package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final RecyclerView.n f33603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33604b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f33605c = new Rect();

    public z(RecyclerView.n nVar) {
        this.f33603a = nVar;
    }

    public static z a(RecyclerView.n nVar, int i10) {
        if (i10 == 0) {
            return new x(nVar);
        }
        if (i10 == 1) {
            return new y(nVar);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    public abstract int b(View view);

    public abstract int c(View view);

    public abstract int d(View view);

    public abstract int e(View view);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public final int m() {
        if (Integer.MIN_VALUE == this.f33604b) {
            return 0;
        }
        return l() - this.f33604b;
    }

    public abstract int n(View view);

    public abstract int o(View view);

    public abstract void p(int i10);
}
