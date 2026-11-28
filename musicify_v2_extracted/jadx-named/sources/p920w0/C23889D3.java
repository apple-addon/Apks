package p920w0;

import p118F9.C1361g;
import p212K.InterfaceC2958I0;
import p295O1.C4292f;
import p335Q.InterfaceC4709k;
import p438V0.C7017y;
import p438V0.InterfaceC6957C;
import p786o1.InterfaceC21006j;

/* JADX INFO: renamed from: w0.D3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23889D3 implements InterfaceC2958I0 {

    /* JADX INFO: renamed from: a */
    public final boolean f79820a;

    /* JADX INFO: renamed from: b */
    public final float f79821b;

    /* JADX INFO: renamed from: c */
    public final long f79822c;

    /* JADX INFO: renamed from: w0.D3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC6957C {
        public a() {
        }

        @Override // p438V0.InterfaceC6957C
        /* JADX INFO: renamed from: a */
        public final long mo9332a() {
            return C23889D3.this.f79822c;
        }
    }

    public C23889D3(long j10, float f10, boolean z10) {
        this.f79820a = z10;
        this.f79821b = f10;
        this.f79822c = j10;
    }

    @Override // p212K.InterfaceC2958I0
    /* JADX INFO: renamed from: a */
    public final InterfaceC21006j mo4786a(InterfaceC4709k interfaceC4709k) {
        a aVar = new a();
        return new C24223x1(interfaceC4709k, this.f79820a, this.f79821b, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23889D3)) {
            return false;
        }
        C23889D3 c23889d3 = (C23889D3) obj;
        if (this.f79820a == c23889d3.f79820a && C4292f.m6472e(this.f79821b, c23889d3.f79821b)) {
            return C7017y.m9470c(this.f79822c, c23889d3.f79822c);
        }
        return false;
    }

    @Override // p212K.InterfaceC2958I0
    public final int hashCode() {
        int iM2290b = C1361g.m2290b(this.f79821b, Boolean.hashCode(this.f79820a) * 31, 961);
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f79822c) + iM2290b;
    }
}
