package p371Re;

import android.os.Bundle;
import p118F9.C1365k;

/* JADX INFO: renamed from: Re.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5339q0 {

    /* JADX INFO: renamed from: a */
    public String f18299a;

    /* JADX INFO: renamed from: b */
    public String f18300b;

    /* JADX INFO: renamed from: c */
    public long f18301c;

    /* JADX INFO: renamed from: d */
    public Bundle f18302d;

    /* JADX INFO: renamed from: b */
    public static C5339q0 m7936b(C5143G c5143g) {
        String str = c5143g.f17479a;
        Bundle bundleM7426b0 = c5143g.f17480b.m7426b0();
        C5339q0 c5339q0 = new C5339q0();
        c5339q0.f18299a = str;
        c5339q0.f18300b = c5143g.f17481c;
        c5339q0.f18302d = bundleM7426b0;
        c5339q0.f18301c = c5143g.f17482d;
        return c5339q0;
    }

    /* JADX INFO: renamed from: a */
    public final C5143G m7937a() {
        return new C5143G(this.f18299a, new C5138F(new Bundle(this.f18302d)), this.f18300b, this.f18301c);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f18302d);
        StringBuilder sb2 = new StringBuilder("origin=");
        sb2.append(this.f18300b);
        sb2.append(",name=");
        return C1365k.m2299c(sb2, this.f18299a, ",params=", strValueOf);
    }
}
