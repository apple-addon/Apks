package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41542a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41543b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f41544c;

    public /* synthetic */ d(com.apple.android.music.common.fragment.MusicContentFragment r2, java.util.LinkedHashMap r3) {
            r1 = this;
            r0 = 0
            r1.f41542a = r0
            r1.<init>()
            r1.f41543b = r2
            r1.f41544c = r3
            return
    }

    public /* synthetic */ d(p183ib.d r1, p308oi.a r2, int r3) {
            r0 = this;
            r3 = 1
            r0.f41542a = r3
            r0.<init>()
            r0.f41543b = r1
            r0.f41544c = r2
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            java.lang.Object r0 = r3.f41544c
            java.lang.Object r1 = r3.f41543b
            int r3 = r3.f41542a
            switch(r3) {
                case 0: goto L1f;
                default: goto L9;
            }
        L9:
            z0.n r4 = (p506z0.InterfaceC6988n) r4
            java.lang.Integer r5 = (java.lang.Integer) r5
            r5.getClass()
            r3 = 1
            int r3 = com.apple.android.music.library3.librarypin.o.m(r3)
            ib.d r1 = (p183ib.d) r1
            oi.a r0 = (p308oi.a) r0
            p162hb.l.a(r1, r0, r4, r3)
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
        L1f:
            android.view.MenuItem r4 = (android.view.MenuItem) r4
            com.apple.android.music.common.y r5 = (com.apple.android.music.common.C3569y) r5
            java.lang.String r3 = "menuItem"
            kotlin.jvm.internal.l.g(r4, r3)
            java.lang.String r3 = "navTab"
            kotlin.jvm.internal.l.g(r5, r3)
            com.apple.android.music.common.z r3 = r5.f42696a
            if (r3 == 0) goto L3c
            java.lang.String r2 = r3.o()
            if (r2 == 0) goto L3c
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            r0.put(r2, r5)
        L3c:
            com.apple.android.music.common.fragment.MusicContentFragment r1 = (com.apple.android.music.common.fragment.MusicContentFragment) r1
            java.util.ArrayList r5 = r1.f41447f
            r0 = 0
            if (r3 == 0) goto L48
            java.lang.String r1 = r3.p()
            goto L49
        L48:
            r1 = r0
        L49:
            r5.add(r1)
            android.content.Intent r5 = new android.content.Intent
            if (r3 == 0) goto L55
            java.lang.String r1 = r3.name()
            goto L56
        L55:
            r1 = r0
        L56:
            r5.<init>(r1)
            r4.setIntent(r5)
            if (r3 == 0) goto L67
            int r3 = r3.g()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            goto L68
        L67:
            r3 = r0
        L68:
            if (r3 == 0) goto L72
            int r3 = r3.intValue()
            r4.setIcon(r3)
            goto L75
        L72:
            r4.setIcon(r0)
        L75:
            kotlin.Unit r3 = kotlin.Unit.f62964a
            return r3
    }
}
