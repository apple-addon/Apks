package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x extends androidx.recyclerview.widget.z {
    @Override // androidx.recyclerview.widget.z
    public final int b(android.view.View r2) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r0 = (androidx.recyclerview.widget.RecyclerView.o) r0
            androidx.recyclerview.widget.RecyclerView$n r1 = r1.f33603a
            r1.getClass()
            int r1 = androidx.recyclerview.widget.RecyclerView.n.R(r2)
            int r2 = r0.rightMargin
            int r1 = r1 + r2
            return r1
    }

    @Override // androidx.recyclerview.widget.z
    public final int c(android.view.View r2) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r0 = (androidx.recyclerview.widget.RecyclerView.o) r0
            androidx.recyclerview.widget.RecyclerView$n r1 = r1.f33603a
            r1.getClass()
            int r1 = androidx.recyclerview.widget.RecyclerView.n.Q(r2)
            int r2 = r0.leftMargin
            int r1 = r1 + r2
            int r2 = r0.rightMargin
            int r1 = r1 + r2
            return r1
    }

    @Override // androidx.recyclerview.widget.z
    public final int d(android.view.View r2) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r0 = (androidx.recyclerview.widget.RecyclerView.o) r0
            androidx.recyclerview.widget.RecyclerView$n r1 = r1.f33603a
            r1.getClass()
            int r1 = androidx.recyclerview.widget.RecyclerView.n.P(r2)
            int r2 = r0.topMargin
            int r1 = r1 + r2
            int r2 = r0.bottomMargin
            int r1 = r1 + r2
            return r1
    }

    @Override // androidx.recyclerview.widget.z
    public final int e(android.view.View r2) {
            r1 = this;
            android.view.ViewGroup$LayoutParams r0 = r2.getLayoutParams()
            androidx.recyclerview.widget.RecyclerView$o r0 = (androidx.recyclerview.widget.RecyclerView.o) r0
            androidx.recyclerview.widget.RecyclerView$n r1 = r1.f33603a
            r1.getClass()
            int r1 = androidx.recyclerview.widget.RecyclerView.n.O(r2)
            int r2 = r0.leftMargin
            int r1 = r1 - r2
            return r1
    }

    @Override // androidx.recyclerview.widget.z
    public final int f() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            int r0 = r0.f33249H
            return r0
    }

    @Override // androidx.recyclerview.widget.z
    public final int g() {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView$n r1 = r1.f33603a
            int r0 = r1.f33249H
            int r1 = r1.getPaddingRight()
            int r0 = r0 - r1
            return r0
    }

    @Override // androidx.recyclerview.widget.z
    public final int h() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            int r0 = r0.getPaddingRight()
            return r0
    }

    @Override // androidx.recyclerview.widget.z
    public final int i() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            int r0 = r0.f33261x
            return r0
    }

    @Override // androidx.recyclerview.widget.z
    public final int j() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            int r0 = r0.f33262y
            return r0
    }

    @Override // androidx.recyclerview.widget.z
    public final int k() {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            int r0 = r0.getPaddingLeft()
            return r0
    }

    @Override // androidx.recyclerview.widget.z
    public final int l() {
            r2 = this;
            androidx.recyclerview.widget.RecyclerView$n r2 = r2.f33603a
            int r0 = r2.f33249H
            int r1 = r2.getPaddingLeft()
            int r0 = r0 - r1
            int r2 = r2.getPaddingRight()
            int r0 = r0 - r2
            return r0
    }

    @Override // androidx.recyclerview.widget.z
    public final int n(android.view.View r2) {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r1.f33603a
            android.graphics.Rect r1 = r1.f33605c
            r0.Y(r1, r2)
            int r1 = r1.right
            return r1
    }

    @Override // androidx.recyclerview.widget.z
    public final int o(android.view.View r2) {
            r1 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r1.f33603a
            android.graphics.Rect r1 = r1.f33605c
            r0.Y(r1, r2)
            int r1 = r1.left
            return r1
    }

    @Override // androidx.recyclerview.widget.z
    public final void p(int r1) {
            r0 = this;
            androidx.recyclerview.widget.RecyclerView$n r0 = r0.f33603a
            r0.d0(r1)
            return
    }
}
