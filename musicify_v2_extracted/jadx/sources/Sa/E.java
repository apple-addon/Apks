package Sa;

import com.apple.android.medialibrary.javanative.medialibrary.proxy.SVProxyLogger;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.C3569y;
import com.apple.android.music.common.EnumC3570z;
import com.apple.android.music.model.notifications.NotificationSerializer;
import com.apple.android.music.settings2.fragment.InternalDebugSettingsFragment;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.mediaservices.amskit.bindings.webcontainers.IWebAction;
import com.apple.mediaservices.amskit.webcontainers.WebActionRegistry;
import java.util.List;
import kotlin.Unit;
import p202ja.C5105b;
import p331q0.C5776o0;
import p447w1.C6559n;
import p507z1.AbstractC7027o;
import p507z1.C7015c;
import p507z1.C7036y;
import p507z1.EnumC7020h;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class E implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19208a;

    public /* synthetic */ E(int i10) {
        this.f19208a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f19208a) {
            case 0:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$5(((Boolean) obj).booleanValue());
            case 1:
                Kf.g gVar = (Kf.g) obj;
                AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
                if (gVar == null) {
                    return Unit.f62964a;
                }
                String strD = gVar.d();
                Integer numF = gVar.f();
                int iIntValue = numF != null ? numF.intValue() : 0;
                Integer numA = gVar.a();
                C5105b.f60694a.getClass();
                C5105b.a().h(C5105b.f60695b, Integer.valueOf(numA != null ? numA.intValue() : -1));
                Integer numC = gVar.c();
                C5105b.a().h(C5105b.f60696c, Integer.valueOf(numC != null ? numC.intValue() : -1));
                Integer numB = gVar.b();
                C5105b.a().h(C5105b.f60701h, Integer.valueOf(numB != null ? numB.intValue() : 0));
                C5105b.a().h(C5105b.f60697d, strD == null ? "" : strD);
                C5105b.a().h(C5105b.f60700g, Integer.valueOf(iIntValue));
                if (iIntValue == 2 || iIntValue == 3) {
                    AppleMusicApplication.a.b().get().logError("Google Play Age Signals significant change status: " + iIntValue + " installId " + strD);
                }
                return Unit.f62964a;
            case 2:
                C3569y it = (C3569y) obj;
                kotlin.jvm.internal.l.g(it, "it");
                EnumC3570z enumC3570z = it.f42696a;
                return enumC3570z != null ? enumC3570z.p() : "null";
            case 3:
                return NotificationSerializer.json$lambda$0((gk.g) obj);
            case 4:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                int i10 = InternalDebugSettingsFragment.f49374l0;
                SVProxyLogger.SVProxyLoggerNative.setLoggerEnabled(zBooleanValue);
                return Unit.f62964a;
            case 5:
                return WebActionRegistry.makeAction$lambda$0((IWebAction) obj);
            case 6:
                I.X.b bVar = (I.X.b) obj;
                bVar.f6689a = 1332;
                bVar.b(666, Float.valueOf(0.0f)).f500b = C5776o0.f69252b;
                bVar.b(bVar.f6689a, Float.valueOf(290.0f));
                return Unit.f62964a;
            case 7:
                C6559n c6559n = new C6559n(new N0.l(4), new N0.l(4));
                p445vi.l<Object>[] lVarArr = p447w1.H.f80111a;
                p447w1.K<C6559n> k10 = p447w1.D.f80086v;
                p445vi.l<Object> lVar = p447w1.H.f80111a[13];
                ((p447w1.L) obj).d(k10, c6559n);
                return Unit.f62964a;
            case 8:
                return Unit.f62964a;
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                C7036y c7036y = null;
                aVar = null;
                AbstractC7027o.a aVar = null;
                bVar = null;
                AbstractC7027o.b bVar2 = null;
                a0Var = null;
                p507z1.a0 a0Var = null;
                b0Var = null;
                p507z1.b0 b0Var = null;
                l = null;
                p507z1.L l = null;
                c7036y = null;
                EnumC7020h enumC7020h = obj2 != null ? (EnumC7020h) obj2 : null;
                kotlin.jvm.internal.l.d(enumC7020h);
                Object obj3 = list.get(2);
                Integer num = obj3 != null ? (Integer) obj3 : null;
                kotlin.jvm.internal.l.d(num);
                int iIntValue2 = num.intValue();
                Object obj4 = list.get(3);
                Integer num2 = obj4 != null ? (Integer) obj4 : null;
                kotlin.jvm.internal.l.d(num2);
                int iIntValue3 = num2.intValue();
                Object obj5 = list.get(4);
                String str = obj5 != null ? (String) obj5 : null;
                kotlin.jvm.internal.l.d(str);
                switch (z1.H.c.f86273a[enumC7020h.ordinal()]) {
                    case 1:
                        Object obj6 = list.get(1);
                        L0.u uVar = p507z1.H.f86254h;
                        if (!kotlin.jvm.internal.l.c(obj6, Boolean.FALSE) && obj6 != null) {
                            c7036y = (C7036y) ((p308oi.l) uVar.f11357b).invoke(obj6);
                        }
                        kotlin.jvm.internal.l.d(c7036y);
                        return new C7015c.d(c7036y, iIntValue2, iIntValue3, str);
                    case 2:
                        Object obj7 = list.get(1);
                        L0.u uVar2 = p507z1.H.f86255i;
                        if (!kotlin.jvm.internal.l.c(obj7, Boolean.FALSE) && obj7 != null) {
                            l = (p507z1.L) ((p308oi.l) uVar2.f11357b).invoke(obj7);
                        }
                        kotlin.jvm.internal.l.d(l);
                        return new C7015c.d(l, iIntValue2, iIntValue3, str);
                    case 3:
                        Object obj8 = list.get(1);
                        L0.u uVar3 = p507z1.H.f86250d;
                        if (!kotlin.jvm.internal.l.c(obj8, Boolean.FALSE) && obj8 != null) {
                            b0Var = (p507z1.b0) ((p308oi.l) uVar3.f11357b).invoke(obj8);
                        }
                        kotlin.jvm.internal.l.d(b0Var);
                        return new C7015c.d(b0Var, iIntValue2, iIntValue3, str);
                    case 4:
                        Object obj9 = list.get(1);
                        L0.u uVar4 = p507z1.H.f86251e;
                        if (!kotlin.jvm.internal.l.c(obj9, Boolean.FALSE) && obj9 != null) {
                            a0Var = (p507z1.a0) ((p308oi.l) uVar4.f11357b).invoke(obj9);
                        }
                        kotlin.jvm.internal.l.d(a0Var);
                        return new C7015c.d(a0Var, iIntValue2, iIntValue3, str);
                    case 5:
                        Object obj10 = list.get(1);
                        L0.u uVar5 = p507z1.H.f86252f;
                        if (!kotlin.jvm.internal.l.c(obj10, Boolean.FALSE) && obj10 != null) {
                            bVar2 = (AbstractC7027o.b) ((p308oi.l) uVar5.f11357b).invoke(obj10);
                        }
                        kotlin.jvm.internal.l.d(bVar2);
                        return new C7015c.d(bVar2, iIntValue2, iIntValue3, str);
                    case 6:
                        Object obj11 = list.get(1);
                        L0.u uVar6 = p507z1.H.f86253g;
                        if (!kotlin.jvm.internal.l.c(obj11, Boolean.FALSE) && obj11 != null) {
                            aVar = (AbstractC7027o.a) ((p308oi.l) uVar6.f11357b).invoke(obj11);
                        }
                        kotlin.jvm.internal.l.d(aVar);
                        return new C7015c.d(aVar, iIntValue2, iIntValue3, str);
                    case 7:
                        Object obj12 = list.get(1);
                        String str2 = obj12 != null ? (String) obj12 : null;
                        kotlin.jvm.internal.l.d(str2);
                        return new C7015c.d(new p507z1.N(str2), iIntValue2, iIntValue3, str);
                    default:
                        throw new p020ai.n();
                }
        }
    }

    public /* synthetic */ E(AppleMusicApplication appleMusicApplication) {
        this.f19208a = 1;
    }
}
