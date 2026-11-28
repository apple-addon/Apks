package com.apple.android.music.common;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class I0 extends RecyclerView.s implements RecyclerView.p {
    public static Rect l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f40475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f40476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f40478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f40479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Rect f40480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public View f40481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f40482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f40483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f40484j = 0.0f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a f40485k;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements ViewTreeObserver.OnGlobalLayoutListener {
        public a() {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            I0.this.f();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void onTitleViewScrolled(int i10, float f10);
    }

    public I0(View view, int i10, int i11, b bVar) {
        a aVar = new a();
        this.f40485k = aVar;
        this.f40475a = view;
        if (l == null && view != null) {
            l = new Rect();
            view.getViewTreeObserver().addOnGlobalLayoutListener(aVar);
        }
        this.f40476b = i10;
        this.f40477c = i11;
        this.f40478d = bVar;
        this.f40479e = new int[2];
        this.f40480f = new Rect();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void b(View view) {
        if (view == this.f40482h) {
            this.f40481g = null;
            this.f40482h = null;
            this.f40483i = true;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void c(RecyclerView recyclerView, int i10, int i11) {
        if (this.f40481g != null) {
            e(i10, i11);
        } else if (this.f40483i) {
            e(i10, i11);
            this.f40483i = false;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.p
    public final void d(View view) {
        if (view.getId() == this.f40476b) {
            this.f40483i = false;
            View viewFindViewById = view.findViewById(this.f40477c);
            this.f40481g = viewFindViewById;
            if (viewFindViewById != null) {
                this.f40482h = view;
                f();
            }
        }
    }

    public final void e(int i10, int i11) {
        View view = this.f40481g;
        int[] iArr = this.f40479e;
        if (view != null) {
            view.getLocationOnScreen(iArr);
        } else {
            iArr[0] = iArr[0] - i10;
            iArr[1] = iArr[1] - i11;
        }
        View view2 = this.f40481g;
        int height = view2 != null ? view2.getHeight() : 0;
        float f10 = iArr[1];
        View view3 = this.f40481g;
        float f11 = 0.0f;
        int translationY = (int) (f10 - (view3 != null ? view3.getTranslationY() : 0.0f));
        int i12 = translationY + height;
        View view4 = this.f40481g;
        if (view4 != null) {
            view4.getContext();
        } else {
            View view5 = this.f40475a;
            if (view5 != null) {
                view5.getContext();
            } else {
                View view6 = this.f40482h;
                if (view6 != null) {
                    view6.getContext();
                }
            }
        }
        int i13 = l.bottom;
        if (translationY < i13) {
            int i14 = i12 - i13;
            f11 = i14 <= 0 ? 1.0f : (height - i14) / height;
        }
        this.f40484j = f11;
        this.f40478d.onTitleViewScrolled(this.f40477c, f11);
    }

    public final void f() {
        View view = this.f40475a;
        if (view != null) {
            Rect rect = new Rect();
            view.getGlobalVisibleRect(rect);
            if (rect.equals(l)) {
                return;
            }
            l.set(rect);
            if (this.f40483i || this.f40481g == null) {
                return;
            }
            e(0, 0);
        }
    }
}
