package Ba;

import K.p1;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1183c;

    public /* synthetic */ r(int i10, int i11, Object obj) {
        this.f1181a = i11;
        this.f1183c = obj;
        this.f1182b = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f1181a) {
            case 0:
                X0.c drawWithContent = (X0.c) obj;
                kotlin.jvm.internal.l.g(drawWithContent, "$this$drawWithContent");
                drawWithContent.Z1();
                float fA1 = drawWithContent.A1(C.f989b);
                float fP = ((p1) this.f1183c).f9759a.p();
                float fMin = Math.min(fP, (this.f1182b - fP) - fA1) / fA1;
                C.f988a.getClass();
                C.q(drawWithContent, true, fMin);
                C.q(drawWithContent, false, 1.0f);
                return Unit.f62964a;
            default:
                String str = (String) this.f1183c;
                int i10 = this.f1182b;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("UPDATE workspec SET next_schedule_time_override=9223372036854775807 WHERE (id=? AND next_schedule_time_override_generation=?)");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.y(2, i10);
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
        }
    }
}
