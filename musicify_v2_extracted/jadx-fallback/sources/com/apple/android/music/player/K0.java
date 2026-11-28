package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class K0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45972a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45973b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45974c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f45975d;

    public /* synthetic */ K0(java.lang.Object r1, java.lang.Object r2, java.lang.Object r3, int r4) {
            r0 = this;
            r0.f45972a = r4
            r0.f45973b = r1
            r0.f45974c = r2
            r0.f45975d = r3
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f45972a
            switch(r0) {
                case 0: goto L43;
                case 1: goto L29;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r4.f45973b
            w0.i6 r0 = (p446w0.i6) r0
            boolean r1 = r0.b()
            if (r1 == 0) goto L26
            x0.D r1 = new x0.D
            r2 = 0
            r1.<init>(r0, r2)
            r0 = 3
            java.lang.Object r3 = r4.f45974c
            Nj.G r3 = (Nj.G) r3
            Nj.C1699g.c(r3, r2, r2, r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r4 = r4.f45975d
            z0.t0 r4 = (p506z0.InterfaceC7000t0) r4
            r4.setValue(r0)
        L26:
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L29:
            java.lang.Object r0 = r4.f45973b
            d1.a r0 = (p069d1.a) r0
            r1 = 0
            r0.a(r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            java.lang.Object r1 = r4.f45974c
            oi.p r1 = (p308oi.p) r1
            java.lang.Object r4 = r4.f45975d
            java.util.List r4 = (java.util.List) r4
            r1.invoke(r0, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L43:
            java.lang.Object r0 = r4.f45973b
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            java.lang.Object r1 = r4.f45974c
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            java.lang.Object r4 = r4.f45975d
            com.apple.android.music.model.CollectionItemView r4 = (com.apple.android.music.model.CollectionItemView) r4
            com.apple.android.music.metrics.b.F(r0, r1, r4)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
