package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper", f = "VoiceSearchHelper.kt", l = {706}, m = "makeSearchRequest")
public final class g extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b f3329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public b.a f3330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3331c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f3332d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3333e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f3332d = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f3331c = obj;
        this.f3333e |= Integer.MIN_VALUE;
        return b.e(this.f3332d, null, null, null, this);
    }
}
