package p322pc;

import H0.h;
import O1.f;
import X2.s;
import com.apple.android.music.utils.Q0;
import java.util.List;
import kotlin.Unit;
import p027b3.t;
import p027b3.u;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List<Object> f68470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ q<Object, InterfaceC6988n, Integer, Unit> f68471b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f68472c;

    public b0(List list, q qVar, f fVar) {
        this.f68470a = list;
        this.f68471b = qVar;
        this.f68472c = fVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            s.a aVar = s.a.f25535a;
            interfaceC6988n2.P(-1935982165);
            final List<Object> list = this.f68470a;
            boolean zC = interfaceC6988n2.C(list);
            final q<Object, InterfaceC6988n, Integer, Unit> qVar = this.f68471b;
            boolean zO = zC | interfaceC6988n2.O(qVar);
            final f fVar = this.f68472c;
            boolean zO2 = zO | interfaceC6988n2.O(fVar);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new l() { // from class: pc.Y
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        u LazyColumn = (u) obj;
                        kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                        List list2 = list;
                        LazyColumn.a(list2.size(), new Q0(list2, 1), new h(-1708107944, new a0(list2, qVar, fVar, list2), true));
                        LazyColumn.b(Long.MIN_VALUE, C5699c.f68473a);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            t.a(aVar, 0, (l) objA, interfaceC6988n2, 6);
        }
        return Unit.f62964a;
    }
}
