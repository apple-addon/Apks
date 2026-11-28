package com.apple.android.music.common.views;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class X extends androidx.recyclerview.widget.RecyclerView.f<com.apple.android.music.common.views.X.a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel f42540d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> f42541e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final p338q8.AbstractC6022n3 f42542u;

        public a(p338q8.AbstractC6022n3 r2) {
                r1 = this;
                android.view.View r0 = r2.f30564d
                r1.<init>(r0)
                r1.f42542u = r2
                return
        }
    }

    public X(com.apple.android.music.common.actionsheet.EmojiKeyboardViewModel r2) {
            r1 = this;
            java.lang.String r0 = "emojiViewModel"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f42540d = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r0 = r0.f42541e
            if (r0 == 0) goto L9
            int r0 = r0.size()
            return r0
        L9:
            r0 = 0
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r2, int r3) {
            r1 = this;
            com.apple.android.music.common.views.X$a r2 = (com.apple.android.music.common.views.X.a) r2
            java.util.List<com.apple.android.music.data.emoji.db.entities.Emoji> r0 = r1.f42541e
            if (r0 == 0) goto L14
            java.lang.Object r0 = r0.get(r3)
            com.apple.android.music.data.emoji.db.entities.Emoji r0 = (com.apple.android.music.data.emoji.db.entities.Emoji) r0
            if (r0 == 0) goto L14
            java.lang.String r0 = r0.getEmojiInUnicode()
            if (r0 != 0) goto L16
        L14:
            java.lang.String r0 = "emp"
        L16:
            q8.n3 r2 = r2.f42542u
            r2.o0(r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r2.p0(r0)
            com.apple.android.music.common.views.W r0 = new com.apple.android.music.common.views.W
            r0.<init>(r1, r3)
            android.view.View r1 = r2.f30564d
            r1.setOnClickListener(r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r3, int r4) {
            r2 = this;
            android.content.Context r2 = r3.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            q8.W2 r4 = androidx.databinding.g.f30585b
            r0 = 2131558924(0x7f0d020c, float:1.8743178E38)
            r1 = 0
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r2, r0, r3, r1, r4)
            java.lang.String r3 = "inflate(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            q8.n3 r2 = (p338q8.AbstractC6022n3) r2
            com.apple.android.music.common.views.X$a r3 = new com.apple.android.music.common.views.X$a
            r3.<init>(r2)
            return r3
    }
}
