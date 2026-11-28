package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y extends z {
    @Override // androidx.recyclerview.widget.z
    public final int b(View view) {
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        this.f33603a.getClass();
        return RecyclerView.n.M(view) + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.z
    public final int c(View view) {
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        this.f33603a.getClass();
        return RecyclerView.n.P(view) + ((ViewGroup.MarginLayoutParams) oVar).topMargin + ((ViewGroup.MarginLayoutParams) oVar).bottomMargin;
    }

    @Override // androidx.recyclerview.widget.z
    public final int d(View view) {
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        this.f33603a.getClass();
        return RecyclerView.n.Q(view) + ((ViewGroup.MarginLayoutParams) oVar).leftMargin + ((ViewGroup.MarginLayoutParams) oVar).rightMargin;
    }

    @Override // androidx.recyclerview.widget.z
    public final int e(View view) {
        RecyclerView.o oVar = (RecyclerView.o) view.getLayoutParams();
        this.f33603a.getClass();
        return RecyclerView.n.S(view) - ((ViewGroup.MarginLayoutParams) oVar).topMargin;
    }

    @Override // androidx.recyclerview.widget.z
    public final int f() {
        return this.f33603a.f33250L;
    }

    @Override // androidx.recyclerview.widget.z
    public final int g() {
        RecyclerView.n nVar = this.f33603a;
        return nVar.f33250L - nVar.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.z
    public final int h() {
        return this.f33603a.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.z
    public final int i() {
        return this.f33603a.f33262y;
    }

    @Override // androidx.recyclerview.widget.z
    public final int j() {
        return this.f33603a.f33261x;
    }

    @Override // androidx.recyclerview.widget.z
    public final int k() {
        return this.f33603a.getPaddingTop();
    }

    @Override // androidx.recyclerview.widget.z
    public final int l() {
        RecyclerView.n nVar = this.f33603a;
        return (nVar.f33250L - nVar.getPaddingTop()) - nVar.getPaddingBottom();
    }

    @Override // androidx.recyclerview.widget.z
    public final int n(View view) {
        RecyclerView.n nVar = this.f33603a;
        Rect rect = this.f33605c;
        nVar.Y(rect, view);
        return rect.bottom;
    }

    @Override // androidx.recyclerview.widget.z
    public final int o(View view) {
        RecyclerView.n nVar = this.f33603a;
        Rect rect = this.f33605c;
        nVar.Y(rect, view);
        return rect.top;
    }

    @Override // androidx.recyclerview.widget.z
    public final void p(int i10) {
        this.f33603a.e0(i10);
    }
}
