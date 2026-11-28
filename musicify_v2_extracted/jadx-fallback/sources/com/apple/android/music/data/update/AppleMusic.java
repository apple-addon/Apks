package com.apple.android.music.data.update;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001b\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B+\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\b\u0010\u0019¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/data/update/AppleMusic;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "version", "", "isMandatoryUpdate", "Lfk/k0;", "serializationConstructorMarker", "(IIZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/update/AppleMusic;Lek/b;Ldk/e;)V", "write$Self", "I", "getVersion", "()I", "Z", "()Z", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AppleMusic implements java.io.Serializable {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.update.AppleMusic.Companion Companion = null;
    private final boolean isMandatoryUpdate;
    private final int version;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/update/AppleMusic$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/update/AppleMusic;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.data.update.AppleMusic> serializer() {
                r0 = this;
                com.apple.android.music.data.update.AppleMusic$$serializer r0 = com.apple.android.music.data.update.AppleMusic$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.data.update.AppleMusic$Companion r0 = new com.apple.android.music.data.update.AppleMusic$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.update.AppleMusic.Companion = r0
            return
    }

    public AppleMusic() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ AppleMusic(int r2, int r3, boolean r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.version = r0
            goto Ld
        Lb:
            r1.version = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.isMandatoryUpdate = r0
            return
        L14:
            r1.isMandatoryUpdate = r4
            return
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.data.update.AppleMusic r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            int r0 = r2.version
            if (r0 == 0) goto L11
        Lb:
            int r0 = r2.version
            r1 = 0
            r3.Y(r1, r0, r4)
        L11:
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L18
            goto L1c
        L18:
            boolean r0 = r2.isMandatoryUpdate
            if (r0 == 0) goto L22
        L1c:
            boolean r2 = r2.isMandatoryUpdate
            r0 = 1
            r3.y(r4, r0, r2)
        L22:
            return
    }

    public final int getVersion() {
            r0 = this;
            int r0 = r0.version
            return r0
    }

    public final boolean isMandatoryUpdate() {
            r0 = this;
            boolean r0 = r0.isMandatoryUpdate
            return r0
    }
}
