package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0002 \u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B9\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0002\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR$\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001a¨\u0006!"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;", "main", "beginning", "ending", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;", "getMain", "()Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;", "setMain", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BaseLoudness;)V", "getBeginning", "setBeginning", "getEnding", "setEnding", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Loudness implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness.Companion Companion = null;
    private com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness beginning;
    private com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness ending;
    private com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness main;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/Loudness;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness$Companion r0 = new com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness.Companion = r0
            return
    }

    public Loudness() {
            r0 = this;
            r0.<init>()
            return
    }

    public /* synthetic */ Loudness(int r2, com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r3, com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r4, com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r5, fk.k0 r6) {
            r1 = this;
            r1.<init>()
            r6 = r2 & 1
            r0 = 0
            if (r6 != 0) goto Lb
            r1.main = r0
            goto Ld
        Lb:
            r1.main = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.beginning = r0
            goto L16
        L14:
            r1.beginning = r4
        L16:
            r2 = r2 & 4
            if (r2 != 0) goto L1d
            r1.ending = r0
            return
        L1d:
            r1.ending = r5
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.audioanalysis.attributes.Loudness r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r0 = r3.main
            if (r0 == 0) goto L13
        Lb:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r1 = r3.main
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r0 = r3.beginning
            if (r0 == 0) goto L26
        L1e:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r1 = r3.beginning
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r0 = r3.ending
            if (r0 == 0) goto L39
        L31:
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness$$serializer.INSTANCE
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r3 = r3.ending
            r1 = 2
            r4.Z(r5, r1, r0, r3)
        L39:
            return
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness getBeginning() {
            r0 = this;
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r0 = r0.beginning
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness getEnding() {
            r0 = this;
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r0 = r0.ending
            return r0
    }

    public final com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness getMain() {
            r0 = this;
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r0 = r0.main
            return r0
    }

    public final void setBeginning(com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r1) {
            r0 = this;
            r0.beginning = r1
            return
    }

    public final void setEnding(com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r1) {
            r0 = this;
            r0.ending = r1
            return
    }

    public final void setMain(com.apple.android.music.mediaapi.models.audioanalysis.attributes.BaseLoudness r1) {
            r0 = this;
            r0.main = r1
            return
    }
}
