package com.apple.android.music.player;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerBottomSheetBehavior<V extends android.view.View> extends com.google.android.material.bottomsheet.BottomSheetBehavior<V> {

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public float f46094H0;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public final int[] f46095I0;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public boolean f46096J0;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public int f46097K0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends G2.a {
        public static final android.os.Parcelable.Creator<com.apple.android.music.player.PlayerBottomSheetBehavior.a> CREATOR = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f46098c;

        /* JADX INFO: renamed from: com.apple.android.music.player.PlayerBottomSheetBehavior$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0550a implements android.os.Parcelable.ClassLoaderCreator<com.apple.android.music.player.PlayerBottomSheetBehavior.a> {
            @Override // android.os.Parcelable.Creator
            public final java.lang.Object createFromParcel(android.os.Parcel r2) {
                    r1 = this;
                    com.apple.android.music.player.PlayerBottomSheetBehavior$a r1 = new com.apple.android.music.player.PlayerBottomSheetBehavior$a
                    r0 = 0
                    r1.<init>(r2, r0)
                    return r1
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final com.apple.android.music.player.PlayerBottomSheetBehavior.a createFromParcel(android.os.Parcel r1, java.lang.ClassLoader r2) {
                    r0 = this;
                    com.apple.android.music.player.PlayerBottomSheetBehavior$a r0 = new com.apple.android.music.player.PlayerBottomSheetBehavior$a
                    r0.<init>(r1, r2)
                    return r0
            }

            @Override // android.os.Parcelable.Creator
            public final java.lang.Object[] newArray(int r1) {
                    r0 = this;
                    com.apple.android.music.player.PlayerBottomSheetBehavior$a[] r0 = new com.apple.android.music.player.PlayerBottomSheetBehavior.a[r1]
                    return r0
            }
        }

        static {
                com.apple.android.music.player.PlayerBottomSheetBehavior$a$a r0 = new com.apple.android.music.player.PlayerBottomSheetBehavior$a$a
                r0.<init>()
                com.apple.android.music.player.PlayerBottomSheetBehavior.a.CREATOR = r0
                return
        }

        public a(android.os.Parcel r1, java.lang.ClassLoader r2) {
                r0 = this;
                r0.<init>(r1, r2)
                int r1 = r1.readInt()
                r0.f46098c = r1
                return
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(android.os.Parcel r1, int r2) {
                r0 = this;
                super.writeToParcel(r1, r2)
                int r0 = r0.f46098c
                r1.writeInt(r0)
                return
        }
    }

    public PlayerBottomSheetBehavior(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            r1 = 0
            r0.f46094H0 = r1
            r1 = 2
            int[] r1 = new int[r1]
            r0.f46095I0 = r1
            r1 = 0
            r0.f46096J0 = r1
            r0.f46097K0 = r1
            r1 = 1
            r0.K(r1)
            r1 = 5
            r0.M(r1)
            return
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final float f(android.view.View r1) {
            r0 = this;
            float r0 = r0.f46094H0
            return r0
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(androidx.coordinatorlayout.widget.CoordinatorLayout r4, V r5, android.view.MotionEvent r6) {
            r3 = this;
            boolean r0 = r5 instanceof android.widget.FrameLayout
            if (r0 == 0) goto L26
            r0 = r5
            android.widget.FrameLayout r0 = (android.widget.FrameLayout) r0
            android.graphics.Rect r1 = new android.graphics.Rect
            r1.<init>()
            r0.getHitRect(r1)
            float r0 = r6.getX()
            int r0 = (int) r0
            float r2 = r6.getY()
            int r2 = (int) r2
            boolean r0 = r1.contains(r0, r2)
            if (r0 != 0) goto L26
            int r0 = r3.f54409n0
            r1 = 3
            if (r0 != r1) goto L26
            r3 = 1
            return r3
        L26:
            boolean r3 = super.l(r4, r5, r6)
            return r3
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3, int r4) {
            r1 = this;
            super.m(r2, r3, r4)
            boolean r2 = r1.f54406k0
            r4 = 1
            if (r2 == 0) goto L2f
            int r2 = r1.f54409n0
            r0 = 5
            if (r2 != r0) goto L2f
            android.view.View r2 = r3.getRootView()
            int[] r1 = r1.f46095I0
            r3.getLocationOnScreen(r1)
            int r2 = r2.getHeight()
            r1 = r1[r4]
            int r2 = r2 - r1
            if (r2 <= 0) goto L2f
            java.util.WeakHashMap<android.view.View, x2.Q> r1 = p468x2.E.f82782a
            r3.offsetTopAndBottom(r2)
            r3.toString()
            java.lang.Throwable r1 = new java.lang.Throwable
            r1.<init>()
            r1.fillInStackTrace()
        L2f:
            return r4
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void p(androidx.coordinatorlayout.widget.CoordinatorLayout r3, V r4, android.view.View r5, int r6, int r7, int[] r8, int r9) {
            r2 = this;
            if (r7 >= 0) goto L3b
            int r0 = r5.getId()
            r1 = 2131364121(0x7f0a0919, float:1.834807E38)
            if (r0 == r1) goto L14
            int r0 = r5.getId()
            r1 = 2131363638(0x7f0a0736, float:1.834709E38)
            if (r0 != r1) goto L3b
        L14:
            r0 = -1
            boolean r0 = r5.canScrollVertically(r0)
            if (r0 != 0) goto L3b
            boolean r0 = r2.f46096J0
            if (r0 == 0) goto L2c
            android.content.Context r0 = r5.getContext()
            android.view.ViewConfiguration r0 = android.view.ViewConfiguration.get(r0)
            int r0 = r0.getScaledTouchSlop()
            goto L2f
        L2c:
            r0 = 2147483647(0x7fffffff, float:NaN)
        L2f:
            int r1 = java.lang.Math.abs(r7)
            if (r1 >= r0) goto L3b
            int r0 = r2.f54409n0
            r1 = 1
            if (r0 == r1) goto L3b
            return
        L3b:
            super.p(r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void q(androidx.coordinatorlayout.widget.CoordinatorLayout r1, android.view.View r2, int r3, int r4, int r5, int[] r6) {
            r0 = this;
            r1 = 1
            r2 = 0
            if (r3 != 0) goto L8
            if (r5 == 0) goto L8
            r3 = r1
            goto L9
        L8:
            r3 = r2
        L9:
            r0.f46096J0 = r3
            if (r3 == 0) goto L18
            int r3 = r0.f46097K0
            r4 = 3
            if (r3 >= r4) goto L17
            int r3 = r3 + r1
            r0.f46097K0 = r3
            r0.f46096J0 = r2
        L17:
            return
        L18:
            r0.f46097K0 = r2
            return
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void s(androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3, android.os.Parcelable r4) {
            r1 = this;
            com.apple.android.music.player.PlayerBottomSheetBehavior$a r4 = (com.apple.android.music.player.PlayerBottomSheetBehavior.a) r4
            android.os.Parcelable r0 = r4.f4542a
            super.s(r2, r3, r0)
            int r2 = r4.f46098c
            r1.M(r2)
            return
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final android.os.Parcelable t(androidx.coordinatorlayout.widget.CoordinatorLayout r2, V r3) {
            r1 = this;
            com.apple.android.music.player.PlayerBottomSheetBehavior$a r0 = new com.apple.android.music.player.PlayerBottomSheetBehavior$a
            android.os.Parcelable r2 = super.t(r2, r3)
            int r1 = r1.f54409n0
            r0.<init>(r2)
            r0.f46098c = r1
            return r0
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void v(androidx.coordinatorlayout.widget.CoordinatorLayout r1, V r2, android.view.View r3, int r4) {
            r0 = this;
            super.v(r1, r2, r3, r4)
            r1 = 0
            r0.f46097K0 = r1
            return
    }
}
