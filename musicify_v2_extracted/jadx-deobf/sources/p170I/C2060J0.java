package p170I;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.apple.android.music.playback.player.cache.hls.MediaHlsAssetCache;
import com.apple.android.music.settings2.model.InternalDebugSettingsViewModel;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.mediaservices.amskit.bindings.AMSURL;
import com.apple.mediaservices.amskit.bindings.DataBuffer;
import com.apple.mediaservices.amsuikit.pageview.PageViewResult;
import com.apple.mediaservices.amsuikit.pageview.PageViewState;
import com.apple.mediaservices.amsuikit.pageview.sheets.ServiceProductViewKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p112F3.C1255m;
import p131G1.C1483c;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p234L0.C3428u;
import p295O1.C4302p;
import p295O1.C4304r;
import p438V0.C6989e0;
import p438V0.C7017y;
import p660gk.C18831z;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p985z1.C25650H;
import p985z1.C25651I;
import p985z1.C25654L;
import p985z1.C25672c;
import p985z1.C25694y;

/* JADX INFO: renamed from: I.J0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2060J0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6683a;

    public /* synthetic */ C2060J0(int i10) {
        this.f6683a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0282  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) throws Exception {
        String str;
        float fPow;
        switch (this.f6683a) {
            case 0:
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 1:
                return InternalDebugSettingsViewModel.getPreferenceItems$lambda$15(((Boolean) obj).booleanValue());
            case 2:
                return MediaHlsAssetCache.sortAndMergeByteRange$lambda$34((Pair) obj);
            case 3:
                Context context = (Context) obj;
                List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent().setAction("android.intent.action.PROCESS_TEXT").setType(AppleHeaderName.ContentTypePlainText), 0);
                ArrayList arrayList = new ArrayList(listQueryIntentActivities.size());
                int size = listQueryIntentActivities.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ResolveInfo resolveInfo = listQueryIntentActivities.get(i10);
                    ResolveInfo resolveInfo2 = resolveInfo;
                    if (context.getPackageName().equals(resolveInfo2.activityInfo.packageName)) {
                        arrayList.add(resolveInfo);
                    } else {
                        ActivityInfo activityInfo = resolveInfo2.activityInfo;
                        if (activityInfo.exported && ((str = activityInfo.permission) == null || context.checkSelfPermission(str) == 0)) {
                            arrayList.add(resolveInfo);
                        }
                    }
                }
                return arrayList;
            case 4:
                float fFloatValue = ((Float) obj).floatValue();
                if (fFloatValue > 0.04045f) {
                    double d10 = 2.4f;
                    fFloatValue = (float) Math.pow(fFloatValue + 0.055f, d10);
                    fPow = (float) Math.pow(1.055f, d10);
                } else {
                    fPow = 12.92f;
                }
                return Float.valueOf(fFloatValue / fPow);
            case 5:
                return ((AMSURL) obj).toURL$AMSKit_fullRelease();
            case 6:
                return ((DataBuffer) obj).getData();
            case 7:
                return PageViewState._init_$lambda$0((PageViewResult) obj);
            case 8:
                return ServiceProductViewKt.ServiceProductView$lambda$1$lambda$0((C18831z) obj);
            case 9:
                InterfaceC21050a _connection = (InterfaceC21050a) obj;
                C19981l.m26525g(_connection, "_connection");
                InterfaceC21052c interfaceC21052cMo24558J0 = _connection.mo24558J0("DELETE FROM cached_entity");
                try {
                    interfaceC21052cMo24558J0.mo13839H0();
                    return Unit.f64582a;
                } finally {
                    interfaceC21052cMo24558J0.close();
                }
            case 10:
                C24249H.m30478r((InterfaceC24253L) obj);
                return Unit.f64582a;
            case 11:
                return Boolean.valueOf(!(((C25672c.a) obj) instanceof C25694y));
            default:
                C19981l.m26523e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                int i11 = C7017y.f23613j;
                C3428u c3428u = C25650H.f88162a;
                Boolean bool = Boolean.FALSE;
                C19981l.m26521c(obj2, bool);
                C6989e0 c6989e0 = null;
                C7017y c7017y = obj2 != null ? C19981l.m26521c(obj2, Boolean.FALSE) ? new C7017y(C7017y.f23612i) : new C7017y(C1255m.m2189c(((Integer) obj2).intValue())) : null;
                C19981l.m26522d(c7017y);
                Object obj3 = list.get(1);
                C4304r[] c4304rArr = C4302p.f14591b;
                C25651I c25651i = C25650H.f88185x;
                C19981l.m26521c(obj3, bool);
                InterfaceC21233l<Object, Object> interfaceC21233l = c25651i.f88192b;
                C4302p c4302p = obj3 != null ? (C4302p) interfaceC21233l.invoke(obj3) : null;
                C19981l.m26522d(c4302p);
                Object obj4 = list.get(2);
                C0761p c0761p = C0761p.f2514b;
                C0761p c0761p2 = (C19981l.m26521c(obj4, bool) || obj4 == null) ? null : (C0761p) ((InterfaceC21233l) C25650H.f88175n.f11483b).invoke(obj4);
                Object obj5 = list.get(3);
                C0759n c0759n = (C19981l.m26521c(obj5, bool) || obj5 == null) ? null : (C0759n) ((InterfaceC21233l) C25650H.f88183v.f11483b).invoke(obj5);
                Object obj6 = list.get(4);
                C0760o c0760o = (C19981l.m26521c(obj6, bool) || obj6 == null) ? null : (C0760o) ((InterfaceC21233l) C25650H.f88184w.f11483b).invoke(obj6);
                Object obj7 = list.get(6);
                String str2 = obj7 != null ? (String) obj7 : null;
                Object obj8 = list.get(7);
                C19981l.m26521c(obj8, bool);
                C4302p c4302p2 = obj8 != null ? (C4302p) interfaceC21233l.invoke(obj8) : null;
                C19981l.m26522d(c4302p2);
                Object obj9 = list.get(8);
                C3069a c3069a = (C19981l.m26521c(obj9, bool) || obj9 == null) ? null : (C3069a) ((InterfaceC21233l) C25650H.f88176o.f11483b).invoke(obj9);
                Object obj10 = list.get(9);
                C3080l c3080l = (C19981l.m26521c(obj10, bool) || obj10 == null) ? null : (C3080l) ((InterfaceC21233l) C25650H.f88173l.f11483b).invoke(obj10);
                Object obj11 = list.get(10);
                C1483c c1483c = C1483c.f4557c;
                C1483c c1483c2 = (C19981l.m26521c(obj11, bool) || obj11 == null) ? null : (C1483c) ((InterfaceC21233l) C25650H.f88156A.f11483b).invoke(obj11);
                Object obj12 = list.get(11);
                C19981l.m26521c(obj12, bool);
                C7017y c7017y2 = obj12 != null ? C19981l.m26521c(obj12, Boolean.FALSE) ? new C7017y(C7017y.f23612i) : new C7017y(C1255m.m2189c(((Integer) obj12).intValue())) : null;
                C19981l.m26522d(c7017y2);
                Object obj13 = list.get(12);
                C3077i c3077i = (C19981l.m26521c(obj13, bool) || obj13 == null) ? null : (C3077i) ((InterfaceC21233l) C25650H.f88172k.f11483b).invoke(obj13);
                Object obj14 = list.get(13);
                C6989e0 c6989e1 = C6989e0.f23546d;
                C3428u c3428u2 = C25650H.f88178q;
                if (!C19981l.m26521c(obj14, bool) && obj14 != null) {
                    c6989e0 = (C6989e0) ((InterfaceC21233l) c3428u2.f11483b).invoke(obj14);
                }
                return new C25654L(c7017y.f23614a, c4302p.f14593a, c0761p2, c0759n, c0760o, (AbstractC0751f) null, str2, c4302p2.f14593a, c3069a, c3080l, c1483c2, c7017y2.f23614a, c3077i, c6989e0, 49184);
        }
    }
}
