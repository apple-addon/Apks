package com.apple.android.music.mediaapi.models.audioanalysis.attributes;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0017\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001f\u001eB+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007B9\b\u0016\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0013\u0010\u0014R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019¨\u0006 "}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;", "Ljava/io/Serializable;", "", "main", "beginning", "ending", "<init>", "(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Double;Ljava/lang/Double;Ljava/lang/Double;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self", "(Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;Lek/b;Ldk/e;)V", "Ljava/lang/Double;", "getMain", "()Ljava/lang/Double;", "setMain", "(Ljava/lang/Double;)V", "getBeginning", "setBeginning", "getEnding", "setEnding", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public class MainBegEnding implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding.Companion Companion = null;
    private java.lang.Double beginning;
    private java.lang.Double ending;
    private java.lang.Double main;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/audioanalysis/attributes/MainBegEnding;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding$$serializer r0 = com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding$Companion r0 = new com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding.Companion = r0
            return
    }

    public MainBegEnding() {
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

    public /* synthetic */ MainBegEnding(int r2, java.lang.Double r3, java.lang.Double r4, java.lang.Double r5, fk.k0 r6) {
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

    public MainBegEnding(java.lang.Double r1, java.lang.Double r2, java.lang.Double r3) {
            r0 = this;
            r0.<init>()
            r0.main = r1
            r0.beginning = r2
            r0.ending = r3
            return
    }

    public /* synthetic */ MainBegEnding(java.lang.Double r2, java.lang.Double r3, java.lang.Double r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lb
            r3 = r0
        Lb:
            r5 = r5 & 4
            if (r5 == 0) goto L10
            r4 = r0
        L10:
            r1.<init>(r2, r3, r4)
            return
    }

    public static final /* synthetic */ void write$Self(com.apple.android.music.mediaapi.models.audioanalysis.attributes.MainBegEnding r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.Double r0 = r3.main
            if (r0 == 0) goto L13
        Lb:
            fk.t r0 = fk.C4976t.f58353a
            java.lang.Double r1 = r3.main
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.Double r0 = r3.beginning
            if (r0 == 0) goto L26
        L1e:
            fk.t r0 = fk.C4976t.f58353a
            java.lang.Double r1 = r3.beginning
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.Double r0 = r3.ending
            if (r0 == 0) goto L39
        L31:
            fk.t r0 = fk.C4976t.f58353a
            java.lang.Double r3 = r3.ending
            r1 = 2
            r4.Z(r5, r1, r0, r3)
        L39:
            return
    }

    public final java.lang.Double getBeginning() {
            r0 = this;
            java.lang.Double r0 = r0.beginning
            return r0
    }

    public final java.lang.Double getEnding() {
            r0 = this;
            java.lang.Double r0 = r0.ending
            return r0
    }

    public final java.lang.Double getMain() {
            r0 = this;
            java.lang.Double r0 = r0.main
            return r0
    }

    public final void setBeginning(java.lang.Double r1) {
            r0 = this;
            r0.beginning = r1
            return
    }

    public final void setEnding(java.lang.Double r1) {
            r0 = this;
            r0.ending = r1
            return
    }

    public final void setMain(java.lang.Double r1) {
            r0 = this;
            r0.main = r1
            return
    }
}
