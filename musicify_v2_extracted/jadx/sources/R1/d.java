package R1;

import p291o1.E;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f16369a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p154h1.a {
    }

    public static final void a(s sVar, E e10) {
        long jI = e10.f66494i0.f66677c.I(0L);
        int iRound = Math.round(Float.intBitsToFloat((int) (jI >> 32)));
        int iRound2 = Math.round(Float.intBitsToFloat((int) (jI & 4294967295L)));
        sVar.layout(iRound, iRound2, sVar.getMeasuredWidth() + iRound, sVar.getMeasuredHeight() + iRound2);
    }
}
