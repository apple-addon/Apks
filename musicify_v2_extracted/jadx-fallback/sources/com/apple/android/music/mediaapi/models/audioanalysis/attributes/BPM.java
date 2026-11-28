package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u001c2\u00020\u0001:\u0002\u001d\u001cB\u0007¢\u0006\u0004\b\u0002\u0010\u0003BC\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R$\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;", "<init>", "()V", "", "seen0", "", "main", "beginning", "ending", "percentDeviation", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Double;", "getPercentDeviation", "()Ljava/lang/Double;", "setPercentDeviation", "(Ljava/lang/Double;)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class BPM extends com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding {
    public static final com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM.Companion Companion = null;
    private java.lang.Double percentDeviation;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/BPM;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM$Companion r0 = new com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM.Companion = r0
            return
    }

    public BPM() {
            r6 = this;
            r4 = 7
            r5 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public /* synthetic */ BPM(int r7, java.lang.Double r8, java.lang.Double r9, java.lang.Double r10, java.lang.Double r11, fk.k0 r12) {
            r6 = this;
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r12
            r0.<init>(r1, r2, r3, r4, r5)
            r6 = r1 & 8
            if (r6 != 0) goto L11
            r6 = 0
            r0.percentDeviation = r6
            return
        L11:
            r0.percentDeviation = r11
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.audioanalysis.attributes.BPM r2, ek.b r3, p088dk.e r4) {
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding.write$Self(r2, r3, r4)
            boolean r0 = r3.u0(r4)
            if (r0 == 0) goto La
            goto Le
        La:
            java.lang.Double r0 = r2.percentDeviation
            if (r0 == 0) goto L16
        Le:
            fk.t r0 = fk.C4976t.f58353a
            java.lang.Double r2 = r2.percentDeviation
            r1 = 3
            r3.Z(r4, r1, r0, r2)
        L16:
            return
    }

    public final java.lang.Double getPercentDeviation() {
            r0 = this;
            java.lang.Double r0 = r0.percentDeviation
            return r0
    }

    public final void setPercentDeviation(java.lang.Double r1) {
            r0 = this;
            r0.percentDeviation = r1
            return
    }
}
