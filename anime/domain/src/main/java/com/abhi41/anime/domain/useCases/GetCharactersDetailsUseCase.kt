package com.abhi41.anime.domain.useCases

import com.abhi41.anime.domain.models.CharacterDetails
import com.abhi41.anime.domain.repository.AnimeRepository
import com.abhi41.anime.utils.DispatcherProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import javax.inject.Inject

class GetCharactersDetailsUseCase @Inject constructor(
    private val animeRepository: AnimeRepository,
    private val dispatcherProvider: DispatcherProvider
){

    operator fun invoke(id: Int) = flow<Result<CharacterDetails>> {
        emit(animeRepository.getCharecterDetails(id))
    }.catch {
        emit(Result.failure(it))
    }.flowOn(dispatcherProvider.io)

}