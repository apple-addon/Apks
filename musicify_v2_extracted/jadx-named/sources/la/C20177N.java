package la;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles2.ArtistViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p282N8.C3932d;
import p368Rb.C5054I;
import p389Sb.C5963U1;
import p389Sb.C5982X;
import p418U.InterfaceC6518d;
import p437V.C6948t;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: la.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20177N implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3932d f65280a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f65281b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map<String, Boolean> f65282c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArtistViewModel f65283d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f65284e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20227d f65285f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f65286g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21222a<Unit> f65287h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C20704w f65288j;

    public C20177N(C3932d c3932d, MediaEntity mediaEntity, Map<String, Boolean> map, ArtistViewModel artistViewModel, String str, C20227d c20227d, String str2, InterfaceC21222a<Unit> interfaceC21222a, C20704w c20704w) {
        this.f65280a = c3932d;
        this.f65281b = mediaEntity;
        this.f65282c = map;
        this.f65283d = artistViewModel;
        this.f65284e = str;
        this.f65285f = c20227d;
        this.f65286g = str2;
        this.f65287h = interfaceC21222a;
        this.f65288j = c20704w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            Map<String, Boolean> map = this.f65282c;
            C3932d c3932d = this.f65280a;
            MediaEntity mediaEntity = this.f65281b;
            C20162I.m26685d(c3932d, mediaEntity, map, interfaceC25604n2, 0);
            InterfaceC25623t0 interfaceC25623t0M26694m = C20162I.m26694m(this.f65283d, interfaceC25604n2);
            boolean zM7348d = C5054I.m7348d(interfaceC25604n2);
            String title = mediaEntity.getTitle();
            boolean zBooleanValue = ((Boolean) interfaceC25623t0M26694m.getValue()).booleanValue();
            boolean zM26712C = C20236f0.m26712C(mediaEntity);
            interfaceC25604n2.mo31810P(-792972599);
            C20227d c20227d = this.f65285f;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c20227d) | interfaceC25604n2.mo31797C(mediaEntity);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C5963U1(c20227d, 1, mediaEntity);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-792970391);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(c20227d) | interfaceC25604n2.mo31797C(mediaEntity);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6948t(c20227d, 3, mediaEntity);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-792968051);
            boolean zMo31809O3 = interfaceC25604n2.mo31809O(c20227d) | interfaceC25604n2.mo31797C(mediaEntity);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C5982X(c20227d, 2, mediaEntity);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            String str = this.f65286g;
            InterfaceC21222a<Unit> interfaceC21222a3 = this.f65287h;
            C20145C0.m26679d(new C20292v0(null, null, null, null, this.f65284e, title, interfaceC21222a, interfaceC21222a2, (InterfaceC21222a) objMo31795A3, zBooleanValue, zM26712C, zM7348d, str, interfaceC21222a3, 15), this.f65288j, null, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
