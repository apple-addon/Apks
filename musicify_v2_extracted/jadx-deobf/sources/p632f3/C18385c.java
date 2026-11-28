package p632f3;

import android.content.Context;
import p134G4.C1521c;
import p438V0.C7017y;
import p759m3.InterfaceC20569a;

/* JADX INFO: renamed from: f3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18385c implements InterfaceC20569a {

    /* JADX INFO: renamed from: a */
    public final long f59411a;

    /* JADX INFO: renamed from: b */
    public final long f59412b;

    public C18385c(long j10, long j11) {
        this.f59411a = j10;
        this.f59412b = j11;
    }

    @Override // p759m3.InterfaceC20569a
    /* JADX INFO: renamed from: a */
    public final long mo24551a(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32 ? this.f59412b : this.f59411a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C18385c)) {
            return false;
        }
        C18385c c18385c = (C18385c) obj;
        return C7017y.m9470c(this.f59411a, c18385c.f59411a) && C7017y.m9470c(this.f59412b, c18385c.f59412b);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f59412b) + (Long.hashCode(this.f59411a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DayNightColorProvider(day=");
        C1521c.m2626f(this.f59411a, ", night=", sb2);
        sb2.append((Object) C7017y.m9476i(this.f59412b));
        sb2.append(')');
        return sb2.toString();
    }
}
