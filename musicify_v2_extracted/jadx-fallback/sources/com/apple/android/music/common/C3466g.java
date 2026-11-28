package com.apple.android.music.common;

/* JADX INFO: renamed from: com.apple.android.music.common.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C3466g extends com.apple.android.music.common.w0 implements p120f9.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public java.util.ArrayList f41620c;

    public C3466g() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView, Z6.f
    public com.apple.android.music.model.CollectionItemView clone() {
            r4 = this;
            com.apple.android.music.model.CollectionItemView r4 = super.clone()
            boolean r0 = r4 instanceof com.apple.android.music.common.C3466g
            if (r0 == 0) goto L35
            r0 = r4
            com.apple.android.music.common.g r0 = (com.apple.android.music.common.C3466g) r0
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.ArrayList r2 = r0.f41620c
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L33
            java.lang.Object r3 = r2.next()
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            if (r3 != 0) goto L29
            r3 = 0
            r1.add(r3)
            goto L16
        L29:
            com.apple.android.music.model.CollectionItemView r3 = r3.clone()
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            r1.add(r3)
            goto L16
        L33:
            r0.f41620c = r1
        L35:
            return r4
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.model.BaseCollectionItemView
    /* JADX INFO: renamed from: clone, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ java.lang.Object mo18clone() throws java.lang.CloneNotSupportedException {
            r0 = this;
            com.apple.android.music.model.CollectionItemView r0 = r0.clone()
            return r0
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int r1) {
            r0 = this;
            w2.b r0 = r0.p(r1)
            F r1 = r0.f80194a
            com.apple.android.music.common.w0 r1 = (com.apple.android.music.common.w0) r1
            S r0 = r0.f80195b
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            int r0 = r1.f(r0)
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final com.apple.android.music.model.CollectionItemView getItemAtIndex(int r1) {
            r0 = this;
            w2.b r0 = r0.p(r1)
            F r1 = r0.f80194a
            if (r1 == 0) goto L17
            com.apple.android.music.common.w0 r1 = (com.apple.android.music.common.w0) r1
            S r0 = r0.f80195b
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            com.apple.android.music.model.CollectionItemView r0 = r1.getItemAtIndex(r0)
            return r0
        L17:
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemCount() {
            r3 = this;
            java.util.ArrayList r3 = r3.f41620c
            r0 = 0
            if (r3 == 0) goto L24
            java.util.Iterator r3 = r3.iterator()
        L9:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L24
            java.lang.Object r1 = r3.next()
            com.apple.android.music.common.w0 r1 = (com.apple.android.music.common.w0) r1
            if (r1 == 0) goto L9
            boolean r2 = r1.isEnabled()
            if (r2 == 0) goto L9
            int r1 = r1.getItemCount()
            int r1 = r1 + r0
            r0 = r1
            goto L9
        L24:
            return r0
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final int getItemPosition(com.apple.android.music.model.CollectionItemView r3) {
            r2 = this;
            r0 = 0
        L1:
            int r1 = r2.getItemCount()
            if (r0 >= r1) goto L11
            com.apple.android.music.model.CollectionItemView r1 = r2.getItemAtIndex(r0)
            if (r3 != r1) goto Le
            return r0
        Le:
            int r0 = r0 + 1
            goto L1
        L11:
            r2 = -1
            return r2
    }

    @Override // com.apple.android.music.common.w0
    public final void k(int r1, com.apple.android.music.model.CollectionItemView r2) {
            r0 = this;
            w2.b r0 = r0.p(r1)
            F r1 = r0.f80194a
            com.apple.android.music.common.w0 r1 = (com.apple.android.music.common.w0) r1
            S r0 = r0.f80195b
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1.k(r0, r2)
            return
    }

    @Override // com.apple.android.music.common.w0
    public final boolean l(int r1) {
            r0 = this;
            w2.b r0 = r0.p(r1)
            F r1 = r0.f80194a
            com.apple.android.music.common.w0 r1 = (com.apple.android.music.common.w0) r1
            S r0 = r0.f80195b
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            boolean r0 = r1.l(r0)
            return r0
    }

    @Override // p120f9.i
    public final boolean moveItemToIdx(int r2, int r3) {
            r1 = this;
            boolean r0 = r1.l(r3)
            if (r0 == 0) goto L3c
            boolean r0 = r1.l(r2)
            if (r0 == 0) goto L3c
            w2.b r2 = r1.p(r2)
            w2.b r1 = r1.p(r3)
            F r3 = r2.f80194a
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            S r2 = r2.f80195b
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r0 = r2.intValue()
            com.apple.android.music.model.CollectionItemView r0 = r3.getItemAtIndex(r0)
            int r2 = r2.intValue()
            r3.removeItemAt(r2)
            F r2 = r1.f80194a
            com.apple.android.music.common.w0 r2 = (com.apple.android.music.common.w0) r2
            S r1 = r1.f80195b
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r1 = r1.intValue()
            r2.k(r1, r0)
            r1 = 1
            return r1
        L3c:
            r1 = 0
            return r1
    }

    public final com.apple.android.music.common.w0 n(int r2) {
            r1 = this;
            if (r2 < 0) goto L13
            java.util.ArrayList r0 = r1.f41620c
            int r0 = r0.size()
            if (r2 >= r0) goto L13
            java.util.ArrayList r1 = r1.f41620c
            java.lang.Object r1 = r1.get(r2)
            com.apple.android.music.common.w0 r1 = (com.apple.android.music.common.w0) r1
            return r1
        L13:
            r1 = 0
            return r1
    }

    public final int o(com.apple.android.music.common.w0 r2) {
            r1 = this;
            java.util.ArrayList r0 = r1.f41620c
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto Lf
            java.util.ArrayList r1 = r1.f41620c
            int r1 = r1.indexOf(r2)
            return r1
        Lf:
            r1 = -1
            return r1
    }

    public final p448w2.b<com.apple.android.music.common.w0, java.lang.Integer> p(int r5) {
            r4 = this;
            r0 = 0
            r1 = 0
            r2 = r1
            r1 = r0
        L4:
            java.util.ArrayList r3 = r4.f41620c
            int r3 = r3.size()
            if (r0 >= r3) goto L3b
            java.util.ArrayList r3 = r4.f41620c
            java.lang.Object r3 = r3.get(r0)
            if (r3 == 0) goto L38
            java.util.ArrayList r3 = r4.f41620c
            java.lang.Object r3 = r3.get(r0)
            com.apple.android.music.common.w0 r3 = (com.apple.android.music.common.w0) r3
            boolean r3 = r3.isEnabled()
            if (r3 == 0) goto L38
            java.util.ArrayList r2 = r4.f41620c
            java.lang.Object r2 = r2.get(r0)
            com.apple.android.music.common.w0 r2 = (com.apple.android.music.common.w0) r2
            int r3 = r2.getItemCount()
            int r3 = r3 + r1
            if (r5 >= r3) goto L32
            goto L3b
        L32:
            int r3 = r2.getItemCount()
            int r3 = r3 + r1
            r1 = r3
        L38:
            int r0 = r0 + 1
            goto L4
        L3b:
            w2.b r4 = new w2.b
            int r5 = r5 - r1
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.<init>(r2, r5)
            return r4
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void removeItemAt(int r1) {
            r0 = this;
            w2.b r0 = r0.p(r1)
            F r1 = r0.f80194a
            com.apple.android.music.common.w0 r1 = (com.apple.android.music.common.w0) r1
            S r0 = r0.f80195b
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1.removeItemAt(r0)
            return
    }
}
