#include <jni.h>
#include <string>

extern "C"
jstring
Java_com_qamar_myapplication_MainActivity_secureText(
        JNIEnv* env,
        jobject /* this */) {
    std::string baseURL = "https://dragonball-api.com/";
    return env->NewStringUTF(baseURL.c_str());
}

extern "C"
JNIEXPORT jstring JNICALL
Java_com_abhi41_planet_core_1network_di_NetworkModule_baseUrlFromJNI(
        JNIEnv* env,
        jclass clazz) {
    std::string baseURL = "https://dragonball-api.com/";
    return env->NewStringUTF(baseURL.c_str());
}