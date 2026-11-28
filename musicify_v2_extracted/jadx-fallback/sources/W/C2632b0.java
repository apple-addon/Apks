package W;

/* JADX INFO: renamed from: W.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2632b0 implements p252m1.InterfaceC5477w0, p252m1.InterfaceC5477w0.a, W.C2638e0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f24468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W.C2638e0 f24469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f24471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p252m1.InterfaceC5477w0.a f24472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p506z0.C0 f24474g;

    public C2632b0(java.lang.Object r1, W.C2638e0 r2) {
            r0 = this;
            r0.<init>()
            r0.f24468a = r1
            r0.f24469b = r2
            r1 = -1
            r0.f24470c = r1
            r1 = 0
            z0.C0 r1 = C4.f.h(r1)
            r0.f24474g = r1
            return
    }

    @Override // p252m1.InterfaceC5477w0
    public final W.C2632b0 a() {
            r1 = this;
            boolean r0 = r1.f24473f
            if (r0 == 0) goto L9
            java.lang.String r0 = "Pin should not be called on an already disposed item "
            R.d.c(r0)
        L9:
            int r0 = r1.f24471d
            if (r0 != 0) goto L26
            W.e0 r0 = r1.f24469b
            M0.q r0 = r0.f24491a
            r0.add(r1)
            z0.C0 r0 = r1.f24474g
            java.lang.Object r0 = r0.getValue()
            m1.w0 r0 = (p252m1.InterfaceC5477w0) r0
            if (r0 == 0) goto L23
            W.b0 r0 = r0.a()
            goto L24
        L23:
            r0 = 0
        L24:
            r1.f24472e = r0
        L26:
            int r0 = r1.f24471d
            int r0 = r0 + 1
            r1.f24471d = r0
            return r1
    }

    @Override // W.C2638e0.a
    public final int getIndex() {
            r0 = this;
            int r0 = r0.f24470c
            return r0
    }

    @Override // W.C2638e0.a
    public final java.lang.Object getKey() {
            r0 = this;
            java.lang.Object r0 = r0.f24468a
            return r0
    }

    @Override // p252m1.InterfaceC5477w0.a
    public final void release() {
            r1 = this;
            boolean r0 = r1.f24473f
            if (r0 == 0) goto L5
            goto L28
        L5:
            int r0 = r1.f24471d
            if (r0 <= 0) goto La
            goto Lf
        La:
            java.lang.String r0 = "Release should only be called once"
            R.d.c(r0)
        Lf:
            int r0 = r1.f24471d
            int r0 = r0 + (-1)
            r1.f24471d = r0
            if (r0 != 0) goto L28
            W.e0 r0 = r1.f24469b
            M0.q r0 = r0.f24491a
            r0.remove(r1)
            m1.w0$a r0 = r1.f24472e
            if (r0 == 0) goto L25
            r0.release()
        L25:
            r0 = 0
            r1.f24472e = r0
        L28:
            return
    }
}
