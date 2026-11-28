package com.apple.android.music.player;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class L extends androidx.recyclerview.widget.RecyclerView.f<com.apple.android.music.player.L.a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.view.LayoutInflater f45976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.String f45977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.CharSequence f45978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f45979g;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final androidx.databinding.ViewDataBinding f45980u;

        public a(androidx.databinding.ViewDataBinding r2) {
                r1 = this;
                android.view.View r0 = r2.f30564d
                r1.<init>(r0)
                r1.f45980u = r2
                return
        }
    }

    public L(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r1)
            r0.f45976d = r1
            java.lang.String r1 = ""
            r0.f45977e = r1
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r1 = this;
            java.lang.String r0 = r1.f45977e
            if (r0 == 0) goto Le
            java.lang.CharSequence r0 = r1.f45978f
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Le
            r1 = 2
            return r1
        Le:
            java.lang.CharSequence r1 = r1.f45978f
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L18
            r1 = 1
            return r1
        L18:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int r2) {
            r1 = this;
            java.lang.String r0 = r1.f45977e
            if (r0 != 0) goto L6
            r1 = -1
            return r1
        L6:
            if (r2 != 0) goto L12
            java.lang.CharSequence r1 = r1.f45978f
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L12
            r1 = 1
            return r1
        L12:
            r1 = 0
            return r1
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r1, int r2) {
            r0 = this;
            com.apple.android.music.player.L$a r1 = (com.apple.android.music.player.L.a) r1
            int r2 = r0.f(r2)
            androidx.databinding.ViewDataBinding r1 = r1.f45980u
            if (r2 != 0) goto L12
            q8.q9 r1 = (p338q8.AbstractC6079q9) r1
            java.lang.String r0 = r0.f45977e
            r1.o0(r0)
            return
        L12:
            q8.s9 r1 = (p338q8.AbstractC6112s9) r1
            java.lang.CharSequence r0 = r0.f45978f
            r1.o0(r0)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r3, int r4) {
            r2 = this;
            android.view.LayoutInflater r2 = r2.f45976d
            r0 = 0
            if (r4 != 0) goto L16
            q8.W2 r4 = androidx.databinding.g.f30585b
            r1 = 2131559446(0x7f0d0416, float:1.8744236E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r2, r1, r3, r0, r4)
            q8.q9 r2 = (p338q8.AbstractC6079q9) r2
            com.apple.android.music.player.L$a r3 = new com.apple.android.music.player.L$a
            r3.<init>(r2)
            return r3
        L16:
            q8.W2 r4 = androidx.databinding.g.f30585b
            r1 = 2131559447(0x7f0d0417, float:1.8744238E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r2, r1, r3, r0, r4)
            q8.s9 r2 = (p338q8.AbstractC6112s9) r2
            com.apple.android.music.common.views.CustomTextView r4 = r2.f73455X
            android.content.Context r3 = r3.getContext()
            r0 = 2131100624(0x7f0603d0, float:1.7813635E38)
            int r3 = r3.getColor(r0)
            r4.setTextColor(r3)
            com.apple.android.music.player.L$a r3 = new com.apple.android.music.player.L$a
            r3.<init>(r2)
            return r3
    }
}
