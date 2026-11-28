package Sb;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d6 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20128a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20129b;

    public /* synthetic */ d6(String str, int i10) {
        this.f20128a = i10;
        this.f20129b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f20128a) {
            case 0:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.n(semantics, 0);
                p447w1.H.h(this.f20129b, semantics);
                return Unit.f62964a;
            case 1:
                String str = this.f20129b;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET run_attempt_count=0 WHERE id=?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.H0();
                    return Integer.valueOf(D0.n.g(_connection));
                } finally {
                    cVarJ0.close();
                }
            default:
                p447w1.L semantics2 = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics2, "$this$semantics");
                p447w1.H.n(semantics2, 0);
                p447w1.H.h(this.f20129b, semantics2);
                return Unit.f62964a;
        }
    }
}
