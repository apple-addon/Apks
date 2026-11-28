package Ea;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.search.google.VoiceSearchHelper", f = "VoiceSearchHelper.kt", l = {545}, m = "makeOldRequest")
public final class e extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public b.InterfaceC0038b f3320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f3321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b f3322c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3323d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(b bVar, p150gi.c cVar) {
        super(cVar);
        this.f3322c = bVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f3321b = obj;
        this.f3323d |= Integer.MIN_VALUE;
        return b.c(this.f3322c, null, null, null, null, this);
    }
}
