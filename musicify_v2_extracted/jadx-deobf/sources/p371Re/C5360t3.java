package p371Re;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import p451Vd.C7182a;

/* JADX INFO: renamed from: Re.t3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5360t3 extends AbstractC5236Y3 {

    /* JADX INFO: renamed from: d */
    public final HashMap f18365d;

    /* JADX INFO: renamed from: e */
    public final C5386y0 f18366e;

    /* JADX INFO: renamed from: f */
    public final C5386y0 f18367f;

    /* JADX INFO: renamed from: g */
    public final C5386y0 f18368g;

    /* JADX INFO: renamed from: h */
    public final C5386y0 f18369h;

    /* JADX INFO: renamed from: j */
    public final C5386y0 f18370j;

    /* JADX INFO: renamed from: k */
    public final C5386y0 f18371k;

    public C5360t3(C5259c4 c5259c4) {
        super(c5259c4);
        this.f18365d = new HashMap();
        this.f18366e = new C5386y0(m7964d(), "last_delete_stale", 0L);
        this.f18367f = new C5386y0(m7964d(), "last_delete_stale_batch", 0L);
        this.f18368g = new C5386y0(m7964d(), "backoff", 0L);
        this.f18369h = new C5386y0(m7964d(), "last_upload", 0L);
        this.f18370j = new C5386y0(m7964d(), "last_upload_attempt", 0L);
        this.f18371k = new C5386y0(m7964d(), "midnight_offset", 0L);
    }

    @Override // p371Re.AbstractC5236Y3
    /* JADX INFO: renamed from: o */
    public final boolean mo7415o() {
        return false;
    }

    @Deprecated
    /* JADX INFO: renamed from: p */
    public final String m7959p(String str, boolean z10) {
        mo7517g();
        String str2 = z10 ? (String) m7960q(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestM7888u0 = C5331o4.m7888u0();
        if (messageDigestM7888u0 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestM7888u0.digest(str2.getBytes())));
    }

    @Deprecated
    /* JADX INFO: renamed from: q */
    public final Pair<String, Boolean> m7960q(String str) {
        C5348r3 c5348r3;
        C7182a.a aVarM9653a;
        mo7517g();
        C5198R0 c5198r0 = this.f18376a;
        c5198r0.f17800H.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.f18365d;
        C5348r3 c5348r4 = (C5348r3) map.get(str);
        if (c5348r4 != null && jElapsedRealtime < c5348r4.f18326c) {
            return new Pair<>(c5348r4.f18324a, Boolean.valueOf(c5348r4.f18325b));
        }
        C5296j c5296j = c5198r0.f17823g;
        c5296j.getClass();
        long jM7741n = c5296j.m7741n(str, C5153I.f17572b) + jElapsedRealtime;
        try {
            try {
                aVarM9653a = C7182a.m9653a(c5198r0.f17811a);
            } catch (PackageManager.NameNotFoundException unused) {
                if (c5348r4 != null && jElapsedRealtime < c5348r4.f18326c + c5296j.m7741n(str, C5153I.f17575c)) {
                    return new Pair<>(c5348r4.f18324a, Boolean.valueOf(c5348r4.f18325b));
                }
                aVarM9653a = null;
            }
            if (aVarM9653a == null) {
                return new Pair<>("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = aVarM9653a.f24484a;
            boolean z10 = aVarM9653a.f24485b;
            c5348r3 = str2 != null ? new C5348r3(z10, str2, jM7741n) : new C5348r3(z10, "", jM7741n);
            map.put(str, c5348r3);
            return new Pair<>(c5348r3.f18324a, Boolean.valueOf(c5348r3.f18325b));
        } catch (Exception e10) {
            mo7589j().f18231y.m7867a(e10, "Unable to get advertising id");
            c5348r3 = new C5348r3(false, "", jM7741n);
        }
    }
}
