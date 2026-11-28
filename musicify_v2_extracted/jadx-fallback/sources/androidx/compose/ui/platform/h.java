package androidx.compose.ui.platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements p506z0.InterfaceC7005w, androidx.lifecycle.A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.compose.ui.platform.a f30166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p506z0.A f30167b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f30168c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.AbstractC2922u f30169d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> f30170e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<androidx.compose.ui.platform.a.b, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.compose.ui.platform.h f30171a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> f30172b;

        public a(androidx.compose.ui.platform.h r1, p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2) {
                r0 = this;
                r0.f30171a = r1
                r0.f30172b = r2
                r1 = 1
                r0.<init>(r1)
                return
        }

        @Override // p308oi.l
        public final kotlin.Unit invoke(androidx.compose.ui.platform.a.b r4) {
                r3 = this;
                androidx.compose.ui.platform.a$b r4 = (androidx.compose.ui.platform.a.b) r4
                androidx.compose.ui.platform.h r0 = r3.f30171a
                boolean r1 = r0.f30168c
                if (r1 != 0) goto L3b
                androidx.lifecycle.C r4 = r4.f30089a
                androidx.lifecycle.u r4 = r4.getLifecycle()
                oi.p<z0.n, java.lang.Integer, kotlin.Unit> r3 = r3.f30172b
                r0.f30170e = r3
                androidx.lifecycle.u r1 = r0.f30169d
                if (r1 != 0) goto L1c
                r0.f30169d = r4
                r4.a(r0)
                goto L3b
            L1c:
                androidx.lifecycle.u$b r4 = r4.b()
                androidx.lifecycle.u$b r1 = androidx.lifecycle.AbstractC2922u.b.CREATED
                boolean r4 = r4.a(r1)
                if (r4 == 0) goto L3b
                androidx.compose.ui.platform.g r4 = new androidx.compose.ui.platform.g
                r4.<init>(r0, r3)
                H0.h r3 = new H0.h
                r1 = 1330788943(0x4f523a4f, float:3.5270367E9)
                r2 = 1
                r3.<init>(r1, r4, r2)
                z0.A r4 = r0.f30167b
                r4.c(r3)
            L3b:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    public h(androidx.compose.ui.platform.a r1, p506z0.A r2) {
            r0 = this;
            r0.<init>()
            r0.f30166a = r1
            r0.f30167b = r2
            H0.h r1 = p312p1.C5673n0.f67954a
            r0.f30170e = r1
            return
    }

    @Override // p506z0.InterfaceC7005w
    public final void c(p308oi.p<? super p506z0.InterfaceC6988n, ? super java.lang.Integer, kotlin.Unit> r2) {
            r1 = this;
            androidx.compose.ui.platform.h$a r0 = new androidx.compose.ui.platform.h$a
            r0.<init>(r1, r2)
            androidx.compose.ui.platform.a r1 = r1.f30166a
            r1.setOnViewTreeOwnersAvailable(r0)
            return
    }

    @Override // p506z0.InterfaceC7005w
    public final void dispose() {
            r3 = this;
            boolean r0 = r3.f30168c
            if (r0 != 0) goto L1b
            r0 = 1
            r3.f30168c = r0
            androidx.compose.ui.platform.a r0 = r3.f30166a
            android.view.View r0 = r0.getView()
            r1 = 2131364743(0x7f0a0b87, float:1.8349332E38)
            r2 = 0
            r0.setTag(r1, r2)
            androidx.lifecycle.u r0 = r3.f30169d
            if (r0 == 0) goto L1b
            r0.d(r3)
        L1b:
            z0.A r3 = r3.f30167b
            r3.dispose()
            return
    }

    @Override // androidx.lifecycle.A
    public final void i(androidx.lifecycle.C r1, androidx.lifecycle.AbstractC2922u.a r2) {
            r0 = this;
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_DESTROY
            if (r2 != r1) goto L8
            r0.dispose()
            return
        L8:
            androidx.lifecycle.u$a r1 = androidx.lifecycle.AbstractC2922u.a.ON_CREATE
            if (r2 != r1) goto L15
            boolean r1 = r0.f30168c
            if (r1 != 0) goto L15
            oi.p<? super z0.n, ? super java.lang.Integer, kotlin.Unit> r1 = r0.f30170e
            r0.c(r1)
        L15:
            return
    }
}
