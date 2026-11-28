package F3;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f3758j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f3759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f3761c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final byte[] f3762d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, String> f3763e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f3764f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3765g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3766h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3767i;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Uri f3768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f3769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f3770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f3771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public Map<String, String> f3772e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f3773f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f3774g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public String f3775h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f3776i;

        public final n a() {
            m.u(this.f3768a, "The uri must be set.");
            Uri uri = this.f3768a;
            long j10 = this.f3769b;
            return new n(uri, this.f3770c, this.f3771d, j10, this.f3773f, this.f3774g, this.f3775h, this.f3776i, this.f3772e);
        }
    }

    static {
        p509z3.x.a("media3.datasource");
    }

    public n(Uri uri, int i10, byte[] bArr, long j10, long j11, long j12, String str, int i11, Map map) {
        m.n(j10 + j11 >= 0);
        m.n(j11 >= 0);
        m.n(j12 > 0 || j12 == -1);
        uri.getClass();
        this.f3759a = uri;
        this.f3760b = j10;
        this.f3761c = i10;
        this.f3762d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f3763e = Collections.unmodifiableMap(new HashMap(map));
        this.f3764f = j11;
        this.f3765g = j12;
        this.f3766h = str;
        this.f3767i = i11;
    }

    public final a a() {
        a aVar = new a();
        aVar.f3768a = this.f3759a;
        aVar.f3769b = this.f3760b;
        aVar.f3770c = this.f3761c;
        aVar.f3771d = this.f3762d;
        aVar.f3772e = this.f3763e;
        aVar.f3773f = this.f3764f;
        aVar.f3774g = this.f3765g;
        aVar.f3775h = this.f3766h;
        aVar.f3776i = this.f3767i;
        return aVar;
    }

    public final n b(long j10, long j11) {
        if (j10 == 0 && this.f3765g == j11) {
            return this;
        }
        long j12 = this.f3764f + j10;
        Map<String, String> map = this.f3763e;
        String str = this.f3766h;
        return new n(this.f3759a, this.f3761c, this.f3762d, this.f3760b, j12, j11, str, this.f3767i, map);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("DataSpec[");
        int i10 = this.f3761c;
        if (i10 == 1) {
            str = "GET";
        } else if (i10 == 2) {
            str = "POST";
        } else {
            if (i10 != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        sb2.append(str);
        sb2.append(" ");
        sb2.append(this.f3759a);
        sb2.append(", ");
        sb2.append(this.f3764f);
        sb2.append(", ");
        sb2.append(this.f3765g);
        sb2.append(", ");
        sb2.append(this.f3766h);
        sb2.append(", ");
        return G8.m.b(this.f3767i, "]", sb2);
    }
}
