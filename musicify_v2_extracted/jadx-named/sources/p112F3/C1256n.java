package p112F3;

import android.net.Uri;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import p138G8.C1592m;
import p987z3.C25745x;

/* JADX INFO: renamed from: F3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1256n {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f3769j = 0;

    /* JADX INFO: renamed from: a */
    public final Uri f3770a;

    /* JADX INFO: renamed from: b */
    public final long f3771b;

    /* JADX INFO: renamed from: c */
    public final int f3772c;

    /* JADX INFO: renamed from: d */
    public final byte[] f3773d;

    /* JADX INFO: renamed from: e */
    public final Map<String, String> f3774e;

    /* JADX INFO: renamed from: f */
    public final long f3775f;

    /* JADX INFO: renamed from: g */
    public final long f3776g;

    /* JADX INFO: renamed from: h */
    public final String f3777h;

    /* JADX INFO: renamed from: i */
    public final int f3778i;

    /* JADX INFO: renamed from: F3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public Uri f3779a;

        /* JADX INFO: renamed from: b */
        public long f3780b;

        /* JADX INFO: renamed from: c */
        public int f3781c;

        /* JADX INFO: renamed from: d */
        public byte[] f3782d;

        /* JADX INFO: renamed from: e */
        public Map<String, String> f3783e;

        /* JADX INFO: renamed from: f */
        public long f3784f;

        /* JADX INFO: renamed from: g */
        public long f3785g;

        /* JADX INFO: renamed from: h */
        public String f3786h;

        /* JADX INFO: renamed from: i */
        public int f3787i;

        /* JADX INFO: renamed from: a */
        public final C1256n m2215a() {
            C1255m.m2207u(this.f3779a, "The uri must be set.");
            Uri uri = this.f3779a;
            long j10 = this.f3780b;
            return new C1256n(uri, this.f3781c, this.f3782d, j10, this.f3784f, this.f3785g, this.f3786h, this.f3787i, this.f3783e);
        }
    }

    static {
        C25745x.m32169a("media3.datasource");
    }

    public C1256n(Uri uri, int i10, byte[] bArr, long j10, long j11, long j12, String str, int i11, Map map) {
        C1255m.m2200n(j10 + j11 >= 0);
        C1255m.m2200n(j11 >= 0);
        C1255m.m2200n(j12 > 0 || j12 == -1);
        uri.getClass();
        this.f3770a = uri;
        this.f3771b = j10;
        this.f3772c = i10;
        this.f3773d = (bArr == null || bArr.length == 0) ? null : bArr;
        this.f3774e = Collections.unmodifiableMap(new HashMap(map));
        this.f3775f = j11;
        this.f3776g = j12;
        this.f3777h = str;
        this.f3778i = i11;
    }

    /* JADX INFO: renamed from: a */
    public final a m2213a() {
        a aVar = new a();
        aVar.f3779a = this.f3770a;
        aVar.f3780b = this.f3771b;
        aVar.f3781c = this.f3772c;
        aVar.f3782d = this.f3773d;
        aVar.f3783e = this.f3774e;
        aVar.f3784f = this.f3775f;
        aVar.f3785g = this.f3776g;
        aVar.f3786h = this.f3777h;
        aVar.f3787i = this.f3778i;
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    public final C1256n m2214b(long j10, long j11) {
        if (j10 == 0 && this.f3776g == j11) {
            return this;
        }
        long j12 = this.f3775f + j10;
        Map<String, String> map = this.f3774e;
        String str = this.f3777h;
        return new C1256n(this.f3770a, this.f3772c, this.f3773d, this.f3771b, j12, j11, str, this.f3778i, map);
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("DataSpec[");
        int i10 = this.f3772c;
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
        sb2.append(this.f3770a);
        sb2.append(", ");
        sb2.append(this.f3775f);
        sb2.append(", ");
        sb2.append(this.f3776g);
        sb2.append(", ");
        sb2.append(this.f3777h);
        sb2.append(", ");
        return C1592m.m2677b(this.f3778i, "]", sb2);
    }
}
