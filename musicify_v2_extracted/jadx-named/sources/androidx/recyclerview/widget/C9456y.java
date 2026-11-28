package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.recyclerview.widget.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9456y extends AbstractC9457z {
    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: b */
    public final int mo13788b(View view) {
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        this.f34116a.getClass();
        return RecyclerView.AbstractC9413n.m13560M(view) + ((ViewGroup.MarginLayoutParams) c9414o).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: c */
    public final int mo13789c(View view) {
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        this.f34116a.getClass();
        return RecyclerView.AbstractC9413n.m13562P(view) + ((ViewGroup.MarginLayoutParams) c9414o).topMargin + ((ViewGroup.MarginLayoutParams) c9414o).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: d */
    public final int mo13790d(View view) {
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        this.f34116a.getClass();
        return RecyclerView.AbstractC9413n.m13563Q(view) + ((ViewGroup.MarginLayoutParams) c9414o).leftMargin + ((ViewGroup.MarginLayoutParams) c9414o).rightMargin;
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: e */
    public final int mo13791e(View view) {
        RecyclerView.C9414o c9414o = (RecyclerView.C9414o) view.getLayoutParams();
        this.f34116a.getClass();
        return RecyclerView.AbstractC9413n.m13565S(view) - ((ViewGroup.MarginLayoutParams) c9414o).topMargin;
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: f */
    public final int mo13792f() {
        return this.f34116a.f33754L;
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: g */
    public final int mo13793g() {
        RecyclerView.AbstractC9413n abstractC9413n = this.f34116a;
        return abstractC9413n.f33754L - abstractC9413n.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: h */
    public final int mo13794h() {
        return this.f34116a.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: i */
    public final int mo13795i() {
        return this.f34116a.f33767y;
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: j */
    public final int mo13796j() {
        return this.f34116a.f33766x;
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: k */
    public final int mo13797k() {
        return this.f34116a.getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: l */
    public final int mo13798l() {
        RecyclerView.AbstractC9413n abstractC9413n = this.f34116a;
        return (abstractC9413n.f33754L - abstractC9413n.getPaddingTop()) - abstractC9413n.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: n */
    public final int mo13799n(View view) {
        RecyclerView.AbstractC9413n abstractC9413n = this.f34116a;
        Rect rect = this.f34118c;
        abstractC9413n.m13590Y(rect, view);
        return rect.bottom;
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: o */
    public final int mo13800o(View view) {
        RecyclerView.AbstractC9413n abstractC9413n = this.f34116a;
        Rect rect = this.f34118c;
        abstractC9413n.m13590Y(rect, view);
        return rect.top;
    }

    @Override // androidx.recyclerview.widget.AbstractC9457z
    /* JADX INFO: renamed from: p */
    public final void mo13801p(int i10) {
        this.f34116a.mo13593e0(i10);
    }
}
