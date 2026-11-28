package com.google.android.material.datepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class s implements p468x2.InterfaceC6773q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f54725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ android.view.View f54726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f54727c;

    public s(android.view.View r1, int r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f54725a = r2
            r0.f54726b = r1
            r0.f54727c = r3
            return
    }

    @Override // p468x2.InterfaceC6773q
    public final p468x2.V f(android.view.View r4, p468x2.V r5) {
            r3 = this;
            x2.V$k r4 = r5.f82818a
            r0 = 519(0x207, float:7.27E-43)
            n2.b r4 = r4.g(r0)
            int r4 = r4.f65671b
            android.view.View r0 = r3.f54726b
            int r1 = r3.f54725a
            if (r1 < 0) goto L1e
            android.view.ViewGroup$LayoutParams r2 = r0.getLayoutParams()
            int r1 = r1 + r4
            r2.height = r1
            android.view.ViewGroup$LayoutParams r1 = r0.getLayoutParams()
            r0.setLayoutParams(r1)
        L1e:
            int r1 = r0.getPaddingLeft()
            int r3 = r3.f54727c
            int r3 = r3 + r4
            int r4 = r0.getPaddingRight()
            int r2 = r0.getPaddingBottom()
            r0.setPadding(r1, r3, r4, r2)
            return r5
    }
}
