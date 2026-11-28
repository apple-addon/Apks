package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B%\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/MultiplexResult;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/internals/Target;", "target", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/Target;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/MultiplexResult;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/internals/Target;", "getTarget", "()Lcom/apple/android/music/mediaapi/models/internals/Target;", "setTarget", "(Lcom/apple/android/music/mediaapi/models/internals/Target;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class MultiplexResult implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.internals.MultiplexResult.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.internals.Target target;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/MultiplexResult$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/MultiplexResult;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.MultiplexResult> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.MultiplexResult$$serializer r0 = com.apple.android.music.mediaapi.models.internals.MultiplexResult$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.MultiplexResult$Companion r0 = new com.apple.android.music.mediaapi.models.internals.MultiplexResult$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.MultiplexResult.Companion = r0
            return
    }

    public MultiplexResult() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ MultiplexResult(int r1, com.apple.android.music.mediaapi.models.internals.Target r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.target = r1
            return
        Lb:
            r0.target = r2
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.MultiplexResult r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            com.apple.android.music.mediaapi.models.internals.Target r0 = r2.target
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.mediaapi.models.internals.Target$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Target$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.internals.Target r2 = r2.target
            r1 = 0
            r3.Z(r4, r1, r0, r2)
        L13:
            return
    }

    public final com.apple.android.music.mediaapi.models.internals.Target getTarget() {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Target r0 = r0.target
            return r0
    }

    public final void setTarget(com.apple.android.music.mediaapi.models.internals.Target r1) {
            r0 = this;
            r0.target = r1
            return
    }
}
