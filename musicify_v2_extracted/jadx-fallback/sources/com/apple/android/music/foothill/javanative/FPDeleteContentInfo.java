package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"FairPlayStructuresPublic.h", "PlatformTypes.h"}, link = {"storeapi"})
@org.bytedeco.javacpp.annotation.Name({"FPDeleteContentInfo"})
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\t\u001a\u00020\u0007H\u0087 J\u0011\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\n\u001a\u00020\u0007H\u0087 J\u0011\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\u000b\u001a\u00020\fH\u0087 J\u0011\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\fH\u0087 ¨\u0006\r"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "purchaserAccountID", "", "value", "downloaderAccountID", "familyID", "familyDepartureFlag", "", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FPDeleteContentInfo extends org.bytedeco.javacpp.Pointer {
    public FPDeleteContentInfo() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    private final native void allocate();

    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native long downloaderAccountID();

    @org.bytedeco.javacpp.annotation.MemberSetter
    public final native void downloaderAccountID(long r1);

    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native int familyDepartureFlag();

    @org.bytedeco.javacpp.annotation.MemberSetter
    public final native void familyDepartureFlag(int r1);

    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native long familyID();

    @org.bytedeco.javacpp.annotation.MemberSetter
    public final native void familyID(long r1);

    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native long purchaserAccountID();

    @org.bytedeco.javacpp.annotation.MemberSetter
    public final native void purchaserAccountID(long r1);
}
