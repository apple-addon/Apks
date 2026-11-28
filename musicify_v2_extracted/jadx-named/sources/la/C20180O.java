package la;

import android.content.res.Configuration;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles2.ArtistViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0335u;
import p116F7.C1313G;
import p116F7.C1343z;
import p282N8.C3932d;
import p368Rb.C5054I;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: la.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20180O implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3932d f65317a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f65318b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map<String, Boolean> f65319c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArtistViewModel f65320d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f65321e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C20227d f65322f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f65323g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21222a<Unit> f65324h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f65325j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f65326k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ C20704w f65327l;

    public C20180O(C3932d c3932d, MediaEntity mediaEntity, Map<String, Boolean> map, ArtistViewModel artistViewModel, String str, C20227d c20227d, String str2, InterfaceC21222a<Unit> interfaceC21222a, boolean z10, boolean z11, C20704w c20704w) {
        this.f65317a = c3932d;
        this.f65318b = mediaEntity;
        this.f65319c = map;
        this.f65320d = artistViewModel;
        this.f65321e = str;
        this.f65322f = c20227d;
        this.f65323g = str2;
        this.f65324h = interfaceC21222a;
        this.f65325j = z10;
        this.f65326k = z11;
        this.f65327l = c20704w;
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
            C3932d c3932d = this.f65317a;
            MediaEntity mediaEntity = this.f65318b;
            C20162I.m26685d(c3932d, mediaEntity, this.f65319c, interfaceC25604n2, 0);
            InterfaceC25623t0 interfaceC25623t0M26694m = C20162I.m26694m(this.f65320d, interfaceC25604n2);
            boolean zM7348d = C5054I.m7348d(interfaceC25604n2);
            String imageUrl = mediaEntity.getImageUrl();
            String title = mediaEntity.getTitle();
            boolean zBooleanValue = ((Boolean) interfaceC25623t0M26694m.getValue()).booleanValue();
            boolean zM26712C = C20236f0.m26712C(mediaEntity);
            interfaceC25604n2.mo31810P(-792938007);
            C20227d c20227d = this.f65322f;
            boolean zMo31809O = interfaceC25604n2.mo31809O(c20227d) | interfaceC25604n2.mo31797C(mediaEntity);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C0335u(c20227d, 3, mediaEntity);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-792935927);
            boolean zMo31809O2 = interfaceC25604n2.mo31809O(c20227d) | interfaceC25604n2.mo31797C(mediaEntity);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31809O2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C1343z(c20227d, 4, mediaEntity);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A2;
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-792933715);
            boolean zMo31809O3 = interfaceC25604n2.mo31809O(c20227d) | interfaceC25604n2.mo31797C(mediaEntity);
            Object objMo31795A3 = interfaceC25604n2.mo31795A();
            if (zMo31809O3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C1313G(c20227d, 2, mediaEntity);
                interfaceC25604n2.mo31830t(objMo31795A3);
            }
            interfaceC25604n2.mo31804J();
            C20292v0 c20292v0 = new C20292v0(null, imageUrl, null, null, this.f65321e, title, interfaceC21222a, interfaceC21222a2, (InterfaceC21222a) objMo31795A3, zBooleanValue, zM26712C, zM7348d, this.f65323g, this.f65324h, 13);
            float f10 = ((Configuration) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenWidthDp;
            boolean z10 = this.f65325j;
            float f11 = f10 * (z10 ? 0.5f : 1.0f);
            boolean z11 = this.f65326k;
            C20704w c20704w = this.f65327l;
            if (z11) {
                interfaceC25604n2.mo31810P(1189263256);
                C20195T0.m26704h(c20704w, c20292v0, f11, EnumC20250i2.Landscape, interfaceC25604n2, 3072);
                interfaceC25604n2.mo31804J();
            } else if (z10) {
                interfaceC25604n2.mo31810P(1189514201);
                C20195T0.m26704h(c20704w, c20292v0, f11, EnumC20250i2.Portrait, interfaceC25604n2, 3072);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-792904695);
                C20145C0.m26681f(c20292v0, c20704w, f11, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
