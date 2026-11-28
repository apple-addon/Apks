package Re;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: renamed from: Re.t3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1984t3 extends Y3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f18130d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C2006y0 f18131e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2006y0 f18132f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2006y0 f18133g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2006y0 f18134h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2006y0 f18135j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C2006y0 f18136k;

    public C1984t3(c4 c4Var) {
        super(c4Var);
        this.f18130d = new HashMap();
        this.f18131e = new C2006y0(d(), "last_delete_stale", 0L);
        this.f18132f = new C2006y0(d(), "last_delete_stale_batch", 0L);
        this.f18133g = new C2006y0(d(), "backoff", 0L);
        this.f18134h = new C2006y0(d(), "last_upload", 0L);
        this.f18135j = new C2006y0(d(), "last_upload_attempt", 0L);
        this.f18136k = new C2006y0(d(), "midnight_offset", 0L);
    }

    @Override // Re.Y3
    public final boolean o() {
        return false;
    }

    @Deprecated
    public final String p(String str, boolean z10) {
        g();
        String str2 = z10 ? (String) q(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestU0 = o4.u0();
        if (messageDigestU0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestU0.digest(str2.getBytes())));
    }

    @Deprecated
    public final Pair<String, Boolean> q(String str) {
        C1974r3 c1974r3;
        Vd.a.C0251a c0251aA;
        g();
        R0 r10 = this.f18141a;
        r10.f17572H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.f18130d;
        C1974r3 c1974r4 = (C1974r3) map.get(str);
        if (c1974r4 != null && jElapsedRealtime < c1974r4.f18091c) {
            return new Pair<>(c1974r4.f18089a, Boolean.valueOf(c1974r4.f18090b));
        }
        C1931j c1931j = r10.f17595g;
        c1931j.getClass();
        long jN = c1931j.n(str, I.f17351b) + jElapsedRealtime;
        try {
            try {
                c0251aA = Vd.a.a(r10.f17583a);
            } catch (PackageManager.NameNotFoundException unused) {
                if (c1974r4 != null && jElapsedRealtime < c1974r4.f18091c + c1931j.n(str, I.f17354c)) {
                    return new Pair<>(c1974r4.f18089a, Boolean.valueOf(c1974r4.f18090b));
                }
                c0251aA = null;
            }
            if (c0251aA == null) {
                return new Pair<>("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = c0251aA.f24165a;
            boolean z10 = c0251aA.f24166b;
            c1974r3 = str2 != null ? new C1974r3(z10, str2, jN) : new C1974r3(z10, "", jN);
            map.put(str, c1974r3);
            return new Pair<>(c1974r3.f18089a, Boolean.valueOf(c1974r3.f18090b));
        } catch (Exception e10) {
            j().f17997y.a(e10, "Unable to get advertising id");
            c1974r3 = new C1974r3(false, "", jN);
        }
    }
}
