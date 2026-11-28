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
import p132G2.AbstractC1485a;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class PlayerBottomSheetBehavior<V extends View> extends BottomSheetBehavior<V> {

    /* JADX INFO: renamed from: H0 */
    public float f47362H0;

    /* JADX INFO: renamed from: I0 */
    public final int[] f47363I0;

    /* JADX INFO: renamed from: J0 */
    public boolean f47364J0;

    /* JADX INFO: renamed from: K0 */
    public int f47365K0;

    /* JADX INFO: renamed from: com.apple.android.music.player.PlayerBottomSheetBehavior$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class C13618a extends AbstractC1485a {
        public static final Parcelable.Creator<C13618a> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        public int f47366c;

        /* JADX INFO: renamed from: com.apple.android.music.player.PlayerBottomSheetBehavior$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.ClassLoaderCreator<C13618a> {
            @Override // android.os.Parcelable.ClassLoaderCreator
            public final C13618a createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C13618a(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i10) {
                return new C13618a[i10];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel parcel) {
                return new C13618a(parcel, null);
            }
        }

        public C13618a(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f47366c = parcel.readInt();
        }

        @Override // p132G2.AbstractC1485a, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f47366c);
        }
    }

    public PlayerBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f47362H0 = 0.0f;
        this.f47363I0 = new int[2];
        this.f47364J0 = false;
        this.f47365K0 = 0;
        m22237K(true);
        m22239M(5);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: f */
    public final float mo11613f(View view) {
        return this.f47362H0;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: l */
    public boolean mo10434l(CoordinatorLayout coordinatorLayout, V v9, MotionEvent motionEvent) {
        if (v9 instanceof FrameLayout) {
            Rect rect = new Rect();
            ((FrameLayout) v9).getHitRect(rect);
            if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY()) && this.f55859n0 == 3) {
                return true;
            }
        }
        return super.mo10434l(coordinatorLayout, v9, motionEvent);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: m */
    public boolean mo10441m(CoordinatorLayout coordinatorLayout, V v9, int i10) {
        super.mo10441m(coordinatorLayout, v9, i10);
        if (this.f55855k0 && this.f55859n0 == 5) {
            View rootView = v9.getRootView();
            int[] iArr = this.f47363I0;
            v9.getLocationOnScreen(iArr);
            int height = rootView.getHeight() - iArr[1];
            if (height > 0) {
                WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
                v9.offsetTopAndBottom(height);
                v9.toString();
                new Throwable().fillInStackTrace();
            }
        }
        return true;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: p */
    public final void mo11620p(CoordinatorLayout coordinatorLayout, V v9, View view, int i10, int i11, int[] iArr, int i12) {
        if (i11 < 0 && ((view.getId() == R.id.queue_main_content || view.getId() == R.id.lyrics_main_content) && !view.canScrollVertically(-1))) {
            if (Math.abs(i11) < (this.f47364J0 ? ViewConfiguration.get(view.getContext()).getScaledTouchSlop() : Log.LOG_LEVEL_OFF) && this.f55859n0 != 1) {
                return;
            }
        }
        super.mo11620p(coordinatorLayout, v9, view, i10, i11, iArr, i12);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: q */
    public final void mo11621q(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int[] iArr) {
        boolean z10 = i10 == 0 && i12 != 0;
        this.f47364J0 = z10;
        if (!z10) {
            this.f47365K0 = 0;
            return;
        }
        int i13 = this.f47365K0;
        if (i13 < 3) {
            this.f47365K0 = i13 + 1;
            this.f47364J0 = false;
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: s */
    public final void mo11623s(CoordinatorLayout coordinatorLayout, V v9, Parcelable parcelable) {
        C13618a c13618a = (C13618a) parcelable;
        super.mo11623s(coordinatorLayout, v9, c13618a.f4562a);
        m22239M(c13618a.f47366c);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: t */
    public final Parcelable mo11624t(CoordinatorLayout coordinatorLayout, V v9) {
        Parcelable parcelableMo11624t = super.mo11624t(coordinatorLayout, v9);
        int i10 = this.f55859n0;
        C13618a c13618a = new C13618a(parcelableMo11624t);
        c13618a.f47366c = i10;
        return c13618a;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.AbstractC8844c
    /* JADX INFO: renamed from: v */
    public final void mo11626v(CoordinatorLayout coordinatorLayout, V v9, View view, int i10) {
        super.mo11626v(coordinatorLayout, v9, view, i10);
        this.f47365K0 = 0;
    }
}
