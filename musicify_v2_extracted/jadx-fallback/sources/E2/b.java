package E2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends android.widget.Filter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E2.a f3171a;

    @Override // android.widget.Filter
    public final java.lang.CharSequence convertResultToString(java.lang.Object r1) {
            r0 = this;
            android.database.Cursor r1 = (android.database.Cursor) r1
            E2.a r0 = r0.f3171a
            q.Q r0 = (p330q.Q) r0
            java.lang.String r0 = r0.d(r1)
            return r0
    }

    @Override // android.widget.Filter
    public final android.widget.Filter.FilterResults performFiltering(java.lang.CharSequence r4) {
            r3 = this;
            E2.a r3 = r3.f3171a
            q.Q r3 = (p330q.Q) r3
            if (r4 != 0) goto L9
            java.lang.String r4 = ""
            goto L10
        L9:
            r3.getClass()
            java.lang.String r4 = r4.toString()
        L10:
            androidx.appcompat.widget.SearchView r0 = r3.l
            int r1 = r0.getVisibility()
            r2 = 0
            if (r1 != 0) goto L2c
            int r0 = r0.getWindowVisibility()
            if (r0 == 0) goto L20
            goto L2c
        L20:
            android.app.SearchableInfo r0 = r3.f68766x     // Catch: java.lang.RuntimeException -> L2c
            android.database.Cursor r3 = r3.h(r0, r4)     // Catch: java.lang.RuntimeException -> L2c
            if (r3 == 0) goto L2c
            r3.getCount()     // Catch: java.lang.RuntimeException -> L2c
            goto L2d
        L2c:
            r3 = r2
        L2d:
            android.widget.Filter$FilterResults r4 = new android.widget.Filter$FilterResults
            r4.<init>()
            if (r3 == 0) goto L3d
            int r0 = r3.getCount()
            r4.count = r0
            r4.values = r3
            goto L42
        L3d:
            r3 = 0
            r4.count = r3
            r4.values = r2
        L42:
            return r4
    }

    @Override // android.widget.Filter
    public final void publishResults(java.lang.CharSequence r1, android.widget.Filter.FilterResults r2) {
            r0 = this;
            E2.a r0 = r0.f3171a
            android.database.Cursor r1 = r0.f3164c
            java.lang.Object r2 = r2.values
            if (r2 == 0) goto L11
            if (r2 == r1) goto L11
            android.database.Cursor r2 = (android.database.Cursor) r2
            q.Q r0 = (p330q.Q) r0
            r0.c(r2)
        L11:
            return
    }
}
