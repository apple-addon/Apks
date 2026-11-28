package androidx.car.app.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class SectionedItemList {
    private final androidx.car.app.model.CarText mHeader;
    private final androidx.car.app.model.ItemList mItemList;

    private SectionedItemList() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.mItemList = r0
            r1.mHeader = r0
            return
    }

    private SectionedItemList(androidx.car.app.model.ItemList r1, androidx.car.app.model.CarText r2) {
            r0 = this;
            r0.<init>()
            r0.mItemList = r1
            r0.mHeader = r2
            return
    }

    public static androidx.car.app.model.SectionedItemList create(androidx.car.app.model.ItemList r3, java.lang.CharSequence r4) {
            java.util.Objects.requireNonNull(r4)
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            androidx.car.app.model.CarText r4 = androidx.car.app.model.CarText.create(r4)
            y.c r0 = p485y.c.f84178b
            r0.getClass()
            java.util.List r1 = r4.getSpans()
            r0.a(r1)
            java.util.List r1 = r4.getSpansForVariants()
            java.util.Iterator r1 = r1.iterator()
        L1d:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L2d
            java.lang.Object r2 = r1.next()
            java.util.List r2 = (java.util.List) r2
            r0.a(r2)
            goto L1d
        L2d:
            androidx.car.app.model.SectionedItemList r0 = new androidx.car.app.model.SectionedItemList
            java.util.Objects.requireNonNull(r3)
            r0.<init>(r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.car.app.model.SectionedItemList
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.car.app.model.SectionedItemList r5 = (androidx.car.app.model.SectionedItemList) r5
            androidx.car.app.model.ItemList r1 = r4.mItemList
            androidx.car.app.model.ItemList r3 = r5.mItemList
            boolean r1 = java.util.Objects.equals(r1, r3)
            if (r1 == 0) goto L21
            androidx.car.app.model.CarText r4 = r4.mHeader
            androidx.car.app.model.CarText r5 = r5.mHeader
            boolean r4 = java.util.Objects.equals(r4, r5)
            if (r4 == 0) goto L21
            return r0
        L21:
            return r2
    }

    public androidx.car.app.model.CarText getHeader() {
            r0 = this;
            androidx.car.app.model.CarText r0 = r0.mHeader
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public androidx.car.app.model.ItemList getItemList() {
            r0 = this;
            androidx.car.app.model.ItemList r0 = r0.mItemList
            java.util.Objects.requireNonNull(r0)
            return r0
    }

    public int hashCode() {
            r1 = this;
            androidx.car.app.model.ItemList r0 = r1.mItemList
            androidx.car.app.model.CarText r1 = r1.mHeader
            java.lang.Object[] r1 = new java.lang.Object[]{r0, r1}
            int r1 = java.util.Objects.hash(r1)
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[ items: "
            r0.<init>(r1)
            androidx.car.app.model.ItemList r1 = r2.mItemList
            r0.append(r1)
            java.lang.String r1 = ", has header: "
            r0.append(r1)
            androidx.car.app.model.CarText r2 = r2.mHeader
            if (r2 == 0) goto L17
            r2 = 1
            goto L18
        L17:
            r2 = 0
        L18:
            java.lang.String r1 = "]"
            java.lang.String r2 = J3.C1340h.b(r0, r2, r1)
            return r2
    }
}
