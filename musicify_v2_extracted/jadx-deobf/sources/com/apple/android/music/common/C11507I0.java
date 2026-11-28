package com.apple.android.music.common;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: com.apple.android.music.common.I0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C11507I0 extends RecyclerView.AbstractC9418s implements RecyclerView.InterfaceC9415p {

    /* JADX INFO: renamed from: l */
    public static Rect f41660l;

    /* JADX INFO: renamed from: a */
    public final View f41661a;

    /* JADX INFO: renamed from: b */
    public final int f41662b;

    /* JADX INFO: renamed from: c */
    public final int f41663c;

    /* JADX INFO: renamed from: d */
    public final b f41664d;

    /* JADX INFO: renamed from: e */
    public final int[] f41665e;

    /* JADX INFO: renamed from: f */
    public final Rect f41666f;

    /* JADX INFO: renamed from: g */
    public View f41667g;

    /* JADX INFO: renamed from: h */
    public View f41668h;

    /* JADX INFO: renamed from: i */
    public boolean f41669i;

    /* JADX INFO: renamed from: j */
    public float f41670j = 0.0f;

    /* JADX INFO: renamed from: k */
    public final a f41671k;

    /* JADX INFO: renamed from: com.apple.android.music.common.I0$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            C11507I0.this.m15784f();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.common.I0$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void onTitleViewScrolled(int i10, float f10);
    }

    public C11507I0(View view, int i10, int i11, b bVar) {
        a aVar = new a();
        this.f41671k = aVar;
        this.f41661a = view;
        if (f41660l == null && view != null) {
            f41660l = new Rect();
            view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
        }
        this.f41662b = i10;
        this.f41663c = i11;
        this.f41664d = bVar;
        this.f41665e = new int[2];
        this.f41666f = new Rect();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
    /* JADX INFO: renamed from: b */
    public final void mo506b(View view) {
        if (view == this.f41668h) {
            this.f41667g = null;
            this.f41668h = null;
            this.f41669i = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9418s
    /* JADX INFO: renamed from: c */
    public final void mo13323c(RecyclerView recyclerView, int i10, int i11) {
        if (this.f41667g != null) {
            m15783e(i10, i11);
        } else if (this.f41669i) {
            m15783e(i10, i11);
            this.f41669i = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.InterfaceC9415p
    /* JADX INFO: renamed from: d */
    public final void mo507d(View view) {
        if (view.getId() == this.f41662b) {
            this.f41669i = false;
            View viewFindViewById = view.findViewById(this.f41663c);
            this.f41667g = viewFindViewById;
            if (viewFindViewById != null) {
                this.f41668h = view;
                m15784f();
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m15783e(int i10, int i11) {
        View view = this.f41667g;
        int[] iArr = this.f41665e;
        if (view != null) {
            view.getLocationOnScreen(iArr);
        } else {
            iArr[0] = iArr[0] - i10;
            iArr[1] = iArr[1] - i11;
        }
        View view2 = this.f41667g;
        int height = view2 != null ? view2.getHeight() : 0;
        float f10 = iArr[1];
        View view3 = this.f41667g;
        float f11 = 0.0f;
        int translationY = (int) (f10 - (view3 != null ? view3.getTranslationY() : 0.0f));
        int i12 = translationY + height;
        View view4 = this.f41667g;
        if (view4 != null) {
            view4.getContext();
        } else {
            View view5 = this.f41661a;
            if (view5 != null) {
                view5.getContext();
            } else {
                View view6 = this.f41668h;
                if (view6 != null) {
                    view6.getContext();
                }
            }
        }
        int i13 = f41660l.bottom;
        if (translationY < i13) {
            int i14 = i12 - i13;
            f11 = i14 <= 0 ? 1.0f : (height - i14) / height;
        }
        this.f41670j = f11;
        this.f41664d.onTitleViewScrolled(this.f41663c, f11);
    }

    /* JADX INFO: renamed from: f */
    public final void m15784f() {
        View view = this.f41661a;
        if (view != null) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            if (rect.equals(f41660l)) {
                return;
            }
            f41660l.set(rect);
            if (this.f41669i || this.f41667g == null) {
                return;
            }
            m15783e(0, 0);
        }
    }
}
