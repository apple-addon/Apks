package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.utils.C15493F;
import com.apple.android.music.utils.C15582q0;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p112F3.C1255m;
import p282N8.C3932d;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5589f1;
import p389Sb.C6000Z3;
import p418U.InterfaceC6518d;
import p438V0.C7017y;
import p558b0.C9590D;
import p568bc.C9927l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19737P implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaEntity f63727a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f63728b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC21233l<MediaEntity, Unit> f63729c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C3932d f63730d;

    /* JADX WARN: Multi-variable type inference failed */
    public C19737P(MediaEntity mediaEntity, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l, InterfaceC21233l<? super MediaEntity, Unit> interfaceC21233l2, C3932d c3932d) {
        this.f63727a = mediaEntity;
        this.f63728b = interfaceC21233l;
        this.f63729c = interfaceC21233l2;
        this.f63730d = c3932d;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            final MediaEntity mediaEntity = this.f63727a;
            String artworkBGColor = mediaEntity.getArtworkBGColor();
            C7017y c7017y = artworkBGColor != null ? new C7017y(C1255m.m2189c(C15493F.m19335o(artworkBGColor))) : null;
            C6000Z3.m8386a(null, C4303q.m6520s(interfaceC25604n2, R.string.set_list_shelf_header), null, false, null, interfaceC25604n2, 24576, 45);
            String imageUrl = mediaEntity.getImageUrl();
            int iM19468c = C15582q0.m19468c(mediaEntity);
            String title = mediaEntity.getTitle();
            String subtitle = mediaEntity.getSubtitle();
            interfaceC25604n2.mo31810P(798680144);
            InterfaceC21233l<MediaEntity, Unit> interfaceC21233l = this.f63728b;
            boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31797C(mediaEntity);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C9590D(interfaceC21233l, 1, mediaEntity);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(798685427);
            final InterfaceC21233l<MediaEntity, Unit> interfaceC21233l2 = this.f63729c;
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21233l2) | interfaceC25604n2.mo31797C(mediaEntity);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new InterfaceC21222a() { // from class: k8.N
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        interfaceC21233l2.invoke(mediaEntity);
                        return Unit.f64582a;
                    }
                };
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            C19780c2.m26301a(null, imageUrl, c7017y, iM19468c, title, subtitle, interfaceC21222a, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 0);
            C0953M.m1662c(C5589f1.m8195f(InterfaceC4280i.a.f14547a, ((C9927l) interfaceC25604n2.mo31835y(C5068n.f17224c)).f36376h), interfaceC25604n2);
            C3932d c3932d = this.f63730d;
            if (c3932d != null) {
                String id2 = mediaEntity.getId();
                interfaceC25604n2.mo31810P(798698194);
                boolean zMo31797C = interfaceC25604n2.mo31797C(mediaEntity) | interfaceC25604n2.mo31797C(c3932d);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C19734O(mediaEntity, c3932d, null);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31754g(id2, (InterfaceC21237p) objMo31795A3, interfaceC25604n2);
            }
        }
        return Unit.f64582a;
    }
}
