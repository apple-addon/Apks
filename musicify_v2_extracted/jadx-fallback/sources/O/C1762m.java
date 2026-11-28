package O;

/* JADX INFO: renamed from: O.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.foundation.gestures.AnchoredDraggableState", f = "AnchoredDraggable.kt", l = {1173}, m = "anchoredDrag", v = 1)
public final class C1762m extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f14085a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O.C1768p<java.lang.Object> f14086b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f14087c;

    public C1762m(O.C1768p r1, p150gi.c r2) {
            r0 = this;
            r0.f14086b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f14085a = r2
            int r2 = r1.f14087c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f14087c = r2
            O.p<java.lang.Object> r2 = r1.f14086b
            r0 = 0
            java.lang.Object r1 = r2.a(r0, r0, r0, r1)
            return r1
    }
}
