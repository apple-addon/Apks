package I;

import V0.C2558y;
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
import p507z1.C7015c;
import p507z1.C7036y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class J0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6618a;

    public /* synthetic */ J0(int i10) {
        this.f6618a = i10;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0282  */
    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        String str;
        float fPow;
        switch (this.f6618a) {
            case 0:
                ((p308oi.a) obj).invoke();
                return Unit.f62964a;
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
                return ServiceProductViewKt.ServiceProductView$lambda$1$lambda$0((gk.z) obj);
            case 9:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("DELETE FROM cached_entity");
                try {
                    cVarJ0.H0();
                    return Unit.f62964a;
                } finally {
                    cVarJ0.close();
                }
            case 10:
                p447w1.H.r((p447w1.L) obj);
                return Unit.f62964a;
            case 11:
                return Boolean.valueOf(!(((C7015c.a) obj) instanceof C7036y));
            default:
                kotlin.jvm.internal.l.e(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list = (List) obj;
                Object obj2 = list.get(0);
                int i11 = C2558y.f23312j;
                L0.u uVar = p507z1.H.f86247a;
                Boolean bool = Boolean.FALSE;
                kotlin.jvm.internal.l.c(obj2, bool);
                V0.e0 e0Var = null;
                C2558y c2558y = obj2 != null ? kotlin.jvm.internal.l.c(obj2, Boolean.FALSE) ? new C2558y(C2558y.f23311i) : new C2558y(F3.m.c(((Integer) obj2).intValue())) : null;
                kotlin.jvm.internal.l.d(c2558y);
                Object obj3 = list.get(1);
                O1.r[] rVarArr = O1.p.f14408b;
                p507z1.I i12 = p507z1.H.f86268x;
                kotlin.jvm.internal.l.c(obj3, bool);
                p308oi.l<Object, Object> lVar = i12.f86275b;
                O1.p pVar = obj3 != null ? (O1.p) lVar.invoke(obj3) : null;
                kotlin.jvm.internal.l.d(pVar);
                Object obj4 = list.get(2);
                D1.p pVar2 = D1.p.f2515b;
                D1.p pVar3 = (kotlin.jvm.internal.l.c(obj4, bool) || obj4 == null) ? null : (D1.p) ((p308oi.l) p507z1.H.f86259n.f11357b).invoke(obj4);
                Object obj5 = list.get(3);
                D1.n nVar = (kotlin.jvm.internal.l.c(obj5, bool) || obj5 == null) ? null : (D1.n) ((p308oi.l) p507z1.H.f86267v.f11357b).invoke(obj5);
                Object obj6 = list.get(4);
                D1.o oVar = (kotlin.jvm.internal.l.c(obj6, bool) || obj6 == null) ? null : (D1.o) ((p308oi.l) p507z1.H.w.f11357b).invoke(obj6);
                Object obj7 = list.get(6);
                String str2 = obj7 != null ? (String) obj7 : null;
                Object obj8 = list.get(7);
                kotlin.jvm.internal.l.c(obj8, bool);
                O1.p pVar4 = obj8 != null ? (O1.p) lVar.invoke(obj8) : null;
                kotlin.jvm.internal.l.d(pVar4);
                Object obj9 = list.get(8);
                K1.a aVar = (kotlin.jvm.internal.l.c(obj9, bool) || obj9 == null) ? null : (K1.a) ((p308oi.l) p507z1.H.f86260o.f11357b).invoke(obj9);
                Object obj10 = list.get(9);
                K1.l lVar2 = (kotlin.jvm.internal.l.c(obj10, bool) || obj10 == null) ? null : (K1.l) ((p308oi.l) p507z1.H.l.f11357b).invoke(obj10);
                Object obj11 = list.get(10);
                G1.c cVar = G1.c.f4537c;
                G1.c cVar2 = (kotlin.jvm.internal.l.c(obj11, bool) || obj11 == null) ? null : (G1.c) ((p308oi.l) p507z1.H.f86241A.f11357b).invoke(obj11);
                Object obj12 = list.get(11);
                kotlin.jvm.internal.l.c(obj12, bool);
                C2558y c2558y2 = obj12 != null ? kotlin.jvm.internal.l.c(obj12, Boolean.FALSE) ? new C2558y(C2558y.f23311i) : new C2558y(F3.m.c(((Integer) obj12).intValue())) : null;
                kotlin.jvm.internal.l.d(c2558y2);
                Object obj13 = list.get(12);
                K1.i iVar = (kotlin.jvm.internal.l.c(obj13, bool) || obj13 == null) ? null : (K1.i) ((p308oi.l) p507z1.H.f86257k.f11357b).invoke(obj13);
                Object obj14 = list.get(13);
                V0.e0 e0Var2 = V0.e0.f23245d;
                L0.u uVar2 = p507z1.H.f86262q;
                if (!kotlin.jvm.internal.l.c(obj14, bool) && obj14 != null) {
                    e0Var = (V0.e0) ((p308oi.l) uVar2.f11357b).invoke(obj14);
                }
                return new p507z1.L(c2558y.f23313a, pVar.f14410a, pVar3, nVar, oVar, (D1.f) null, str2, pVar4.f14410a, aVar, lVar2, cVar2, c2558y2.f23313a, iVar, e0Var, 49184);
        }
    }
}
