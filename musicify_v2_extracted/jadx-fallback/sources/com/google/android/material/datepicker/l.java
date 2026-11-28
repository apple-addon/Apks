package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends androidx.recyclerview.widget.RecyclerView.m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.Calendar f54683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.Calendar f54684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.datepicker.j f54685c;

    public l(com.google.android.material.datepicker.j r2) {
            r1 = this;
            r1.f54685c = r2
            r1.<init>()
            r2 = 0
            java.util.Calendar r0 = com.google.android.material.datepicker.E.e(r2)
            r1.f54683a = r0
            java.util.Calendar r2 = com.google.android.material.datepicker.E.e(r2)
            r1.f54684b = r2
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.m
    public final void g(android.graphics.Canvas r22, androidx.recyclerview.widget.RecyclerView r23, androidx.recyclerview.widget.RecyclerView.z r24) {
            r21 = this;
            r0 = r21
            androidx.recyclerview.widget.RecyclerView$f r1 = r23.getAdapter()
            boolean r1 = r1 instanceof com.google.android.material.datepicker.G
            if (r1 == 0) goto Le4
            androidx.recyclerview.widget.RecyclerView$n r1 = r23.getLayoutManager()
            boolean r1 = r1 instanceof androidx.recyclerview.widget.GridLayoutManager
            if (r1 != 0) goto L14
            goto Le4
        L14:
            androidx.recyclerview.widget.RecyclerView$f r1 = r23.getAdapter()
            com.google.android.material.datepicker.G r1 = (com.google.android.material.datepicker.G) r1
            androidx.recyclerview.widget.RecyclerView$n r2 = r23.getLayoutManager()
            androidx.recyclerview.widget.GridLayoutManager r2 = (androidx.recyclerview.widget.GridLayoutManager) r2
            com.google.android.material.datepicker.j r3 = r0.f54685c
            com.google.android.material.datepicker.d<S> r4 = r3.f54670c
            java.util.Collection r4 = r4.P()
            java.util.Iterator r4 = r4.iterator()
        L2c:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto Le4
            java.lang.Object r5 = r4.next()
            w2.b r5 = (p448w2.b) r5
            F r6 = r5.f80194a
            if (r6 == 0) goto L2c
            S r5 = r5.f80195b
            if (r5 != 0) goto L41
            goto L2c
        L41:
            java.lang.Long r6 = (java.lang.Long) r6
            long r6 = r6.longValue()
            java.util.Calendar r8 = r0.f54683a
            r8.setTimeInMillis(r6)
            java.lang.Long r5 = (java.lang.Long) r5
            long r5 = r5.longValue()
            java.util.Calendar r7 = r0.f54684b
            r7.setTimeInMillis(r5)
            r5 = 1
            int r6 = r8.get(r5)
            com.google.android.material.datepicker.j<?> r8 = r1.f54632d
            com.google.android.material.datepicker.a r8 = r8.f54671d
            com.google.android.material.datepicker.v r8 = r8.f54636a
            int r8 = r8.f54734c
            int r6 = r6 - r8
            int r5 = r7.get(r5)
            com.google.android.material.datepicker.j<?> r7 = r1.f54632d
            com.google.android.material.datepicker.a r7 = r7.f54671d
            com.google.android.material.datepicker.v r7 = r7.f54636a
            int r7 = r7.f54734c
            int r5 = r5 - r7
            android.view.View r7 = r2.E(r6)
            android.view.View r8 = r2.E(r5)
            int r9 = r2.f33058i0
            int r6 = r6 / r9
            int r5 = r5 / r9
            r9 = r6
        L7f:
            if (r9 > r5) goto L2c
            int r10 = r2.f33058i0
            int r10 = r10 * r9
            android.view.View r10 = r2.E(r10)
            if (r10 != 0) goto L8b
            goto Le1
        L8b:
            int r11 = r10.getTop()
            com.google.android.material.datepicker.c r12 = r3.f54675h
            com.google.android.material.datepicker.b r12 = r12.f54655d
            android.graphics.Rect r12 = r12.f54646a
            int r12 = r12.top
            int r11 = r11 + r12
            int r10 = r10.getBottom()
            com.google.android.material.datepicker.c r12 = r3.f54675h
            com.google.android.material.datepicker.b r12 = r12.f54655d
            android.graphics.Rect r12 = r12.f54646a
            int r12 = r12.bottom
            int r10 = r10 - r12
            if (r9 != r6) goto Lb5
            if (r7 == 0) goto Lb5
            int r12 = r7.getLeft()
            int r13 = r7.getWidth()
            int r13 = r13 / 2
            int r13 = r13 + r12
            goto Lb6
        Lb5:
            r13 = 0
        Lb6:
            if (r9 != r5) goto Lc6
            if (r8 == 0) goto Lc6
            int r12 = r8.getLeft()
            int r14 = r8.getWidth()
            int r14 = r14 / 2
            int r14 = r14 + r12
            goto Lca
        Lc6:
            int r14 = r23.getWidth()
        Lca:
            float r12 = (float) r13
            float r11 = (float) r11
            float r13 = (float) r14
            float r10 = (float) r10
            com.google.android.material.datepicker.c r14 = r3.f54675h
            android.graphics.Paint r14 = r14.f54659h
            r15 = r22
            r19 = r10
            r17 = r11
            r16 = r12
            r18 = r13
            r20 = r14
            r15.drawRect(r16, r17, r18, r19, r20)
        Le1:
            int r9 = r9 + 1
            goto L7f
        Le4:
            return
    }
}
