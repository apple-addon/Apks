package p477X;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;
import p293O.EnumC4150D0;
import p295O1.C4305s;
import p663h1.InterfaceC18861a;
import p902ui.C23539j;

/* JADX INFO: renamed from: X.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7538a implements InterfaceC18861a {

    /* JADX INFO: renamed from: a */
    public final C7541d f25615a;

    /* JADX INFO: renamed from: b */
    public final EnumC4150D0 f25616b;

    public C7538a(C7541d c7541d, EnumC4150D0 enumC4150D0) {
        this.f25615a = c7541d;
        this.f25616b = enumC4150D0;
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: V */
    public final long mo9995V(int i10, long j10) {
        if (i10 != 1) {
            return 0L;
        }
        C7541d c7541d = this.f25615a;
        if (Math.abs(c7541d.m9984m()) <= 1.0E-6d) {
            return 0L;
        }
        EnumC4150D0 enumC4150D0 = EnumC4150D0.Horizontal;
        EnumC4150D0 enumC4150D1 = this.f25616b;
        if (Math.abs(Float.intBitsToFloat((int) (enumC4150D1 == enumC4150D0 ? j10 >> 32 : j10 & 4294967295L))) <= 0.0f) {
            return 0L;
        }
        float fM9984m = c7541d.m9984m() * c7541d.m9987p();
        float fMo9972k = ((c7541d.m9985n().mo9972k() + c7541d.m9985n().mo9970h()) * (-Math.signum(c7541d.m9984m()))) + fM9984m;
        if (c7541d.m9984m() > 0.0f) {
            fMo9972k = fM9984m;
            fM9984m = fMo9972k;
        }
        float fIntBitsToFloat = -c7541d.f25580k.mo4867e(-C23539j.m29859g(Float.intBitsToFloat((int) (enumC4150D1 == enumC4150D0 ? j10 >> 32 : j10 & 4294967295L)), fM9984m, fMo9972k));
        float fIntBitsToFloat2 = enumC4150D1 == enumC4150D0 ? fIntBitsToFloat : Float.intBitsToFloat((int) (j10 >> 32));
        if (enumC4150D1 != EnumC4150D0.Vertical) {
            fIntBitsToFloat = Float.intBitsToFloat((int) (j10 & 4294967295L));
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32);
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: w0 */
    public final long mo6356w0(int i10, long j10, long j11) {
        if (i10 != 2) {
            return 0L;
        }
        if (Float.intBitsToFloat((int) (this.f25616b == EnumC4150D0.Horizontal ? j11 >> 32 : 4294967295L & j11)) == 0.0f) {
            return 0L;
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // p663h1.InterfaceC18861a
    /* JADX INFO: renamed from: z */
    public final Object mo6357z(long j10, long j11, Continuation<? super C4305s> continuation) {
        return new C4305s(this.f25616b == EnumC4150D0.Vertical ? C4305s.m6525a(0.0f, 0.0f, 2, j11) : C4305s.m6525a(0.0f, 0.0f, 1, j11));
    }
}
