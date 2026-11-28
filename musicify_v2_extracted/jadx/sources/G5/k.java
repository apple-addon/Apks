package G5;

import Gj.A;
import Sb.T4;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Ticket;
import gk.AbstractC5005c;
import gk.v;
import hk.B;
import hk.C5041x;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import p042bi.H;
import p042bi.y;
import p202ja.Y;
import p242la.C5328d;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5044a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f5045b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f5046c;

    public /* synthetic */ k(Object obj, int i10, Object obj2) {
        this.f5044a = i10;
        this.f5045b = obj;
        this.f5046c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        String[] strArrNames;
        switch (this.f5044a) {
            case 0:
                ((H5.a) ((m) this.f5045b).f5051a).b((j) this.f5046c);
                return Unit.f62964a;
            case 1:
                Y.f60604a.getClass();
                Y.j().h(Y.f60610g, Boolean.TRUE);
                ((InterfaceC7000t0) this.f5046c).setValue(T4.NONE);
                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.bubbleTip;
                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.DISMISS;
                N8.q qVar = (N8.q) this.f5045b;
                if (qVar != null) {
                    ArrayList arrayList = new ArrayList();
                    HashMap map = new HashMap();
                    map.put("id", "PinYourGoToMusic");
                    map.put("locationType", clickTargetType);
                    map.put("locationPosition", 0);
                    map.put("name", "PinYourGoToMusic");
                    arrayList.add(map);
                    com.apple.android.music.metrics.c.h(qVar, clickTargetType, clickActionType, "Close", null, arrayList, null, null, null, null, 512);
                }
                return Unit.f62964a;
            case 2:
                ((p308oi.l) this.f5045b).invoke((p496yb.b) this.f5046c);
                return Unit.f62964a;
            case 3:
                ((p308oi.l) this.f5045b).invoke(A.k0((String) ((InterfaceC7000t0) this.f5046c).getValue()).toString());
                return Unit.f62964a;
            case 4:
                if (((String) ((InterfaceC7000t0) this.f5046c).getValue()).length() == 0) {
                    ((p308oi.a) this.f5045b).invoke();
                }
                return Unit.f62964a;
            case 5:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                AbstractC5005c abstractC5005c = (AbstractC5005c) this.f5046c;
                gk.i iVar = abstractC5005c.f58900a;
                p088dk.e eVar = (p088dk.e) this.f5045b;
                B.d(eVar, abstractC5005c);
                int iD = eVar.d();
                for (int i10 = 0; i10 < iD; i10++) {
                    List<Annotation> listF = eVar.f(i10);
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj : listF) {
                        if (obj instanceof v) {
                            arrayList2.add(obj);
                        }
                    }
                    v vVar = (v) p042bi.v.B0(arrayList2);
                    if (vVar != null && (strArrNames = vVar.names()) != null) {
                        for (String str : strArrNames) {
                            String str2 = kotlin.jvm.internal.l.c(eVar.getKind(), dk.i.b.f56975a) ? "enum value" : "property";
                            if (linkedHashMap.containsKey(str)) {
                                String message = "The suggested name '" + str + "' for " + str2 + ' ' + eVar.e(i10) + " is already one of the names for " + str2 + ' ' + eVar.e(((Number) H.q(str, linkedHashMap)).intValue()) + " in " + eVar;
                                kotlin.jvm.internal.l.g(message, "message");
                                throw new C5041x(message);
                            }
                            linkedHashMap.put(str, Integer.valueOf(i10));
                        }
                    }
                }
                return linkedHashMap.isEmpty() ? y.f36259a : linkedHashMap;
            case 6:
                ((p308oi.l) this.f5045b).invoke((Ticket) this.f5046c);
                return Unit.f62964a;
            default:
                ((C5328d) this.f5045b).f63897f.invoke((MediaEntity) this.f5046c);
                return Unit.f62964a;
        }
    }
}
