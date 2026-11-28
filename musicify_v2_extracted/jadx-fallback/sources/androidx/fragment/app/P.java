package androidx.fragment.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@java.lang.Deprecated
public abstract class P extends p491y5.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.fragment.app.G f30969c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.fragment.app.C2853a f30970d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final java.util.ArrayList<androidx.fragment.app.ComponentCallbacksC2867o.n> f30971e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.util.ArrayList<androidx.fragment.app.ComponentCallbacksC2867o> f30972f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public androidx.fragment.app.ComponentCallbacksC2867o f30973g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f30974h;

    @java.lang.Deprecated
    public P(androidx.fragment.app.G r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f30970d = r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.f30971e = r1
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2.f30972f = r1
            r2.f30973g = r0
            r2.f30969c = r3
            return
    }

    @Override // p491y5.a
    public final void b() {
            r3 = this;
            androidx.fragment.app.a r0 = r3.f30970d
            if (r0 == 0) goto L19
            boolean r1 = r3.f30974h
            if (r1 != 0) goto L16
            r1 = 1
            r2 = 0
            r3.f30974h = r1     // Catch: java.lang.Throwable -> L12
            r0.j()     // Catch: java.lang.Throwable -> L12
            r3.f30974h = r2
            goto L16
        L12:
            r0 = move-exception
            r3.f30974h = r2
            throw r0
        L16:
            r0 = 0
            r3.f30970d = r0
        L19:
            return
    }

    @Override // p491y5.a
    public final boolean g(android.view.View r1, java.lang.Object r2) {
            r0 = this;
            androidx.fragment.app.o r2 = (androidx.fragment.app.ComponentCallbacksC2867o) r2
            android.view.View r0 = r2.getView()
            if (r0 != r1) goto La
            r0 = 1
            return r0
        La:
            r0 = 0
            return r0
    }

    @Override // p491y5.a
    public final void h(android.os.Parcelable r6, java.lang.ClassLoader r7) {
            r5 = this;
            if (r6 == 0) goto L67
            android.os.Bundle r6 = (android.os.Bundle) r6
            r6.setClassLoader(r7)
            java.lang.String r7 = "states"
            android.os.Parcelable[] r7 = r6.getParcelableArray(r7)
            java.util.ArrayList<androidx.fragment.app.o$n> r0 = r5.f30971e
            r0.clear()
            java.util.ArrayList<androidx.fragment.app.o> r1 = r5.f30972f
            r1.clear()
            r2 = 0
            if (r7 == 0) goto L28
            r3 = r2
        L1b:
            int r4 = r7.length
            if (r3 >= r4) goto L28
            r4 = r7[r3]
            androidx.fragment.app.o$n r4 = (androidx.fragment.app.ComponentCallbacksC2867o.n) r4
            r0.add(r4)
            int r3 = r3 + 1
            goto L1b
        L28:
            java.util.Set r7 = r6.keySet()
            java.util.Iterator r7 = r7.iterator()
        L30:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r7.next()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.String r3 = "f"
            boolean r3 = r0.startsWith(r3)
            if (r3 == 0) goto L30
            r3 = 1
            java.lang.String r3 = r0.substring(r3)
            int r3 = java.lang.Integer.parseInt(r3)
            androidx.fragment.app.G r4 = r5.f30969c
            androidx.fragment.app.o r0 = r4.I(r0, r6)
            if (r0 == 0) goto L30
        L55:
            int r4 = r1.size()
            if (r4 > r3) goto L60
            r4 = 0
            r1.add(r4)
            goto L55
        L60:
            r0.setMenuVisibility(r2)
            r1.set(r3, r0)
            goto L30
        L67:
            return
    }

    @Override // p491y5.a
    public final android.os.Parcelable i() {
            r5 = this;
            java.util.ArrayList<androidx.fragment.app.o$n> r0 = r5.f30971e
            int r1 = r0.size()
            if (r1 <= 0) goto L1c
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
            int r2 = r0.size()
            androidx.fragment.app.o$n[] r2 = new androidx.fragment.app.ComponentCallbacksC2867o.n[r2]
            r0.toArray(r2)
            java.lang.String r0 = "states"
            r1.putParcelableArray(r0, r2)
            goto L1d
        L1c:
            r1 = 0
        L1d:
            r0 = 0
        L1e:
            java.util.ArrayList<androidx.fragment.app.o> r2 = r5.f30972f
            int r3 = r2.size()
            if (r0 >= r3) goto L49
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.o r2 = (androidx.fragment.app.ComponentCallbacksC2867o) r2
            if (r2 == 0) goto L46
            boolean r3 = r2.isAdded()
            if (r3 == 0) goto L46
            if (r1 != 0) goto L3b
            android.os.Bundle r1 = new android.os.Bundle
            r1.<init>()
        L3b:
            java.lang.String r3 = "f"
            java.lang.String r3 = F9.c.a(r0, r3)
            androidx.fragment.app.G r4 = r5.f30969c
            r4.X(r1, r2, r3)
        L46:
            int r0 = r0 + 1
            goto L1e
        L49:
            return r1
    }

    @Override // p491y5.a
    public final void k(androidx.viewpager.widget.ViewPager r3) {
            r2 = this;
            int r3 = r3.getId()
            r0 = -1
            if (r3 == r0) goto L8
            return
        L8:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ViewPager with adapter "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = " requires a view id"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
    }
}
