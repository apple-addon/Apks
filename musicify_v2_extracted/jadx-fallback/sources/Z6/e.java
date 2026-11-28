package Z6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends Z6.a<com.apple.android.music.model.CollectionItemView> {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final java.lang.Object f28224p = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public com.apple.android.music.player.C3882a f28225o;

    static {
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            Z6.e.f28224p = r0
            return
    }

    public e(android.content.Context r2, com.apple.android.music.common.C3568x r3) {
            r1 = this;
            f8.c r0 = p119f8.c.f58006a
            r1.<init>(r2, r3, r0)
            com.apple.android.music.player.a r2 = com.apple.android.music.player.C3882a.f46318g
            r1.f28225o = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int r2) {
            r1 = this;
            java.lang.Object r0 = r1.w(r2)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            com.apple.android.music.common.x r1 = r1.f28191f
            int r1 = r1.d(r2, r0)
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ void l(androidx.recyclerview.widget.RecyclerView.D r1, int r2) {
            r0 = this;
            Z6.a$b r1 = (Z6.a.b) r1
            r0.y(r1, r2)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void m(androidx.recyclerview.widget.RecyclerView.D r4, int r5, java.util.List r6) {
            r3 = this;
            Z6.a$b r4 = (Z6.a.b) r4
            java.lang.Object r0 = r3.w(r5)
            com.apple.android.music.model.CollectionItemView r0 = (com.apple.android.music.model.CollectionItemView) r0
            if (r0 == 0) goto L3b
            boolean r1 = r6.isEmpty()
            if (r1 == 0) goto L11
            goto L3b
        L11:
            java.util.Iterator r6 = r6.iterator()
        L15:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r6.next()
            java.lang.Object r2 = Z6.e.f28224p
            if (r1 == r2) goto L15
            goto L3b
        L24:
            androidx.databinding.ViewDataBinding r5 = r4.f28200u
            com.apple.android.music.player.a r3 = r3.f28225o
            boolean r3 = r3.d(r0)
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)
            r6 = 240(0xf0, float:3.36E-43)
            r5.j0(r6, r3)
            androidx.databinding.ViewDataBinding r3 = r4.f28200u
            r3.n()
            return
        L3b:
            r3.y(r4, r5)
            return
    }

    public final void y(Z6.a.b r9, int r10) {
            r8 = this;
            androidx.databinding.ViewDataBinding r0 = r9.f28200u
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2 = 13
            r0.j0(r2, r1)
            androidx.databinding.ViewDataBinding r0 = r9.f28200u
            r2 = 219(0xdb, float:3.07E-43)
            r0.j0(r2, r1)
            java.lang.Object r1 = r8.w(r10)
            com.apple.android.music.model.CollectionItemView r1 = (com.apple.android.music.model.CollectionItemView) r1
            if (r1 == 0) goto Lb0
            com.apple.android.music.player.a r2 = r8.f28225o
            boolean r2 = r2.d(r1)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            r3 = 240(0xf0, float:3.36E-43)
            r0.j0(r3, r2)
            com.apple.android.music.common.R0 r2 = r8.f28192g
            if (r2 == 0) goto La8
            q8.w0 r3 = r8.f28193h
            int r4 = r8.f28194i
            r5 = 92
            r0.j0(r5, r1)
            boolean r5 = r1.isGroupedCollection()
            java.util.ArrayList r6 = r9.f28201v
            if (r5 == 0) goto L65
            boolean r5 = r1 instanceof com.apple.android.music.model.PageModule
            if (r5 == 0) goto L65
            r5 = r1
            com.apple.android.music.model.PageModule r5 = (com.apple.android.music.model.PageModule) r5
            java.util.List r7 = r5.getContentItems()
            if (r7 == 0) goto L65
            java.util.List r5 = r5.getContentItems()
            java.util.Iterator r5 = r5.iterator()
        L51:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L6c
            java.lang.Object r7 = r5.next()
            com.apple.android.music.model.CollectionItemView r7 = (com.apple.android.music.model.CollectionItemView) r7
            java.lang.String r7 = r7.getId()
            r6.add(r7)
            goto L51
        L65:
            java.lang.String r5 = r1.getId()
            r6.add(r5)
        L6c:
            r5 = 95
            r0.j0(r5, r2)
            int r2 = r9.c()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5 = 336(0x150, float:4.71E-43)
            r0.j0(r5, r2)
            r2 = -1
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r5 = 175(0xaf, float:2.45E-43)
            r0.j0(r5, r2)
            r2 = 45
            r0.j0(r2, r3)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            r3 = 294(0x126, float:4.12E-43)
            r0.j0(r3, r2)
            r2 = 420(0x1a4, float:5.89E-43)
            r3 = 0
            r0.j0(r2, r3)
            r2 = 357(0x165, float:5.0E-43)
            r0.j0(r2, r3)
            r0.n()
            r8.x(r10, r1)
            goto Lb0
        La8:
            java.lang.RuntimeException r8 = new java.lang.RuntimeException
            java.lang.String r9 = "Dont let the view controller be null!"
            r8.<init>(r9)
            throw r8
        Lb0:
            if (r1 == 0) goto Lc9
            android.view.View r8 = r9.f33215a
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            boolean r9 = r9 instanceof androidx.recyclerview.widget.StaggeredGridLayoutManager.c
            if (r9 == 0) goto Lc9
            android.view.ViewGroup$LayoutParams r8 = r8.getLayoutParams()
            androidx.recyclerview.widget.StaggeredGridLayoutManager$c r8 = (androidx.recyclerview.widget.StaggeredGridLayoutManager.c) r8
            boolean r9 = r1 instanceof com.apple.android.music.model.ConnectPost
            if (r9 != 0) goto Lc9
            r9 = 1
            r8.f33349f = r9
        Lc9:
            return
    }
}
