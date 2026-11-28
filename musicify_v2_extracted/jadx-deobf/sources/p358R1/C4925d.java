package p358R1;

import p663h1.InterfaceC18861a;
import p786o1.C20956E;

/* JADX INFO: renamed from: R1.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4925d {

    /* JADX INFO: renamed from: a */
    public static final a f16570a = new a();

    /* JADX INFO: renamed from: R1.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC18861a {
    }

    /* JADX INFO: renamed from: a */
    public static final void m7169a(C4940s c4940s, C20956E c20956e) {
        long jMo26995I = c20956e.f68163i0.f68351c.mo26995I(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jMo26995I >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jMo26995I & 4294967295L)));
        c4940s.layout(iRound, iRound2, c4940s.getMeasuredWidth() + iRound, c4940s.getMeasuredHeight() + iRound2);
    }
}
