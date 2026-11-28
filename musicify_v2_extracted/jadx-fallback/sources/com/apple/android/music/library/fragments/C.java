package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C extends androidx.databinding.h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.library.fragments.LibraryDetailsPageFragment f43748a;

    public C(com.apple.android.music.library.fragments.LibraryDetailsPageFragment r1) {
            r0 = this;
            r0.f43748a = r1
            r0.<init>()
            return
    }

    @Override // androidx.databinding.h.a
    public final void a(int r4, androidx.databinding.h r5) {
            r3 = this;
            r0 = 182(0xb6, float:2.55E-43)
            if (r4 != r0) goto L43
            r5.removeOnPropertyChangedCallback(r3)
            com.apple.android.music.library.fragments.LibraryDetailsPageFragment r3 = r3.f43748a
            q8.s8 r4 = r3.f43820o0
            q8.T0 r4 = r4.f73446g0
            float r4 = r4.f71150d0
            android.util.TypedValue r5 = new android.util.TypedValue
            r5.<init>()
            q8.s8 r0 = r3.f43820o0
            android.view.View r0 = r0.f30564d
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131166711(0x7f0705f7, float:1.7947675E38)
            r2 = 1
            r0.getValue(r1, r5, r2)
            float r5 = r5.getFloat()
            q8.s8 r0 = r3.f43820o0
            android.view.View r0 = r0.f30564d
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131034134(0x7f050016, float:1.7678777E38)
            boolean r0 = r0.getBoolean(r1)
            if (r0 == 0) goto L3b
            r0 = -1082130432(0xffffffffbf800000, float:-1.0)
            float r5 = r5 * r0
        L3b:
            q8.s8 r3 = r3.f43820o0
            androidx.constraintlayout.widget.ConstraintLayout r3 = r3.f73440a0
            float r4 = r4 * r5
            r3.setTranslationX(r4)
        L43:
            return
    }
}
