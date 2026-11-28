package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "com.google.firebase.sessions.SessionFirelogPublisherImpl", f = "SessionFirelogPublisher.kt", l = {94}, m = "shouldLogSession")
public final class A extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public z f28443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f28444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ z f28445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(z zVar, p150gi.c cVar) {
        super(cVar);
        this.f28445c = zVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f28444b = obj;
        this.f28446d |= Integer.MIN_VALUE;
        return z.b(this.f28445c, this);
    }
}
