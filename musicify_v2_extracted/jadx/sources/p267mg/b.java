package p267mg;

import B1.e;
import G4.L;
import Qe.a;
import Uf.l0;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C0;
import com.google.android.gms.internal.measurement.E0;
import com.google.android.gms.internal.measurement.Z0;
import com.google.firebase.messaging.Constants;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import p283ne.C5538m;
import p285ng.c;
import p285ng.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile b f65473c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f65474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f65475b;

    public b(a aVar) {
        C5538m.h(aVar);
        this.f65474a = aVar;
        this.f65475b = new ConcurrentHashMap();
    }

    @Override // p267mg.a
    public final void a(String str, String str2, Bundle bundle) {
        boolean z10;
        Object obj;
        boolean z11 = false;
        if (p285ng.a.f66056c.contains(str)) {
            return;
        }
        if (!p285ng.a.f66055b.contains(str2)) {
            l0 l0Var = p285ng.a.f66057d;
            int i10 = l0Var.f22822d;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    z10 = true;
                    break;
                }
                Object obj2 = l0Var.get(i11);
                i11++;
                if (bundle.containsKey((String) obj2)) {
                    z10 = false;
                    break;
                }
            }
        } else {
            z10 = false;
            break;
        }
        if (z10) {
            if (!Constants.ScionAnalytics.EVENT_FIREBASE_CAMPAIGN.equals(str2)) {
                z11 = true;
            } else if (!p285ng.a.f66056c.contains(str)) {
                l0 l0Var2 = p285ng.a.f66057d;
                int i12 = l0Var2.f22822d;
                int i13 = 0;
                do {
                    if (i13 < i12) {
                        obj = l0Var2.get(i13);
                        i13++;
                    } else {
                        switch (str) {
                            case "fcm":
                                bundle.putString("_cis", "fcm_integration");
                                break;
                            case "fdl":
                                bundle.putString("_cis", "fdl_integration");
                                break;
                            case "fiam":
                                bundle.putString("_cis", "fiam_integration");
                                break;
                        }
                        z11 = true;
                    }
                } while (!bundle.containsKey((String) obj));
            }
            if (z11) {
                if ("clx".equals(str) && "_ae".equals(str2)) {
                    bundle.putLong("_r", 1L);
                }
                C0 c10 = this.f65474a.f15822a;
                c10.getClass();
                c10.b(new Z0(c10, str, str2, bundle));
            }
        }
    }

    @Override // p267mg.a
    public final L b(String str, e eVar) {
        Object obj;
        if (!p285ng.a.f66056c.contains(str)) {
            boolean zIsEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.f65475b;
            if (zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean zEquals = "fiam".equals(str);
                a aVar = this.f65474a;
                if (zEquals) {
                    c cVar = new c();
                    cVar.f66060b = eVar;
                    aVar.a(new p285ng.b(cVar));
                    cVar.f66059a = new HashSet();
                    obj = cVar;
                } else if ("clx".equals(str)) {
                    p285ng.e eVar2 = new p285ng.e();
                    eVar2.f66062a = eVar;
                    aVar.a(new d(eVar2));
                    obj = eVar2;
                } else {
                    obj = null;
                }
                if (obj != null) {
                    concurrentHashMap.put(str, obj);
                    return new L();
                }
            }
        }
        return null;
    }

    @Override // p267mg.a
    public final void c(String str) {
        if (p285ng.a.f66056c.contains(Constants.ScionAnalytics.ORIGIN_FCM)) {
            return;
        }
        C0 c10 = this.f65474a.f15822a;
        c10.getClass();
        c10.b(new E0(c10, str));
    }
}
