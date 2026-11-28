package p731k8;

import ai.C8537n;
import android.content.Context;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.InterfaceC3945q;
import p295O1.C4303q;
import p710j8.C19361x;
import p710j8.C19363z;
import p710j8.EnumC19362y;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C24167p1;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: k8.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19778c0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC25623t0<C19361x> f63940a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24167p1 f63941b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC3945q f63942c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Context f63943d;

    public C19778c0(InterfaceC25623t0 interfaceC25623t0, C24167p1 c24167p1, InterfaceC3945q interfaceC3945q, Context context) {
        this.f63940a = interfaceC25623t0;
        this.f63941b = c24167p1;
        this.f63942c = interfaceC3945q;
        this.f63943d = context;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        C19361x c19361xM25670e;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            for (final EnumC19362y type : EnumC19362y.m25664a()) {
                interfaceC25604n2.mo31810P(2129169727);
                boolean zMo31809O = interfaceC25604n2.mo31809O(type);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == c26305a) {
                    C19981l.m26525g(type, "type");
                    int i10 = C19363z.a.f61929a[type.ordinal()];
                    if (i10 == 1) {
                        c19361xM25670e = C19363z.m25670e();
                    } else if (i10 == 2) {
                        c19361xM25670e = C19363z.m25671f();
                    } else if (i10 == 3) {
                        c19361xM25670e = C19363z.m25669d();
                    } else if (i10 == 4) {
                        c19361xM25670e = C19363z.m25667b();
                    } else {
                        if (i10 != 5) {
                            throw new C8537n();
                        }
                        c19361xM25670e = C19363z.m25668c();
                    }
                    objMo31795A = c19361xM25670e;
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                final C19361x c19361x = (C19361x) objMo31795A;
                interfaceC25604n2.mo31804J();
                Pair<Long, Long> pair = c19361x.f61925a;
                final InterfaceC25623t0<C19361x> interfaceC25623t0 = this.f63940a;
                C19361x value = interfaceC25623t0.getValue();
                final boolean zEquals = pair.equals(value != null ? value.f61925a : null);
                String strM6520s = C4303q.m6520s(interfaceC25604n2, type.m25665e());
                interfaceC25604n2.mo31810P(2129180556);
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC25623t0) | interfaceC25604n2.mo31813c(zEquals);
                final C24167p1 c24167p1 = this.f63941b;
                boolean zMo31809O3 = zMo31809O2 | interfaceC25604n2.mo31809O(c24167p1) | interfaceC25604n2.mo31809O(c19361x);
                final InterfaceC3945q interfaceC3945q = this.f63942c;
                boolean zMo31797C = zMo31809O3 | interfaceC25604n2.mo31797C(interfaceC3945q);
                final Context context = this.f63943d;
                boolean zMo31797C2 = zMo31797C | interfaceC25604n2.mo31797C(context) | interfaceC25604n2.mo31809O(type);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new InterfaceC21222a() { // from class: k8.b0
                        @Override // p803oi.InterfaceC21222a
                        public final Object invoke() {
                            C19361x c19361x2;
                            C24167p1 c24167p2 = c24167p1;
                            if (zEquals) {
                                c19361x2 = null;
                                c24167p2.m30419f(null, null);
                            } else {
                                c19361x2 = c19361x;
                                Pair<Long, Long> pair2 = c19361x2.f61925a;
                                c24167p2.m30419f(Long.valueOf(pair2.getFirst().longValue()), Long.valueOf(pair2.getSecond().longValue()));
                                ClickEvent.ClickTargetType clickTargetType = ClickEvent.ClickTargetType.button;
                                ClickEvent.ClickActionType clickActionType = ClickEvent.ClickActionType.SELECT;
                                String string = context.getString(type.m25665e());
                                C19981l.m26524f(string, "getString(...)");
                                C13332c.m16937h(interfaceC3945q, clickTargetType, clickActionType, "dateSpanPicker_".concat(string), null, null, null, null, null, null, 1008);
                            }
                            interfaceC25623t0.setValue(c19361x2);
                            return Unit.f64582a;
                        }
                    };
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C19843u0.m26327a(strM6520s, zEquals, (InterfaceC21222a) objMo31795A2, null, interfaceC25604n2, 0, 8);
            }
        }
        return Unit.f64582a;
    }
}
