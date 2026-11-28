package com.apple.android.music.player2;

import com.apple.android.music.R;
import kotlin.Unit;
import p170I.C2098c;
import p170I.C2134o;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5589f1;
import p424U5.C6623G;
import p438V0.C6966L;
import p559b1.C9743d;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23984R1;
import p921w1.C24281v;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.player2.B0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13910B0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f48466a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C2098c<Float, C2134o> f48467b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C13935H.a f48468c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ long f48469d;

    public C13910B0(boolean z10, C2098c<Float, C2134o> c2098c, C13935H.a aVar, long j10) {
        this.f48466a = z10;
        this.f48467b = c2098c;
        this.f48468c = aVar;
        this.f48469d = j10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            boolean z10 = this.f48466a;
            C9743d c9743dM29694b = C23401f.m29694b(z10 ? R.drawable.ic_video_player_forward : R.drawable.ic_video_player_rewind, interfaceC25604n2, 6);
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            interfaceC25604n2.mo31810P(373431295);
            Object objMo31795A = interfaceC25604n2.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C13908A0(0);
                interfaceC25604n2.mo31830t(objMo31795A);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(aVar, false, (InterfaceC21233l) objMo31795A);
            interfaceC25604n2.mo31810P(373433231);
            C2098c<Float, C2134o> c2098c = this.f48467b;
            boolean zMo31797C = interfaceC25604n2.mo31797C(c2098c);
            Object objMo31795A2 = interfaceC25604n2.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6623G(c2098c, 5);
                interfaceC25604n2.mo31830t(objMo31795A2);
            }
            interfaceC25604n2.mo31804J();
            InterfaceC4280i interfaceC4280iM9336a = C6966L.m9336a(interfaceC4280iM30493b, (InterfaceC21233l) objMo31795A2);
            float f10 = this.f48468c.f48544b;
            C23984R1.m30322c(c9743dM29694b, null, C5589f1.m8203n(interfaceC4280iM9336a, f10), this.f48469d, interfaceC25604n2, 48, 0);
            C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_video_player_seek_10_text, interfaceC25604n2, 54), C4303q.m6520s(interfaceC25604n2, z10 ? R.string.ax_video_player_fast_forward : R.string.ax_video_player_rewind), C5589f1.m8203n(aVar, f10), this.f48469d, interfaceC25604n2, 0, 0);
        }
        return Unit.f64582a;
    }
}
