package Xg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements p326pg.d, com.airbnb.epoxy.b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f26391b;

    public /* synthetic */ e(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f26390a = r1
            r0.f26391b = r2
            r0.<init>()
            return
    }

    @Override // p326pg.d
    public java.lang.Object c(p326pg.v r2) {
            r1 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.Object r2 = r2.a(r0)
            android.content.Context r2 = (android.content.Context) r2
            java.lang.Object r0 = r1.f26391b
            Xg.f$a r0 = (Xg.f.a) r0
            java.lang.String r2 = r0.e(r2)
            Xg.a r0 = new Xg.a
            java.lang.Object r1 = r1.f26390a
            java.lang.String r1 = (java.lang.String) r1
            r0.<init>(r1, r2)
            return r0
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.s0 r2 = (com.apple.android.music.C4061s0) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f26390a
            com.apple.android.music.common.actionsheet.M$a r0 = (com.apple.android.music.common.actionsheet.M.a) r0
            java.lang.Object r1 = r1.f26391b
            com.apple.android.music.common.actionsheet.PlaylistSortViewController r1 = (com.apple.android.music.common.actionsheet.PlaylistSortViewController) r1
            com.apple.android.music.common.actionsheet.PlaylistSortViewController.a(r0, r1, r2, r3, r4)
            return
    }
}
