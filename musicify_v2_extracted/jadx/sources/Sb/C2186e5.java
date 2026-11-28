package Sb;

import kotlin.Unit;

/* JADX INFO: renamed from: Sb.e5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C2186e5 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f20139b;

    public /* synthetic */ C2186e5(String str, int i10) {
        this.f20138a = i10;
        this.f20139b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f20138a) {
            case 0:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h(this.f20139b, semantics);
                return Unit.f62964a;
            default:
                String str = this.f20139b;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT long_value FROM Preference where `key`=?");
                try {
                    cVarJ0.J(1, str);
                    Long lValueOf = null;
                    if (cVarJ0.H0() && !cVarJ0.N(0)) {
                        lValueOf = Long.valueOf(cVarJ0.n0(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    cVarJ0.close();
                }
        }
    }
}
