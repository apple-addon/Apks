package com.apple.android.music.lyrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends androidx.recyclerview.widget.RecyclerView.f<com.apple.android.music.lyrics.a.C0540a> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public android.view.LayoutInflater f45305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public com.apple.android.music.model.PlaybackItem f45306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public com.apple.android.music.lyrics.b f45307f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public java.lang.String[] f45308g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public java.lang.String[] f45309h;

    /* JADX INFO: renamed from: com.apple.android.music.lyrics.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0540a extends androidx.recyclerview.widget.RecyclerView.D {

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public final androidx.databinding.ViewDataBinding f45310u;

        public C0540a(androidx.databinding.ViewDataBinding r2) {
                r1 = this;
                android.view.View r0 = r2.f30564d
                r1.<init>(r0)
                r1.f45310u = r2
                return
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r3 = this;
            com.apple.android.music.lyrics.b r0 = r3.f45307f
            com.apple.android.music.lyrics.b r1 = com.apple.android.music.lyrics.b.LOADING
            r2 = 2
            if (r0 != r1) goto L8
            return r2
        L8:
            com.apple.android.music.lyrics.b r1 = com.apple.android.music.lyrics.b.SUCCESS
            if (r0 != r1) goto L11
            java.lang.String[] r3 = r3.f45308g
            int r3 = r3.length
            int r3 = r3 + r2
            return r3
        L11:
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r2 = 0
            return r2
        L4:
            com.apple.android.music.lyrics.b r0 = r2.f45307f
            com.apple.android.music.lyrics.b r1 = com.apple.android.music.lyrics.b.LOADING
            if (r0 != r1) goto Lc
            r2 = 2
            return r2
        Lc:
            com.apple.android.music.lyrics.b r1 = com.apple.android.music.lyrics.b.SUCCESS
            if (r0 != r1) goto L1b
            int r2 = r2.d()
            r0 = 1
            int r2 = r2 - r0
            if (r3 >= r2) goto L19
            return r0
        L19:
            r2 = 4
            return r2
        L1b:
            r2 = 3
            return r2
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r5, int r6) {
            r4 = this;
            com.apple.android.music.lyrics.a$a r5 = (com.apple.android.music.lyrics.a.C0540a) r5
            int r0 = r4.f(r6)
            com.apple.android.music.model.PlaybackItem r1 = r4.f45306e
            androidx.databinding.ViewDataBinding r5 = r5.f45310u
            r2 = 92
            if (r0 == 0) goto L74
            r3 = 1
            if (r0 == r3) goto L4d
            r3 = 2
            if (r0 == r3) goto L46
            r3 = 3
            if (r0 == r3) goto L77
            r3 = 4
            if (r0 != r3) goto L2e
            r5.j0(r2, r1)
            com.apple.android.music.common.actionsheet.e r4 = new com.apple.android.music.common.actionsheet.e
            android.view.View r6 = r5.f30564d
            android.content.Context r6 = r6.getContext()
            r4.<init>(r6, r1)
            r6 = 95
            r5.j0(r6, r4)
            goto L77
        L2e:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Undefined view type: "
            r0.<init>(r1)
            int r4 = r4.f(r6)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
            r5.<init>(r4)
            throw r5
        L46:
            android.view.View r4 = r5.f30564d
            r6 = 0
            r4.setVisibility(r6)
            goto L77
        L4d:
            java.lang.String[] r0 = r4.f45308g
            int r6 = r6 - r3
            r0 = r0[r6]
            java.lang.String[] r4 = r4.f45309h
            r1 = 0
            if (r4 == 0) goto L5a
            r4 = r4[r6]
            goto L5b
        L5a:
            r4 = r1
        L5b:
            boolean r6 = r0.equalsIgnoreCase(r4)
            if (r6 != 0) goto L69
            boolean r6 = p202ja.C5120i0.g()
            if (r6 != 0) goto L68
            goto L69
        L68:
            r1 = r4
        L69:
            r4 = 278(0x116, float:3.9E-43)
            r5.j0(r4, r0)
            r4 = 452(0x1c4, float:6.33E-43)
            r5.j0(r4, r1)
            goto L77
        L74:
            r5.j0(r2, r1)
        L77:
            r5.n()
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final androidx.recyclerview.widget.RecyclerView.D n(android.view.ViewGroup r3, int r4) {
            r2 = this;
            android.view.LayoutInflater r2 = r2.f45305d
            r0 = 0
            if (r4 == 0) goto L59
            r1 = 1
            if (r4 == r1) goto L46
            r1 = 2
            if (r4 == r1) goto L35
            r1 = 3
            if (r4 == r1) goto L24
            r1 = 4
            if (r4 == r1) goto L13
            r2 = 0
            return r2
        L13:
            q8.W2 r4 = androidx.databinding.g.f30585b
            r1 = 2131559451(0x7f0d041b, float:1.8744246E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r2, r1, r3, r0, r4)
            q8.A9 r2 = (p338q8.A9) r2
            com.apple.android.music.lyrics.a$a r3 = new com.apple.android.music.lyrics.a$a
            r3.<init>(r2)
            return r3
        L24:
            q8.W2 r4 = androidx.databinding.g.f30585b
            r1 = 2131559440(0x7f0d0410, float:1.8744224E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r2, r1, r3, r0, r4)
            q8.e9 r2 = (p338q8.AbstractC5876e9) r2
            com.apple.android.music.lyrics.a$a r3 = new com.apple.android.music.lyrics.a$a
            r3.<init>(r2)
            return r3
        L35:
            q8.W2 r4 = androidx.databinding.g.f30585b
            r1 = 2131560360(0x7f0d07a8, float:1.874609E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.g.d(r2, r1, r3, r0, r4)
            q8.Vf r2 = (p338q8.Vf) r2
            com.apple.android.music.lyrics.a$a r3 = new com.apple.android.music.lyrics.a$a
            r3.<init>(r2)
            return r3
        L46:
            int r4 = p338q8.AbstractC5842c9.f72004c0
            q8.W2 r4 = androidx.databinding.g.f30585b
            r1 = 2131559439(0x7f0d040f, float:1.8744222E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.ViewDataBinding.w(r2, r1, r3, r0, r4)
            q8.c9 r2 = (p338q8.AbstractC5842c9) r2
            com.apple.android.music.lyrics.a$a r3 = new com.apple.android.music.lyrics.a$a
            r3.<init>(r2)
            return r3
        L59:
            int r4 = p338q8.AbstractC5910g9.f72429c0
            q8.W2 r4 = androidx.databinding.g.f30585b
            r1 = 2131559441(0x7f0d0411, float:1.8744226E38)
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.ViewDataBinding.w(r2, r1, r3, r0, r4)
            q8.g9 r2 = (p338q8.AbstractC5910g9) r2
            com.apple.android.music.lyrics.a$a r3 = new com.apple.android.music.lyrics.a$a
            r3.<init>(r2)
            return r3
    }
}
