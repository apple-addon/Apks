package com.airbnb.epoxy;

import com.airbnb.epoxy.AbstractC3245w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p0<T extends com.airbnb.epoxy.AbstractC3245w<?>, V> implements android.widget.CompoundButton.OnCheckedChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.airbnb.epoxy.d0<T, V> f37515a;

    public p0(com.airbnb.epoxy.d0<T, V> r1) {
            r0 = this;
            r0.<init>()
            r0.f37515a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.airbnb.epoxy.p0
            if (r0 != 0) goto La
            r1 = 0
            return r1
        La:
            com.airbnb.epoxy.p0 r2 = (com.airbnb.epoxy.p0) r2
            com.airbnb.epoxy.d0<T extends com.airbnb.epoxy.w<?>, V> r1 = r1.f37515a
            com.airbnb.epoxy.d0<T extends com.airbnb.epoxy.w<?>, V> r2 = r2.f37515a
            boolean r1 = r1.equals(r2)
            return r1
    }

    public final int hashCode() {
            r0 = this;
            com.airbnb.epoxy.d0<T extends com.airbnb.epoxy.w<?>, V> r0 = r0.f37515a
            int r0 = r0.hashCode()
            return r0
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(android.widget.CompoundButton r9, boolean r10) {
            r8 = this;
            androidx.recyclerview.widget.RecyclerView r0 = com.airbnb.epoxy.U.a(r9)
            r1 = 0
            if (r0 != 0) goto L8
            goto L1f
        L8:
            android.view.View r2 = r0.F(r9)
            if (r2 != 0) goto L10
            r0 = r1
            goto L14
        L10:
            androidx.recyclerview.widget.RecyclerView$D r0 = r0.N(r2)
        L14:
            if (r0 != 0) goto L17
            goto L1f
        L17:
            boolean r2 = r0 instanceof com.airbnb.epoxy.J
            if (r2 != 0) goto L1c
            goto L1f
        L1c:
            r1 = r0
            com.airbnb.epoxy.J r1 = (com.airbnb.epoxy.J) r1
        L1f:
            if (r1 != 0) goto L22
            goto L39
        L22:
            int r7 = r1.c()
            r0 = -1
            if (r7 == r0) goto L39
            r1.s()
            com.airbnb.epoxy.w r3 = r1.f37401u
            java.lang.Object r4 = r1.u()
            com.airbnb.epoxy.d0<T extends com.airbnb.epoxy.w<?>, V> r2 = r8.f37515a
            r5 = r9
            r6 = r10
            r2.d(r3, r4, r5, r6, r7)
        L39:
            return
    }
}
