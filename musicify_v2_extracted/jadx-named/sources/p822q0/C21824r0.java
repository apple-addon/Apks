package p822q0;

import p118F9.C1361g;
import p212K.InterfaceC2958I0;
import p295O1.C4292f;
import p335Q.InterfaceC4709k;
import p438V0.C7017y;
import p438V0.InterfaceC6957C;
import p786o1.InterfaceC21006j;

/* JADX INFO: renamed from: q0.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C21824r0 implements InterfaceC2958I0 {

    /* JADX INFO: renamed from: a */
    public final boolean f70961a;

    /* JADX INFO: renamed from: b */
    public final long f70962b;

    /* JADX INFO: renamed from: q0.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC6957C {
        public a() {
        }

        @Override // p438V0.InterfaceC6957C
        /* JADX INFO: renamed from: a */
        public final long mo9332a() {
            return C21824r0.this.f70962b;
        }
    }

    public C21824r0(long j10, boolean z10) {
        this.f70961a = z10;
        this.f70962b = j10;
    }

    @Override // p212K.InterfaceC2958I0
    /* JADX INFO: renamed from: a */
    public final InterfaceC21006j mo4786a(InterfaceC4709k interfaceC4709k) {
        return new C21745I(interfaceC4709k, this.f70961a, new a());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21824r0)) {
            return false;
        }
        C21824r0 c21824r0 = (C21824r0) obj;
        if (this.f70961a == c21824r0.f70961a && C4292f.m6472e(Float.NaN, Float.NaN)) {
            return C7017y.m9470c(this.f70962b, c21824r0.f70962b);
        }
        return false;
    }

    @Override // p212K.InterfaceC2958I0
    public final int hashCode() {
        int iM2290b = C1361g.m2290b(Float.NaN, Boolean.hashCode(this.f70961a) * 31, 961);
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f70962b) + iM2290b;
    }
}
