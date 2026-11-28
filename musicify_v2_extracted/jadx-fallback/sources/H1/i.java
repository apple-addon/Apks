package H1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p506z0.D1<java.lang.Boolean> f5998a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.emoji2.text.c.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p506z0.C0 f5999a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ H1.i f6000b;

        public a(p506z0.C0 r1, H1.i r2) {
                r0 = this;
                r0.f5999a = r1
                r0.f6000b = r2
                r0.<init>()
                return
        }

        @Override // androidx.emoji2.text.c.e
        public final void a() {
                r1 = this;
                H1.m r0 = H1.l.f6003a
                H1.i r1 = r1.f6000b
                r1.f5998a = r0
                return
        }

        @Override // androidx.emoji2.text.c.e
        public final void b() {
                r2 = this;
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                z0.C0 r1 = r2.f5999a
                r1.setValue(r0)
                H1.m r0 = new H1.m
                r1 = 1
                r0.<init>(r1)
                H1.i r2 = r2.f6000b
                r2.f5998a = r0
                return
        }
    }

    public final p506z0.D1<java.lang.Boolean> a() {
            r3 = this;
            androidx.emoji2.text.c r0 = androidx.emoji2.text.c.a()
            int r1 = r0.c()
            r2 = 1
            if (r1 != r2) goto L11
            H1.m r3 = new H1.m
            r3.<init>(r2)
            return r3
        L11:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            z0.C0 r1 = C4.f.h(r1)
            H1.i$a r2 = new H1.i$a
            r2.<init>(r1, r3)
            r0.h(r2)
            return r1
    }
}
