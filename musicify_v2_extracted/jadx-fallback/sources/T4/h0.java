package T4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends androidx.recyclerview.widget.m.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T4.g0<java.lang.Object> f20993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T4.g0<java.lang.Object> f20994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.m.e<java.lang.Object> f20995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f20997e;

    public h0(T4.g0<java.lang.Object> r1, T4.g0<java.lang.Object> r2, androidx.recyclerview.widget.m.e<java.lang.Object> r3, int r4, int r5) {
            r0 = this;
            r0.f20993a = r1
            r0.f20994b = r2
            r0.f20995c = r3
            r0.f20996d = r4
            r0.f20997e = r5
            r0.<init>()
            return
    }

    @Override // androidx.recyclerview.widget.m.b
    public final boolean a(int r2, int r3) {
            r1 = this;
            T4.g0<java.lang.Object> r0 = r1.f20993a
            java.lang.Object r2 = r0.getItem(r2)
            T4.g0<java.lang.Object> r0 = r1.f20994b
            java.lang.Object r3 = r0.getItem(r3)
            if (r2 != r3) goto L10
            r1 = 1
            return r1
        L10:
            androidx.recyclerview.widget.m$e<java.lang.Object> r1 = r1.f20995c
            boolean r1 = r1.a(r2, r3)
            return r1
    }

    @Override // androidx.recyclerview.widget.m.b
    public final boolean b(int r2, int r3) {
            r1 = this;
            T4.g0<java.lang.Object> r0 = r1.f20993a
            java.lang.Object r2 = r0.getItem(r2)
            T4.g0<java.lang.Object> r0 = r1.f20994b
            java.lang.Object r3 = r0.getItem(r3)
            if (r2 != r3) goto L10
            r1 = 1
            return r1
        L10:
            androidx.recyclerview.widget.m$e<java.lang.Object> r1 = r1.f20995c
            boolean r1 = r1.b(r2, r3)
            return r1
    }

    @Override // androidx.recyclerview.widget.m.b
    public final java.lang.Object c(int r2, int r3) {
            r1 = this;
            T4.g0<java.lang.Object> r0 = r1.f20993a
            java.lang.Object r2 = r0.getItem(r2)
            T4.g0<java.lang.Object> r0 = r1.f20994b
            java.lang.Object r3 = r0.getItem(r3)
            if (r2 != r3) goto L11
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            return r1
        L11:
            androidx.recyclerview.widget.m$e<java.lang.Object> r1 = r1.f20995c
            java.lang.Object r1 = r1.c(r2, r3)
            return r1
    }

    @Override // androidx.recyclerview.widget.m.b
    public final int d() {
            r0 = this;
            int r0 = r0.f20997e
            return r0
    }

    @Override // androidx.recyclerview.widget.m.b
    public final int e() {
            r0 = this;
            int r0 = r0.f20996d
            return r0
    }
}
