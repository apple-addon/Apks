package p203jb;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.TokenProvider", f = "TokenProvider.kt", l = {28, 29}, m = "mut")
public final class r extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f61087a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p203jb.s f61088b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f61089c;

    public r(p203jb.s r1, kotlin.coroutines.Continuation<? super p203jb.r> r2) {
            r0 = this;
            r0.f61088b = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f61087a = r2
            int r2 = r1.f61089c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f61089c = r2
            jb.s r2 = r1.f61088b
            java.lang.Object r1 = r2.d(r1)
            return r1
    }
}
