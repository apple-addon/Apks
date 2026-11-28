package p135G5;

import bi.C10056H;
import bi.C10083v;
import bi.C10086y;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Ticket;
import com.apple.android.music.metrics.C13332c;
import dk.AbstractC18181i;
import dk.InterfaceC18177e;
import hk.C18969B;
import hk.C19018x;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import la.C20227d;
import p149Gj.C1708A;
import p156H5.InterfaceC1899a;
import p282N8.InterfaceC3945q;
import p389Sb.EnumC5959T4;
import p660gk.AbstractC18808c;
import p660gk.C18814i;
import p660gk.InterfaceC18827v;
import p712ja.C19412Y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p974yb.C25370b;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: G5.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1555k implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f5082a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f5083b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f5084c;

    public /* synthetic */ C1555k(Object obj, int i10, Object obj2) {
        this.f5082a = i10;
        this.f5083b = obj;
        this.f5084c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        String[] strArrNames;
        switch (this.f5082a) {
            case 0:
                ((InterfaceC1899a) ((C1557m) this.f5083b).f5089a).mo3205b((C1554j) this.f5084c);
                return Unit.f64582a;
            case 1:
                C19412Y.f62180a.getClass();
                C19412Y.m25741j().m25683h(C19412Y.f62186g, Boolean.TRUE);
                ((InterfaceC25623t0) this.f5084c).setValue(EnumC5959T4.NONE);
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.bubbleTip;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                InterfaceC3945q interfaceC3945q = (InterfaceC3945q) this.f5083b;
                if (interfaceC3945q != null) {
                    ArrayList arrayList = new ArrayList();
                    HashMap map = new HashMap();
                    map.put("id", "PinYourGoToMusic");
                    map.put("locationType", clickTargetType);
                    map.put("locationPosition", 0);
                    map.put("name", "PinYourGoToMusic");
                    arrayList.add(map);
                    C13332c.m16937h(interfaceC3945q, clickTargetType, clickActionType, "Close", null, arrayList, null, null, null, null, 512);
                }
                return Unit.f64582a;
            case 2:
                ((InterfaceC21233l) this.f5083b).invoke((C25370b) this.f5084c);
                return Unit.f64582a;
            case 3:
                ((InterfaceC21233l) this.f5083b).invoke(C1708A.m2880k0((String) ((InterfaceC25623t0) this.f5084c).getValue()).toString());
                return Unit.f64582a;
            case 4:
                if (((String) ((InterfaceC25623t0) this.f5084c).getValue()).length() == 0) {
                    ((InterfaceC21222a) this.f5083b).invoke();
                }
                return Unit.f64582a;
            case 5:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AbstractC18808c abstractC18808c = (AbstractC18808c) this.f5084c;
                C18814i c18814i = abstractC18808c.f60460a;
                InterfaceC18177e interfaceC18177e = (InterfaceC18177e) this.f5083b;
                C18969B.m25168d(interfaceC18177e, abstractC18808c);
                int iMo24197d = interfaceC18177e.mo24197d();
                for (int i10 = 0; i10 < iMo24197d; i10++) {
                    List<Annotation> listMo24199f = interfaceC18177e.mo24199f(i10);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listMo24199f) {
                        if (obj instanceof InterfaceC18827v) {
                            arrayList2.add(obj);
                        }
                    }
                    InterfaceC18827v interfaceC18827v = (InterfaceC18827v) C10083v.m14415B0(arrayList2);
                    if (interfaceC18827v != null && (strArrNames = interfaceC18827v.names()) != null) {
                        for (String str : strArrNames) {
                            String str2 = C19981l.m26521c(interfaceC18177e.getKind(), AbstractC18181i.b.f58487a) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                String message = "The suggested name '" + str + "' for " + str2 + ' ' + interfaceC18177e.mo24198e(i10) + " is already one of the names for " + str2 + ' ' + interfaceC18177e.mo24198e(((Number) C10056H.m14322q(str, linkedHashMap)).intValue()) + " in " + interfaceC18177e;
                                C19981l.m26525g(message, "message");
                                throw new C19018x(message);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i10));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? C10086y.f36820a : linkedHashMap;
            case 6:
                ((InterfaceC21233l) this.f5083b).invoke((Ticket) this.f5084c);
                return Unit.f64582a;
            default:
                ((C20227d) this.f5083b).f65531f.invoke((MediaEntity) this.f5084c);
                return Unit.f64582a;
        }
    }
}
