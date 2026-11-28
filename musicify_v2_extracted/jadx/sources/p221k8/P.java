package p221k8;

import E1.M;
import F3.m;
import N8.d;
import O0.i;
import Rb.n;
import S.C2062f1;
import Sb.Z3;
import U.InterfaceC2404d;
import V0.C2558y;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.C4170q0;
import com.apple.android.music.utils.F;
import kotlin.Unit;
import p024b0.D;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class P implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f62117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l<MediaEntity, Unit> f62118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ l<MediaEntity, Unit> f62119c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f62120d;

    /* JADX WARN: Multi-variable type inference failed */
    public P(MediaEntity mediaEntity, l<? super MediaEntity, Unit> lVar, l<? super MediaEntity, Unit> lVar2, d dVar) {
        this.f62117a = mediaEntity;
        this.f62118b = lVar;
        this.f62119c = lVar2;
        this.f62120d = dVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            final MediaEntity mediaEntity = this.f62117a;
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C2558y c2558y = artworkBGColor != null ? new C2558y(m.c(F.o(artworkBGColor))) : null;
            Z3.a(null, O1.q.s(interfaceC6988n2, R.string.set_list_shelf_header), null, false, null, interfaceC6988n2, 24576, 45);
            String imageUrl = mediaEntity.getImageUrl();
            int iC = C4170q0.c(mediaEntity);
            String title = mediaEntity.getTitle();
            String subtitle = mediaEntity.getSubtitle();
            interfaceC6988n2.P(798680144);
            l<MediaEntity, Unit> lVar = this.f62118b;
            boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.C(mediaEntity);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new D(lVar, 1, mediaEntity);
                interfaceC6988n2.t(objA);
            }
            a aVar = (a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(798685427);
            final l<MediaEntity, Unit> lVar2 = this.f62119c;
            boolean zO2 = interfaceC6988n2.O(lVar2) | interfaceC6988n2.C(mediaEntity);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new a() { // from class: k8.N
                    @Override // p308oi.a
                    public final Object invoke() {
                        lVar2.invoke(mediaEntity);
                        return Unit.f62964a;
                    }
                };
                interfaceC6988n2.t(objA2);
            }
            interfaceC6988n2.J();
            c2.a(null, imageUrl, c2558y, iC, title, subtitle, aVar, (a) objA2, interfaceC6988n2, 0);
            M.c(C2062f1.f(i.a.f14365a, ((p036bc.l) interfaceC6988n2.y(n.f17008c)).f35823h), interfaceC6988n2);
            d dVar = this.f62120d;
            if (dVar != null) {
                String id2 = mediaEntity.getId();
                interfaceC6988n2.P(798698194);
                boolean zC = interfaceC6988n2.C(mediaEntity) | interfaceC6988n2.C(dVar);
                Object objA3 = interfaceC6988n2.A();
                if (zC || objA3 == c0912a) {
                    objA3 = new O(mediaEntity, dVar, null);
                    interfaceC6988n2.t(objA3);
                }
                interfaceC6988n2.J();
                V.g(id2, (p) objA3, interfaceC6988n2);
            }
        }
        return Unit.f62964a;
    }
}
