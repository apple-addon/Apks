package com.apple.android.music.player;

import android.content.Context;
import android.graphics.Rect;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.apple.android.music.R;
import com.google.android.exoplayer2.util.Log;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {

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
        public static final Parcelable.Creator<a> CREATOR = new C0550a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f46098c;

        /* JADX INFO: renamed from: com.apple.android.music.player.PlayerBottomSheetBehavior$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0550a implements Parcelable.ClassLoaderCreator<a> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new a[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new a(parcel, null);
            }
        }

        public a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f46098c = parcel.readInt();
        }

        @Override // G2.a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f46098c);
        }
    }

    public PlayerBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f46094H0 = 0.0f;
        this.f46095I0 = new int[2];
        this.f46096J0 = false;
        this.f46097K0 = 0;
        K(true);
        M(5);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final float f(View view) {
        return this.f46094H0;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (v9 instanceof FrameLayout) {
            Rect rect = new Rect();
            ((FrameLayout) v9).getHitRect(rect);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY()) && this.f54409n0 == 3) {
                return true;
            }
        }
        return super.l(coordinatorLayout, v9, motionEvent);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public boolean m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        super.m(coordinatorLayout, v9, i10);
        if (this.f54406k0 && this.f54409n0 == 5) {
            View rootView = v9.getRootView();
            int[] iArr = this.f46095I0;
            v9.getLocationOnScreen(iArr);
            int height = rootView.getHeight() - iArr[1];
            if (height > 0) {
                WeakHashMap<View, p468x2.Q> weakHashMap = p468x2.E.f82782a;
                v9.offsetTopAndBottom(height);
                v9.toString();
                new Throwable().fillInStackTrace();
            }
        }
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void p(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int[] iArr, int i12) {
        if (i11 < 0 && ((view.getId() == R.id.queue_main_content || view.getId() == R.id.lyrics_main_content) && !view.canScrollVertically(-1))) {
            if (Math.abs(i11) < (this.f46096J0 ? ViewConfiguration.get(view.getContext()).getScaledTouchSlop() : Log.LOG_LEVEL_OFF) && this.f54409n0 != 1) {
                return;
            }
        }
        super.p(coordinatorLayout, v9, view, i10, i11, iArr, i12);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
        boolean z10 = i10 == 0 && i12 != 0;
        this.f46096J0 = z10;
        if (!z10) {
            this.f46097K0 = 0;
            return;
        }
        int i13 = this.f46097K0;
        if (i13 < 3) {
            this.f46097K0 = i13 + 1;
            this.f46096J0 = false;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void s(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        a aVar = (a) parcelable;
        super.s(coordinatorLayout, v9, aVar.f4542a);
        M(aVar.f46098c);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final Parcelable t(CoordinatorLayout coordinatorLayout, V v9) {
        Parcelable parcelableT = super.t(coordinatorLayout, v9);
        int i10 = this.f54409n0;
        a aVar = new a(parcelableT);
        aVar.f46098c = i10;
        return aVar;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.c
    public final void v(CoordinatorLayout coordinatorLayout, V v9, View view, int i10) {
        super.v(coordinatorLayout, v9, view, i10);
        this.f46097K0 = 0;
    }
}
