package G9;

import com.apple.android.music.mediaapi.models.anthem.AnthemResponse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.medialibrary.playlistedit.anthem.AnthemSessionManagerImpl", f = "AnthemSessionManagerImpl.kt", l = {80, 86}, m = "queryAnthem")
public final class k extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f5175a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public K9.a f5176b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AnthemResponse f5177c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b f5178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public f f5179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f5180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g f5181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5182h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(g gVar, p150gi.c cVar) {
        super(cVar);
        this.f5181g = gVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f5180f = obj;
        this.f5182h |= Integer.MIN_VALUE;
        return this.f5181g.f(null, null, null, null, null, null, null, null, null, this);
    }
}
