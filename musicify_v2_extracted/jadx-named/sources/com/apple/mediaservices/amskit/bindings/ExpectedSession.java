package com.apple.mediaservices.amskit.bindings;

import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoOffset;
import org.bytedeco.javacpp.annotation.Properties;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Name({"AMSCore::Expected<AMSCore::Session, AMSCore::Error>"})
@NoOffset
@Properties(inherit = {NativeLibraryConfig.class})
public class ExpectedSession extends NativeExpected<Session> {
    public ExpectedSession(Session session) {
        allocate(session);
    }

    @Name({"AMSCore::createSharedExpectedError<AMSCore::Session, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Error error);

    @Name({"AMSCore::createSharedExpected<AMSCore::Session, AMSCore::Error>"})
    @SharedPtr
    private native void allocate(@ByRef(true) Session session);

    @ByVal
    @Name({"AMSCore::moveValue<AMSCore::Session, AMSCore::Error>"})
    @Namespace("")
    public static native Session takeValue(@ByRef(true) ExpectedSession expectedSession);

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @ByVal
    public native Error error();

    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    @Name({"has_value"})
    public native boolean hasValue();

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.apple.mediaservices.amskit.bindings.NativeExpected
    public Session value() {
        return takeValue(this);
    }

    public ExpectedSession(Error error) {
        allocate(error);
    }
}
