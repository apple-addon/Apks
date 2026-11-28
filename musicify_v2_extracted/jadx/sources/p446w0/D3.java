package p446w0;

import F9.g;
import K.I0;
import O1.f;
import Q.k;
import V0.C;
import V0.C2558y;
import p291o1.InterfaceC5569j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class D3 implements I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f78052a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f78053b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f78054c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C {
        public a() {
        }

        @Override // V0.C
        public final long a() {
            return D3.this.f78054c;
        }
    }

    public D3(long j10, float f10, boolean z10) {
        this.f78052a = z10;
        this.f78053b = f10;
        this.f78054c = j10;
    }

    @Override // K.I0
    public final InterfaceC5569j a(k kVar) {
        a aVar = new a();
        return new C6527x1(kVar, this.f78052a, this.f78053b, aVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof D3)) {
            return false;
        }
        D3 d10 = (D3) obj;
        if (this.f78052a == d10.f78052a && f.e(this.f78053b, d10.f78053b)) {
            return C2558y.c(this.f78054c, d10.f78054c);
        }
        return false;
    }

    @Override // K.I0
    public final int hashCode() {
        int iB = g.b(this.f78053b, Boolean.hashCode(this.f78052a) * 31, 961);
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f78054c) + iB;
    }
}
