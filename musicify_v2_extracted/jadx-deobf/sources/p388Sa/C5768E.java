package p388Sa;

import ai.C8537n;
import com.apple.android.medialibrary.javanative.medialibrary.proxy.SVProxyLogger;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C12177y;
import com.apple.android.music.common.EnumC12179z;
import com.apple.android.music.model.notifications.NotificationSerializer;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction;
import com.apple.mediaservices.amskit.webcontainers.WebActionRegistry;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p170I.C2086X;
import p228Kf.AbstractC3301g;
import p234L0.C3428u;
import p274N0.C3796l;
import p660gk.C18812g;
import p712ja.C19419b;
import p803oi.InterfaceC21233l;
import p822q0.C21818o0;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.C24252K;
import p921w1.C24273n;
import p921w1.InterfaceC24253L;
import p985z1.AbstractC25684o;
import p985z1.C25650H;
import p985z1.C25654L;
import p985z1.C25656N;
import p985z1.C25669a0;
import p985z1.C25671b0;
import p985z1.C25672c;
import p985z1.C25694y;
import p985z1.EnumC25677h;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: Sa.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5768E implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19455a;

    public /* synthetic */ C5768E(int i10) {
        this.f19455a = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f19455a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$5(((Boolean) obj).booleanValue());
            case 1:
                AbstractC3301g abstractC3301g = (AbstractC3301g) obj;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
                if (abstractC3301g == null) {
                    return Unit.f64582a;
                }
                String strMo5192d = abstractC3301g.mo5192d();
                Integer numMo5194f = abstractC3301g.mo5194f();
                int iIntValue = numMo5194f != null ? numMo5194f.intValue() : 0;
                Integer numMo5189a = abstractC3301g.mo5189a();
                C19419b.f62274a.getClass();
                C19419b.m25773a().m25683h(C19419b.f62275b, Integer.valueOf(numMo5189a != null ? numMo5189a.intValue() : -1));
                Integer numMo5191c = abstractC3301g.mo5191c();
                C19419b.m25773a().m25683h(C19419b.f62276c, Integer.valueOf(numMo5191c != null ? numMo5191c.intValue() : -1));
                Integer numMo5190b = abstractC3301g.mo5190b();
                C19419b.m25773a().m25683h(C19419b.f62281h, Integer.valueOf(numMo5190b != null ? numMo5190b.intValue() : 0));
                C19419b.m25773a().m25683h(C19419b.f62277d, strMo5192d == null ? "" : strMo5192d);
                C19419b.m25773a().m25683h(C19419b.f62280g, Integer.valueOf(iIntValue));
                if (iIntValue == 2 || iIntValue == 3) {
                    AppleMusicApplication.C10541a.m15194b().get().logError("Google Play Age Signals significant change status: " + iIntValue + " installId " + strMo5192d);
                }
                return Unit.f64582a;
            case 2:
                C12177y it = (C12177y) obj;
                C19981l.m26525g(it, "it");
                EnumC12179z enumC12179z = it.f43902a;
                return enumC12179z != null ? enumC12179z.m16209p() : "null";
            case 3:
                return NotificationSerializer.json$lambda$0((C18812g) obj);
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = InternalDebugSettingsFragment.f50743l0;
                SVProxyLogger.SVProxyLoggerNative.setLoggerEnabled(zBooleanValue);
                return Unit.f64582a;
            case 5:
                return WebActionRegistry.makeAction$lambda$0((IWebAction) obj);
            case 6:
                C2086X.b bVar = (C2086X.b) obj;
                bVar.f6754a = 1332;
                bVar.m3473b(666, Float.valueOf(0.0f)).f472b = C21818o0.f70953b;
                bVar.m3473b(bVar.f6754a, Float.valueOf(290.0f));
                return Unit.f64582a;
            case 7:
                C24273n c24273n = new C24273n(new C3796l(4), new C3796l(4));
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                C24252K<C24273n> c24252k = C24245D.f81910v;
                InterfaceC23823l<Object> interfaceC23823l = C24249H.f81936a[13];
                ((InterfaceC24253L) obj).mo11527d(c24252k, c24273n);
                return Unit.f64582a;
            case 8:
                return Unit.f64582a;
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                C25694y c25694y = null;
                aVar = null;
                AbstractC25684o.a aVar = null;
                bVar = null;
                AbstractC25684o.b bVar2 = null;
                c25669a0 = null;
                C25669a0 c25669a0 = null;
                c25671b0 = null;
                C25671b0 c25671b0 = null;
                c25654l = null;
                C25654L c25654l = null;
                c25694y = null;
                EnumC25677h enumC25677h = obj2 != null ? (EnumC25677h) obj2 : null;
                C19981l.m26522d(enumC25677h);
                Object obj3 = list.get(2);
                Integer num = obj3 != null ? (Integer) obj3 : null;
                C19981l.m26522d(num);
                int iIntValue2 = num.intValue();
                Object obj4 = list.get(3);
                Integer num2 = obj4 != null ? (Integer) obj4 : null;
                C19981l.m26522d(num2);
                int iIntValue3 = num2.intValue();
                Object obj5 = list.get(4);
                String str = obj5 != null ? (String) obj5 : null;
                C19981l.m26522d(str);
                switch (C25650H.c.f88190a[enumC25677h.ordinal()]) {
                    case 1:
                        Object obj6 = list.get(1);
                        C3428u c3428u = C25650H.f88169h;
                        if (!C19981l.m26521c(obj6, Boolean.FALSE) && obj6 != null) {
                            c25694y = (C25694y) ((InterfaceC21233l) c3428u.f11483b).invoke(obj6);
                        }
                        C19981l.m26522d(c25694y);
                        return new C25672c.d(c25694y, iIntValue2, iIntValue3, str);
                    case 2:
                        Object obj7 = list.get(1);
                        C3428u c3428u2 = C25650H.f88170i;
                        if (!C19981l.m26521c(obj7, Boolean.FALSE) && obj7 != null) {
                            c25654l = (C25654L) ((InterfaceC21233l) c3428u2.f11483b).invoke(obj7);
                        }
                        C19981l.m26522d(c25654l);
                        return new C25672c.d(c25654l, iIntValue2, iIntValue3, str);
                    case 3:
                        Object obj8 = list.get(1);
                        C3428u c3428u3 = C25650H.f88165d;
                        if (!C19981l.m26521c(obj8, Boolean.FALSE) && obj8 != null) {
                            c25671b0 = (C25671b0) ((InterfaceC21233l) c3428u3.f11483b).invoke(obj8);
                        }
                        C19981l.m26522d(c25671b0);
                        return new C25672c.d(c25671b0, iIntValue2, iIntValue3, str);
                    case 4:
                        Object obj9 = list.get(1);
                        C3428u c3428u4 = C25650H.f88166e;
                        if (!C19981l.m26521c(obj9, Boolean.FALSE) && obj9 != null) {
                            c25669a0 = (C25669a0) ((InterfaceC21233l) c3428u4.f11483b).invoke(obj9);
                        }
                        C19981l.m26522d(c25669a0);
                        return new C25672c.d(c25669a0, iIntValue2, iIntValue3, str);
                    case 5:
                        Object obj10 = list.get(1);
                        C3428u c3428u5 = C25650H.f88167f;
                        if (!C19981l.m26521c(obj10, Boolean.FALSE) && obj10 != null) {
                            bVar2 = (AbstractC25684o.b) ((InterfaceC21233l) c3428u5.f11483b).invoke(obj10);
                        }
                        C19981l.m26522d(bVar2);
                        return new C25672c.d(bVar2, iIntValue2, iIntValue3, str);
                    case 6:
                        Object obj11 = list.get(1);
                        C3428u c3428u6 = C25650H.f88168g;
                        if (!C19981l.m26521c(obj11, Boolean.FALSE) && obj11 != null) {
                            aVar = (AbstractC25684o.a) ((InterfaceC21233l) c3428u6.f11483b).invoke(obj11);
                        }
                        C19981l.m26522d(aVar);
                        return new C25672c.d(aVar, iIntValue2, iIntValue3, str);
                    case 7:
                        Object obj12 = list.get(1);
                        String str2 = obj12 != null ? (String) obj12 : null;
                        C19981l.m26522d(str2);
                        return new C25672c.d(new C25656N(str2), iIntValue2, iIntValue3, str);
                    default:
                        throw new C8537n();
                }
        }
    }

    public /* synthetic */ C5768E(AppleMusicApplication appleMusicApplication) {
        this.f19455a = 1;
    }
}
