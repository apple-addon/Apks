package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"FairPlayStructuresPublic.h"}, link = {"storeapi"})
@org.bytedeco.javacpp.annotation.Name({"FairPlayAndroidHWInfo"})
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\b\u0010\u0003J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u000e\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0016\u001a\u00020\u00072\b\b\u0001\u0010\u0010\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0016\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0019\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", "size", "(J)V", "", "allocate", "allocateArray", "position", "at", "(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;", "", "AndroidHwIDFieldFilledFlag", "()Z", "value", "(Z)V", "Lorg/bytedeco/javacpp/BytePointer;", "AndroidHwID", "()Lorg/bytedeco/javacpp/BytePointer;", "", "AndroidHwIDFieldEnum", "()I", "(I)V", "AndroidHwIDFieldLength", "Companion", "a", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FairPlayAndroidHWInfo extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.a Companion = null;
    private static final int kFairPlayAndroidAndroidID = 3;
    private static final int kFairPlayAndroidHwProperties = 0;
    private static final int kFairPlayAndroidMacAddress = 1;
    private static final int kFairPlayAndroidReserved2 = 4;
    private static final int kFairPlayAndroidReserved3 = 5;
    private static final int kFairPlayAndroidSavedSerialNo = 2;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo$a r0 = new com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo$a
            r0.<init>()
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.Companion = r0
            return
    }

    public FairPlayAndroidHWInfo() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public FairPlayAndroidHWInfo(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public static final /* synthetic */ int access$getKFairPlayAndroidAndroidID$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.kFairPlayAndroidAndroidID
            return r0
    }

    public static final /* synthetic */ int access$getKFairPlayAndroidHwProperties$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.kFairPlayAndroidHwProperties
            return r0
    }

    public static final /* synthetic */ int access$getKFairPlayAndroidMacAddress$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.kFairPlayAndroidMacAddress
            return r0
    }

    public static final /* synthetic */ int access$getKFairPlayAndroidReserved2$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.kFairPlayAndroidReserved2
            return r0
    }

    public static final /* synthetic */ int access$getKFairPlayAndroidReserved3$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.kFairPlayAndroidReserved3
            return r0
    }

    public static final /* synthetic */ int access$getKFairPlayAndroidSavedSerialNo$cp() {
            int r0 = com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo.kFairPlayAndroidSavedSerialNo
            return r0
    }

    private final native void allocate();

    private final native void allocateArray(long r1);

    @org.bytedeco.javacpp.annotation.Cast({"unsigned char*"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native org.bytedeco.javacpp.BytePointer AndroidHwID();

    @org.bytedeco.javacpp.annotation.Cast({"FairPlayAndroidHwInfoField"})
    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native int AndroidHwIDFieldEnum();

    @org.bytedeco.javacpp.annotation.MemberSetter
    public final native void AndroidHwIDFieldEnum(@org.bytedeco.javacpp.annotation.Cast({"FairPlayAndroidHwInfoField"}) int r1);

    @org.bytedeco.javacpp.annotation.MemberSetter
    public final native void AndroidHwIDFieldFilledFlag(boolean r1);

    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native boolean AndroidHwIDFieldFilledFlag();

    @org.bytedeco.javacpp.annotation.MemberGetter
    public final native int AndroidHwIDFieldLength();

    @org.bytedeco.javacpp.annotation.MemberSetter
    public final native void AndroidHwIDFieldLength(int r1);

    public final com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo at(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            java.lang.String r1 = "position(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo r0 = (com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo) r0
            return r0
    }
}
