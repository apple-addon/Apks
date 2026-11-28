package com.apple.mediaservices.amskit.bindings.privacy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Privacy/PrivacyBundle.hpp", "AMSKit/Android/library/src/main/cpp/AndroidPrivacyBundle.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\bH\u0083 ¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyBundle;", "Lorg/bytedeco/javacpp/Pointer;", "", "identifier", "Lai/z;", "version", "<init>", "(Ljava/lang/String;JLkotlin/jvm/internal/g;)V", "", "", "allocate", "(Ljava/lang/String;J)V", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class IPrivacyBundle extends org.bytedeco.javacpp.Pointer {
    private IPrivacyBundle(java.lang.String r2, long r3) {
            r1 = this;
            java.lang.String r0 = "identifier"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.allocate(r2, r3)
            return
    }

    public /* synthetic */ IPrivacyBundle(java.lang.String r1, long r2, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @org.bytedeco.javacpp.annotation.Name({"::std::make_unique<AMSCore::AndroidPrivacyBundle>"})
    @org.bytedeco.javacpp.annotation.UniquePtr
    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, long r2);
}
