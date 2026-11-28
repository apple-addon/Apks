package com.apple.android.music.data.update;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0017\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B%\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0002\u0010\nJ'\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u0012\u0004\b\u0015\u0010\u0003¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/data/update/AppleApps;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/data/update/AppleMusic;", "appleMusic", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/data/update/AppleMusic;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$app_fuseRelease", "(Lcom/apple/android/music/data/update/AppleApps;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/data/update/AppleMusic;", "getAppleMusic$annotations", "Companion", "$serializer", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AppleApps implements java.io.Serializable {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.update.AppleApps.Companion Companion = null;
    public final com.apple.android.music.data.update.AppleMusic appleMusic;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/update/AppleApps$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/data/update/AppleApps;", "serializer", "()Lbk/c;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.data.update.AppleApps> serializer() {
                r0 = this;
                com.apple.android.music.data.update.AppleApps$$serializer r0 = com.apple.android.music.data.update.AppleApps$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.data.update.AppleApps$Companion r0 = new com.apple.android.music.data.update.AppleApps$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.update.AppleApps.Companion = r0
            return
    }

    public AppleApps() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ AppleApps(int r1, com.apple.android.music.data.update.AppleMusic r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lb
            r1 = 0
            r0.appleMusic = r1
            return
        Lb:
            r0.appleMusic = r2
            return
    }

    public static /* synthetic */ void getAppleMusic$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$app_fuseRelease(com.apple.android.music.data.update.AppleApps r2, ek.b r3, p088dk.e r4) {
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            com.apple.android.music.data.update.AppleMusic r0 = r2.appleMusic
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.data.update.AppleMusic$$serializer r0 = com.apple.android.music.data.update.AppleMusic$$serializer.INSTANCE
            com.apple.android.music.data.update.AppleMusic r2 = r2.appleMusic
            r1 = 0
            r3.Z(r4, r1, r0, r2)
        L13:
            return
    }
}
