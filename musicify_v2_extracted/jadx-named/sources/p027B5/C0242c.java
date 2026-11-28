package p027B5;

import android.content.Context;
import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.work.impl.WorkDatabase;
import je.C19514d;
import kotlin.jvm.internal.C19981l;
import mg.InterfaceC20656a;
import ne.C20854l;
import p102Ee.BinderC1071c;
import p102Ee.C1072d;
import p102Ee.C1085q;
import p102Ee.C1088t;
import p102Ee.C1090v;
import p205Jd.C2865c;
import p205Jd.InterfaceC2864b;
import p247Le.C3517n;
import p247Le.C3518o;
import p247Le.C3525v;
import p329Pe.C4615C;
import p329Pe.C4617a;
import p452Ve.C7202l;
import p490Xd.C7812e;
import p750le.InterfaceC20374n;
import tg.InterfaceC23339a;

/* JADX INFO: renamed from: B5.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C0242c implements InterfaceC20374n, InterfaceC2864b, InterfaceC23339a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f878a;

    /* JADX INFO: renamed from: b */
    public final Object f879b;

    public /* synthetic */ C0242c(C1072d c1072d, C7812e c7812e) {
        this.f878a = 1;
        this.f879b = c7812e;
    }

    @Override // tg.InterfaceC23339a
    /* JADX INFO: renamed from: a */
    public void mo505a(Bundle bundle) {
        ((InterfaceC20656a) this.f879b).mo27219a("clx", "_ae", bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        Location locationMo5449l;
        boolean z10 = true;
        Object obj3 = this.f879b;
        switch (this.f878a) {
            case 1:
                BinderC1071c binderC1071c = new BinderC1071c((C7202l) obj2);
                C1090v c1090v = (C1090v) ((C1088t) obj).m27411z();
                Parcel parcelM1790s = c1090v.m1790s();
                int i10 = C1085q.f3392a;
                parcelM1790s.writeStrongBinder(binderC1071c);
                C1085q.m1801c(parcelM1790s, (C7812e) obj3);
                c1090v.m1789A(parcelM1790s, 2);
                break;
            default:
                C3518o c3518o = (C3518o) obj;
                C7202l c7202l = (C7202l) obj2;
                C4617a c4617a = (C4617a) obj3;
                c4617a.getClass();
                C19514d[] c19514dArrM27404n = c3518o.m27404n();
                C19514d c19514d = C4615C.f15591a;
                int length = c19514dArrM27404n != null ? c19514dArrM27404n.length : 0;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        if (!C20854l.m27418a(c19514dArrM27404n[i11], c19514d)) {
                            i11++;
                        } else if (i11 < 0) {
                        }
                    }
                    z10 = false;
                }
                C3517n c3517n = c3518o.f11837h0;
                if (z10) {
                    C3525v c3525v = c3517n.f11833a;
                    c3525v.f11857a.m27407r();
                    locationMo5449l = c3525v.m5457a().mo5450w0(c4617a.f64484b);
                } else {
                    C3525v c3525v2 = c3517n.f11833a;
                    c3525v2.f11857a.m27407r();
                    locationMo5449l = c3525v2.m5457a().mo5449l();
                }
                c7202l.m9686b(locationMo5449l);
                break;
        }
    }

    @Override // p535Zh.InterfaceC8343a
    public Object get() {
        String packageName = ((Context) ((C2865c) this.f879b).f9433a).getPackageName();
        if (packageName != null) {
            return packageName;
        }
        throw new NullPointerException("Cannot return null from a non-@Nullable @Provides method");
    }

    public /* synthetic */ C0242c(Object obj, int i10) {
        this.f878a = i10;
        this.f879b = obj;
    }

    public C0242c(WorkDatabase workDatabase) {
        this.f878a = 4;
        C19981l.m26525g(workDatabase, "workDatabase");
        this.f879b = workDatabase;
    }
}
