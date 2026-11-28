package Zg;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@p150gi.e(c = "com.google.firebase.sessions.InstallationId$Companion", f = "InstallationId.kt", l = {32, 40}, m = "create")
public final class n extends p150gi.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f28529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f28530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o.a f28531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f28532d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(o.a aVar, p150gi.c cVar) {
        super(cVar);
        this.f28531c = aVar;
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        this.f28530b = obj;
        this.f28532d |= Integer.MIN_VALUE;
        return this.f28531c.a(null, this);
    }
}
