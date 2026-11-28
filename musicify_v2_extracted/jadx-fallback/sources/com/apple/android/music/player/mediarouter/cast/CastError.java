package com.apple.android.music.player.mediarouter.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B-\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastError;", "", "<init>", "()V", "", "seen0", "", "message", "errorCode", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;ILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/player/mediarouter/cast/CastError;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getMessage", "()Ljava/lang/String;", "I", "getErrorCode", "()I", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class CastError {
    public static final int $stable = 0;
    public static final com.apple.android.music.player.mediarouter.cast.CastError.Companion Companion = null;
    private final int errorCode;
    private final java.lang.String message;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/player/mediarouter/cast/CastError$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/player/mediarouter/cast/CastError;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.player.mediarouter.cast.CastError> serializer() {
                r0 = this;
                com.apple.android.music.player.mediarouter.cast.CastError$$serializer r0 = com.apple.android.music.player.mediarouter.cast.CastError$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.player.mediarouter.cast.CastError$Companion r0 = new com.apple.android.music.player.mediarouter.cast.CastError$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.player.mediarouter.cast.CastError.Companion = r0
            return
    }

    public CastError() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ CastError(int r1, java.lang.String r2, int r3, fk.k0 r4) {
            r0 = this;
            r0.<init>()
            r4 = r1 & 1
            if (r4 != 0) goto L8
            r2 = 0
        L8:
            r0.message = r2
            r1 = r1 & 2
            if (r1 != 0) goto L12
            r1 = 0
            r0.errorCode = r1
            return
        L12:
            r0.errorCode = r3
            return
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.player.mediarouter.cast.CastError r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.message
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.message
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            int r0 = r3.errorCode
            if (r0 == 0) goto L24
        L1e:
            int r3 = r3.errorCode
            r0 = 1
            r4.Y(r0, r3, r5)
        L24:
            return
    }

    public final int getErrorCode() {
            r0 = this;
            int r0 = r0.errorCode
            return r0
    }

    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }
}
