package mg;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.C16945C0;
import com.google.android.gms.internal.measurement.C16959E0;
import com.google.android.gms.internal.measurement.C17105Z0;
import com.google.firebase.messaging.Constants;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import ne.C20856m;
import ng.C20871a;
import ng.C20872b;
import ng.C20873c;
import ng.C20874d;
import ng.C20875e;
import p023B1.C0220e;
import p134G4.C1516L;
import p350Qe.C4788a;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: mg.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20657b implements InterfaceC20656a {

    /* JADX INFO: renamed from: c */
    public static volatile C20657b f67129c;

    /* JADX INFO: renamed from: a */
    public final C4788a f67130a;

    /* JADX INFO: renamed from: b */
    public final ConcurrentHashMap f67131b;

    public C20657b(C4788a c4788a) {
        C20856m.m27427h(c4788a);
        this.f67130a = c4788a;
        this.f67131b = new ConcurrentHashMap();
    }

    @Override // mg.InterfaceC20656a
    /* JADX INFO: renamed from: a */
    public final void mo27219a(String str, String str2, Bundle bundle) {
        boolean z10;
        Object obj;
        boolean z11 = false;
        if (C20871a.f67714c.contains(str)) {
            return;
        }
        if (!C20871a.f67713b.contains(str2)) {
            C6809l0 c6809l0 = C20871a.f67715d;
            int i10 = c6809l0.f23114d;
            int i11 = 0;
            while (true) {
                if (i11 >= i10) {
                    z10 = true;
                    break;
                }
                Object obj2 = c6809l0.get(i11);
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
            } else if (!C20871a.f67714c.contains(str)) {
                C6809l0 c6809l1 = C20871a.f67715d;
                int i12 = c6809l1.f23114d;
                int i13 = 0;
                do {
                    if (i13 < i12) {
                        obj = c6809l1.get(i13);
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
                C16945C0 c16945c0 = this.f67130a.f16018a;
                c16945c0.getClass();
                c16945c0.m20747b(new C17105Z0(c16945c0, str, str2, bundle));
            }
        }
    }

    @Override // mg.InterfaceC20656a
    /* JADX INFO: renamed from: b */
    public final C1516L mo27220b(String str, C0220e c0220e) {
        Object obj;
        if (!C20871a.f67714c.contains(str)) {
            boolean zIsEmpty = str.isEmpty();
            ConcurrentHashMap concurrentHashMap = this.f67131b;
            if (zIsEmpty || !concurrentHashMap.containsKey(str) || concurrentHashMap.get(str) == null) {
                boolean zEquals = "fiam".equals(str);
                C4788a c4788a = this.f67130a;
                if (zEquals) {
                    C20873c c20873c = new C20873c();
                    c20873c.f67718b = c0220e;
                    c4788a.m7065a(new C20872b(c20873c));
                    c20873c.f67717a = new HashSet();
                    obj = c20873c;
                } else if ("clx".equals(str)) {
                    C20875e c20875e = new C20875e();
                    c20875e.f67720a = c0220e;
                    c4788a.m7065a(new C20874d(c20875e));
                    obj = c20875e;
                } else {
                    obj = null;
                }
                if (obj != null) {
                    concurrentHashMap.put(str, obj);
                    return new C1516L();
                }
            }
        }
        return null;
    }

    @Override // mg.InterfaceC20656a
    /* JADX INFO: renamed from: c */
    public final void mo27221c(String str) {
        if (C20871a.f67714c.contains(Constants.ScionAnalytics.ORIGIN_FCM)) {
            return;
        }
        C16945C0 c16945c0 = this.f67130a.f16018a;
        c16945c0.getClass();
        c16945c0.m20747b(new C16959E0(c16945c0, str));
    }
}
