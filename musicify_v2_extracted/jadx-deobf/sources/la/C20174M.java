package la;

import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.profiles2.ArtistViewModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.C3932d;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20174M implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3932d f65263a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f65264b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Map<String, Boolean> f65265c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ ArtistViewModel f65266d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f65267e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ String f65268f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ String f65269g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21222a<Unit> f65270h;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ C20227d f65271j;

    public C20174M(C3932d c3932d, MediaEntity mediaEntity, Map<String, Boolean> map, ArtistViewModel artistViewModel, String str, String str2, String str3, InterfaceC21222a<Unit> interfaceC21222a, C20227d c20227d) {
        this.f65263a = c3932d;
        this.f65264b = mediaEntity;
        this.f65265c = map;
        this.f65266d = artistViewModel;
        this.f65267e = str;
        this.f65268f = str2;
        this.f65269g = str3;
        this.f65270h = interfaceC21222a;
        this.f65271j = c20227d;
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
            C20162I.m26685d(this.f65263a, this.f65264b, this.f65265c, interfaceC25604n2, 0);
            C20162I.m26689h(this.f65266d, this.f65264b, this.f65267e, this.f65268f, this.f65269g, this.f65270h, this.f65271j, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
