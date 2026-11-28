package com.apple.android.music.foothill.javanative;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.MemberSetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Platform(include = {"FairPlayStructuresPublic.h", "PlatformTypes.h"}, link = {"storeapi"})
@Name({"FPDeleteContentInfo"})
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0011\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\t\u001a\u00020\u0007H\u0087 J\u0011\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\n\u001a\u00020\u0007H\u0087 J\u0011\u0010\n\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\u000b\u001a\u00020\fH\u0087 J\u0011\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\fH\u0087 ¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FPDeleteContentInfo;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "purchaserAccountID", "", "value", "downloaderAccountID", "familyID", "familyDepartureFlag", "", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FPDeleteContentInfo extends Pointer {
    public FPDeleteContentInfo() {
        allocate();
    }

    private final native void allocate();

    @MemberGetter
    public final native long downloaderAccountID();

    @MemberSetter
    public final native void downloaderAccountID(long value);

    @MemberGetter
    public final native int familyDepartureFlag();

    @MemberSetter
    public final native void familyDepartureFlag(int value);

    @MemberGetter
    public final native long familyID();

    @MemberSetter
    public final native void familyID(long value);

    @MemberGetter
    public final native long purchaserAccountID();

    @MemberSetter
    public final native void purchaserAccountID(long value);
}
