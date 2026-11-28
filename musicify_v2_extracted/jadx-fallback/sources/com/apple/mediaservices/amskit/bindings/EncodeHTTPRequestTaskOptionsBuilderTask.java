package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/TaskAdaptor.hpp", "AMSKit/Android/library/src/main/cpp/CompletableTaskAdaptor.hpp"})
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Task<AMSCore::EncodeHTTPRequestTask::OptionsBuilder, AMSCore::Error>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class EncodeHTTPRequestTaskOptionsBuilderTask extends com.apple.mediaservices.amskit.bindings.Task<com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder> {


    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"::AMSCore::TaskCallbackAdaptor<AMSCore::EncodeHTTPRequestTask::OptionsBuilder, AMSCore::Error>"})
    public static class TaskCallbackAdaptor extends org.bytedeco.javacpp.Pointer {
        public TaskCallbackAdaptor() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.SharedPtr
        public static native com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilderTask.TaskCallbackAdaptor make();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.mediaservices.amskit.bindings.ExpectedEncodeHTTPRequestTaskOptionsBuilder get();

        public native void then(@org.bytedeco.javacpp.annotation.Raw com.apple.mediaservices.amskit.bindings.NativeCallback r1, @org.bytedeco.javacpp.annotation.Raw(withEnv = true) java.lang.Class<com.apple.mediaservices.amskit.bindings.NativeCallback> r2, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilderTask r3);
    }

    public EncodeHTTPRequestTaskOptionsBuilderTask() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.Task
    public void fromContinuation(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.NativeExpected<com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilder>> r3) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilderTask$TaskCallbackAdaptor r0 = com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilderTask.TaskCallbackAdaptor.make()
            com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilderTask$1 r1 = new com.apple.mediaservices.amskit.bindings.EncodeHTTPRequestTaskOptionsBuilderTask$1
            r1.<init>(r2, r3, r0, r2)
            java.lang.Class<com.apple.mediaservices.amskit.bindings.NativeCallback> r3 = com.apple.mediaservices.amskit.bindings.NativeCallback.class
            r0.then(r1, r3, r2)
            return
    }
}
