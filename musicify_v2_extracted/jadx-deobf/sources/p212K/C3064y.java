package p212K;

import ai.C8537n;
import com.apple.android.music.playback.C13449BR;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p419U0.C6544d;
import p419U0.C6545e;
import p419U0.C6546f;
import p438V0.AbstractC6974U;
import p438V0.AbstractC7014v;
import p438V0.C6975V;
import p438V0.C6981a0;
import p438V0.C7000k;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p478X0.C7564a;
import p478X0.C7572i;
import p478X0.InterfaceC7568e;
import p786o1.C20962H;
import p786o1.C21011l0;
import p786o1.C21024s;
import p786o1.InterfaceC20961G0;
import p786o1.InterfaceC21009k0;
import p786o1.InterfaceC21022r;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: K.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3064y extends InterfaceC4280i.c implements InterfaceC21022r, InterfaceC21009k0, InterfaceC20961G0 {

    /* JADX INFO: renamed from: L */
    public long f9949L;

    /* JADX INFO: renamed from: M */
    public AbstractC7014v f9950M;

    /* JADX INFO: renamed from: Q */
    public float f9951Q;

    /* JADX INFO: renamed from: T */
    public InterfaceC6991f0 f9952T;

    /* JADX INFO: renamed from: U */
    public long f9953U;

    /* JADX INFO: renamed from: V */
    public EnumC4300n f9954V;

    /* JADX INFO: renamed from: W */
    public AbstractC6974U f9955W;

    /* JADX INFO: renamed from: X */
    public InterfaceC6991f0 f9956X;

    /* JADX INFO: renamed from: Y */
    public AbstractC6974U f9957Y;

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: I0 */
    public final void mo4787I0(InterfaceC24253L interfaceC24253L) {
        C24249H.m30475o(interfaceC24253L, this.f9952T);
    }

    @Override // p786o1.InterfaceC21022r
    /* JADX INFO: renamed from: i */
    public final void mo4790i(C20962H c20962h) {
        AbstractC6974U abstractC6974U;
        AbstractC7014v abstractC7014v;
        C7000k c7000k;
        if (this.f9952T == C6981a0.f23513a) {
            if (!C7017y.m9470c(this.f9949L, C7017y.f23612i)) {
                InterfaceC7568e.m10047u1(c20962h, this.f9949L, 0L, 0L, 0.0f, 0, 126);
            }
            AbstractC7014v abstractC7014v2 = this.f9950M;
            if (abstractC7014v2 != null) {
                InterfaceC7568e.m10037J1(c20962h, abstractC7014v2, 0L, 0L, this.f9951Q, null, null, 0, C13449BR.drawableResId);
            }
        } else {
            C7564a c7564a = c20962h.f68192a;
            if (C6546f.m8832a(c7564a.mo10050c(), this.f9953U) && c20962h.getLayoutDirection() == this.f9954V && C19981l.m26521c(this.f9956X, this.f9952T)) {
                abstractC6974U = this.f9955W;
                C19981l.m26522d(abstractC6974U);
            } else {
                C21011l0.m27773a(this, new C3061x(this, 0, c20962h));
                abstractC6974U = this.f9957Y;
                this.f9957Y = null;
            }
            this.f9955W = abstractC6974U;
            this.f9953U = c7564a.mo10050c();
            this.f9954V = c20962h.getLayoutDirection();
            this.f9956X = this.f9952T;
            C19981l.m26522d(abstractC6974U);
            if (!C7017y.m9470c(this.f9949L, C7017y.f23612i)) {
                C6975V.m9371b(c20962h, abstractC6974U, this.f9949L);
            }
            AbstractC7014v abstractC7014v3 = this.f9950M;
            if (abstractC7014v3 != null) {
                float f10 = this.f9951Q;
                C7572i c7572i = C7572i.f25725a;
                if (abstractC6974U instanceof AbstractC6974U.b) {
                    C6544d c6544d = ((AbstractC6974U.b) abstractC6974U).f23506a;
                    c20962h.mo10006P0(abstractC7014v3, (4294967295L & ((long) Float.floatToRawIntBits(c6544d.f22022b))) | (Float.floatToRawIntBits(c6544d.f22021a) << 32), C6975V.m9372c(c6544d), f10, c7572i, null, 3);
                } else {
                    if (abstractC6974U instanceof AbstractC6974U.c) {
                        AbstractC6974U.c cVar = (AbstractC6974U.c) abstractC6974U;
                        abstractC7014v = abstractC7014v3;
                        c7000k = cVar.f23508b;
                        if (c7000k == null) {
                            C6545e c6545e = cVar.f23507a;
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (c6545e.f22032h >> 32));
                            c20962h.mo10001D(abstractC7014v, (((long) Float.floatToRawIntBits(c6545e.f22025a)) << 32) | (((long) Float.floatToRawIntBits(c6545e.f22026b)) & 4294967295L), (((long) Float.floatToRawIntBits(c6545e.m8831b())) << 32) | (((long) Float.floatToRawIntBits(c6545e.m8830a())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), f10, c7572i, null, 3);
                        }
                    } else {
                        if (!(abstractC6974U instanceof AbstractC6974U.a)) {
                            throw new C8537n();
                        }
                        abstractC7014v = abstractC7014v3;
                        c7000k = ((AbstractC6974U.a) abstractC6974U).f23505a;
                    }
                    c20962h.mo10011b2(c7000k, abstractC7014v, f10, c7572i, null, 3);
                }
            }
        }
        c20962h.mo10035Z1();
    }

    @Override // p786o1.InterfaceC21009k0
    /* JADX INFO: renamed from: u0 */
    public final void mo4796u0() {
        this.f9953U = 9205357640488583168L;
        this.f9954V = null;
        this.f9955W = null;
        this.f9956X = null;
        C21024s.m27795a(this);
    }

    @Override // p786o1.InterfaceC20961G0
    /* JADX INFO: renamed from: w */
    public final boolean mo4789w() {
        return false;
    }
}
