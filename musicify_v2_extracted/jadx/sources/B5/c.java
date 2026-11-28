package B5;

import Ee.q;
import Ee.t;
import Ee.v;
import Le.n;
import Le.o;
import Pe.C;
import Pe.C1817a;
import Ve.l;
import Xd.e;
import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.work.impl.WorkDatabase;
import p206je.C5157d;
import p245le.InterfaceC5409n;
import p283ne.C5537l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c implements InterfaceC5409n, Jd.b, p405tg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f898b;

    public /* synthetic */ c(Ee.d dVar, e eVar) {
        this.f897a = 1;
        this.f898b = eVar;
    }

    @Override // p405tg.a
    public void a(Bundle bundle) {
        ((p267mg.a) this.f898b).a("clx", "_ae", bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        Location locationL;
        boolean z10 = true;
        Object obj3 = this.f898b;
        switch (this.f897a) {
            case 1:
                Ee.c cVar = new Ee.c((l) obj2);
                v vVar = (v) ((t) obj).z();
                Parcel parcelS = vVar.s();
                int i10 = q.f3384a;
                parcelS.writeStrongBinder(cVar);
                q.c(parcelS, (e) obj3);
                vVar.A(parcelS, 2);
                break;
            default:
                o oVar = (o) obj;
                l lVar = (l) obj2;
                C1817a c1817a = (C1817a) obj3;
                c1817a.getClass();
                C5157d[] c5157dArrN = oVar.n();
                C5157d c5157d = C.f15400a;
                int length = c5157dArrN != null ? c5157dArrN.length : 0;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        if (!C5537l.a(c5157dArrN[i11], c5157d)) {
                            i11++;
                        } else if (i11 < 0) {
                        }
                    }
                    z10 = false;
                }
                n nVar = oVar.f11702h0;
                if (z10) {
                    Le.v vVar2 = nVar.f11698a;
                    vVar2.f11721a.r();
                    locationL = vVar2.a().w0(c1817a.f62868b);
                } else {
                    Le.v vVar3 = nVar.f11698a;
                    vVar3.f11721a.r();
                    locationL = vVar3.a().l();
                }
                lVar.b(locationL);
                break;
        }
    }

    @Override // Zh.a
    public Object get() {
        String packageName = ((Context) ((Jd.c) this.f898b).f9321a).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public /* synthetic */ c(Object obj, int i10) {
        this.f897a = i10;
        this.f898b = obj;
    }

    public c(WorkDatabase workDatabase) {
        this.f897a = 4;
        kotlin.jvm.internal.l.g(workDatabase, "workDatabase");
        this.f898b = workDatabase;
    }
}
