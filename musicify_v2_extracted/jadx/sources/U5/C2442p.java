package U5;

import kotlin.Unit;

/* JADX INFO: renamed from: U5.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2442p implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f22152b;

    public /* synthetic */ C2442p(String str, int i10) {
        this.f22151a = i10;
        this.f22152b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f22151a) {
            case 0:
                String str = this.f22152b;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("DELETE FROM SystemIdInfo where work_spec_id=?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            case 1:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h(this.f22152b, semantics);
                return Unit.f62964a;
            case 2:
                p447w1.H.h(this.f22152b, (p447w1.L) obj);
                return Unit.f62964a;
            default:
                p447w1.L semantics2 = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics2, "$this$semantics");
                p447w1.H.n(semantics2, 0);
                p447w1.H.h(this.f22152b, semantics2);
                return Unit.f62964a;
        }
    }
}
