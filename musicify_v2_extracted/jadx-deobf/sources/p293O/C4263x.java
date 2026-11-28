package p293O;

import kotlin.Unit;
import kotlin.jvm.internal.C19960B;
import p292Nj.C4130u0;
import p292Nj.InterfaceC4124r0;
import p683i1.C19081x;
import p803oi.InterfaceC21233l;
import p807p0.InterfaceC21301E;
import p807p0.InterfaceC21354q;

/* JADX INFO: renamed from: O.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4263x implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f14486a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f14487b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f14488c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f14489d;

    public /* synthetic */ C4263x(C4260w c4260w, C4146B1 c4146b1, InterfaceC4124r0 interfaceC4124r0, InterfaceC4145B0 interfaceC4145B0) {
        this.f14487b = c4260w;
        this.f14488c = interfaceC4124r0;
        this.f14489d = interfaceC4145B0;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        switch (this.f14486a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                C4260w c4260w = (C4260w) this.f14487b;
                float f10 = c4260w.f14459Q ? 1.0f : -1.0f;
                C4232m1 c4232m1 = c4260w.f14458M;
                float fM6392g = c4232m1.m6392g(c4232m1.m6390e(((InterfaceC4145B0) this.f14489d).mo6306a(c4232m1.m6390e(c4232m1.m6393h(f10 * fFloatValue))))) * f10;
                if (Math.abs(fM6392g) < Math.abs(fFloatValue)) {
                    C4130u0.m6262f((InterfaceC4124r0) this.f14488c, "Scroll animation cancelled because scroll was not consumed (" + fM6392g + " < " + fFloatValue + ')');
                }
                break;
            default:
                C19081x c19081x = (C19081x) obj;
                if (((InterfaceC21354q) this.f14487b).mo26988d(c19081x.f61095c, (InterfaceC21301E) this.f14488c)) {
                    c19081x.m25297a();
                    ((C19960B) this.f14489d).f64583a = true;
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C4263x(InterfaceC21354q interfaceC21354q, InterfaceC21301E interfaceC21301E, C19960B c19960b) {
        this.f14487b = interfaceC21354q;
        this.f14488c = interfaceC21301E;
        this.f14489d = c19960b;
    }
}
