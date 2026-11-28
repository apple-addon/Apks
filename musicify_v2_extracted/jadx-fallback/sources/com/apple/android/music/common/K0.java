package com.apple.android.music.common;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class K0 extends androidx.navigation.fragment.NavHostFragment {
    public K0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onHiddenChanged(boolean r3) {
            r2 = this;
            super.onHiddenChanged(r3)
            androidx.fragment.app.G r2 = r2.getChildFragmentManager()
            androidx.fragment.app.o r2 = r2.f30903y
            if (r3 != 0) goto L22
            if (r2 == 0) goto L22
            boolean r0 = r2 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r0 == 0) goto L18
            r0 = r2
            com.apple.android.music.common.BaseActivityFragment r0 = (com.apple.android.music.common.BaseActivityFragment) r0
            r1 = 1
            r0.onFragmentChange(r1)
        L18:
            boolean r0 = r2 instanceof com.apple.android.music.common.J0
            if (r0 == 0) goto L22
            r0 = r2
            com.apple.android.music.common.J0 r0 = (com.apple.android.music.common.J0) r0
            r0.P()
        L22:
            boolean r0 = r2 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r0 == 0) goto L2b
            com.apple.android.music.common.BaseActivityFragment r2 = (com.apple.android.music.common.BaseActivityFragment) r2
            r2.onFragmentHidden(r3)
        L2b:
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void setArguments(android.os.Bundle r2) {
            r1 = this;
            android.content.Context r0 = r1.getContext()
            if (r0 == 0) goto L2d
            androidx.fragment.app.G r0 = r1.getChildFragmentManager()
            if (r0 == 0) goto L2d
            androidx.fragment.app.G r1 = r1.getChildFragmentManager()
            androidx.fragment.app.o r1 = r1.f30903y
            java.util.Objects.toString(r1)
            java.util.Objects.toString(r2)
            if (r1 == 0) goto L2d
            boolean r0 = r1 instanceof com.apple.android.music.common.BaseActivityFragment
            if (r0 == 0) goto L2d
            android.content.Intent r0 = new android.content.Intent
            r0.<init>()
            if (r2 == 0) goto L28
            r0.putExtras(r2)
        L28:
            com.apple.android.music.common.BaseActivityFragment r1 = (com.apple.android.music.common.BaseActivityFragment) r1
            r1.onNewIntent(r0)
        L2d:
            return
    }
}
