package p245le;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class i0 extends androidx.fragment.app.ComponentCallbacksC2867o implements p245le.InterfaceC5402g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.WeakHashMap f64431b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p245le.h0 f64432a;

    static {
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            p245le.i0.f64431b = r0
            return
    }

    public i0() {
            r1 = this;
            r1.<init>()
            le.h0 r0 = new le.h0
            r0.<init>()
            r1.f64432a = r0
            return
    }

    @Override // p245le.InterfaceC5402g
    public final p245le.C5401f D() {
            r1 = this;
            le.h0 r1 = r1.f64432a
            java.util.Map r1 = r1.f64428a
            java.lang.String r0 = "ConnectionlessLifecycleHelper"
            java.lang.Object r1 = r1.get(r0)
            java.lang.Class<le.s> r0 = p245le.C5413s.class
            java.lang.Object r1 = r0.cast(r1)
            le.f r1 = (p245le.C5401f) r1
            return r1
    }

    @Override // p245le.InterfaceC5402g
    public final void L(p245le.C5413s r1) {
            r0 = this;
            le.h0 r0 = r0.f64432a
            r0.a(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void dump(java.lang.String r1, java.io.FileDescriptor r2, java.io.PrintWriter r3, java.lang.String[] r4) {
            r0 = this;
            super.dump(r1, r2, r3, r4)
            le.h0 r0 = r0.f64432a
            java.util.Map r0 = r0.f64428a
            java.util.Collection r0 = r0.values()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1f
            java.lang.Object r1 = r0.next()
            le.f r1 = (p245le.C5401f) r1
            r1.getClass()
            goto Lf
        L1f:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onActivityResult(int r2, int r3, android.content.Intent r4) {
            r1 = this;
            super.onActivityResult(r2, r3, r4)
            le.h0 r1 = r1.f64432a
            java.util.Map r1 = r1.f64428a
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r1.next()
            le.f r0 = (p245le.C5401f) r0
            r0.b(r2, r3, r4)
            goto Lf
        L1f:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            le.h0 r0 = r0.f64432a
            r0.b(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onDestroy() {
            r1 = this;
            super.onDestroy()
            r0 = 5
            le.h0 r1 = r1.f64432a
            r1.f64429b = r0
            java.util.Map r1 = r1.f64428a
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            le.f r0 = (p245le.C5401f) r0
            r0.getClass()
            goto L12
        L22:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r1 = this;
            super.onResume()
            r0 = 3
            le.h0 r1 = r1.f64432a
            r1.f64429b = r0
            java.util.Map r1 = r1.f64428a
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            le.f r0 = (p245le.C5401f) r0
            r0.d()
            goto L12
        L22:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r1) {
            r0 = this;
            super.onSaveInstanceState(r1)
            le.h0 r0 = r0.f64432a
            r0.c(r1)
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStart() {
            r1 = this;
            super.onStart()
            r0 = 2
            le.h0 r1 = r1.f64432a
            r1.f64429b = r0
            java.util.Map r1 = r1.f64428a
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            le.f r0 = (p245le.C5401f) r0
            r0.f()
            goto L12
        L22:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onStop() {
            r1 = this;
            super.onStop()
            r0 = 4
            le.h0 r1 = r1.f64432a
            r1.f64429b = r0
            java.util.Map r1 = r1.f64428a
            java.util.Collection r1 = r1.values()
            java.util.Iterator r1 = r1.iterator()
        L12:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            le.f r0 = (p245le.C5401f) r0
            r0.g()
            goto L12
        L22:
            return
    }
}
