package com.apple.android.music.foothill.javanative;

import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Platform(include = {"FairPlayStructuresPublic.h", "PlatformTypes.h"}, link = {"storeapi"})
@Name({"FPSubscriptionInfo"})
@Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\u0006\u001a\u00020\u0007H\u0083 J\t\u0010\b\u001a\u00020\tH\u0083 R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "accountIDRaw", "", "stateRaw", "", "accountID", "getAccountID", "()J", "state", "getState", "()I", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class FPSubscriptionInfo extends Pointer {
    public FPSubscriptionInfo() {
        allocate();
    }

    @MemberGetter
    @Name({"accountID"})
    private final native long accountIDRaw();

    private final native void allocate();

    @MemberGetter
    @Name({"state"})
    private final native int stateRaw();

    public final long getAccountID() {
        return accountIDRaw();
    }

    public final int getState() {
        return stateRaw();
    }
}
