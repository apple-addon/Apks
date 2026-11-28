package p331q0;

import F9.g;
import K.I0;
import O1.f;
import Q.k;
import V0.C;
import V0.C2558y;
import p291o1.InterfaceC5569j;

/* JADX INFO: renamed from: q0.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5781r0 implements I0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f69260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f69261b;

    /* JADX INFO: renamed from: q0.r0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C {
        public a() {
        }

        @Override // V0.C
        public final long a() {
            return C5781r0.this.f69261b;
        }
    }

    public C5781r0(long j10, boolean z10) {
        this.f69260a = z10;
        this.f69261b = j10;
    }

    @Override // K.I0
    public final InterfaceC5569j a(k kVar) {
        return new I(kVar, this.f69260a, new a());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5781r0)) {
            return false;
        }
        C5781r0 c5781r0 = (C5781r0) obj;
        if (this.f69260a == c5781r0.f69260a && f.e(Float.NaN, Float.NaN)) {
            return C2558y.c(this.f69261b, c5781r0.f69261b);
        }
        return false;
    }

    @Override // K.I0
    public final int hashCode() {
        int iB = g.b(Float.NaN, Boolean.hashCode(this.f69260a) * 31, 961);
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f69261b) + iB;
    }
}
