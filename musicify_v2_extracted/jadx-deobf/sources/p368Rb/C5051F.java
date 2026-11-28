package p368Rb;

import ai.C8537n;
import android.content.ContentResolver;
import androidx.lifecycle.AbstractC9187u;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.metrics.C13332c;
import kotlin.Unit;
import p282N8.InterfaceC3945q;
import p295O1.C4298l;
import p419U0.C6543c;
import p558b0.C9625O1;
import p558b0.C9641U0;
import p558b0.EnumC9597F0;
import p803oi.InterfaceC21222a;
import p807p0.C21353p0;
import p807p0.C21359s0;
import p902ui.C23539j;
import p984z0.InterfaceC25623t0;
import p985z1.C25659Q;
import p985z1.C25664W;
import p985z1.C25672c;
import p985z1.C25688s;

/* JADX INFO: renamed from: Rb.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5051F implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17194a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f17195b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f17196c;

    public /* synthetic */ C5051F(Object obj, int i10, Object obj2) {
        this.f17194a = i10;
        this.f17195b = obj;
        this.f17196c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C25672c c25672cM28120m;
        long j10;
        C9625O1 c9625o1M14004d;
        C9641U0 c9641u0;
        C25672c c25672c;
        boolean z10 = false;
        Object obj = this.f17195b;
        Object obj2 = this.f17196c;
        switch (this.f17194a) {
            case 0:
                ((ContentResolver) obj).unregisterContentObserver((C5052G.a) obj2);
                return Unit.f64582a;
            case 1:
                if (((AbstractC9187u.b) ((InterfaceC25623t0) obj2).getValue()).m12827a(AbstractC9187u.b.STARTED) && ((Boolean) ((InterfaceC21222a) obj).invoke()).booleanValue()) {
                    z10 = true;
                }
                return Boolean.valueOf(z10);
            case 2:
                ((InterfaceC21222a) obj).invoke();
                ((InterfaceC21222a) obj2).invoke();
                return Unit.f64582a;
            case 3:
                ((InterfaceC21222a) obj).invoke();
                C13332c.m16937h((InterfaceC3945q) obj2, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "GenresFilter", null, null, null, null, null, null, 1008);
                return Unit.f64582a;
            default:
                long j11 = ((C4298l) ((InterfaceC25623t0) obj2).getValue()).f14589a;
                C21353p0 c21353p0 = (C21353p0) obj;
                C6543c c6543cM28116i = c21353p0.m28116i();
                long jFloatToRawIntBits = 9205357640488583168L;
                if (c6543cM28116i != null && (c25672cM28120m = c21353p0.m28120m()) != null && c25672cM28120m.f88265b.length() != 0) {
                    EnumC9597F0 enumC9597F0 = (EnumC9597F0) c21353p0.f69357s.getValue();
                    int i10 = enumC9597F0 == null ? -1 : C21359s0.c.f69381a[enumC9597F0.ordinal()];
                    if (i10 != -1) {
                        if (i10 == 1 || i10 == 2) {
                            long j12 = c21353p0.m28121n().f3075b;
                            int i11 = C25664W.f88246c;
                            j10 = j12 >> 32;
                        } else {
                            if (i10 != 3) {
                                throw new C8537n();
                            }
                            long j13 = c21353p0.m28121n().f3075b;
                            int i12 = C25664W.f88246c;
                            j10 = j13 & 4294967295L;
                        }
                        int i13 = (int) j10;
                        C9641U0 c9641u1 = c21353p0.f69342d;
                        if (c9641u1 != null && (c9625o1M14004d = c9641u1.m14004d()) != null && (c9641u0 = c21353p0.f69342d) != null && (c25672c = c9641u0.f34917a.f35096a) != null) {
                            int iM29860h = C23539j.m29860h(c21353p0.f69340b.mo1645b(i13), 0, c25672c.f88265b.length());
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (c9625o1M14004d.m13985d(c6543cM28116i.f22019a) >> 32));
                            C25659Q c25659q = c9625o1M14004d.f34860a;
                            C25688s c25688s = c25659q.f88232b;
                            int iM32039d = c25688s.m32039d(iM29860h);
                            float fM31975f = c25659q.m31975f(iM32039d);
                            float fM31976g = c25659q.m31976g(iM32039d);
                            float fM29859g = C23539j.m29859g(fIntBitsToFloat, Math.min(fM31975f, fM31976g), Math.max(fM31975f, fM31976g));
                            if (C4298l.m6491b(j11, 0L) || Math.abs(fIntBitsToFloat - fM29859g) <= ((int) (j11 >> 32)) / 2) {
                                float fM32041f = c25688s.m32041f(iM32039d);
                                jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM29859g)) << 32) | (((long) Float.floatToRawIntBits(((c25688s.m32037b(iM32039d) - fM32041f) / 2) + fM32041f)) & 4294967295L);
                            }
                        }
                    }
                }
                return new C6543c(jFloatToRawIntBits);
        }
    }
}
