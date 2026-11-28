package com.apple.android.music.shareplay;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \r2\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/shareplay/SharePlaySessionManagerEpoxyController;", "Lcom/airbnb/epoxy/TypedEpoxyController;", "", "Lwc/a;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "participants", "", "buildModels", "([Lwc/a;)V", "Landroid/content/Context;", "Companion", "a", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SharePlaySessionManagerEpoxyController extends com.airbnb.epoxy.TypedEpoxyController<p458wc.a[]> {
    public static final int $stable = 8;
    public static final com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController.a Companion = null;
    private static final java.lang.String TAG = "SharePlaySessionManagerEpoxyController";
    private final android.content.Context context;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    static {
            com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController$a r0 = new com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController$a
            r0.<init>()
            com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController.Companion = r0
            return
    }

    public SharePlaySessionManagerEpoxyController(android.content.Context r2) {
            r1 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.context = r2
            return
    }

    public static /* synthetic */ void a(com.apple.android.music.C3257c1 r0, com.airbnb.epoxy.AbstractC3235l.a r1, int r2) {
            buildModels$lambda$3$lambda$2(r0, r1, r2)
            return
    }

    public static final /* synthetic */ java.lang.String access$getTAG$cp() {
            java.lang.String r0 = com.apple.android.music.shareplay.SharePlaySessionManagerEpoxyController.TAG
            return r0
    }

    public static /* synthetic */ void b(android.view.View r0) {
            buildModels$lambda$3$lambda$2$lambda$1$lambda$0(r0)
            return
    }

    private static final void buildModels$lambda$3$lambda$2(com.apple.android.music.C3257c1 r0, com.airbnb.epoxy.AbstractC3235l.a r1, int r2) {
            androidx.databinding.ViewDataBinding r0 = r1.f37500a
            boolean r1 = r0 instanceof p338q8.Dc
            if (r1 == 0) goto L9
            q8.Dc r0 = (p338q8.Dc) r0
            goto La
        L9:
            r0 = 0
        La:
            if (r0 == 0) goto L16
            Wa.a r1 = new Wa.a
            r1.<init>()
            com.apple.android.music.common.views.CustomTextButton r0 = r0.f69786Y
            r0.setOnClickListener(r1)
        L16:
            return
    }

    private static final void buildModels$lambda$3$lambda$2$lambda$1$lambda$0(android.view.View r0) {
            com.apple.android.music.player.X r0 = com.apple.android.music.player.X.a()
            Z9.a r0 = r0.b()
            r0.b()
            return
    }

    @Override // com.airbnb.epoxy.TypedEpoxyController
    public /* bridge */ /* synthetic */ void buildModels(p458wc.a[] r1) {
            r0 = this;
            wc.a[] r1 = (p458wc.a[]) r1
            r0.buildModels2(r1)
            return
    }

    /* JADX INFO: renamed from: buildModels, reason: avoid collision after fix types in other method */
    public void buildModels2(p458wc.a[] r9) {
            r8 = this;
            java.lang.String r0 = "participants"
            kotlin.jvm.internal.l.g(r9, r0)
            int r0 = r9.length
            com.apple.android.music.c1 r1 = new com.apple.android.music.c1
            r1.<init>()
            java.lang.String r2 = "active_users_item"
            r1.p(r2)
            r2 = 2131232635(0x7f08077b, float:1.8081385E38)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r1.t()
            r1.l = r2
            android.content.Context r2 = r8.context
            android.content.res.Resources r2 = r2.getResources()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r4 = 2131886123(0x7f12002b, float:1.9406816E38)
            java.lang.String r0 = r2.getQuantityString(r4, r0, r3)
            r1.t()
            r1.f38408x = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.t()
            r1.f38403H = r0
            Cg.a r0 = new Cg.a
            r2 = 3
            r0.<init>(r2)
            r1.t()
            r1.f38407k = r0
            r8.add(r1)
            int r0 = r9.length
            r1 = 0
        L4d:
            if (r1 >= r0) goto Lbe
            r2 = r9[r1]
            com.apple.android.music.c1 r3 = new com.apple.android.music.c1
            r3.<init>()
            java.lang.String r4 = r2.f82298a
            si.c$a r5 = p387si.c.f75702a
            r5.getClass()
            si.a r5 = p387si.c.f75703b
            int r5 = r5.b()
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "listItem"
            r6.<init>(r7)
            r6.append(r4)
            r6.append(r5)
            java.lang.String r4 = r6.toString()
            r3.p(r4)
            java.lang.String r4 = r2.f82301d
            r3.t()
            r3.f38408x = r4
            android.content.Context r5 = r8.context
            r6 = 2132019641(0x7f1409b9, float:1.9677623E38)
            java.lang.String r5 = r5.getString(r6)
            r3.t()
            r3.f38409y = r5
            r3.t()
            r5 = 0
            r3.l = r5
            java.lang.String r5 = r2.f82305h
            r3.t()
            r3.f38405M = r5
            java.lang.String r5 = r2.f82305h
            if (r5 == 0) goto La3
            int r5 = r5.length()
            if (r5 != 0) goto La8
        La3:
            r3.t()
            r3.f38406Q = r4
        La8:
            int r2 = p042bi.n.Y(r9, r2)
            int r4 = r9.length
            int r4 = r4 + (-1)
            if (r2 != r4) goto Lb8
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r3.t()
            r3.f38404L = r2
        Lb8:
            r8.add(r3)
            int r1 = r1 + 1
            goto L4d
        Lbe:
            return
    }
}
