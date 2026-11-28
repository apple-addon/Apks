package p154h1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", f = "NestedScrollModifier.kt", l = {222, 224}, m = "dispatchPostFling-RZ2iAVY", v = 1)
public final class c extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f59012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p154h1.b f59013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f59014c;

    public c(p154h1.b r1, p150gi.c r2) {
            r0 = this;
            r0.f59013b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            r6 = this;
            r6.f59012a = r7
            int r7 = r6.f59014c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r0
            r6.f59014c = r7
            r3 = 0
            h1.b r0 = r6.f59013b
            r1 = 0
            r5 = r6
            java.lang.Object r6 = r0.a(r1, r3, r5)
            return r6
    }
}
