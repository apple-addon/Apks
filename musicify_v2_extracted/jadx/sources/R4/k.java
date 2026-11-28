package R4;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f16883b;

    public /* synthetic */ k(String str, int i10) {
        this.f16882a = i10;
        this.f16883b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f16882a) {
            case 0:
                return Boolean.valueOf(kotlin.jvm.internal.l.c((String) obj, this.f16883b));
            default:
                String str = this.f16883b;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("DELETE FROM workspec WHERE id=?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
        }
    }
}
