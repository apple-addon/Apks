package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/TaskAdaptor.hpp", "AMSKit/Android/library/src/main/cpp/CompletableTaskAdaptor.hpp"})
@org.bytedeco.javacpp.annotation.Name({"AMSCore::Task<std::vector<std::unique_ptr<AMSCore::IMediaAccount> >, AMSCore::Error>"})
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class IMediaAccountVectorTask extends com.apple.mediaservices.amskit.bindings.Task<com.apple.mediaservices.amskit.bindings.IMediaAccountVector> {


    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"::AMSCore::CompletableTaskAdaptor<std::vector<std::unique_ptr<AMSCore::IMediaAccount> >, AMSCore::Error>"})
    @org.bytedeco.javacpp.annotation.Namespace("")
    public static class Completable extends org.bytedeco.javacpp.Pointer implements com.apple.mediaservices.amskit.bindings.Task.ICompletable {
        public Completable() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.SharedPtr
        public static native com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask.Completable make();

        public native void complete(@org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.ExpectedIMediaAccountVector r1);

        @Override // com.apple.mediaservices.amskit.bindings.Task.ICompletable
        public void completeError(com.apple.mediaservices.amskit.bindings.Error r2) {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.ExpectedIMediaAccountVector r0 = new com.apple.mediaservices.amskit.bindings.ExpectedIMediaAccountVector
                r0.<init>(r2)
                r1.complete(r0)
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask takeTask();
    }

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Name({"::AMSCore::TaskCallbackAdaptor<std::vector<std::unique_ptr<AMSCore::IMediaAccount> >, AMSCore::Error>"})
    public static class TaskCallbackAdaptor extends org.bytedeco.javacpp.Pointer {
        public TaskCallbackAdaptor() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.SharedPtr
        public static native com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask.TaskCallbackAdaptor make();

        @org.bytedeco.javacpp.annotation.ByVal
        public native com.apple.mediaservices.amskit.bindings.ExpectedIMediaAccountVector get();

        public native void then(@org.bytedeco.javacpp.annotation.Raw com.apple.mediaservices.amskit.bindings.NativeCallback r1, @org.bytedeco.javacpp.annotation.Raw(withEnv = true) java.lang.Class<com.apple.mediaservices.amskit.bindings.NativeCallback> r2, @org.bytedeco.javacpp.annotation.ByRef(true) com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask r3);
    }

    public IMediaAccountVectorTask() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.mediaservices.amskit.bindings.Task
    public void fromContinuation(kotlin.coroutines.Continuation<? super com.apple.mediaservices.amskit.bindings.NativeExpected<com.apple.mediaservices.amskit.bindings.IMediaAccountVector>> r3) {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask$TaskCallbackAdaptor r0 = com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask.TaskCallbackAdaptor.make()
            com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask$1 r1 = new com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask$1
            r1.<init>(r2, r3, r0, r2)
            java.lang.Class<com.apple.mediaservices.amskit.bindings.NativeCallback> r3 = com.apple.mediaservices.amskit.bindings.NativeCallback.class
            r0.then(r1, r3, r2)
            return
    }
}
