package U4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Qj.InterfaceC1832g<androidx.paging.W<T>> f22064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p108ei.e f22065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final U4.e.a f22066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f22067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f22068e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.paging.Y<T> {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final /* synthetic */ U4.e<T> f22069m;

        public a(U4.e<T> r1, p108ei.e r2, androidx.paging.W<T> r3) {
                r0 = this;
                r0.f22069m = r1
                r0.<init>(r2, r3)
                return
        }

        @Override // androidx.paging.Y
        public final kotlin.Unit b() {
                r1 = this;
                U4.e<T> r1 = r1.f22069m
                U4.e$a r0 = r1.f22066c
                T4.B r0 = r0.c()
                z0.C0 r1 = r1.f22067d
                r1.setValue(r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public e(Qj.InterfaceC1832g<androidx.paging.W<T>> r7) {
            r6 = this;
            java.lang.String r0 = "flow"
            kotlin.jvm.internal.l.g(r7, r0)
            r6.<init>()
            r6.f22064a = r7
            ai.t r0 = p312p1.T.f67837x
            java.lang.Object r0 = r0.getValue()
            ei.e r0 = (p108ei.e) r0
            r6.f22065b = r0
            boolean r1 = r7 instanceof Qj.n0
            if (r1 == 0) goto L25
            Qj.n0 r7 = (Qj.n0) r7
            java.util.List r7 = r7.d()
            java.lang.Object r7 = p042bi.v.d0(r7)
            androidx.paging.W r7 = (androidx.paging.W) r7
            goto L26
        L25:
            r7 = 0
        L26:
            U4.e$a r1 = new U4.e$a
            r1.<init>(r6, r0, r7)
            r6.f22066c = r1
            T4.B r7 = r1.c()
            z0.C0 r7 = C4.f.h(r7)
            r6.f22067d = r7
            Qj.l0 r7 = r1.f32668k
            Qj.j0 r7 = r7.f16135a
            java.lang.Object r7 = r7.getValue()
            T4.n r7 = (T4.C2364n) r7
            if (r7 != 0) goto L52
            T4.n r0 = new T4.n
            androidx.paging.y r4 = U4.h.f22080a
            androidx.paging.x r1 = r4.f32879a
            r5 = 0
            androidx.paging.x r2 = r4.f32880b
            androidx.paging.x r3 = r4.f32881c
            r0.<init>(r1, r2, r3, r4, r5)
            r7 = r0
        L52:
            z0.C0 r7 = C4.f.h(r7)
            r6.f22068e = r7
            return
    }

    public final java.lang.Object a(p150gi.i r3) {
            r2 = this;
            U4.e$a r0 = r2.f22066c
            Qj.l0 r0 = r0.f32668k
            U4.c r1 = new U4.c
            r1.<init>(r2)
            Qj.a0$a r2 = new Qj.a0$a
            r2.<init>(r1)
            Qj.j0 r0 = r0.f16135a
            java.lang.Object r2 = r0.collect(r2, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L19
            goto L1b
        L19:
            kotlin.Unit r2 = kotlin.Unit.f62964a
        L1b:
            if (r2 != r3) goto L1e
            return r2
        L1e:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
