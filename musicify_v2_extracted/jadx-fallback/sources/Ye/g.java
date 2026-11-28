package Ye;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.view.View f26970a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f26971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f26972c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f26973d;

    public g(android.view.View r1) {
            r0 = this;
            r0.<init>()
            r0.f26970a = r1
            return
    }

    public final void a() {
            r4 = this;
            int r0 = r4.f26973d
            android.view.View r1 = r4.f26970a
            int r2 = r1.getTop()
            int r3 = r4.f26971b
            int r2 = r2 - r3
            int r0 = r0 - r2
            java.util.WeakHashMap<android.view.View, x2.Q> r2 = p468x2.E.f82782a
            r1.offsetTopAndBottom(r0)
            int r0 = r1.getLeft()
            int r4 = r4.f26972c
            int r0 = r0 - r4
            int r4 = 0 - r0
            r1.offsetLeftAndRight(r4)
            return
    }

    public final boolean b(int r2) {
            r1 = this;
            int r0 = r1.f26973d
            if (r0 == r2) goto Lb
            r1.f26973d = r2
            r1.a()
            r1 = 1
            return r1
        Lb:
            r1 = 0
            return r1
    }
}
