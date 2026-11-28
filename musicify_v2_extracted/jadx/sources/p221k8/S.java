package p221k8;

import E1.M;
import N8.d;
import O0.i;
import Rb.n;
import S.C2062f1;
import U.InterfaceC2404d;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class S implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f62164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<MediaEntity> f62165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f62167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Relationship f62168e;

    /* JADX WARN: Multi-variable type inference failed */
    public S(d dVar, List<? extends MediaEntity> list, String str, int i10, Relationship relationship) {
        this.f62164a = dVar;
        this.f62165b = list;
        this.f62166c = str;
        this.f62167d = i10;
        this.f62168e = relationship;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        List<MediaEntity> list;
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(1130182291);
            d dVar = this.f62164a;
            if (dVar != null && (list = this.f62165b) != null && !list.isEmpty()) {
                interfaceC6988n2.P(1130185977);
                String str = this.f62166c;
                boolean zO = interfaceC6988n2.O(str) | interfaceC6988n2.e(this.f62167d);
                Relationship relationship = this.f62168e;
                boolean zC = interfaceC6988n2.C(dVar) | zO | interfaceC6988n2.C(relationship);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    Q q2 = new Q(this.f62166c, this.f62167d, relationship, this.f62164a, null);
                    interfaceC6988n2.t(q2);
                    objA = q2;
                }
                interfaceC6988n2.J();
                V.g(str, (p) objA, interfaceC6988n2);
            }
            interfaceC6988n2.J();
            M.c(C2062f1.f(i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
        }
        return Unit.f62964a;
    }
}
