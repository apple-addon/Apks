package p242la;

import N8.d;
import Rb.A;
import Sb.I4;
import U.InterfaceC2404d;
import W8.c;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class Y implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ C5328d f63816H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f63817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63818b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63819c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f63820d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63821e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Relationship f63822f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Relationship f63823g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f63824h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ Map<String, List<String>> f63825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f63826k;
    public final /* synthetic */ c l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final /* synthetic */ int f63827x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final /* synthetic */ Object f63828y;

    /* JADX WARN: Multi-variable type inference failed */
    public Y(d dVar, String str, int i10, String str2, String str3, Relationship relationship, Relationship relationship2, String str4, Map<String, ? extends List<String>> map, List<? extends MediaEntity> list, c cVar, int i11, List<? extends MediaEntity> list2, C5328d c5328d) {
        this.f63817a = dVar;
        this.f63818b = str;
        this.f63819c = i10;
        this.f63820d = str2;
        this.f63821e = str3;
        this.f63822f = relationship;
        this.f63823g = relationship2;
        this.f63824h = str4;
        this.f63825j = map;
        this.f63826k = list;
        this.l = cVar;
        this.f63827x = i11;
        this.f63828y = list2;
        this.f63816H = c5328d;
    }

    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object, java.util.List] */
    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            String str = this.f63818b;
            I.f(this.f63817a, str == null ? "" : str, this.f63819c, this.f63820d, interfaceC6988n2, 0);
            interfaceC6988n2.P(766414760);
            final String str2 = this.f63821e;
            boolean zO = interfaceC6988n2.O(str2);
            final Relationship relationship = this.f63822f;
            boolean zO2 = zO | interfaceC6988n2.O(relationship) | interfaceC6988n2.O(this.f63823g);
            final String str3 = this.f63820d;
            boolean zO3 = zO2 | interfaceC6988n2.O(str3);
            String str4 = this.f63824h;
            boolean zO4 = zO3 | interfaceC6988n2.O(str4);
            Map<String, List<String>> map = this.f63825j;
            boolean zO5 = zO4 | interfaceC6988n2.O(map);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO5 || objA == c0912a) {
                final Relationship relationship2 = this.f63823g;
                final String str5 = this.f63820d;
                final C5328d c5328d = this.f63816H;
                final Relationship relationship3 = this.f63822f;
                final String str6 = this.f63824h;
                final Map<String, List<String>> map2 = this.f63825j;
                objA = new a() { // from class: la.V
                    @Override // p308oi.a
                    public final Object invoke() {
                        c5328d.f63898g.a(str2, relationship3, relationship2, str5, str6, map2);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            a aVar = (a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(766423887);
            boolean zO6 = interfaceC6988n2.O(str2) | interfaceC6988n2.O(str3);
            final int i10 = this.f63819c;
            boolean zE = zO6 | interfaceC6988n2.e(i10);
            Object objA2 = interfaceC6988n2.A();
            final C5328d c5328d2 = this.f63816H;
            if (zE || objA2 == c0912a) {
                objA2 = new q() { // from class: la.W
                    @Override // p308oi.q
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        Integer num2 = (Integer) obj;
                        num2.getClass();
                        List list = (List) obj2;
                        l.g(list, "list");
                        l.g((ClickEvent.ClickTargetType) obj3, "<unused var>");
                        c5328d2.f63899h.k(str2, str3, list, Integer.valueOf(i10), num2);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            q qVar = (q) objA2;
            interfaceC6988n2.J();
            interfaceC6988n2.P(766433342);
            boolean zE2 = interfaceC6988n2.e(i10) | interfaceC6988n2.O(relationship);
            Object objA3 = interfaceC6988n2.A();
            if (zE2 || objA3 == c0912a) {
                objA3 = new p() { // from class: la.X
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        Integer num2 = (Integer) obj;
                        int iIntValue2 = num2.intValue();
                        List list = (List) obj2;
                        l.g(list, "list");
                        c5328d2.f63900i.invoke(Integer.valueOf(i10), relationship, list.get(iIntValue2), num2);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA3);
            }
            p pVar = (p) objA3;
            interfaceC6988n2.J();
            interfaceC6988n2.P(766442116);
            boolean zO7 = interfaceC6988n2.O(str2) | interfaceC6988n2.O(map);
            Object objA4 = interfaceC6988n2.A();
            if (zO7 || objA4 == c0912a) {
                objA4 = new A(str2, map);
                interfaceC6988n2.t(objA4);
            }
            A a10 = (A) objA4;
            interfaceC6988n2.J();
            boolean zEquals = str2.equals("MORE_TO_HEAR");
            String str7 = str == null ? str2 : str;
            List<MediaEntity> list = this.f63826k;
            if (!I.l(relationship, str4, list.size(), this.f63828y.size())) {
                aVar = null;
            }
            I4.a(null, this.f63820d, null, list, this.l, this.f63827x, zEquals, false, false, str7, a10, aVar, qVar, pVar, false, interfaceC6988n2, 100663296, 0, 33293);
        }
        return Unit.f62964a;
    }
}
