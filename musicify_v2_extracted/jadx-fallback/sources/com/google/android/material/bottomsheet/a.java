package com.google.android.material.bottomsheet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements p468x2.InterfaceC6773q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.google.android.material.bottomsheet.b f54436a;

    public a(com.google.android.material.bottomsheet.b r1) {
            r0 = this;
            r0.<init>()
            r0.f54436a = r1
            return
    }

    @Override // p468x2.InterfaceC6773q
    public final p468x2.V f(android.view.View r2, p468x2.V r3) {
            r1 = this;
            com.google.android.material.bottomsheet.b r1 = r1.f54436a
            com.google.android.material.bottomsheet.b$b r2 = r1.f54446y
            if (r2 == 0) goto Lb
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r0 = r1.f54440f
            r0.I(r2)
        Lb:
            com.google.android.material.bottomsheet.b$b r2 = new com.google.android.material.bottomsheet.b$b
            android.widget.FrameLayout r0 = r1.f54443j
            r2.<init>(r0, r3)
            r1.f54446y = r2
            android.view.Window r0 = r1.getWindow()
            r2.e(r0)
            com.google.android.material.bottomsheet.BottomSheetBehavior<android.widget.FrameLayout> r2 = r1.f54440f
            com.google.android.material.bottomsheet.b$b r1 = r1.f54446y
            r2.x(r1)
            return r3
    }
}
