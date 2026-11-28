package Xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Xc.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Set<p037bd.i<?>> f26319a;

    public n() {
            r1 = this;
            r1.<init>()
            java.util.WeakHashMap r0 = new java.util.WeakHashMap
            r0.<init>()
            java.util.Set r0 = java.util.Collections.newSetFromMap(r0)
            r1.f26319a = r0
            return
    }

    @Override // Xc.f
    public final void a() {
            r1 = this;
            java.util.Set<bd.i<?>> r1 = r1.f26319a
            java.util.ArrayList r1 = p103ed.l.e(r1)
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            bd.i r0 = (p037bd.i) r0
            r0.a()
            goto La
        L1a:
            return
    }

    @Override // Xc.f
    public final void k() {
            r1 = this;
            java.util.Set<bd.i<?>> r1 = r1.f26319a
            java.util.ArrayList r1 = p103ed.l.e(r1)
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            bd.i r0 = (p037bd.i) r0
            r0.k()
            goto La
        L1a:
            return
    }

    @Override // Xc.f
    public final void onDestroy() {
            r1 = this;
            java.util.Set<bd.i<?>> r1 = r1.f26319a
            java.util.ArrayList r1 = p103ed.l.e(r1)
            java.util.Iterator r1 = r1.iterator()
        La:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1a
            java.lang.Object r0 = r1.next()
            bd.i r0 = (p037bd.i) r0
            r0.onDestroy()
            goto La
        L1a:
            return
    }
}
