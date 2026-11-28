package Kc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements Kc.h, Kc.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Kc.i<?> f10752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Kc.j f10753b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f10754c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile Kc.e f10755d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile java.lang.Object f10756e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile Oc.r.a<?> f10757f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile Kc.f f10758g;

    public A(Kc.i r1, Kc.j r2) {
            r0 = this;
            r0.<init>()
            r0.f10752a = r1
            r0.f10753b = r2
            return
    }

    @Override // Kc.h.a
    public final void a(Ic.f r1, java.lang.Object r2, com.bumptech.glide.load.data.d<?> r3, Ic.a r4, Ic.f r5) {
            r0 = this;
            r4 = r0
            Kc.j r0 = r4.f10753b
            Oc.r$a<?> r4 = r4.f10757f
            com.bumptech.glide.load.data.d<Data> r4 = r4.f14975c
            Ic.a r4 = r4.d()
            r5 = r1
            r0.a(r1, r2, r3, r4, r5)
            return
    }

    @Override // Kc.h
    public final boolean b() {
            r5 = this;
            java.lang.Object r0 = r5.f10756e
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L17
            java.lang.Object r0 = r5.f10756e
            r5.f10756e = r1
            boolean r0 = r5.c(r0)     // Catch: java.io.IOException -> L11
            if (r0 != 0) goto L17
            goto L23
        L11:
            java.lang.String r0 = "SourceGenerator"
            r3 = 3
            android.util.Log.isLoggable(r0, r3)
        L17:
            Kc.e r0 = r5.f10755d
            if (r0 == 0) goto L24
            Kc.e r0 = r5.f10755d
            boolean r0 = r0.b()
            if (r0 == 0) goto L24
        L23:
            return r2
        L24:
            r5.f10755d = r1
            r5.f10757f = r1
            r0 = 0
        L29:
            if (r0 != 0) goto L87
            int r1 = r5.f10754c
            Kc.i<?> r3 = r5.f10752a
            java.util.ArrayList r3 = r3.b()
            int r3 = r3.size()
            if (r1 >= r3) goto L87
            Kc.i<?> r1 = r5.f10752a
            java.util.ArrayList r1 = r1.b()
            int r3 = r5.f10754c
            int r4 = r3 + 1
            r5.f10754c = r4
            java.lang.Object r1 = r1.get(r3)
            Oc.r$a r1 = (Oc.r.a) r1
            r5.f10757f = r1
            Oc.r$a<?> r1 = r5.f10757f
            if (r1 == 0) goto L29
            Kc.i<?> r1 = r5.f10752a
            Kc.l r1 = r1.f10797p
            Oc.r$a<?> r3 = r5.f10757f
            com.bumptech.glide.load.data.d<Data> r3 = r3.f14975c
            Ic.a r3 = r3.d()
            boolean r1 = r1.c(r3)
            if (r1 != 0) goto L73
            Kc.i<?> r1 = r5.f10752a
            Oc.r$a<?> r3 = r5.f10757f
            com.bumptech.glide.load.data.d<Data> r3 = r3.f14975c
            java.lang.Class r3 = r3.a()
            Kc.t r1 = r1.c(r3)
            if (r1 == 0) goto L29
        L73:
            Oc.r$a<?> r0 = r5.f10757f
            Oc.r$a<?> r1 = r5.f10757f
            com.bumptech.glide.load.data.d<Data> r1 = r1.f14975c
            Kc.i<?> r3 = r5.f10752a
            com.bumptech.glide.g r3 = r3.f10796o
            Kc.z r4 = new Kc.z
            r4.<init>(r5, r0)
            r1.e(r3, r4)
            r0 = r2
            goto L29
        L87:
            return r0
    }

    public final boolean c(java.lang.Object r13) throws java.io.IOException {
            r12 = this;
            java.lang.String r0 = "SourceGenerator"
            int r1 = p103ed.h.f57232a
            android.os.SystemClock.elapsedRealtimeNanos()
            r1 = 0
            Kc.i<?> r2 = r12.f10752a     // Catch: java.lang.Throwable -> L51
            com.bumptech.glide.e r2 = r2.f10785c     // Catch: java.lang.Throwable -> L51
            com.bumptech.glide.h r2 = r2.a()     // Catch: java.lang.Throwable -> L51
            com.bumptech.glide.load.data.e r2 = r2.g(r13)     // Catch: java.lang.Throwable -> L51
            java.lang.Object r3 = r2.a()     // Catch: java.lang.Throwable -> L51
            Kc.i<?> r4 = r12.f10752a     // Catch: java.lang.Throwable -> L51
            Ic.d r4 = r4.d(r3)     // Catch: java.lang.Throwable -> L51
            Kc.g r5 = new Kc.g     // Catch: java.lang.Throwable -> L51
            Kc.i<?> r6 = r12.f10752a     // Catch: java.lang.Throwable -> L51
            Ic.i r6 = r6.f10791i     // Catch: java.lang.Throwable -> L51
            r5.<init>(r4, r3, r6)     // Catch: java.lang.Throwable -> L51
            Kc.f r3 = new Kc.f     // Catch: java.lang.Throwable -> L51
            Oc.r$a<?> r6 = r12.f10757f     // Catch: java.lang.Throwable -> L51
            Ic.f r6 = r6.f14973a     // Catch: java.lang.Throwable -> L51
            Kc.i<?> r7 = r12.f10752a     // Catch: java.lang.Throwable -> L51
            Ic.f r8 = r7.f10795n     // Catch: java.lang.Throwable -> L51
            r3.<init>(r6, r8)     // Catch: java.lang.Throwable -> L51
            Kc.m$c r6 = r7.f10790h     // Catch: java.lang.Throwable -> L51
            Mc.a r6 = r6.a()     // Catch: java.lang.Throwable -> L51
            r6.c(r3, r5)     // Catch: java.lang.Throwable -> L51
            r5 = 2
            boolean r5 = android.util.Log.isLoggable(r0, r5)     // Catch: java.lang.Throwable -> L51
            if (r5 == 0) goto L54
            r3.toString()     // Catch: java.lang.Throwable -> L51
            r13.toString()     // Catch: java.lang.Throwable -> L51
            r4.toString()     // Catch: java.lang.Throwable -> L51
            android.os.SystemClock.elapsedRealtimeNanos()     // Catch: java.lang.Throwable -> L51
            goto L54
        L51:
            r0 = move-exception
            r13 = r0
            goto La6
        L54:
            java.io.File r4 = r6.b(r3)     // Catch: java.lang.Throwable -> L51
            r5 = 1
            if (r4 == 0) goto L76
            r12.f10758g = r3     // Catch: java.lang.Throwable -> L51
            Kc.e r13 = new Kc.e     // Catch: java.lang.Throwable -> L51
            Oc.r$a<?> r0 = r12.f10757f     // Catch: java.lang.Throwable -> L51
            Ic.f r0 = r0.f14973a     // Catch: java.lang.Throwable -> L51
            java.util.List r0 = java.util.Collections.singletonList(r0)     // Catch: java.lang.Throwable -> L51
            Kc.i<?> r2 = r12.f10752a     // Catch: java.lang.Throwable -> L51
            r13.<init>(r0, r2, r12)     // Catch: java.lang.Throwable -> L51
            r12.f10755d = r13     // Catch: java.lang.Throwable -> L51
            Oc.r$a<?> r12 = r12.f10757f
            com.bumptech.glide.load.data.d<Data> r12 = r12.f14975c
            r12.b()
            return r5
        L76:
            r3 = 3
            boolean r0 = android.util.Log.isLoggable(r0, r3)     // Catch: java.lang.Throwable -> L51
            if (r0 == 0) goto L85
            Kc.f r0 = r12.f10758g     // Catch: java.lang.Throwable -> L51
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L51
            r13.toString()     // Catch: java.lang.Throwable -> L51
        L85:
            Kc.j r6 = r12.f10753b     // Catch: java.lang.Throwable -> La3
            Oc.r$a<?> r13 = r12.f10757f     // Catch: java.lang.Throwable -> La3
            Ic.f r7 = r13.f14973a     // Catch: java.lang.Throwable -> La3
            java.lang.Object r8 = r2.a()     // Catch: java.lang.Throwable -> La3
            Oc.r$a<?> r13 = r12.f10757f     // Catch: java.lang.Throwable -> La3
            com.bumptech.glide.load.data.d<Data> r9 = r13.f14975c     // Catch: java.lang.Throwable -> La3
            Oc.r$a<?> r13 = r12.f10757f     // Catch: java.lang.Throwable -> La3
            com.bumptech.glide.load.data.d<Data> r13 = r13.f14975c     // Catch: java.lang.Throwable -> La3
            Ic.a r10 = r13.d()     // Catch: java.lang.Throwable -> La3
            Oc.r$a<?> r13 = r12.f10757f     // Catch: java.lang.Throwable -> La3
            Ic.f r11 = r13.f14973a     // Catch: java.lang.Throwable -> La3
            r6.a(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> La3
            return r1
        La3:
            r0 = move-exception
            r13 = r0
            r1 = r5
        La6:
            if (r1 != 0) goto Laf
            Oc.r$a<?> r12 = r12.f10757f
            com.bumptech.glide.load.data.d<Data> r12 = r12.f14975c
            r12.b()
        Laf:
            throw r13
    }

    @Override // Kc.h
    public final void cancel() {
            r0 = this;
            Oc.r$a<?> r0 = r0.f10757f
            if (r0 == 0) goto L9
            com.bumptech.glide.load.data.d<Data> r0 = r0.f14975c
            r0.cancel()
        L9:
            return
    }

    @Override // Kc.h.a
    public final void g(Ic.f r1, java.lang.Exception r2, com.bumptech.glide.load.data.d<?> r3, Ic.a r4) {
            r0 = this;
            Kc.j r4 = r0.f10753b
            Oc.r$a<?> r0 = r0.f10757f
            com.bumptech.glide.load.data.d<Data> r0 = r0.f14975c
            Ic.a r0 = r0.d()
            r4.g(r1, r2, r3, r0)
            return
    }
}
