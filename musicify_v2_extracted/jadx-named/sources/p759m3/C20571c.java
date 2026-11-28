package p759m3;

import android.content.Context;
import p438V0.C7017y;

/* JADX INFO: renamed from: m3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20571c implements InterfaceC20569a {

    /* JADX INFO: renamed from: a */
    public final long f66733a;

    public C20571c(long j10) {
        this.f66733a = j10;
    }

    @Override // p759m3.InterfaceC20569a
    /* JADX INFO: renamed from: a */
    public final long mo24551a(Context context) {
        return this.f66733a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C20571c) && C7017y.m9470c(this.f66733a, ((C20571c) obj).f66733a);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f66733a);
    }

    public final String toString() {
        return "FixedColorProvider(color=" + ((Object) C7017y.m9476i(this.f66733a)) + ')';
    }
}
