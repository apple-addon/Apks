package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {
    public static androidx.recyclerview.widget.RecyclerView a(android.view.View r2) {
            r0 = 0
            if (r2 != 0) goto L4
            return r0
        L4:
            android.view.ViewParent r2 = r2.getParent()
            boolean r1 = r2 instanceof androidx.recyclerview.widget.RecyclerView
            if (r1 == 0) goto Lf
            androidx.recyclerview.widget.RecyclerView r2 = (androidx.recyclerview.widget.RecyclerView) r2
            return r2
        Lf:
            boolean r1 = r2 instanceof android.view.View
            if (r1 == 0) goto L1a
            android.view.View r2 = (android.view.View) r2
            androidx.recyclerview.widget.RecyclerView r2 = a(r2)
            return r2
        L1a:
            return r0
    }
}
