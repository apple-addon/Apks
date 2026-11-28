package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C0 extends com.google.android.material.bottomsheet.c {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.common.r {

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.player.C0 f45942T;

        public a(com.apple.android.music.player.C0 r2) {
                r1 = this;
                r1.f45942T = r2
                android.content.Context r2 = r2.getContext()
                r0 = 0
                r1.<init>(r2, r0)
                return
        }

        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void z(int r2, android.view.View r3, com.apple.android.music.model.CollectionItemView r4) {
                r1 = this;
                r0 = 0
                r1.a0(r4, r3, r2, r0)
                com.apple.android.music.player.C0 r1 = r1.f45942T
                com.apple.android.music.utils.ExtensionsKt.w(r1)
                return
        }
    }

    public C0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r0 = this;
            r0 = 2132083057(0x7f150171, float:1.9806246E38)
            return r0
    }

    @Override // com.google.android.material.bottomsheet.c, p212k.s, androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r3) {
            r2 = this;
            com.apple.android.music.common.actionsheet.v r3 = new com.apple.android.music.common.actionsheet.v
            android.content.Context r0 = r2.getContext()
            r1 = 2132083057(0x7f150171, float:1.9806246E38)
            r3.<init>(r0, r1)
            android.view.Window r0 = r3.getWindow()
            if (r0 == 0) goto L20
            android.content.res.Resources r2 = r2.getResources()
            r1 = 2131099698(0x7f060032, float:1.7811757E38)
            int r2 = r2.getColor(r1)
            r0.setNavigationBarColor(r2)
        L20:
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r6, android.view.ViewGroup r7, android.os.Bundle r8) {
            r5 = this;
            r8 = 1
            android.content.Context r0 = r5.getContext()
            int r1 = p338q8.AbstractC5900g.f72389i0
            q8.W2 r1 = androidx.databinding.g.f30585b
            r2 = 2131558432(0x7f0d0020, float:1.874218E38)
            androidx.databinding.ViewDataBinding r6 = androidx.databinding.ViewDataBinding.w(r6, r2, r7, r8, r1)
            q8.g r6 = (p338q8.AbstractC5900g) r6
            android.os.Bundle r7 = r5.getArguments()
            java.lang.String r1 = "dataSource"
            java.io.Serializable r7 = r7.getSerializable(r1)
            Z6.c r7 = (Z6.c) r7
            if (r7 == 0) goto L95
            com.apple.android.music.player.C0$a r1 = new com.apple.android.music.player.C0$a
            r1.<init>(r5)
            Z6.d r2 = new Z6.d
            com.apple.android.music.common.x r3 = new com.apple.android.music.common.x
            r4 = 2131559375(0x7f0d03cf, float:1.8744092E38)
            r3.<init>(r4)
            r4 = 0
            r2.<init>(r0, r7, r3, r4)
            r6.o0(r1)
            r2.z(r1)
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131166480(0x7f070510, float:1.7947207E38)
            float r0 = r0.getDimension(r1)
            int r0 = (int) r0
            com.apple.android.music.common.recyclerview.ExclusiveViewPoolEpoxyRecyclerView r1 = r6.f72396d0
            r3 = 0
            r1.setPadding(r3, r0, r3, r3)
            androidx.recyclerview.widget.LinearLayoutManager r0 = new androidx.recyclerview.widget.LinearLayoutManager
            r0.<init>(r8)
            r1.setLayoutManager(r0)
            r1.setAdapter(r2)
            androidx.lifecycle.C r5 = r5.getViewLifecycleOwner()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.a.b(r1, r5, r4, r3, r3)
            java.util.HashSet r5 = new java.util.HashSet
            r0 = 3
            r5.<init>(r0)
        L63:
            int r0 = r7.getItemCount()
            if (r3 >= r0) goto L78
            com.apple.android.music.model.CollectionItemView r0 = r7.getItemAtIndex(r3)
            java.lang.String r0 = r0.getId()
            if (r0 == 0) goto L76
            r5.add(r0)
        L76:
            int r3 = r3 + r8
            goto L63
        L78:
            Mh.a r5 = p224kb.l.b(r5)
            zh.l r8 = p502yh.a.a()
            Mh.m r5 = r5.i(r8)
            J4.x2 r8 = new J4.x2
            r8.<init>(r7, r2)
            com.apple.android.music.common.D0 r7 = new com.apple.android.music.common.D0
            r7.<init>()
            com.apple.android.music.common.D0$a r7 = r7.a()
            r5.j(r8, r7)
        L95:
            android.widget.LinearLayout r5 = r6.f72390X
            r7 = 8
            r5.setVisibility(r7)
            android.view.View r5 = r6.f30564d
            return r5
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r3 = this;
            androidx.fragment.app.t r0 = r3.getActivity()
            boolean r0 = com.apple.android.music.utils.f1.j(r0)
            if (r0 == 0) goto L2b
            android.app.Dialog r0 = r3.getDialog()
            android.view.Window r0 = r0.getWindow()
            android.content.res.Resources r1 = r3.getResources()
            r2 = 2131165469(0x7f07011d, float:1.7945156E38)
            int r1 = r1.getDimensionPixelSize(r2)
            android.view.WindowManager$LayoutParams r2 = r0.getAttributes()
            int r2 = r2.height
            r0.setLayout(r1, r2)
            r1 = 17
            r0.setGravity(r1)
        L2b:
            super.onResume()
            return
    }
}
