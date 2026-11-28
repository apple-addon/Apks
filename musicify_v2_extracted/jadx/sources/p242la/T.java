package p242la;

import G5.f;
import N8.d;
import R4.i;
import Rb.A;
import Ta.V;
import U.InterfaceC2404d;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p268mh.C5525w;
import p308oi.q;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class T implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f63735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f63736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f63737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Relationship f63738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ A f63739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C5525w f63740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C5328d f63741g;

    public T(d dVar, int i10, String str, Relationship relationship, A a10, C5525w c5525w, C5328d c5328d) {
        this.f63735a = dVar;
        this.f63736b = i10;
        this.f63737c = str;
        this.f63738d = relationship;
        this.f63739e = a10;
        this.f63740f = c5525w;
        this.f63741g = c5328d;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            StringBuilder sb2 = new StringBuilder("featured/FEATURED_CONTENT#");
            int i10 = this.f63736b;
            sb2.append(i10);
            I.f(this.f63735a, sb2.toString(), this.f63736b, this.f63737c, interfaceC6988n2, 0);
            interfaceC6988n2.P(-672020445);
            boolean zO = interfaceC6988n2.O(this.f63738d) | interfaceC6988n2.e(i10) | interfaceC6988n2.O(this.f63737c);
            A a10 = this.f63739e;
            boolean zO2 = zO | interfaceC6988n2.O(a10);
            Object objA = interfaceC6988n2.A();
            if (zO2 || objA == InterfaceC6988n.a.f86081a) {
                C5328d c5328d = this.f63741g;
                String str = this.f63737c;
                S s10 = new S(c5328d, str, i10);
                Relationship relationship = this.f63738d;
                M1 m10 = new M1(relationship, str, a10, s10, new V(c5328d, i10, relationship), new i(c5328d, 11), new f(c5328d, 9));
                interfaceC6988n2.t(m10);
                objA = m10;
            }
            interfaceC6988n2.J();
            B1.a((M1) objA, this.f63740f, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
