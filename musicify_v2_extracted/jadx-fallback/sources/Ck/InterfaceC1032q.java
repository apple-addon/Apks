package Ck;

/* JADX INFO: renamed from: Ck.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1032q {

    /* JADX INFO: renamed from: Ck.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static /* synthetic */ O0.i a(Ck.InterfaceC1032q r7, O0.i r8, boolean r9, p308oi.l r10, p308oi.a r11, int r12) {
                r0 = r12 & 1
                if (r0 == 0) goto L5
                r9 = 1
            L5:
                r2 = r9
                r9 = r12 & 4
                if (r9 == 0) goto L10
                Ck.o r10 = new Ck.o
                r9 = 0
                r10.<init>(r9)
            L10:
                r4 = r10
                r9 = r12 & 8
                if (r9 == 0) goto L1b
                Ck.p r11 = new Ck.p
                r9 = 0
                r11.<init>(r9)
            L1b:
                r5 = r11
                Ck.c$b r6 = Ck.InterfaceC1018c.b.f2303a
                r3 = 0
                r0 = r7
                r1 = r8
                O0.i r7 = r0.a(r1, r2, r3, r4, r5, r6)
                return r7
        }
    }

    O0.i a(O0.i r1, boolean r2, Q.k r3, p308oi.l<? super U0.c, kotlin.Unit> r4, p308oi.a<kotlin.Unit> r5, Ck.InterfaceC1018c r6);

    O0.i b(O0.i r1, p308oi.l r2, p308oi.a r3);
}
