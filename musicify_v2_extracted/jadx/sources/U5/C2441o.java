package U5;

import kotlin.Unit;
import p263mc.AbstractC5489h;

/* JADX INFO: renamed from: U5.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2441o implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f22150c;

    public /* synthetic */ C2441o(int i10, int i11, Object obj) {
        this.f22148a = i11;
        this.f22150c = obj;
        this.f22149b = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        C2439m c2439m;
        switch (this.f22148a) {
            case 0:
                String str = (String) this.f22150c;
                int i10 = this.f22149b;
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?");
                try {
                    cVarJ0.J(1, str);
                    cVarJ0.y(2, i10);
                    int iF = Bi.e.f(cVarJ0, "work_spec_id");
                    int iF2 = Bi.e.f(cVarJ0, "generation");
                    int iF3 = Bi.e.f(cVarJ0, "system_id");
                    if (cVarJ0.H0()) {
                        c2439m = new C2439m(cVarJ0.y0(iF), (int) cVarJ0.n0(iF2), (int) cVarJ0.n0(iF3));
                        break;
                    } else {
                        c2439m = null;
                    }
                    return c2439m;
                } finally {
                    cVarJ0.close();
                }
            default:
                ((AbstractC5489h) this.f22150c).f65370b.remove(Integer.valueOf(this.f22149b));
                return Unit.f62964a;
        }
    }
}
