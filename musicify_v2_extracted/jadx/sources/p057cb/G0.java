package p057cb;

import Sb.I4;
import W8.c;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p013ab.f;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class G0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f.e f36707a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<String, Unit> f36708b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l<String, Unit> f36709c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p<Integer, List<? extends MediaEntity>, Unit> f36710d;

    public G0(f.e eVar, l lVar, l lVar2, p pVar) {
        this.f36707a = eVar;
        this.f36708b = lVar;
        this.f36709c = lVar2;
        this.f36710d = pVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        a aVar;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            f.e eVar = this.f36707a;
            String str = eVar.f28957a;
            c cVar = c.f24809c;
            interfaceC6988n2.P(1944221411);
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (eVar.f28960d) {
                interfaceC6988n2.P(1944223529);
                l<String, Unit> lVar = this.f36708b;
                boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.O(eVar);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == c0912a) {
                    objA = new E0(lVar, eVar);
                    interfaceC6988n2.t(objA);
                }
                aVar = (a) objA;
                interfaceC6988n2.J();
            } else {
                aVar = null;
            }
            a aVar2 = aVar;
            interfaceC6988n2.J();
            interfaceC6988n2.P(1944228426);
            l<String, Unit> lVar2 = this.f36709c;
            boolean zO2 = interfaceC6988n2.O(lVar2);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new F0(lVar2);
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            I4.a(null, str, null, eVar.f28958b, cVar, 0, false, false, false, null, null, aVar2, (q) objA2, this.f36710d, false, interfaceC6988n2, 196608, 0, 36813);
        }
        return Unit.f62964a;
    }
}
