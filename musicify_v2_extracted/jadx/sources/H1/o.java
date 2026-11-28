package H1;

import p506z0.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final D1<Object> f6007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f6008b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f6009c;

    public o(D1<? extends Object> d10, o oVar) {
        this.f6007a = d10;
        this.f6008b = oVar;
        this.f6009c = d10.getValue();
    }

    public final boolean a() {
        if (this.f6007a.getValue() != this.f6009c) {
            return true;
        }
        o oVar = this.f6008b;
        return oVar != null && oVar.a();
    }
}
