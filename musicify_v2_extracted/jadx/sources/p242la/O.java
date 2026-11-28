package p242la;

import Ba.C0977u;
import F7.G;
import F7.z;
import N8.d;
import Rb.I;
import U.InterfaceC2404d;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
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
public final class O implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f63686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f63687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<String, Boolean> f63688c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArtistViewModel f63689d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f63690e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C5328d f63691f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63692g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f63693h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ boolean f63694j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ boolean f63695k;
    public final /* synthetic */ C5525w l;

    public O(d dVar, MediaEntity mediaEntity, Map<String, Boolean> map, ArtistViewModel artistViewModel, String str, C5328d c5328d, String str2, a<Unit> aVar, boolean z10, boolean z11, C5525w c5525w) {
        this.f63686a = dVar;
        this.f63687b = mediaEntity;
        this.f63688c = map;
        this.f63689d = artistViewModel;
        this.f63690e = str;
        this.f63691f = c5328d;
        this.f63692g = str2;
        this.f63693h = aVar;
        this.f63694j = z10;
        this.f63695k = z11;
        this.l = c5525w;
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
            d dVar = this.f63686a;
            MediaEntity mediaEntity = this.f63687b;
            I.d(dVar, mediaEntity, this.f63688c, interfaceC6988n2, 0);
            InterfaceC7000t0 interfaceC7000t0M = I.m(this.f63689d, interfaceC6988n2);
            boolean zD = I.d(interfaceC6988n2);
            String imageUrl = mediaEntity.getImageUrl();
            String title = mediaEntity.getTitle();
            boolean zBooleanValue = ((Boolean) interfaceC7000t0M.getValue()).booleanValue();
            boolean zC = C5335f0.C(mediaEntity);
            interfaceC6988n2.P(-792938007);
            C5328d c5328d = this.f63691f;
            boolean zO = interfaceC6988n2.O(c5328d) | interfaceC6988n2.C(mediaEntity);
            Object objA = interfaceC6988n2.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                objA = new C0977u(c5328d, 3, mediaEntity);
                interfaceC6988n2.t(objA);
            }
            a aVar = (a) objA;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-792935927);
            boolean zO2 = interfaceC6988n2.O(c5328d) | interfaceC6988n2.C(mediaEntity);
            Object objA2 = interfaceC6988n2.A();
            if (zO2 || objA2 == c0912a) {
                objA2 = new z(c5328d, 4, mediaEntity);
                interfaceC6988n2.t(objA2);
            }
            a aVar2 = (a) objA2;
            interfaceC6988n2.J();
            interfaceC6988n2.P(-792933715);
            boolean zO3 = interfaceC6988n2.O(c5328d) | interfaceC6988n2.C(mediaEntity);
            Object objA3 = interfaceC6988n2.A();
            if (zO3 || objA3 == c0912a) {
                objA3 = new G(c5328d, 2, mediaEntity);
                interfaceC6988n2.t(objA3);
            }
            interfaceC6988n2.J();
            C5382v0 c5382v0 = new C5382v0(null, imageUrl, null, null, this.f63690e, title, aVar, aVar2, (a) objA3, zBooleanValue, zC, zD, this.f63692g, this.f63693h, 13);
            float f10 = ((Configuration) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29971a)).screenWidthDp;
            boolean z10 = this.f63694j;
            float f11 = f10 * (z10 ? 0.5f : 1.0f);
            boolean z11 = this.f63695k;
            C5525w c5525w = this.l;
            if (z11) {
                interfaceC6988n2.P(1189263256);
                T0.h(c5525w, c5382v0, f11, i2.Landscape, interfaceC6988n2, 3072);
                interfaceC6988n2.J();
            } else if (z10) {
                interfaceC6988n2.P(1189514201);
                T0.h(c5525w, c5382v0, f11, i2.Portrait, interfaceC6988n2, 3072);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-792904695);
                C0.f(c5382v0, c5525w, f11, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            }
        }
        return Unit.f62964a;
    }
}
