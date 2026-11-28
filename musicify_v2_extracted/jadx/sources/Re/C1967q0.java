package Re;

import android.os.Bundle;

/* JADX INFO: renamed from: Re.q0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1967q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f18065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f18066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Bundle f18067d;

    public static C1967q0 b(G g10) {
        String str = g10.f17259a;
        Bundle bundleB0 = g10.f17260b.b0();
        C1967q0 c1967q0 = new C1967q0();
        c1967q0.f18064a = str;
        c1967q0.f18065b = g10.f17261c;
        c1967q0.f18067d = bundleB0;
        c1967q0.f18066c = g10.f17262d;
        return c1967q0;
    }

    public final G a() {
        return new G(this.f18064a, new F(new Bundle(this.f18067d)), this.f18065b, this.f18066c);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f18067d);
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(this.f18065b);
        sb2.append(",name=");
        return F9.k.c(sb2, this.f18064a, ",params=", strValueOf);
    }
}
