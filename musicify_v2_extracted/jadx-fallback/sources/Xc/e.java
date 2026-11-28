package Xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Xc.d, androidx.lifecycle.B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashSet f26291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.AbstractC2922u f26292b;

    public e(androidx.lifecycle.AbstractC2922u r2) {
            r1 = this;
            r1.<init>()
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1.f26291a = r0
            r1.f26292b = r2
            r2.a(r1)
            return
    }

    @Override // Xc.d
    public final void c(Xc.f r3) {
            r2 = this;
            java.util.HashSet r0 = r2.f26291a
            r0.add(r3)
            androidx.lifecycle.u r2 = r2.f26292b
            androidx.lifecycle.u$b r0 = r2.b()
            androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.DESTROYED
            if (r0 != r1) goto L13
            r3.onDestroy()
            return
        L13:
            androidx.lifecycle.u$b r2 = r2.b()
            androidx.lifecycle.u$b r0 = androidx.lifecycle.AbstractC2922u.b.STARTED
            boolean r2 = r2.a(r0)
            if (r2 == 0) goto L23
            r3.k()
            return
        L23:
            r3.a()
            return
    }

    @Override // Xc.d
    public final void d(Xc.f r1) {
            r0 = this;
            java.util.HashSet r0 = r0.f26291a
            r0.remove(r1)
            return
    }

    @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_DESTROY)
    public void onDestroy(androidx.lifecycle.C r3) {
            r2 = this;
            java.util.HashSet r0 = r2.f26291a
            java.util.ArrayList r0 = p103ed.l.e(r0)
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            Xc.f r1 = (Xc.f) r1
            r1.onDestroy()
            goto La
        L1a:
            androidx.lifecycle.u r3 = r3.getLifecycle()
            r3.d(r2)
            return
    }

    @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_START)
    public void onStart(androidx.lifecycle.C r1) {
            r0 = this;
            java.util.HashSet r0 = r0.f26291a
            java.util.ArrayList r0 = p103ed.l.e(r0)
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            Xc.f r1 = (Xc.f) r1
            r1.k()
            goto La
        L1a:
            return
    }

    @androidx.lifecycle.L(androidx.lifecycle.AbstractC2922u.a.ON_STOP)
    public void onStop(androidx.lifecycle.C r1) {
            r0 = this;
            java.util.HashSet r0 = r0.f26291a
            java.util.ArrayList r0 = p103ed.l.e(r0)
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L1a
            java.lang.Object r1 = r0.next()
            Xc.f r1 = (Xc.f) r1
            r1.a()
            goto La
        L1a:
            return
    }
}
