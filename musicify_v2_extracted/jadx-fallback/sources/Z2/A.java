package Z2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A {
    public static void a(android.widget.RemoteViews r7, int r8, Z2.Y0 r9) {
            android.widget.RemoteViews$RemoteCollectionItems$Builder r0 = new android.widget.RemoteViews$RemoteCollectionItems$Builder
            r0.<init>()
            boolean r1 = r9.f27707c
            android.widget.RemoteViews$RemoteCollectionItems$Builder r0 = r0.setHasStableIds(r1)
            int r1 = r9.f27708d
            android.widget.RemoteViews$RemoteCollectionItems$Builder r0 = r0.setViewTypeCount(r1)
            long[] r1 = r9.f27705a
            int r2 = r1.length
            r3 = 0
        L15:
            if (r3 >= r2) goto L23
            r4 = r1[r3]
            android.widget.RemoteViews[] r6 = r9.f27706b
            r6 = r6[r3]
            r0.addItem(r4, r6)
            int r3 = r3 + 1
            goto L15
        L23:
            android.widget.RemoteViews$RemoteCollectionItems r9 = r0.build()
            r7.setRemoteAdapter(r8, r9)
            return
    }
}
