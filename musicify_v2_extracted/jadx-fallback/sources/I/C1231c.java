package I;

import I.AbstractC1262s;

/* JADX INFO: renamed from: I.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1231c<T, V extends I.AbstractC1262s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final I.S0<T, V> f6715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f6716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final I.C1253n<T, V> f6717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f6718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f6719e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final I.C1236e0 f6720f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final I.C1250l0<T> f6721g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final V f6722h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final V f6723i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final V f6724j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final V f6725k;

    /* JADX INFO: renamed from: I.c$a */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.compose.animation.core.Animatable$snapTo$2", f = "Animatable.kt", l = {}, m = "invokeSuspend", v = 1)
    public static final class a extends p150gi.i implements p308oi.l<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ I.C1231c<T, V> f6726a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ T f6727b;

        public a(I.C1231c<T, V> r1, T r2, kotlin.coroutines.Continuation<? super I.C1231c.a> r3) {
                r0 = this;
                r0.f6726a = r1
                r0.f6727b = r2
                r1 = 1
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(kotlin.coroutines.Continuation<?> r3) {
                r2 = this;
                I.c$a r0 = new I.c$a
                I.c<T, V extends I.s> r1 = r2.f6726a
                T r2 = r2.f6727b
                r0.<init>(r1, r2, r3)
                return r0
        }

        @Override // p308oi.l
        public final java.lang.Object invoke(kotlin.coroutines.Continuation<? super kotlin.Unit> r1) {
                r0 = this;
                kotlin.coroutines.Continuation r1 = (kotlin.coroutines.Continuation) r1
                kotlin.coroutines.Continuation r0 = r0.create(r1)
                I.c$a r0 = (I.C1231c.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                I.c<T, V extends I.s> r2 = r1.f6726a
                I.C1231c.b(r2)
                T r1 = r1.f6727b
                java.lang.Object r1 = I.C1231c.a(r2, r1)
                I.n<T, V extends I.s> r0 = r2.f6717c
                z0.C0 r0 = r0.f6803b
                r0.setValue(r1)
                z0.C0 r2 = r2.f6719e
                r2.setValue(r1)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public C1231c(java.lang.Object r4, I.S0 r5, java.lang.Object r6) {
            r3 = this;
            r3.<init>()
            r3.f6715a = r5
            r3.f6716b = r6
            I.n r0 = new I.n
            r1 = 60
            r2 = 0
            r0.<init>(r5, r4, r2, r1)
            r3.f6717c = r0
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            z0.C0 r5 = C4.f.h(r5)
            r3.f6718d = r5
            z0.C0 r4 = C4.f.h(r4)
            r3.f6719e = r4
            I.e0 r4 = new I.e0
            r4.<init>()
            r3.f6720f = r4
            I.l0 r4 = new I.l0
            r5 = 3
            r4.<init>(r6, r5)
            r3.f6721g = r4
            V extends I.s r4 = r0.f6804c
            boolean r5 = r4 instanceof I.C1255o
            if (r5 == 0) goto L37
            I.o r4 = I.C1235e.f6735e
            goto L47
        L37:
            boolean r5 = r4 instanceof I.C1257p
            if (r5 == 0) goto L3e
            I.p r4 = I.C1235e.f6736f
            goto L47
        L3e:
            boolean r4 = r4 instanceof I.C1259q
            if (r4 == 0) goto L45
            I.q r4 = I.C1235e.f6737g
            goto L47
        L45:
            I.r r4 = I.C1235e.f6738h
        L47:
            java.lang.String r5 = "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable"
            kotlin.jvm.internal.l.e(r4, r5)
            r3.f6722h = r4
            V extends I.s r6 = r0.f6804c
            boolean r0 = r6 instanceof I.C1255o
            if (r0 == 0) goto L57
            I.o r6 = I.C1235e.f6731a
            goto L67
        L57:
            boolean r0 = r6 instanceof I.C1257p
            if (r0 == 0) goto L5e
            I.p r6 = I.C1235e.f6732b
            goto L67
        L5e:
            boolean r6 = r6 instanceof I.C1259q
            if (r6 == 0) goto L65
            I.q r6 = I.C1235e.f6733c
            goto L67
        L65:
            I.r r6 = I.C1235e.f6734d
        L67:
            kotlin.jvm.internal.l.e(r6, r5)
            r3.f6723i = r6
            r3.f6724j = r4
            r3.f6725k = r6
            return
    }

    public /* synthetic */ C1231c(java.lang.Object r1, I.S0 r2, java.lang.Object r3, int r4) {
            r0 = this;
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            r0.<init>(r1, r2, r3)
            return
    }

    public static final java.lang.Object a(I.C1231c r8, java.lang.Object r9) {
            V extends I.s r0 = r8.f6722h
            V extends I.s r1 = r8.f6724j
            boolean r0 = kotlin.jvm.internal.l.c(r1, r0)
            V extends I.s r2 = r8.f6725k
            if (r0 == 0) goto L15
            V extends I.s r0 = r8.f6723i
            boolean r0 = kotlin.jvm.internal.l.c(r2, r0)
            if (r0 == 0) goto L15
            goto L63
        L15:
            I.S0<T, V extends I.s> r8 = r8.f6715a
            oi.l r0 = r8.a()
            java.lang.Object r0 = r0.invoke(r9)
            I.s r0 = (I.AbstractC1262s) r0
            int r3 = r0.b()
            r4 = 0
            r5 = r4
        L27:
            if (r4 >= r3) goto L58
            float r6 = r0.a(r4)
            float r7 = r1.a(r4)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 < 0) goto L41
            float r6 = r0.a(r4)
            float r7 = r2.a(r4)
            int r6 = (r6 > r7 ? 1 : (r6 == r7 ? 0 : -1))
            if (r6 <= 0) goto L55
        L41:
            float r5 = r0.a(r4)
            float r6 = r1.a(r4)
            float r7 = r2.a(r4)
            float r5 = p425ui.j.g(r5, r6, r7)
            r0.e(r5, r4)
            r5 = 1
        L55:
            int r4 = r4 + 1
            goto L27
        L58:
            if (r5 == 0) goto L63
            oi.l r8 = r8.b()
            java.lang.Object r8 = r8.invoke(r0)
            return r8
        L63:
            return r9
    }

    public static final void b(I.C1231c r3) {
            I.n<T, V extends I.s> r0 = r3.f6717c
            V extends I.s r1 = r0.f6804c
            r1.d()
            r1 = -9223372036854775808
            r0.f6805d = r1
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r3 = r3.f6718d
            r3.setValue(r0)
            return
    }

    public static java.lang.Object c(I.C1231c r10, java.lang.Object r11, I.InterfaceC1249l r12, p308oi.l r13, kotlin.coroutines.Continuation r14, int r15) {
            r0 = r15 & 2
            if (r0 == 0) goto L6
            I.l0<T> r12 = r10.f6721g
        L6:
            r1 = r12
            I.S0<T, V extends I.s> r12 = r10.f6715a
            oi.l r12 = r12.b()
            I.n<T, V extends I.s> r0 = r10.f6717c
            V extends I.s r0 = r0.f6804c
            java.lang.Object r12 = r12.invoke(r0)
            r15 = r15 & 8
            if (r15 == 0) goto L1a
            r13 = 0
        L1a:
            r8 = r13
            java.lang.Object r3 = r10.d()
            I.w0 r0 = new I.w0
            I.S0<T, V extends I.s> r2 = r10.f6715a
            oi.l r13 = r2.a()
            java.lang.Object r13 = r13.invoke(r12)
            r5 = r13
            I.s r5 = (I.AbstractC1262s) r5
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            I.n<T, V extends I.s> r11 = r10.f6717c
            long r6 = r11.f6805d
            I.b r2 = new I.b
            r9 = 0
            r3 = r10
            r4 = r12
            r5 = r0
            r2.<init>(r3, r4, r5, r6, r8, r9)
            I.e0 r10 = r3.f6720f
            java.lang.Object r10 = I.C1236e0.a(r10, r2, r14)
            return r10
    }

    public final T d() {
            r0 = this;
            I.n<T, V extends I.s> r0 = r0.f6717c
            z0.C0 r0 = r0.f6803b
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final java.lang.Object e(T r3, kotlin.coroutines.Continuation<? super kotlin.Unit> r4) {
            r2 = this;
            I.c$a r0 = new I.c$a
            r1 = 0
            r0.<init>(r2, r3, r1)
            I.e0 r2 = r2.f6720f
            java.lang.Object r2 = I.C1236e0.a(r2, r0, r4)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }

    public final java.lang.Object f(p150gi.i r3) {
            r2 = this;
            I.d r0 = new I.d
            r1 = 0
            r0.<init>(r2, r1)
            I.e0 r2 = r2.f6720f
            java.lang.Object r2 = I.C1236e0.a(r2, r0, r3)
            fi.a r3 = p129fi.a.COROUTINE_SUSPENDED
            if (r2 != r3) goto L11
            return r2
        L11:
            kotlin.Unit r2 = kotlin.Unit.f62964a
            return r2
    }
}
