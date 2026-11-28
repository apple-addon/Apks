package K;

import androidx.work.impl.WorkDatabase;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: renamed from: K.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1566w0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f9823b;

    public /* synthetic */ C1566w0(String str, int i10) {
        this.f9822a = i10;
        this.f9823b = str;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f9822a) {
            case 0:
                p447w1.L l = (p447w1.L) obj;
                p447w1.H.h(this.f9823b, l);
                p447w1.H.n(l, 5);
                return Unit.f62964a;
            case 1:
                String str = this.f9823b;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("DELETE from WorkProgress where work_spec_id=?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            default:
                WorkDatabase db2 = (WorkDatabase) obj;
                kotlin.jvm.internal.l.g(db2, "db");
                Object objApply = U5.z.f22168z.apply(db2.g().m(this.f9823b));
                kotlin.jvm.internal.l.f(objApply, "apply(...)");
                return (List) objApply;
        }
    }
}
