package Ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public final class a extends Z6.d {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public java.util.HashSet<java.lang.Integer> f9296s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p338q8.W2 f9297t;

    @Override // Z6.d, androidx.recyclerview.widget.RecyclerView.f
    public final /* bridge */ /* synthetic */ void l(androidx.recyclerview.widget.RecyclerView.D r1, int r2) {
            r0 = this;
            Z6.d$b r1 = (Z6.d.b) r1
            r0.y(r1, r2)
            return
    }

    @Override // Z6.d
    public final void y(Z6.d.b r4, int r5) {
            r3 = this;
            androidx.databinding.ViewDataBinding r0 = r4.f28219u
            boolean r1 = r3.f28206g
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            r2 = 219(0xdb, float:3.07E-43)
            r0.j0(r2, r1)
            Z6.f r0 = r3.f28203d
            com.apple.android.music.model.CollectionItemView r0 = r0.getItemAtIndex(r5)
            androidx.databinding.ViewDataBinding r1 = r4.f28219u
            if (r0 == 0) goto L34
            boolean r2 = r3.f28206g
            if (r2 == 0) goto L34
            java.util.HashSet<java.lang.Integer> r2 = r3.f9296s
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            boolean r5 = r2.contains(r5)
            r2 = 233(0xe9, float:3.27E-43)
            if (r5 == 0) goto L2f
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            r1.j0(r2, r5)
            goto L34
        L2f:
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            r1.j0(r2, r5)
        L34:
            if (r0 == 0) goto L46
            android.view.View r5 = r1.f30564d
            android.content.Context r5 = r5.getContext()
            com.apple.android.music.common.R0 r5 = r3.w(r5)
            q8.W2 r3 = r3.f9297t
            r1 = 0
            r4.s(r0, r5, r3, r1)
        L46:
            return
    }
}
