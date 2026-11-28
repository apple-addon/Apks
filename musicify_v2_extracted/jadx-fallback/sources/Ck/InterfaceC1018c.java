package Ck;

/* JADX INFO: renamed from: Ck.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1018c {

    /* JADX INFO: renamed from: Ck.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Ck.InterfaceC1018c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ck.InterfaceC1018c.a f2302a = null;

        static {
                Ck.c$a r0 = new Ck.c$a
                r0.<init>()
                Ck.InterfaceC1018c.a.f2302a = r0
                return
        }

        @Override // Ck.InterfaceC1018c
        public final java.lang.Object a(p173i1.E r7, Ck.C1021f r8, Ck.C1022g r9, Ck.C1023h r10, p308oi.p r11, kotlin.coroutines.Continuation r12) {
                r6 = this;
                float r6 = O.S.f13850a
                O.O r0 = new O.O
                r5 = 0
                r1 = r8
                r2 = r9
                r3 = r10
                r4 = r11
                r0.<init>(r1, r2, r3, r4, r5)
                java.lang.Object r6 = O.C1755i0.b(r7, r0, r12)
                fi.a r7 = p129fi.a.COROUTINE_SUSPENDED
                if (r6 != r7) goto L15
                goto L17
            L15:
                kotlin.Unit r6 = kotlin.Unit.f62964a
            L17:
                if (r6 != r7) goto L1a
                return r6
            L1a:
                kotlin.Unit r6 = kotlin.Unit.f62964a
                return r6
        }
    }

    /* JADX INFO: renamed from: Ck.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Ck.InterfaceC1018c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Ck.InterfaceC1018c.b f2303a = null;

        static {
                Ck.c$b r0 = new Ck.c$b
                r0.<init>()
                Ck.InterfaceC1018c.b.f2303a = r0
                return
        }

        @Override // Ck.InterfaceC1018c
        public final java.lang.Object a(p173i1.E r1, Ck.C1021f r2, Ck.C1022g r3, Ck.C1023h r4, p308oi.p r5, kotlin.coroutines.Continuation r6) {
                r0 = this;
                java.lang.Object r0 = O.S.e(r1, r2, r3, r4, r5, r6)
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                if (r0 != r1) goto L9
                return r0
            L9:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    java.lang.Object a(p173i1.E r1, Ck.C1021f r2, Ck.C1022g r3, Ck.C1023h r4, p308oi.p r5, kotlin.coroutines.Continuation r6);
}
