package H;

/* JADX INFO: renamed from: H.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1165h implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M0.q f5800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5801b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ r f5802c;

    public C1165h(M0.q qVar, Object obj, r rVar) {
        this.f5800a = qVar;
        this.f5801b = obj;
        this.f5802c = rVar;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // p506z0.Q
    public final void dispose() {
        M0.q qVar = this.f5800a;
        Object obj = this.f5801b;
        qVar.remove(obj);
        this.f5802c.f5858e.k((S) obj);
    }
}
