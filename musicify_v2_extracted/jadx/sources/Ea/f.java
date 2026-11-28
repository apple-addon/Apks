package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper", f = "VoiceSearchHelper.kt", l = {688}, m = "makeRequest")
public final class f extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f3324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.a f3325b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f3327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3328e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f3327d = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f3326c = obj;
        this.f3328e |= Integer.MIN_VALUE;
        return b.d(this.f3327d, null, null, null, null, this);
    }
}
