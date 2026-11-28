package p112F3;

import android.net.TrafficStats;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import p047C3.C0519d0;
import p047C3.C0550x;
import p096E8.C1037h;
import p150H.C1787a;
import p434Uf.AbstractC6834y;
import p434Uf.C6784Y;
import p434Uf.C6811m0;
import p434Uf.C6814o;
import p434Uf.C6829v0;
import p453Vf.C7218b;

/* JADX INFO: renamed from: F3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1258p extends AbstractC1244b {

    /* JADX INFO: renamed from: e */
    public final int f3801e;

    /* JADX INFO: renamed from: f */
    public final int f3802f;

    /* JADX INFO: renamed from: g */
    public final String f3803g;

    /* JADX INFO: renamed from: h */
    public final C1037h f3804h;

    /* JADX INFO: renamed from: i */
    public final C1037h f3805i;

    /* JADX INFO: renamed from: j */
    public C1256n f3806j;

    /* JADX INFO: renamed from: k */
    public HttpURLConnection f3807k;

    /* JADX INFO: renamed from: l */
    public InputStream f3808l;

    /* JADX INFO: renamed from: m */
    public boolean f3809m;

    /* JADX INFO: renamed from: n */
    public int f3810n;

    /* JADX INFO: renamed from: o */
    public long f3811o;

    /* JADX INFO: renamed from: p */
    public long f3812p;

    /* JADX INFO: renamed from: F3.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1248f.a {

        /* JADX INFO: renamed from: b */
        public String f3814b;

        /* JADX INFO: renamed from: a */
        public final C1037h f3813a = new C1037h();

        /* JADX INFO: renamed from: c */
        public final int f3815c = 8000;

        /* JADX INFO: renamed from: d */
        public final int f3816d = 8000;

        @Override // p112F3.InterfaceC1248f.a
        public final InterfaceC1248f createDataSource() {
            return new C1258p(this.f3814b, this.f3815c, this.f3816d, this.f3813a);
        }
    }

    /* JADX INFO: renamed from: F3.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC6834y<String, List<String>> {

        /* JADX INFO: renamed from: a */
        public final Map<String, List<String>> f3817a;

        public b(Map<String, List<String>> map) {
            this.f3817a = map;
        }

        @Override // p434Uf.AbstractC6836z
        /* JADX INFO: renamed from: a */
        public final Object mo2221a() {
            return this.f3817a;
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            return obj != null && this.f3817a.containsKey(obj);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            Iterator it = ((C6814o) entrySet()).iterator();
            it.getClass();
            if (obj == null) {
                while (it.hasNext()) {
                    if (((Map.Entry) it.next()).getValue() == null) {
                        return true;
                    }
                }
                return false;
            }
            while (it.hasNext()) {
                if (obj.equals(((Map.Entry) it.next()).getValue())) {
                    return true;
                }
            }
            return false;
        }

        @Override // p434Uf.AbstractC6834y, java.util.Map
        public final Set<Map.Entry<String, List<String>>> entrySet() {
            return C6829v0.m9233b(super.entrySet(), new C1259q());
        }

        @Override // java.util.Map
        public final boolean equals(Object obj) {
            return obj != null && C6784Y.m9162a(obj, this);
        }

        @Override // java.util.Map
        public final Object get(Object obj) {
            if (obj == null) {
                return null;
            }
            return this.f3817a.get(obj);
        }

        @Override // java.util.Map
        public final int hashCode() {
            return C6829v0.m9234c(entrySet());
        }

        @Override // p434Uf.AbstractC6834y, java.util.Map
        public final boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && this.f3817a.containsKey(null));
        }

        @Override // p434Uf.AbstractC6834y, java.util.Map
        public final Set<String> keySet() {
            return C6829v0.m9233b(super.keySet(), new C1260r());
        }

        @Override // p434Uf.AbstractC6834y, java.util.Map
        public final int size() {
            return super.size() - (this.f3817a.containsKey(null) ? 1 : 0);
        }
    }

    public C1258p(String str, int i10, int i11, C1037h c1037h) {
        super(true);
        this.f3803g = str;
        this.f3801e = i10;
        this.f3802f = i11;
        this.f3804h = c1037h;
        this.f3805i = new C1037h();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:41:0x0100 A[Catch: NumberFormatException -> 0x011f, TRY_LEAVE, TryCatch #4 {NumberFormatException -> 0x011f, blocks: (B:36:0x00da, B:41:0x0100), top: B:108:0x00da }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0137  */
    /* JADX WARN: Code duplicated, block: B:47:0x0139  */
    /* JADX WARN: Code duplicated, block: B:74:0x0191  */
    /* JADX WARN: Instruction removed from duplicated block: B:41:0x0100, please report this as an issue */
    @Override // p112F3.InterfaceC1248f
    /* JADX INFO: renamed from: b */
    public final long mo2166b(C1256n c1256n) throws C1263u {
        long j10;
        long jMax;
        long j11;
        Matcher matcher;
        long j12;
        this.f3806j = c1256n;
        this.f3812p = 0L;
        this.f3811o = 0L;
        m2172e(c1256n);
        try {
            Thread threadCurrentThread = Thread.currentThread();
            int i10 = Build.VERSION.SDK_INT;
            TrafficStats.setThreadStatsTag((int) threadCurrentThread.getId());
            HttpURLConnection httpURLConnectionM2219h = m2219h(new URL(c1256n.f3770a.toString()), c1256n.f3772c, c1256n.f3773d, c1256n.f3775f, c1256n.f3776g, (c1256n.f3778i & 1) == 1, true, c1256n.f3774e);
            this.f3807k = httpURLConnectionM2219h;
            this.f3810n = httpURLConnectionM2219h.getResponseCode();
            httpURLConnectionM2219h.getResponseMessage();
            int i11 = this.f3810n;
            long j13 = -1;
            long j14 = c1256n.f3775f;
            long j15 = c1256n.f3776g;
            if (i11 < 200 || i11 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionM2219h.getHeaderFields();
                if (this.f3810n == 416) {
                    String headerField = httpURLConnectionM2219h.getHeaderField("Content-Range");
                    Pattern pattern = C1266x.f3825a;
                    if (TextUtils.isEmpty(headerField)) {
                        j10 = -1;
                    } else {
                        Matcher matcher2 = C1266x.f3826b.matcher(headerField);
                        if (matcher2.matches()) {
                            String strGroup = matcher2.group(1);
                            strGroup.getClass();
                            j10 = Long.parseLong(strGroup);
                        } else {
                            j10 = -1;
                        }
                    }
                    if (j14 == j10) {
                        this.f3809m = true;
                        m2173f(c1256n);
                        if (j15 != -1) {
                            return j15;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionM2219h.getErrorStream();
                try {
                    if (errorStream != null) {
                        C7218b.m9701b(errorStream);
                    } else {
                        int i12 = C0519d0.f1713a;
                    }
                } catch (IOException unused) {
                    int i13 = C0519d0.f1713a;
                }
                m2218g();
                throw new C1265w(this.f3810n, this.f3810n == 416 ? new C1253k(2008) : null, headerFields);
            }
            httpURLConnectionM2219h.getContentType();
            if (this.f3810n != 200 || j14 == 0) {
                j14 = 0;
            }
            boolean zEqualsIgnoreCase = AppleHeaderName.ContentTypeGzip.equalsIgnoreCase(httpURLConnectionM2219h.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase || j15 != -1) {
                this.f3811o = j15;
            } else {
                String headerField2 = httpURLConnectionM2219h.getHeaderField("Content-Length");
                String headerField3 = httpURLConnectionM2219h.getHeaderField("Content-Range");
                Pattern pattern2 = C1266x.f3825a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        j13 = -1;
                        jMax = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        C0550x.m1059d("Unexpected Content-Length [" + headerField2 + "]");
                        jMax = j13;
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        matcher = C1266x.f3825a.matcher(headerField3);
                        if (matcher.matches()) {
                            try {
                                String strGroup2 = matcher.group(2);
                                strGroup2.getClass();
                                long j16 = Long.parseLong(strGroup2);
                                String strGroup3 = matcher.group(1);
                                strGroup3.getClass();
                                j12 = (j16 - Long.parseLong(strGroup3)) + 1;
                                if (jMax < 0) {
                                    jMax = j12;
                                } else if (jMax != j12) {
                                    C0550x.m1062g("Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                    jMax = Math.max(jMax, j12);
                                }
                            } catch (NumberFormatException unused3) {
                                C0550x.m1059d("Unexpected Content-Range [" + headerField3 + "]");
                            }
                        }
                    }
                    if (jMax != j13) {
                        j11 = jMax - j14;
                    } else {
                        j11 = j13;
                    }
                    this.f3811o = j11;
                }
                jMax = j13;
                if (!TextUtils.isEmpty(headerField3)) {
                    matcher = C1266x.f3825a.matcher(headerField3);
                    if (matcher.matches()) {
                        String strGroup4 = matcher.group(2);
                        strGroup4.getClass();
                        long j17 = Long.parseLong(strGroup4);
                        String strGroup5 = matcher.group(1);
                        strGroup5.getClass();
                        j12 = (j17 - Long.parseLong(strGroup5)) + 1;
                        if (jMax < 0) {
                            jMax = j12;
                        } else if (jMax != j12) {
                            C0550x.m1062g("Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                            jMax = Math.max(jMax, j12);
                        }
                    }
                }
                if (jMax != j13) {
                    j11 = jMax - j14;
                } else {
                    j11 = j13;
                }
                this.f3811o = j11;
            }
            try {
                this.f3808l = httpURLConnectionM2219h.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.f3808l = new GZIPInputStream(this.f3808l);
                }
                this.f3809m = true;
                m2173f(c1256n);
                try {
                    m2220i(j14);
                    return this.f3811o;
                } catch (IOException e10) {
                    m2218g();
                    if (e10 instanceof C1263u) {
                        throw ((C1263u) e10);
                    }
                    throw new C1263u(2000, 1, e10);
                }
            } catch (IOException e11) {
                m2218g();
                throw new C1263u(2000, 1, e11);
            }
        } catch (IOException e12) {
            m2218g();
            throw C1263u.m2222a(1, e12);
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final void close() throws C1263u {
        try {
            InputStream inputStream = this.f3808l;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    int i10 = C0519d0.f1713a;
                    throw new C1263u(2000, 3, e10);
                }
            }
            this.f3808l = null;
            m2218g();
            if (this.f3809m) {
                this.f3809m = false;
                m2171d();
            }
            this.f3807k = null;
            this.f3806j = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th2) {
            this.f3808l = null;
            m2218g();
            if (this.f3809m) {
                this.f3809m = false;
                m2171d();
            }
            this.f3807k = null;
            this.f3806j = null;
            TrafficStats.clearThreadStatsTag();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m2218g() {
        HttpURLConnection httpURLConnection = this.f3807k;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                C0550x.m1060e("Unexpected error while disconnecting", e10);
            }
        }
    }

    @Override // p112F3.InterfaceC1248f
    public final Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f3807k;
        return httpURLConnection == null ? C6811m0.f23115g : new b(httpURLConnection.getHeaderFields());
    }

    @Override // p112F3.InterfaceC1248f
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.f3807k;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        C1256n c1256n = this.f3806j;
        if (c1256n != null) {
            return c1256n.f3770a;
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final HttpURLConnection m2219h(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) throws IOException {
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f3801e);
        httpURLConnection.setReadTimeout(this.f3802f);
        HashMap map2 = new HashMap();
        C1037h c1037h = this.f3804h;
        if (c1037h != null) {
            map2.putAll(c1037h.m1757a());
        }
        map2.putAll(this.f3805i.m1757a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = C1266x.f3825a;
        if (j10 == 0 && j11 == -1) {
            string = null;
        } else {
            StringBuilder sbM3021g = C1787a.m3021g(j10, "bytes=", "-");
            if (j11 != -1) {
                sbM3021g.append((j10 + j11) - 1);
            }
            string = sbM3021g.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str2 = this.f3803g;
        if (str2 != null) {
            httpURLConnection.setRequestProperty(AppleHeaderName.UserAgent, str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z10 ? AppleHeaderName.ContentTypeGzip : "identity");
        httpURLConnection.setInstanceFollowRedirects(z11);
        httpURLConnection.setDoOutput(bArr != null);
        int i11 = C1256n.f3769j;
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
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            httpURLConnection.connect();
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        httpURLConnection.connect();
        OutputStream outputStream = httpURLConnection.getOutputStream();
        outputStream.write(bArr);
        outputStream.close();
        return httpURLConnection;
    }

    /* JADX INFO: renamed from: i */
    public final void m2220i(long j10) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int iMin = (int) Math.min(j10, 4096);
            InputStream inputStream = this.f3808l;
            int i10 = C0519d0.f1713a;
            int i11 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new C1263u(2000, 1, new InterruptedIOException());
            }
            if (i11 == -1) {
                throw new C1263u();
            }
            j10 -= (long) i11;
            m2170c(i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // p987z3.InterfaceC25734m
    public final int read(byte[] bArr, int i10, int i11) throws C1263u {
        int i12;
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.f3811o;
            if (j10 != -1) {
                long j11 = j10 - this.f3812p;
                if (j11 != 0) {
                    i11 = (int) Math.min(i11, j11);
                    InputStream inputStream = this.f3808l;
                    int i13 = C0519d0.f1713a;
                    i12 = inputStream.read(bArr, i10, i11);
                    if (i12 != -1) {
                        this.f3812p += (long) i12;
                        m2170c(i12);
                        return i12;
                    }
                }
            } else {
                InputStream inputStream2 = this.f3808l;
                int i14 = C0519d0.f1713a;
                i12 = inputStream2.read(bArr, i10, i11);
                if (i12 != -1) {
                    this.f3812p += (long) i12;
                    m2170c(i12);
                    return i12;
                }
            }
            return -1;
        } catch (IOException e10) {
            int i15 = C0519d0.f1713a;
            throw C1263u.m2222a(2, e10);
        }
    }
}
