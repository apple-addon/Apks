package U5;

import kotlin.Unit;

/* JADX INFO: renamed from: U5.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2429c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22131b;

    public /* synthetic */ C2429c(String str, int i10) {
        this.f22130a = i10;
        this.f22131b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22130a) {
            case 0:
                String str = this.f22131b;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?");
                try {
                    cVarJ0.J(1, str);
                    boolean z10 = false;
                    if (cVarJ0.H0()) {
                        z10 = ((int) cVarJ0.n0(0)) != 0;
                    }
                    return Boolean.valueOf(z10);
                } finally {
                    cVarJ0.close();
                }
            default:
                ((p175i3.d) obj).a(Bd.c.l(this.f22131b));
                return Unit.f62964a;
        }
    }
}
