package com.apple.android.music.common.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements com.google.android.material.navigation.NavigationView.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.fragment.MusicContentFragment f41562a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O4.H f41563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ F7.p f41564c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.common.MainActivity f41565d;

    public /* synthetic */ k(com.apple.android.music.common.fragment.MusicContentFragment r1, O4.H r2, F7.p r3, com.apple.android.music.common.MainActivity r4) {
            r0 = this;
            r0.<init>()
            r0.f41562a = r1
            r0.f41563b = r2
            r0.f41564c = r3
            r0.f41565d = r4
            return
    }

    public final void a(android.view.MenuItem r5) {
            r4 = this;
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r5, r0)
            android.content.Intent r0 = r5.getIntent()
            r1 = 0
            if (r0 == 0) goto L11
            java.lang.String r0 = r0.getAction()
            goto L12
        L11:
            r0 = r1
        L12:
            com.apple.android.music.common.fragment.MusicContentFragment r2 = r4.f41562a
            androidx.fragment.app.G r3 = r2.getChildFragmentManager()
            androidx.fragment.app.o r3 = r3.f30903y
            if (r3 == 0) goto L21
            java.lang.String r3 = r3.getTag()
            goto L22
        L21:
            r3 = r1
        L22:
            boolean r0 = kotlin.jvm.internal.l.c(r3, r0)
            if (r0 != 0) goto L46
            androidx.fragment.app.G r0 = r2.getChildFragmentManager()
            java.lang.String r3 = "getChildFragmentManager(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            O4.H r3 = r4.f41563b
            androidx.fragment.app.a r5 = r2.l1(r5, r3, r0)
            r5.c(r1)
            r0 = 0
            r5.h(r0)
            androidx.fragment.app.G r5 = r2.getChildFragmentManager()
            r5.B()
            goto L4b
        L46:
            F7.p r5 = r4.f41564c
            r5.invoke()
        L4b:
            com.apple.android.music.common.MainActivity r4 = r4.f41565d
            if (r4 == 0) goto L59
            com.google.android.material.navigation.NavigationView r5 = r4.g1()
            if (r5 == 0) goto L59
            android.view.ViewParent r1 = r5.getParent()
        L59:
            boolean r5 = r1 instanceof H2.c
            if (r5 == 0) goto L63
            H2.c r1 = (H2.c) r1
            r1.close()
            goto L75
        L63:
            if (r4 == 0) goto L75
            com.google.android.material.navigation.NavigationView r4 = r4.g1()
            if (r4 == 0) goto L75
            com.google.android.material.bottomsheet.BottomSheetBehavior r4 = S4.b.a(r4)
            if (r4 == 0) goto L75
            r5 = 5
            r4.M(r5)
        L75:
            return
    }
}
