package la;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.H */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20159H implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f65181a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ MediaEntity f65182b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C20266m2 f65183c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f65184d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ float f65185e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f65186f;

    public C20159H(boolean z10, MediaEntity mediaEntity, C20266m2 c20266m2, String str, float f10, boolean z11) {
        this.f65181a = z10;
        this.f65182b = mediaEntity;
        this.f65183c = c20266m2;
        this.f65184d = str;
        this.f65185e = f10;
        this.f65186f = z11;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            boolean z10 = this.f65181a;
            C20266m2 c20266m2 = this.f65183c;
            if (z10) {
                interfaceC25604n2.mo31810P(441284600);
                EnumC20250i2 enumC20250i2 = EnumC20250i2.Landscape;
                C20162I.m26688g(this.f65185e, 3072, this.f65182b, this.f65184d, enumC20250i2, c20266m2, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else if (this.f65186f) {
                interfaceC25604n2.mo31810P(441289335);
                EnumC20250i2 enumC20250i3 = EnumC20250i2.Portrait;
                C20162I.m26688g(this.f65185e, 3072, this.f65182b, this.f65184d, enumC20250i3, c20266m2, interfaceC25604n2);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(441293118);
                C20162I.m26686e(this.f65182b, c20266m2.f65714a, this.f65184d, this.f65185e, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
