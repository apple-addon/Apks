package androidx.recyclerview.widget;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.recyclerview.widget.RecyclerView.n f33603a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f33604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.graphics.Rect f33605c;

    public z(androidx.recyclerview.widget.RecyclerView.n r2) {
            r1 = this;
            r1.<init>()
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1.f33604b = r0
            android.graphics.Rect r0 = new android.graphics.Rect
            r0.<init>()
            r1.f33605c = r0
            r1.f33603a = r2
            return
    }

    public static androidx.recyclerview.widget.z a(androidx.recyclerview.widget.RecyclerView.n r1, int r2) {
            if (r2 == 0) goto L13
            r0 = 1
            if (r2 != r0) goto Lb
            androidx.recyclerview.widget.y r2 = new androidx.recyclerview.widget.y
            r2.<init>(r1)
            return r2
        Lb:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "invalid orientation"
            r1.<init>(r2)
            throw r1
        L13:
            androidx.recyclerview.widget.x r2 = new androidx.recyclerview.widget.x
            r2.<init>(r1)
            return r2
    }

    public abstract int b(android.view.View r1);

    public abstract int c(android.view.View r1);

    public abstract int d(android.view.View r1);

    public abstract int e(android.view.View r1);

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract int i();

    public abstract int j();

    public abstract int k();

    public abstract int l();

    public final int m() {
            r2 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            int r1 = r2.f33604b
            if (r0 != r1) goto L8
            r2 = 0
            return r2
        L8:
            int r0 = r2.l()
            int r2 = r2.f33604b
            int r0 = r0 - r2
            return r0
    }

    public abstract int n(android.view.View r1);

    public abstract int o(android.view.View r1);

    public abstract void p(int r1);
}
