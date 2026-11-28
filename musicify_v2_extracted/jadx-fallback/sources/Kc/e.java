package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Kc.h, com.bumptech.glide.load.data.d.a<java.lang.Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.List<Ic.f> f10769a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Kc.i<?> f10770b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Kc.h.a f10771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Ic.f f10773e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.util.List<Oc.r<java.io.File, ?>> f10774f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10775g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Oc.r.a<?> f10776h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public java.io.File f10777j;

    public e(java.util.List<Ic.f> r2, Kc.i<?> r3, Kc.h.a r4) {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.f10772d = r0
            r1.f10769a = r2
            r1.f10770b = r3
            r1.f10771c = r4
            return
    }

    @Override // Kc.h
    public final boolean b() {
            r7 = this;
        L0:
            java.util.List<Oc.r<java.io.File, ?>> r0 = r7.f10774f
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L5d
            int r3 = r7.f10775g
            int r0 = r0.size()
            if (r3 >= r0) goto L5d
            r0 = 0
            r7.f10776h = r0
        L11:
            if (r2 != 0) goto L5c
            int r0 = r7.f10775g
            java.util.List<Oc.r<java.io.File, ?>> r3 = r7.f10774f
            int r3 = r3.size()
            if (r0 >= r3) goto L5c
            java.util.List<Oc.r<java.io.File, ?>> r0 = r7.f10774f
            int r3 = r7.f10775g
            int r4 = r3 + 1
            r7.f10775g = r4
            java.lang.Object r0 = r0.get(r3)
            Oc.r r0 = (Oc.r) r0
            java.io.File r3 = r7.f10777j
            Kc.i<?> r4 = r7.f10770b
            int r5 = r4.f10787e
            int r6 = r4.f10788f
            Ic.i r4 = r4.f10791i
            Oc.r$a r0 = r0.b(r3, r5, r6, r4)
            r7.f10776h = r0
            Oc.r$a<?> r0 = r7.f10776h
            if (r0 == 0) goto L11
            Kc.i<?> r0 = r7.f10770b
            Oc.r$a<?> r3 = r7.f10776h
            com.bumptech.glide.load.data.d<Data> r3 = r3.f14975c
            java.lang.Class r3 = r3.a()
            Kc.t r0 = r0.c(r3)
            if (r0 == 0) goto L11
            Oc.r$a<?> r0 = r7.f10776h
            com.bumptech.glide.load.data.d<Data> r0 = r0.f14975c
            Kc.i<?> r2 = r7.f10770b
            com.bumptech.glide.g r2 = r2.f10796o
            r0.e(r2, r7)
            r2 = r1
            goto L11
        L5c:
            return r2
        L5d:
            int r0 = r7.f10772d
            int r0 = r0 + r1
            r7.f10772d = r0
            java.util.List<Ic.f> r1 = r7.f10769a
            int r1 = r1.size()
            if (r0 < r1) goto L6b
            return r2
        L6b:
            java.util.List<Ic.f> r0 = r7.f10769a
            int r1 = r7.f10772d
            java.lang.Object r0 = r0.get(r1)
            Ic.f r0 = (Ic.f) r0
            Kc.f r1 = new Kc.f
            Kc.i<?> r3 = r7.f10770b
            Ic.f r4 = r3.f10795n
            r1.<init>(r0, r4)
            Kc.m$c r3 = r3.f10790h
            Mc.a r3 = r3.a()
            java.io.File r1 = r3.b(r1)
            r7.f10777j = r1
            if (r1 == 0) goto L0
            r7.f10773e = r0
            Kc.i<?> r0 = r7.f10770b
            com.bumptech.glide.e r0 = r0.f10785c
            com.bumptech.glide.h r0 = r0.a()
            java.util.List r0 = r0.f(r1)
            r7.f10774f = r0
            r7.f10775g = r2
            goto L0
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void c(java.lang.Exception r4) {
            r3 = this;
            Kc.h$a r0 = r3.f10771c
            Ic.f r1 = r3.f10773e
            Oc.r$a<?> r3 = r3.f10776h
            com.bumptech.glide.load.data.d<Data> r3 = r3.f14975c
            Ic.a r2 = Ic.a.DATA_DISK_CACHE
            r0.g(r1, r4, r3, r2)
            return
    }

    @Override // Kc.h
    public final void cancel() {
            r0 = this;
            Oc.r$a<?> r0 = r0.f10776h
            if (r0 == 0) goto L9
            com.bumptech.glide.load.data.d<Data> r0 = r0.f14975c
            r0.cancel()
        L9:
            return
    }

    @Override // com.bumptech.glide.load.data.d.a
    public final void f(java.lang.Object r7) {
            r6 = this;
            Kc.h$a r0 = r6.f10771c
            Ic.f r1 = r6.f10773e
            Oc.r$a<?> r2 = r6.f10776h
            com.bumptech.glide.load.data.d<Data> r3 = r2.f14975c
            Ic.a r4 = Ic.a.DATA_DISK_CACHE
            Ic.f r5 = r6.f10773e
            r2 = r7
            r0.a(r1, r2, r3, r4, r5)
            return
    }
}
