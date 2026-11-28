package X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", f = "LazyLayoutPager.kt", l = {384}, m = "performFling", v = 1)
public final class Y extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f25270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X.Z f25271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25272c;

    public Y(X.Z r1, p150gi.c r2) {
            r0 = this;
            r0.f25271b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
            r2 = this;
            r2.f25270a = r3
            int r3 = r2.f25272c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 | r0
            r2.f25272c = r3
            r3 = 0
            X.Z r0 = r2.f25271b
            r1 = 0
            java.lang.Object r2 = r0.a(r1, r3, r2)
            return r2
    }
}
