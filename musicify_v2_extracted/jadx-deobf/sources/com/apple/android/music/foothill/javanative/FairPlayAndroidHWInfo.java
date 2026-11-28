package com.apple.android.music.foothill.javanative;

import com.apple.android.music.playback.util.PlayerConstants;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.BytePointer;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.MemberSetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Platform(include = {"FairPlayStructuresPublic.h"}, link = {"storeapi"})
@Name({"FairPlayAndroidHWInfo"})
@Metadata(m26486d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0082 ¢\u0006\u0004\b\b\u0010\u0003J\u0018\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004H\u0082 ¢\u0006\u0004\b\t\u0010\u0006J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u000e\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u0087 ¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0016\u001a\u00020\u00072\b\b\u0001\u0010\u0010\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0016\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0019\u0010\u0017J\u0018\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u0015H\u0087 ¢\u0006\u0004\b\u0019\u0010\u0018¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "(J)V", "", "allocate", "allocateArray", "position", "at", "(J)Lcom/apple/android/music/foothill/javanative/FairPlayAndroidHWInfo;", "", "AndroidHwIDFieldFilledFlag", "()Z", "value", "(Z)V", "Lorg/bytedeco/javacpp/BytePointer;", "AndroidHwID", "()Lorg/bytedeco/javacpp/BytePointer;", "", "AndroidHwIDFieldEnum", "()I", "(I)V", "AndroidHwIDFieldLength", "Companion", CarrierLinkQueryParameters.ADAM_ID, "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FairPlayAndroidHWInfo extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion();
    private static final int kFairPlayAndroidAndroidID = 3;
    private static final int kFairPlayAndroidHwProperties = 0;
    private static final int kFairPlayAndroidMacAddress = 1;
    private static final int kFairPlayAndroidReserved2 = 4;
    private static final int kFairPlayAndroidReserved3 = 5;
    private static final int kFairPlayAndroidSavedSerialNo = 2;

    /* JADX INFO: renamed from: com.apple.android.music.foothill.javanative.FairPlayAndroidHWInfo$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MusicApp */
    public static final class Companion {
    }

    public FairPlayAndroidHWInfo() {
        allocate();
    }

    private final native void allocate();

    private final native void allocateArray(long size);

    @Cast({"unsigned char*"})
    @MemberGetter
    public final native BytePointer AndroidHwID();

    @Cast({"FairPlayAndroidHwInfoField"})
    @MemberGetter
    public final native int AndroidHwIDFieldEnum();

    @MemberSetter
    public final native void AndroidHwIDFieldEnum(@Cast({"FairPlayAndroidHwInfoField"}) int value);

    @MemberSetter
    public final native void AndroidHwIDFieldFilledFlag(boolean value);

    @MemberGetter
    public final native boolean AndroidHwIDFieldFilledFlag();

    @MemberGetter
    public final native int AndroidHwIDFieldLength();

    @MemberSetter
    public final native void AndroidHwIDFieldLength(int value);

    /* JADX INFO: renamed from: at */
    public final FairPlayAndroidHWInfo m16356at(long position) {
        Pointer pointerPosition = super.position(position);
        C19981l.m26524f(pointerPosition, "position(...)");
        return (FairPlayAndroidHWInfo) pointerPosition;
    }

    public FairPlayAndroidHWInfo(long j10) {
        super((Pointer) null);
        allocateArray(j10);
    }
}
