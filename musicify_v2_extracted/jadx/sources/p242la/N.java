package p242la;

import N8.d;
import Rb.I;
import Sb.U1;
import Sb.X;
import U.InterfaceC2404d;
import V.C2528t;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles2.ArtistViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p268mh.C5525w;
import p308oi.a;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class N implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f63651a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f63652b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<String, Boolean> f63653c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArtistViewModel f63654d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63655e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C5328d f63656f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63657g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f63658h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C5525w f63659j;

    public N(d dVar, MediaEntity mediaEntity, Map<String, Boolean> map, ArtistViewModel artistViewModel, String str, C5328d c5328d, String str2, a<Unit> aVar, C5525w c5525w) {
        this.f63651a = dVar;
        this.f63652b = mediaEntity;
        this.f63653c = map;
        this.f63654d = artistViewModel;
        this.f63655e = str;
        this.f63656f = c5328d;
        this.f63657g = str2;
        this.f63658h = aVar;
        this.f63659j = c5525w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            Map<String, Boolean> map = this.f63653c;
            d dVar = this.f63651a;
            MediaEntity mediaEntity = this.f63652b;
            I.d(dVar, mediaEntity, map, interfaceC6988n2, 0);
            InterfaceC7000t0 interfaceC7000t0M = I.m(this.f63654d, interfaceC6988n2);
            boolean zD = I.d(interfaceC6988n2);
            String title = mediaEntity.getTitle();
            boolean zBooleanValue = ((Boolean) interfaceC7000t0M.getValue()).booleanValue();
            boolean zC = C5335f0.C(mediaEntity);
            interfaceC6988n2.P(-792972599);
            C5328d c5328d = this.f63656f;
            boolean zO = interfaceC6988n2.O(c5328d) | interfaceC6988n2.C(mediaEntity);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new U1(c5328d, 1, mediaEntity);
                interfaceC6988n2.t(objA);
            }
            a aVar = (a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-792970391);
            boolean zO2 = interfaceC6988n2.O(c5328d) | interfaceC6988n2.C(mediaEntity);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new C2528t(c5328d, 3, mediaEntity);
                interfaceC6988n2.t(objA2);
            }
            a aVar2 = (a) objA2;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-792968051);
            boolean zO3 = interfaceC6988n2.O(c5328d) | interfaceC6988n2.C(mediaEntity);
            Object objA3 = interfaceC6988n2.A();
            if (zO3 || objA3 == c0912a) {
                objA3 = new X(c5328d, 2, mediaEntity);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            String str = this.f63657g;
            a<Unit> aVar3 = this.f63658h;
            C0.d(new C5382v0(null, null, null, null, this.f63655e, title, aVar, aVar2, (a) objA3, zBooleanValue, zC, zD, str, aVar3, 15), this.f63659j, null, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
