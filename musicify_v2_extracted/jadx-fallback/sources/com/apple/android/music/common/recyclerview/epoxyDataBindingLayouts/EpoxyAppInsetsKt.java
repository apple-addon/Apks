package com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class EpoxyAppInsetsKt {
    public static final androidx.lifecycle.MediatorLiveData a(com.apple.android.music.common.MainActivity r5, androidx.lifecycle.C r6, boolean r7, boolean r8) {
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.f r0 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.f
            r0.<init>(r5)
            androidx.lifecycle.d0 r1 = new androidx.lifecycle.d0
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.common.MainActivityViewModel> r3 = com.apple.android.music.common.MainActivityViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.g r3 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.g
            r3.<init>(r5)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.h r4 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.h
            r4.<init>(r5)
            r1.<init>(r2, r3, r0, r4)
            androidx.lifecycle.MediatorLiveData r5 = new androidx.lifecycle.MediatorLiveData
            r5.<init>()
            java.lang.Object r0 = r1.getValue()
            com.apple.android.music.common.MainActivityViewModel r0 = (com.apple.android.music.common.MainActivityViewModel) r0
            androidx.lifecycle.MutableLiveData r0 = r0.getLiveNavBarHeight()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.c r2 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.c
            r2.<init>(r5, r7, r8, r1)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r5.addSource(r0, r3)
            if (r7 == 0) goto L52
            java.lang.Object r7 = r1.getValue()
            com.apple.android.music.common.MainActivityViewModel r7 = (com.apple.android.music.common.MainActivityViewModel) r7
            androidx.lifecycle.MutableLiveData r7 = r7.getLiveNavTabsHeight()
            Y9.g r0 = new Y9.g
            r2 = 3
            r0.<init>(r5, r2, r1)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0 r2 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0
            r2.<init>(r0)
            r5.addSource(r7, r2)
        L52:
            if (r8 == 0) goto L6c
            java.lang.Object r7 = r1.getValue()
            com.apple.android.music.common.MainActivityViewModel r7 = (com.apple.android.music.common.MainActivityViewModel) r7
            androidx.lifecycle.MutableLiveData r7 = r7.getLiveMiniPlayerHeight()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.d r8 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.d
            r0 = 0
            r8.<init>(r5, r0, r1)
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0 r0 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.EpoxyAppInsetsKt$sam$androidx_lifecycle_Observer$0
            r0.<init>(r8)
            r5.addSource(r7, r0)
        L6c:
            androidx.lifecycle.u r6 = r6.getLifecycle()
            com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.i r7 = new com.apple.android.music.common.recyclerview.epoxyDataBindingLayouts.i
            r7.<init>(r5, r1)
            r6.a(r7)
            return r5
    }
}
