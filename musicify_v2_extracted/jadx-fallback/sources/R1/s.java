package R1;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s<T extends android.view.View> extends R1.b {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final T f16424g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final p154h1.b f16425h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public final L0.n f16426i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public L0.n.a f16427j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public p308oi.l<? super T, kotlin.Unit> f16428k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public p308oi.l<? super T, kotlin.Unit> f16429l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public p308oi.l<? super T, kotlin.Unit> f16430m0;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ R1.s<T> f16431a;

        public a(R1.s<T> r1) {
                r0 = this;
                r0.f16431a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r2 = this;
                R1.s<T extends android.view.View> r2 = r2.f16431a
                oi.l r0 = r2.getReleaseBlock()
                T extends android.view.View r1 = r2.f16424g0
                r0.invoke(r1)
                R1.s.l(r2)
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ R1.s<T> f16432a;

        public b(R1.s<T> r1) {
                r0 = this;
                r0.f16432a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                R1.s<T extends android.view.View> r1 = r1.f16432a
                T extends android.view.View r0 = r1.f16424g0
                oi.l r1 = r1.getResetBlock()
                r1.invoke(r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ R1.s<T> f16433a;

        public c(R1.s<T> r1) {
                r0 = this;
                r0.f16433a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r1 = this;
                R1.s<T extends android.view.View> r1 = r1.f16433a
                T extends android.view.View r0 = r1.f16424g0
                oi.l r1 = r1.getUpdateBlock()
                r1.invoke(r0)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    public s(android.content.Context r8, p308oi.l<? super android.content.Context, ? extends T> r9, p506z0.AbstractC7007x r10, L0.n r11, int r12, p291o1.q0 r13) {
            r7 = this;
            java.lang.Object r9 = r9.invoke(r8)
            r5 = r9
            android.view.View r5 = (android.view.View) r5
            h1.b r4 = new h1.b
            r4.<init>()
            r0 = r7
            r1 = r8
            r2 = r10
            r3 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r0.f16424g0 = r5
            r0.f16425h0 = r4
            r0.f16426i0 = r11
            r7 = 0
            r0.setClipChildren(r7)
            java.lang.String r7 = java.lang.String.valueOf(r3)
            r8 = 0
            if (r11 == 0) goto L2a
            java.lang.Object r9 = r11.d(r7)
            goto L2b
        L2a:
            r9 = r8
        L2b:
            boolean r10 = r9 instanceof android.util.SparseArray
            if (r10 == 0) goto L32
            r8 = r9
            android.util.SparseArray r8 = (android.util.SparseArray) r8
        L32:
            if (r8 == 0) goto L37
            r5.restoreHierarchyState(r8)
        L37:
            if (r11 == 0) goto L46
            R1.r r8 = new R1.r
            r9 = 0
            r8.<init>(r0, r9)
            L0.n$a r7 = r11.b(r7, r8)
            r0.setSavableRegistryEntry(r7)
        L46:
            R1.e$h r7 = R1.e.f16370a
            r0.f16428k0 = r7
            r0.f16429l0 = r7
            r0.f16430m0 = r7
            return
    }

    public static final void l(R1.s r1) {
            r0 = 0
            r1.setSavableRegistryEntry(r0)
            return
    }

    private final void setSavableRegistryEntry(L0.n.a r2) {
            r1 = this;
            L0.n$a r0 = r1.f16427j0
            if (r0 == 0) goto L7
            r0.a()
        L7:
            r1.f16427j0 = r2
            return
    }

    public final p154h1.b getDispatcher() {
            r0 = this;
            h1.b r0 = r0.f16425h0
            return r0
    }

    public final p308oi.l<T, kotlin.Unit> getReleaseBlock() {
            r0 = this;
            oi.l<? super T extends android.view.View, kotlin.Unit> r0 = r0.f16430m0
            return r0
    }

    public final p308oi.l<T, kotlin.Unit> getResetBlock() {
            r0 = this;
            oi.l<? super T extends android.view.View, kotlin.Unit> r0 = r0.f16429l0
            return r0
    }

    public /* bridge */ /* synthetic */ p312p1.AbstractC5643a getSubCompositionView() {
            r0 = this;
            r0 = 0
            return r0
    }

    public final p308oi.l<T, kotlin.Unit> getUpdateBlock() {
            r0 = this;
            oi.l<? super T extends android.view.View, kotlin.Unit> r0 = r0.f16428k0
            return r0
    }

    public android.view.View getViewRoot() {
            r0 = this;
            return r0
    }

    public final void setReleaseBlock(p308oi.l<? super T, kotlin.Unit> r1) {
            r0 = this;
            r0.f16430m0 = r1
            R1.s$a r1 = new R1.s$a
            r1.<init>(r0)
            r0.setRelease(r1)
            return
    }

    public final void setResetBlock(p308oi.l<? super T, kotlin.Unit> r1) {
            r0 = this;
            r0.f16429l0 = r1
            R1.s$b r1 = new R1.s$b
            r1.<init>(r0)
            r0.setReset(r1)
            return
    }

    public final void setUpdateBlock(p308oi.l<? super T, kotlin.Unit> r1) {
            r0 = this;
            r0.f16428k0 = r1
            R1.s$c r1 = new R1.s$c
            r1.<init>(r0)
            r0.setUpdate(r1)
            return
    }
}
