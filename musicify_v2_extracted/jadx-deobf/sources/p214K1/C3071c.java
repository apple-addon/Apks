package p214K1;

import p110F1.C1235a;
import p438V0.AbstractC7014v;
import p438V0.C7017y;

/* JADX INFO: renamed from: K1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3071c implements InterfaceC3079k {

    /* JADX INFO: renamed from: a */
    public final long f9971a;

    public C3071c(long j10) {
        this.f9971a = j10;
        if (j10 != 16) {
            return;
        }
        C1235a.m2146a("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
    }

    @Override // p214K1.InterfaceC3079k
    /* JADX INFO: renamed from: a */
    public final long mo4889a() {
        return this.f9971a;
    }

    @Override // p214K1.InterfaceC3079k
    /* JADX INFO: renamed from: d */
    public final AbstractC7014v mo4890d() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3071c) && C7017y.m9470c(this.f9971a, ((C3071c) obj).f9971a);
    }

    @Override // p214K1.InterfaceC3079k
    public final float getAlpha() {
        return C7017y.m9471d(this.f9971a);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f9971a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) C7017y.m9476i(this.f9971a)) + ')';
    }
}
