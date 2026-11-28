package androidx.mediarouter.app;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
class MediaRouteExpandCollapseButton extends p330q.C5734m {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.graphics.drawable.AnimationDrawable f32130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final android.graphics.drawable.AnimationDrawable f32131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final java.lang.String f32132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final java.lang.String f32133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f32134h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public android.view.View.OnClickListener f32135j;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.mediarouter.app.MediaRouteExpandCollapseButton f32136a;

        public a(androidx.mediarouter.app.MediaRouteExpandCollapseButton r1) {
                r0 = this;
                r0.<init>()
                r0.f32136a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r3) {
                r2 = this;
                androidx.mediarouter.app.MediaRouteExpandCollapseButton r2 = r2.f32136a
                boolean r0 = r2.f32134h
                r1 = r0 ^ 1
                r2.f32134h = r1
                if (r0 != 0) goto L1a
                android.graphics.drawable.AnimationDrawable r0 = r2.f32130d
                r2.setImageDrawable(r0)
                android.graphics.drawable.AnimationDrawable r0 = r2.f32130d
                r0.start()
                java.lang.String r0 = r2.f32133g
                r2.setContentDescription(r0)
                goto L29
            L1a:
                android.graphics.drawable.AnimationDrawable r0 = r2.f32131e
                r2.setImageDrawable(r0)
                android.graphics.drawable.AnimationDrawable r0 = r2.f32131e
                r0.start()
                java.lang.String r0 = r2.f32132f
                r2.setContentDescription(r0)
            L29:
                android.view.View$OnClickListener r2 = r2.f32135j
                if (r2 == 0) goto L30
                r2.onClick(r3)
            L30:
                return
        }
    }

    public MediaRouteExpandCollapseButton(android.content.Context r6, android.util.AttributeSet r7) {
            r5 = this;
            r0 = 0
            r5.<init>(r6, r7, r0)
            r7 = 2131232539(0x7f08071b, float:1.808119E38)
            android.graphics.drawable.Drawable r7 = r6.getDrawable(r7)
            android.graphics.drawable.AnimationDrawable r7 = (android.graphics.drawable.AnimationDrawable) r7
            r5.f32130d = r7
            r1 = 2131232538(0x7f08071a, float:1.8081188E38)
            android.graphics.drawable.Drawable r1 = r6.getDrawable(r1)
            android.graphics.drawable.AnimationDrawable r1 = (android.graphics.drawable.AnimationDrawable) r1
            r5.f32131e = r1
            android.graphics.PorterDuffColorFilter r2 = new android.graphics.PorterDuffColorFilter
            int r3 = androidx.mediarouter.app.s.b(r6)
            android.graphics.PorterDuff$Mode r4 = android.graphics.PorterDuff.Mode.SRC_IN
            r2.<init>(r3, r4)
            r7.setColorFilter(r2)
            r1.setColorFilter(r2)
            r1 = 2132018970(0x7f14071a, float:1.9676262E38)
            java.lang.String r1 = r6.getString(r1)
            r5.f32132f = r1
            r2 = 2132018968(0x7f140718, float:1.9676258E38)
            java.lang.String r6 = r6.getString(r2)
            r5.f32133g = r6
            android.graphics.drawable.Drawable r6 = r7.getFrame(r0)
            r5.setImageDrawable(r6)
            r5.setContentDescription(r1)
            androidx.mediarouter.app.MediaRouteExpandCollapseButton$a r6 = new androidx.mediarouter.app.MediaRouteExpandCollapseButton$a
            r6.<init>(r5)
            super.setOnClickListener(r6)
            return
    }

    @Override // android.view.View
    public final void setOnClickListener(android.view.View.OnClickListener r1) {
            r0 = this;
            r0.f32135j = r1
            return
    }
}
