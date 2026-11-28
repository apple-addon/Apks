package com.apple.android.music.foothill.javanative;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"FairPlayStructuresPublic.h", "PlatformTypes.h"}, link = {"storeapi"})
@org.bytedeco.javacpp.annotation.Name({"FPSubscriptionInfo"})
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\t\u0010\u0006\u001a\u00020\u0007H\u0083 J\t\u0010\b\u001a\u00020\tH\u0083 R\u0011\u0010\n\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\r\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/foothill/javanative/FPSubscriptionInfo;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "accountIDRaw", "", "stateRaw", "", "accountID", "getAccountID", "()J", "state", "getState", "()I", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FPSubscriptionInfo extends org.bytedeco.javacpp.Pointer {
    public FPSubscriptionInfo() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Name({"accountID"})
    private final native long accountIDRaw();

    private final native void allocate();

    @org.bytedeco.javacpp.annotation.MemberGetter
    @org.bytedeco.javacpp.annotation.Name({"state"})
    private final native int stateRaw();

    public final long getAccountID() {
            r2 = this;
            long r0 = r2.accountIDRaw()
            return r0
    }

    public final int getState() {
            r0 = this;
            int r0 = r0.stateRaw()
            return r0
    }
}
