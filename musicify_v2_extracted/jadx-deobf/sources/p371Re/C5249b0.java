package p371Re;

import java.math.BigInteger;
import java.util.List;
import java.util.Locale;
import ne.C20856m;

/* JADX INFO: renamed from: Re.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5249b0 extends AbstractC5297j0 {

    /* JADX INFO: renamed from: H */
    public String f17940H;

    /* JADX INFO: renamed from: L */
    public String f17941L;

    /* JADX INFO: renamed from: M */
    public long f17942M;

    /* JADX INFO: renamed from: Q */
    public String f17943Q;

    /* JADX INFO: renamed from: c */
    public String f17944c;

    /* JADX INFO: renamed from: d */
    public String f17945d;

    /* JADX INFO: renamed from: e */
    public int f17946e;

    /* JADX INFO: renamed from: f */
    public String f17947f;

    /* JADX INFO: renamed from: g */
    public String f17948g;

    /* JADX INFO: renamed from: h */
    public long f17949h;

    /* JADX INFO: renamed from: j */
    public long f17950j;

    /* JADX INFO: renamed from: k */
    public List<String> f17951k;

    /* JADX INFO: renamed from: l */
    public String f17952l;

    /* JADX INFO: renamed from: x */
    public int f17953x;

    /* JADX INFO: renamed from: y */
    public String f17954y;

    @Override // p371Re.AbstractC5297j0
    /* JADX INFO: renamed from: m */
    public final boolean mo7418m() {
        return true;
    }

    /* JADX INFO: renamed from: p */
    public final String m7642p() {
        m7749n();
        C20856m.m27427h(this.f17944c);
        return this.f17944c;
    }

    /* JADX INFO: renamed from: q */
    public final String m7643q() {
        mo7517g();
        m7749n();
        C20856m.m27427h(this.f17954y);
        return this.f17954y;
    }

    /* JADX INFO: renamed from: r */
    public final void m7644r() {
        String str;
        mo7517g();
        if (m7964d().m7991s().m8009i(C5387y1.a.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            m7965e().m7930v0().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            mo7589j().f18231y.m7868b("Analytics Storage consent is not granted");
            str = null;
        }
        mo7589j().f18231y.m7868b("Resetting session stitching token to ".concat(str == null ? "null" : "not null"));
        this.f17941L = str;
        this.f18376a.f17800H.getClass();
        this.f17942M = System.currentTimeMillis();
    }
}
