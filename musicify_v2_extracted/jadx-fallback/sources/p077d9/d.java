package p077d9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends Z6.d implements p077d9.g {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p120f9.i f56673s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p077d9.h f56674t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public java.util.BitSet f56675u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public androidx.recyclerview.widget.RecyclerView f56676v;
    public android.os.Handler w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f56677x;

    public d(android.content.Context r2, com.apple.android.music.common.C3466g r3, com.apple.android.music.common.C3568x r4) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r4, r0)
            r1.f56673s = r3
            return
    }

    @Override // Z6.d
    public final void A(Z6.f r2) {
            r1 = this;
            super.A(r2)
            boolean r0 = r2 instanceof p120f9.i
            if (r0 == 0) goto Lb
            f9.i r2 = (p120f9.i) r2
            r1.f56673s = r2
        Lb:
            return
    }

    @Override // Z6.d
    public final void B(boolean r1) {
            r0 = this;
            super.B(r1)
            r0.f56677x = r1
            return
    }

    @Override // Z6.d, androidx.recyclerview.widget.RecyclerView.f
    public final void k(androidx.recyclerview.widget.RecyclerView r1) {
            r0 = this;
            super.k(r1)
            r0.f56676v = r1
            return
    }

    @Override // Z6.d, androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ void l(androidx.recyclerview.widget.RecyclerView.D r1, int r2) {
            r0 = this;
            Z6.d$b r1 = (Z6.d.b) r1
            r0.y(r1, r2)
            return
    }

    @Override // Z6.d
    public final void y(Z6.d.b r3, int r4) {
            r2 = this;
            super.y(r3, r4)
            boolean r4 = r2.f56677x
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            androidx.databinding.ViewDataBinding r0 = r3.f28219u
            r1 = 120(0x78, float:1.68E-43)
            r0.j0(r1, r4)
            r4 = 2131363590(0x7f0a0706, float:1.8346993E38)
            android.view.View r0 = r0.f30564d
            android.view.View r4 = r0.findViewById(r4)
            if (r4 == 0) goto L27
            boolean r0 = r2.f28206g
            if (r0 == 0) goto L27
            d9.c r0 = new d9.c
            r0.<init>(r2, r3)
            r4.setOnTouchListener(r0)
        L27:
            return
    }
}
