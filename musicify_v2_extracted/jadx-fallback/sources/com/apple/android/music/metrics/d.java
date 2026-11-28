package com.apple.android.music.metrics;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends N8.d {
    @Override // N8.d
    public final java.util.ArrayList c() {
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = r10.f13254c
            F.a r2 = r10.f13252a
            if (r1 == 0) goto L27
            java.util.Iterator r10 = r1.iterator()
        Lf:
            boolean r1 = r10.hasNext()
            if (r1 == 0) goto L186
            java.lang.Object r1 = r10.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r1 = r2.get(r1)
            N8.c r1 = (N8.c) r1
            if (r1 == 0) goto Lf
            r0.add(r1)
            goto Lf
        L27:
            java.util.ArrayList r1 = r10.f13253b
            java.util.Iterator r1 = r1.iterator()
        L2d:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L186
            java.lang.Object r3 = r1.next()
            androidx.recyclerview.widget.RecyclerView r3 = (androidx.recyclerview.widget.RecyclerView) r3
            androidx.recyclerview.widget.RecyclerView$n r4 = r3.getLayoutManager()
            boolean r5 = r4 instanceof com.apple.android.music.common.SnappyGridLayoutManager
            r6 = -1
            if (r5 == 0) goto L57
            com.apple.android.music.common.SnappyGridLayoutManager r4 = (com.apple.android.music.common.SnappyGridLayoutManager) r4
            int r5 = r4.f40655Q
            if (r5 != 0) goto L4a
            r4 = 0
            goto L68
        L4a:
            int r7 = r5 + 1
            int r4 = r4.T()
            int r4 = r4 + (-1)
            int r4 = java.lang.Math.min(r7, r4)
            goto L68
        L57:
            boolean r5 = r4 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r5 == 0) goto L66
            androidx.recyclerview.widget.LinearLayoutManager r4 = (androidx.recyclerview.widget.LinearLayoutManager) r4
            int r5 = r4.e1()
            int r4 = r4.f1()
            goto L68
        L66:
            r4 = r6
            r5 = r4
        L68:
            if (r5 == r6) goto L2d
            if (r4 == r6) goto L2d
        L6c:
            if (r5 > r4) goto L2d
            androidx.recyclerview.widget.RecyclerView$D r6 = r3.J(r5)
            boolean r7 = r6 instanceof Z6.d.b
            if (r7 == 0) goto L97
            r7 = r6
            Z6.d$b r7 = (Z6.d.b) r7
            java.util.ArrayList r7 = r7.f28220v
            java.util.Iterator r7 = r7.iterator()
        L7f:
            boolean r8 = r7.hasNext()
            if (r8 == 0) goto L97
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            java.lang.Object r8 = r2.get(r8)
            N8.c r8 = (N8.c) r8
            if (r8 == 0) goto L7f
            r0.add(r8)
            goto L7f
        L97:
            boolean r7 = r6 instanceof com.airbnb.epoxy.J
            if (r7 == 0) goto L182
            com.airbnb.epoxy.J r6 = (com.airbnb.epoxy.J) r6
            r6.s()
            com.airbnb.epoxy.w r7 = r6.f37401u
            boolean r7 = r7 instanceof Fa.l
            r8 = 0
            if (r7 == 0) goto Lb1
            r6.s()
            com.airbnb.epoxy.w r7 = r6.f37401u
            Fa.l r7 = (Fa.l) r7
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.f4190x
            goto Lb2
        Lb1:
            r7 = r8
        Lb2:
            r6.s()
            com.airbnb.epoxy.w r9 = r6.f37401u
            boolean r9 = r9 instanceof Fa.g
            if (r9 == 0) goto Lc4
            r6.s()
            com.airbnb.epoxy.w r7 = r6.f37401u
            Fa.g r7 = (Fa.g) r7
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.f4171x
        Lc4:
            r6.s()
            com.airbnb.epoxy.w r9 = r6.f37401u
            boolean r9 = r9 instanceof Fa.n
            if (r9 == 0) goto Ld6
            r6.s()
            com.airbnb.epoxy.w r7 = r6.f37401u
            Fa.n r7 = (Fa.n) r7
            com.apple.android.music.mediaapi.models.MediaEntity r7 = r7.f4200x
        Ld6:
            r6.s()
            com.airbnb.epoxy.w r9 = r6.f37401u
            boolean r9 = r9 instanceof Fa.e
            if (r9 == 0) goto Le8
            r6.s()
            com.airbnb.epoxy.w r7 = r6.f37401u
            Fa.e r7 = (Fa.e) r7
            com.apple.android.music.mediaapi.models.Search2Hint r7 = r7.f4160k
        Le8:
            r6.s()
            com.airbnb.epoxy.w r9 = r6.f37401u
            boolean r9 = r9 instanceof com.apple.android.music.Y0
            if (r9 == 0) goto L125
            r6.s()
            com.airbnb.epoxy.w r6 = r6.f37401u
            com.apple.android.music.Y0 r6 = (com.apple.android.music.Y0) r6
            if (r6 != 0) goto Lfb
            goto L11f
        Lfb:
            java.util.ArrayList r6 = r6.f38261y
            if (r6 != 0) goto L100
            goto L11f
        L100:
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r6 = r6.iterator()
        L109:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L11f
            java.lang.Object r7 = r6.next()
            java.lang.String r7 = (java.lang.String) r7
            N8.c r7 = r10.e(r7)
            if (r7 == 0) goto L109
            r8.add(r7)
            goto L109
        L11f:
            if (r8 == 0) goto L182
            r0.addAll(r8)
            goto L182
        L125:
            if (r7 == 0) goto L137
            boolean r6 = r7 instanceof com.apple.android.music.mediaapi.models.Search2Hint
            if (r6 == 0) goto L132
            com.apple.android.music.mediaapi.models.Search2Hint r7 = (com.apple.android.music.mediaapi.models.Search2Hint) r7
            java.lang.String r8 = r7.getDisplayTerm()
            goto L16d
        L132:
            java.lang.String r8 = r7.getId()
            goto L16d
        L137:
            r6.s()
            com.airbnb.epoxy.u r7 = r6.w
            boolean r7 = r7 instanceof com.airbnb.epoxy.AbstractC3235l.a
            if (r7 == 0) goto L15b
            r6.s()
            com.airbnb.epoxy.u r6 = r6.w
            com.airbnb.epoxy.l$a r6 = (com.airbnb.epoxy.AbstractC3235l.a) r6
            androidx.databinding.ViewDataBinding r6 = r6.f37500a
            if (r6 == 0) goto L16d
            r7 = 2131363690(0x7f0a076a, float:1.8347196E38)
            android.view.View r6 = r6.f30564d
            java.lang.Object r6 = r6.getTag(r7)
            if (r6 == 0) goto L16d
            java.lang.String r8 = r6.toString()
            goto L16d
        L15b:
            r6.s()
            com.airbnb.epoxy.w r7 = r6.f37401u
            boolean r7 = r7 instanceof p054c8.a
            if (r7 == 0) goto L16d
            r6.s()
            com.airbnb.epoxy.w r6 = r6.f37401u
            c8.a r6 = (p054c8.a) r6
            java.lang.String r8 = r6.f36608H
        L16d:
            if (r8 == 0) goto L182
            java.lang.Object r6 = r2.get(r8)
            N8.c r6 = (N8.c) r6
            if (r6 == 0) goto L182
            boolean r7 = r6.f13231u
            if (r7 == 0) goto L17f
            java.lang.String r7 = "libraryItem"
            r6.f13212a = r7
        L17f:
            r0.add(r6)
        L182:
            int r5 = r5 + 1
            goto L6c
        L186:
            return r0
    }
}
