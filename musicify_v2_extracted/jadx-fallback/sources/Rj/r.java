package Rj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface r<T> extends Qj.InterfaceC1832g<T> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static /* synthetic */ Qj.InterfaceC1832g a(Rj.r r1, p108ei.e r2, int r3, Pj.a r4, int r5) {
                r0 = r5 & 1
                if (r0 == 0) goto L6
                ei.f r2 = p108ei.f.f57341a
            L6:
                r0 = r5 & 2
                if (r0 == 0) goto Lb
                r3 = -3
            Lb:
                r5 = r5 & 4
                if (r5 == 0) goto L11
                Pj.a r4 = Pj.a.SUSPEND
            L11:
                Qj.g r1 = r1.c(r2, r3, r4)
                return r1
        }
    }

    Qj.InterfaceC1832g<T> c(p108ei.e r1, int r2, Pj.a r3);
}
