package Z6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends Z6.a<java.util.List<com.apple.android.music.model.CollectionItemView>> {
    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int f(int r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final void l(androidx.recyclerview.widget.RecyclerView.D r6, int r7) {
            r5 = this;
            Z6.a$b r6 = (Z6.a.b) r6
            androidx.databinding.ViewDataBinding r0 = r6.f28200u
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r2 = 13
            r0.j0(r2, r1)
            androidx.databinding.ViewDataBinding r0 = r6.f28200u
            r2 = 219(0xdb, float:3.07E-43)
            r0.j0(r2, r1)
            java.lang.Object r1 = r5.w(r7)
            java.util.List r1 = (java.util.List) r1
            java.util.Iterator r2 = r1.iterator()
        L1c:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L2c
            java.lang.Object r3 = r2.next()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            r5.x(r7, r3)
            goto L1c
        L2c:
            com.apple.android.music.common.R0 r7 = r5.f28192g
            if (r7 == 0) goto L7d
            q8.w0 r2 = r5.f28193h
            int r5 = r5.f28194i
            r3 = 85
            r0.j0(r3, r1)
            java.util.Iterator r1 = r1.iterator()
        L3d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L53
            java.lang.Object r3 = r1.next()
            com.apple.android.music.model.CollectionItemView r3 = (com.apple.android.music.model.CollectionItemView) r3
            java.util.ArrayList r4 = r6.f28201v
            java.lang.String r3 = r3.getId()
            r4.add(r3)
            goto L3d
        L53:
            r1 = 95
            r0.j0(r1, r7)
            int r6 = r6.c()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r7 = 336(0x150, float:4.71E-43)
            r0.j0(r7, r6)
            r6 = 45
            r0.j0(r6, r2)
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6 = 294(0x126, float:4.12E-43)
            r0.j0(r6, r5)
            r5 = 420(0x1a4, float:5.89E-43)
            r6 = 0
            r0.j0(r5, r6)
            r0.n()
            return
        L7d:
            java.lang.RuntimeException r5 = new java.lang.RuntimeException
            java.lang.String r6 = "Dont let the view controller be null!"
            r5.<init>(r6)
            throw r5
    }
}
