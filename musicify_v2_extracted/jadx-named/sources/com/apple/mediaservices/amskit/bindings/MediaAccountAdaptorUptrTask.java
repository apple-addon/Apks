package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr;
import kotlin.coroutines.Continuation;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.Raw;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Android/library/src/main/cpp/TaskAdaptor.hpp", "AMSKit/Android/library/src/main/cpp/CompletableTaskAdaptor.hpp"})
@Name({"AMSCore::Task<std::unique_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
@Properties(inherit = {NativeLibraryConfig.class})
public class MediaAccountAdaptorUptrTask extends Task<MediaAccountAdaptorUptr> {

    /* JADX INFO: compiled from: MusicApp */
    @Name({"::AMSCore::CompletableTaskAdaptor<std::unique_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
    @Namespace("")
    public static class Completable extends Pointer implements Task.ICompletable {
        @SharedPtr
        public static native Completable make();

        public native void complete(@ByRef(true) ExpectedMediaAccountAdaptorUptr expectedMediaAccountAdaptorUptr);

        @Override // com.apple.mediaservices.amskit.bindings.Task.ICompletable
        public void completeError(Error error) {
            complete(new ExpectedMediaAccountAdaptorUptr(error));
        }

        @ByVal
        public native MediaAccountAdaptorUptrTask takeTask();
    }

    /* JADX INFO: compiled from: MusicApp */
    @Name({"::AMSCore::TaskCallbackAdaptor<std::unique_ptr<AMSCore::IMediaAccount>, AMSCore::Error>"})
    public static class TaskCallbackAdaptor extends Pointer {
        @SharedPtr
        public static native TaskCallbackAdaptor make();

        @ByVal
        public native ExpectedMediaAccountAdaptorUptr get();

        public native void then(@Raw NativeCallback nativeCallback, @Raw(withEnv = true) Class<NativeCallback> cls, @ByRef(true) MediaAccountAdaptorUptrTask mediaAccountAdaptorUptrTask);
    }

    @Override // com.apple.mediaservices.amskit.bindings.Task
    public void fromContinuation(final Continuation<? super NativeExpected<MediaAccountAdaptorUptr>> continuation) {
        final TaskCallbackAdaptor taskCallbackAdaptorMake = TaskCallbackAdaptor.make();
        taskCallbackAdaptorMake.then(new NativeCallback() { // from class: com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask.1
            @Override // com.apple.mediaservices.amskit.bindings.NativeCallback
            public void call() {
                try {
                    continuation.resumeWith(taskCallbackAdaptorMake.get());
                } finally {
                    taskCallbackAdaptorMake.close();
                    this.close();
                }
            }
        }, NativeCallback.class, this);
    }
}
