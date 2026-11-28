package p389Sb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p377S.C5589f1;
import p803oi.InterfaceC21237p;
import p888u1.C23398c;
import p920w0.C23984R1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Sb.Z1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5998Z1 {
    /* JADX INFO: renamed from: a */
    public static final void m8385a(final InterfaceC4280i interfaceC4280i, final long j10, float f10, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        float fM19302h;
        final float f11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2073821948);
        int i12 = i10 | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | (c25613qMo31819i.mo31816f(j10) ? 32 : 16) | 128;
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            f11 = f10;
        } else {
            c25613qMo31819i.m31941z0();
            if ((i10 & 1) == 0 || c25613qMo31819i.m31925g0()) {
                i11 = i12 & (-897);
                fM19302h = ExtensionsKt.m19302h(C5984X1.f20194a, c25613qMo31819i);
            } else {
                c25613qMo31819i.mo31803I();
                i11 = i12 & (-897);
                fM19302h = f10;
            }
            c25613qMo31819i.m31918Z();
            C23984R1.m30321b(C23398c.m29691a(R.drawable.listitem_video, c25613qMo31819i, 6), C4303q.m6520s(c25613qMo31819i, R.string.video), C5589f1.m8203n(interfaceC4280i, fM19302h), j10, c25613qMo31819i, 8 | ((i11 << 6) & 7168), 0);
            f11 = fM19302h;
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(j10, f11, i10) { // from class: Sb.Y1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ long f20219b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ float f20220c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    long j11 = this.f20219b;
                    float f12 = this.f20220c;
                    C5998Z1.m8385a(this.f20218a, j11, f12, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
