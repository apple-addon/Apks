package Re;

import java.math.BigInteger;
import java.util.List;
import java.util.Locale;
import p283ne.C5538m;

/* JADX INFO: renamed from: Re.b0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1892b0 extends AbstractC1932j0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public String f17711H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f17712L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public long f17713M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public String f17714Q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f17715c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f17716d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f17717e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f17718f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f17719g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f17720h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f17721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public List<String> f17722k;
    public String l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f17723x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f17724y;

    @Override // Re.AbstractC1932j0
    public final boolean m() {
        return true;
    }

    public final String p() {
        n();
        C5538m.h(this.f17715c);
        return this.f17715c;
    }

    public final String q() {
        g();
        n();
        C5538m.h(this.f17724y);
        return this.f17724y;
    }

    public final void r() {
        String str;
        g();
        if (d().s().i(C2007y1.a.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            e().v0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            j().f17997y.b("Analytics Storage consent is not granted");
            str = null;
        }
        j().f17997y.b("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.f17712L = str;
        this.f18141a.f17572H.getClass();
        this.f17713M = System.currentTimeMillis();
    }
}
