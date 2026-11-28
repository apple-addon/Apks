package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3271c0 {
    public static final void a(androidx.fragment.app.ComponentCallbacksC2867o r6, int r7, p308oi.a<kotlin.Unit> r8) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            if (r7 > 0) goto Lb
            r8.invoke()
            return
        Lb:
            androidx.fragment.app.t r0 = r6.getActivity()
            boolean r1 = r0 instanceof com.apple.android.music.common.activity.BaseActivity
            r2 = 0
            if (r1 == 0) goto L17
            com.apple.android.music.common.activity.BaseActivity r0 = (com.apple.android.music.common.activity.BaseActivity) r0
            goto L18
        L17:
            r0 = r2
        L18:
            if (r0 != 0) goto L1b
            return
        L1b:
            java.util.ArrayList r1 = new java.util.ArrayList
            r3 = 2
            r1.<init>(r3)
            com.apple.android.music.commerce.fragments.b$d r3 = new com.apple.android.music.commerce.fragments.b$d
            r4 = 2132017813(0x7f140295, float:1.9673915E38)
            java.lang.String r4 = r6.getString(r4)
            r3.<init>(r4, r2)
            r1.add(r3)
            com.apple.android.music.commerce.fragments.b$d r2 = new com.apple.android.music.commerce.fragments.b$d
            r3 = 2132019326(0x7f14087e, float:1.9676984E38)
            java.lang.String r3 = r6.getString(r3)
            com.apple.android.music.collection.mediaapi.fragment.b0 r4 = new com.apple.android.music.collection.mediaapi.fragment.b0
            r5 = 0
            r4.<init>(r8, r5)
            r2.<init>(r3, r4)
            r8 = 2131099839(0x7f0600bf, float:1.7812043E38)
            int r8 = r0.getColor(r8)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r2.f40231c = r8
            com.apple.android.music.commerce.fragments.b$c r8 = I6.P.d(r1, r2)
            android.content.res.Resources r2 = r6.getResources()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            r4 = 2131886117(0x7f120025, float:1.9406804E38)
            java.lang.String r7 = r2.getQuantityString(r4, r7, r3)
            r8.f40223a = r7
            r7 = 2132019327(0x7f14087f, float:1.9676986E38)
            java.lang.String r6 = r6.getString(r7)
            r8.f40224b = r6
            r8.f40225c = r1
            r6 = 1
            r8.f40226d = r6
            com.apple.android.music.commerce.fragments.b$e r6 = com.apple.android.music.commerce.fragments.C3368b.e.HORIZONTAL
            if (r6 == 0) goto L7c
            r8.f40228f = r6
        L7c:
            r0.l0(r8)
            return
    }
}
