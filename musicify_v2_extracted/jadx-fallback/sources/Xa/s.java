package Xa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileCache", f = "SocialProfileCache.kt", l = {336, 151}, m = "load")
public final class s extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f26179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Zj.a f26180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ java.lang.Object f26181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Xa.q f26182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26183e;

    public s(Xa.q r1, kotlin.coroutines.Continuation<? super Xa.s> r2) {
            r0 = this;
            r0.f26182d = r1
            r0.<init>(r2)
            return
    }

    @Override // p150gi.a
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.f26181c = r2
            int r2 = r1.f26183e
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.f26183e = r2
            Xa.q r2 = r1.f26182d
            r0 = 0
            java.io.Serializable r1 = r2.b(r0, r1)
            return r1
    }
}
