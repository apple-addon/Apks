package F3;

/* JADX INFO: renamed from: F3.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1119b implements F3.f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<F3.C> f3726b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3727c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public F3.n f3728d;

    public AbstractC1119b(boolean r2) {
            r1 = this;
            r1.<init>()
            r1.f3725a = r2
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 1
            r2.<init>(r0)
            r1.f3726b = r2
            return
    }

    @Override // F3.f
    public final void a(F3.C r3) {
            r2 = this;
            r3.getClass()
            java.util.ArrayList<F3.C> r0 = r2.f3726b
            boolean r1 = r0.contains(r3)
            if (r1 != 0) goto L14
            r0.add(r3)
            int r3 = r2.f3727c
            int r3 = r3 + 1
            r2.f3727c = r3
        L14:
            return
    }

    public final void c(int r5) {
            r4 = this;
            F3.n r0 = r4.f3728d
            int r1 = C3.d0.f1720a
            r1 = 0
        L5:
            int r2 = r4.f3727c
            if (r1 >= r2) goto L19
            java.util.ArrayList<F3.C> r2 = r4.f3726b
            java.lang.Object r2 = r2.get(r1)
            F3.C r2 = (F3.C) r2
            boolean r3 = r4.f3725a
            r2.e(r0, r3, r5)
            int r1 = r1 + 1
            goto L5
        L19:
            return
    }

    public final void d() {
            r4 = this;
            F3.n r0 = r4.f3728d
            int r1 = C3.d0.f1720a
            r1 = 0
        L5:
            int r2 = r4.f3727c
            if (r1 >= r2) goto L19
            java.util.ArrayList<F3.C> r2 = r4.f3726b
            java.lang.Object r2 = r2.get(r1)
            F3.C r2 = (F3.C) r2
            boolean r3 = r4.f3725a
            r2.c(r0, r3)
            int r1 = r1 + 1
            goto L5
        L19:
            r0 = 0
            r4.f3728d = r0
            return
    }

    public final void e(F3.n r2) {
            r1 = this;
            r2 = 0
        L1:
            int r0 = r1.f3727c
            if (r2 >= r0) goto L13
            java.util.ArrayList<F3.C> r0 = r1.f3726b
            java.lang.Object r0 = r0.get(r2)
            F3.C r0 = (F3.C) r0
            r0.getClass()
            int r2 = r2 + 1
            goto L1
        L13:
            return
    }

    public final void f(F3.n r4) {
            r3 = this;
            r3.f3728d = r4
            r0 = 0
        L3:
            int r1 = r3.f3727c
            if (r0 >= r1) goto L17
            java.util.ArrayList<F3.C> r1 = r3.f3726b
            java.lang.Object r1 = r1.get(r0)
            F3.C r1 = (F3.C) r1
            boolean r2 = r3.f3725a
            r1.d(r4, r2)
            int r0 = r0 + 1
            goto L3
        L17:
            return
    }
}
