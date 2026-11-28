package p299o9;

import O1.f;
import V0.C2558y;
import X0.e;
import X0.i;
import X0.j;
import kotlin.Unit;
import p295o5.a;
import p308oi.l;
import p446w0.C6543z3;
import p486y0.H;
import p506z0.D1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f67098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f67099c;

    public /* synthetic */ b(Object obj, int i10, Object obj2) {
        this.f67097a = i10;
        this.f67098b = obj;
        this.f67099c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f67097a) {
            case 0:
                a _connection = (a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                ((c) this.f67098b).f67101b.insert(_connection, (Object[]) this.f67099c);
                break;
            default:
                e eVar = (e) obj;
                float fA1 = eVar.A1(C6543z3.f80033c);
                D1 d10 = (D1) this.f67098b;
                float f10 = 2;
                float f11 = fA1 / f10;
                e.k1(eVar, ((C2558y) d10.getValue()).f23313a, eVar.A1(H.f84268a / f10) - f11, 0L, new j(0, 0, fA1, 0.0f, 30), null, 0, 108);
                D1 d11 = (D1) this.f67099c;
                if (f.a(((f) d11.getValue()).f14397a, 0) > 0) {
                    e.k1(eVar, ((C2558y) d10.getValue()).f23313a, eVar.A1(((f) d11.getValue()).f14397a) - f11, 0L, i.f25382a, null, 0, 108);
                }
                break;
        }
        return Unit.f62964a;
    }
}
