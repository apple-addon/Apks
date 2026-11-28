package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9457z {

    /* JADX INFO: renamed from: a */
    public final RecyclerView.AbstractC9413n f34116a;

    /* JADX INFO: renamed from: b */
    public int f34117b = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: c */
    public final Rect f34118c = new Rect();

    public AbstractC9457z(RecyclerView.AbstractC9413n abstractC9413n) {
        this.f34116a = abstractC9413n;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC9457z m13802a(RecyclerView.AbstractC9413n abstractC9413n, int i10) {
        if (i10 == 0) {
            return new C9455x(abstractC9413n);
        }
        if (i10 == 1) {
            return new C9456y(abstractC9413n);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: b */
    public abstract int mo13788b(View view);

    /* JADX INFO: renamed from: c */
    public abstract int mo13789c(View view);

    /* JADX INFO: renamed from: d */
    public abstract int mo13790d(View view);

    /* JADX INFO: renamed from: e */
    public abstract int mo13791e(View view);

    /* JADX INFO: renamed from: f */
    public abstract int mo13792f();

    /* JADX INFO: renamed from: g */
    public abstract int mo13793g();

    /* JADX INFO: renamed from: h */
    public abstract int mo13794h();

    /* JADX INFO: renamed from: i */
    public abstract int mo13795i();

    /* JADX INFO: renamed from: j */
    public abstract int mo13796j();

    /* JADX INFO: renamed from: k */
    public abstract int mo13797k();

    /* JADX INFO: renamed from: l */
    public abstract int mo13798l();

    /* JADX INFO: renamed from: m */
    public final int m13803m() {
        if (Integer.MIN_VALUE == this.f34117b) {
            return 0;
        }
        return mo13798l() - this.f34117b;
    }

    /* JADX INFO: renamed from: n */
    public abstract int mo13799n(View view);

    /* JADX INFO: renamed from: o */
    public abstract int mo13800o(View view);

    /* JADX INFO: renamed from: p */
    public abstract void mo13801p(int i10);
}
