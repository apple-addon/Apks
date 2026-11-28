package F3;

import C3.C1005x;
import C3.d0;
import H.C1151a;
import Uf.AbstractC2498y;
import Uf.C2489o;
import Uf.Y;
import Uf.m0;
import Uf.v0;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p extends AbstractC1119b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3790e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3791f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f3792g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final E8.h f3793h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E8.h f3794i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public n f3795j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public HttpURLConnection f3796k;
    public InputStream l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3797m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3798n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3799o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f3800p;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements f.a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f3802b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final E8.h f3801a = new E8.h();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f3803c = 8000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f3804d = 8000;

        @Override // F3.f.a
        public final f createDataSource() {
            return new p(this.f3802b, this.f3803c, this.f3804d, this.f3801a);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends AbstractC2498y<String, List<String>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Map<String, List<String>> f3805a;

        public b(Map<String, List<String>> map) {
            this.f3805a = map;
        }

        @Override // Uf.AbstractC2499z
        public final Object a() {
            return this.f3805a;
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            return obj != null && this.f3805a.containsKey(obj);
        }

        @Override // java.util.Map
        public final boolean containsValue(Object obj) {
            Iterator it = ((C2489o) entrySet()).iterator();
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

        @Override // Uf.AbstractC2498y, java.util.Map
        public final Set<Map.Entry<String, List<String>>> entrySet() {
            return v0.b(super.entrySet(), new q());
        }

        @Override // java.util.Map
        public final boolean equals(Object obj) {
            return obj != null && Y.a(obj, this);
        }

        @Override // java.util.Map
        public final Object get(Object obj) {
            if (obj == null) {
                return null;
            }
            return this.f3805a.get(obj);
        }

        @Override // java.util.Map
        public final int hashCode() {
            return v0.c(entrySet());
        }

        @Override // Uf.AbstractC2498y, java.util.Map
        public final boolean isEmpty() {
            return super.isEmpty() || (super.size() == 1 && this.f3805a.containsKey(null));
        }

        @Override // Uf.AbstractC2498y, java.util.Map
        public final Set<String> keySet() {
            return v0.b(super.keySet(), new r());
        }

        @Override // Uf.AbstractC2498y, java.util.Map
        public final int size() {
            return super.size() - (this.f3805a.containsKey(null) ? 1 : 0);
        }
    }

    public p(String str, int i10, int i11, E8.h hVar) {
        super(true);
        this.f3792g = str;
        this.f3790e = i10;
        this.f3791f = i11;
        this.f3793h = hVar;
        this.f3794i = new E8.h();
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
    @Override // F3.f
    public final long b(n nVar) throws u {
        long j10;
        long jMax;
        long j11;
        Matcher matcher;
        long j12;
        this.f3795j = nVar;
        this.f3800p = 0L;
        this.f3799o = 0L;
        e(nVar);
        try {
            Thread threadCurrentThread = Thread.currentThread();
            int i10 = Build.VERSION.SDK_INT;
            TrafficStats.setThreadStatsTag((int) threadCurrentThread.getId());
            HttpURLConnection httpURLConnectionH = h(new URL(nVar.f3759a.toString()), nVar.f3761c, nVar.f3762d, nVar.f3764f, nVar.f3765g, (nVar.f3767i & 1) == 1, true, nVar.f3763e);
            this.f3796k = httpURLConnectionH;
            this.f3798n = httpURLConnectionH.getResponseCode();
            httpURLConnectionH.getResponseMessage();
            int i11 = this.f3798n;
            long j13 = -1;
            long j14 = nVar.f3764f;
            long j15 = nVar.f3765g;
            if (i11 < 200 || i11 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionH.getHeaderFields();
                if (this.f3798n == 416) {
                    String headerField = httpURLConnectionH.getHeaderField("Content-Range");
                    Pattern pattern = x.f3813a;
                    if (TextUtils.isEmpty(headerField)) {
                        j10 = -1;
                    } else {
                        Matcher matcher2 = x.f3814b.matcher(headerField);
                        if (matcher2.matches()) {
                            String strGroup = matcher2.group(1);
                            strGroup.getClass();
                            j10 = Long.parseLong(strGroup);
                        } else {
                            j10 = -1;
                        }
                    }
                    if (j14 == j10) {
                        this.f3797m = true;
                        f(nVar);
                        if (j15 != -1) {
                            return j15;
                        }
                        return 0L;
                    }
                }
                InputStream errorStream = httpURLConnectionH.getErrorStream();
                try {
                    if (errorStream != null) {
                        Vf.b.b(errorStream);
                    } else {
                        int i12 = d0.f1720a;
                    }
                } catch (IOException unused) {
                    int i13 = d0.f1720a;
                }
                g();
                throw new w(this.f3798n, this.f3798n == 416 ? new k(2008) : null, headerFields);
            }
            httpURLConnectionH.getContentType();
            if (this.f3798n != 200 || j14 == 0) {
                j14 = 0;
            }
            boolean zEqualsIgnoreCase = AppleHeaderName.ContentTypeGzip.equalsIgnoreCase(httpURLConnectionH.getHeaderField("Content-Encoding"));
            if (zEqualsIgnoreCase || j15 != -1) {
                this.f3799o = j15;
            } else {
                String headerField2 = httpURLConnectionH.getHeaderField("Content-Length");
                String headerField3 = httpURLConnectionH.getHeaderField("Content-Range");
                Pattern pattern2 = x.f3813a;
                if (!TextUtils.isEmpty(headerField2)) {
                    try {
                        j13 = -1;
                        jMax = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        C1005x.d("Unexpected Content-Length [" + headerField2 + "]");
                        jMax = j13;
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        matcher = x.f3813a.matcher(headerField3);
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
                                    C1005x.g("Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                                    jMax = Math.max(jMax, j12);
                                }
                            } catch (NumberFormatException unused3) {
                                C1005x.d("Unexpected Content-Range [" + headerField3 + "]");
                            }
                        }
                    }
                    if (jMax != j13) {
                        j11 = jMax - j14;
                    } else {
                        j11 = j13;
                    }
                    this.f3799o = j11;
                }
                jMax = j13;
                if (!TextUtils.isEmpty(headerField3)) {
                    matcher = x.f3813a.matcher(headerField3);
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
                            C1005x.g("Inconsistent headers [" + headerField2 + "] [" + headerField3 + "]");
                            jMax = Math.max(jMax, j12);
                        }
                    }
                }
                if (jMax != j13) {
                    j11 = jMax - j14;
                } else {
                    j11 = j13;
                }
                this.f3799o = j11;
            }
            try {
                this.l = httpURLConnectionH.getInputStream();
                if (zEqualsIgnoreCase) {
                    this.l = new GZIPInputStream(this.l);
                }
                this.f3797m = true;
                f(nVar);
                try {
                    i(j14);
                    return this.f3799o;
                } catch (IOException e10) {
                    g();
                    if (e10 instanceof u) {
                        throw ((u) e10);
                    }
                    throw new u(2000, 1, e10);
                }
            } catch (IOException e11) {
                g();
                throw new u(2000, 1, e11);
            }
        } catch (IOException e12) {
            g();
            throw u.a(1, e12);
        }
    }

    @Override // F3.f
    public final void close() throws u {
        try {
            InputStream inputStream = this.l;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e10) {
                    int i10 = d0.f1720a;
                    throw new u(2000, 3, e10);
                }
            }
            this.l = null;
            g();
            if (this.f3797m) {
                this.f3797m = false;
                d();
            }
            this.f3796k = null;
            this.f3795j = null;
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable th2) {
            this.l = null;
            g();
            if (this.f3797m) {
                this.f3797m = false;
                d();
            }
            this.f3796k = null;
            this.f3795j = null;
            TrafficStats.clearThreadStatsTag();
            throw th2;
        }
    }

    public final void g() {
        HttpURLConnection httpURLConnection = this.f3796k;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e10) {
                C1005x.e("Unexpected error while disconnecting", e10);
            }
        }
    }

    @Override // F3.f
    public final Map<String, List<String>> getResponseHeaders() {
        HttpURLConnection httpURLConnection = this.f3796k;
        return httpURLConnection == null ? m0.f22823g : new b(httpURLConnection.getHeaderFields());
    }

    @Override // F3.f
    public final Uri getUri() {
        HttpURLConnection httpURLConnection = this.f3796k;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        n nVar = this.f3795j;
        if (nVar != null) {
            return nVar.f3759a;
        }
        return null;
    }

    public final HttpURLConnection h(URL url, int i10, byte[] bArr, long j10, long j11, boolean z10, boolean z11, Map<String, String> map) throws IOException {
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.f3790e);
        httpURLConnection.setReadTimeout(this.f3791f);
        HashMap map2 = new HashMap();
        E8.h hVar = this.f3793h;
        if (hVar != null) {
            map2.putAll(hVar.a());
        }
        map2.putAll(this.f3794i.a());
        map2.putAll(map);
        for (Map.Entry entry : map2.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        Pattern pattern = x.f3813a;
        if (j10 == 0 && j11 == -1) {
            string = null;
        } else {
            StringBuilder sbG = C1151a.g(j10, "bytes=", "-");
            if (j11 != -1) {
                sbG.append((j10 + j11) - 1);
            }
            string = sbG.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str2 = this.f3792g;
        if (str2 != null) {
            httpURLConnection.setRequestProperty(AppleHeaderName.UserAgent, str2);
        }
        httpURLConnection.setRequestProperty("Accept-Encoding", z10 ? AppleHeaderName.ContentTypeGzip : "identity");
        httpURLConnection.setInstanceFollowRedirects(z11);
        httpURLConnection.setDoOutput(bArr != null);
        int i11 = n.f3758j;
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

    public final void i(long j10) throws IOException {
        if (j10 == 0) {
            return;
        }
        byte[] bArr = new byte[4096];
        while (j10 > 0) {
            int iMin = (int) Math.min(j10, 4096);
            InputStream inputStream = this.l;
            int i10 = d0.f1720a;
            int i11 = inputStream.read(bArr, 0, iMin);
            if (Thread.currentThread().isInterrupted()) {
                throw new u(2000, 1, new InterruptedIOException());
            }
            if (i11 == -1) {
                throw new u();
            }
            j10 -= (long) i11;
            c(i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0028 A[Catch: IOException -> 0x0032, TRY_LEAVE, TryCatch #0 {IOException -> 0x0032, blocks: (B:5:0x0004, B:7:0x000d, B:10:0x0017, B:11:0x001d, B:14:0x0028), top: B:19:0x0004 }] */
    @Override // p509z3.InterfaceC7050m
    public final int read(byte[] bArr, int i10, int i11) throws u {
        int i12;
        if (i11 == 0) {
            return 0;
        }
        try {
            long j10 = this.f3799o;
            if (j10 != -1) {
                long j11 = j10 - this.f3800p;
                if (j11 != 0) {
                    i11 = (int) Math.min(i11, j11);
                    InputStream inputStream = this.l;
                    int i13 = d0.f1720a;
                    i12 = inputStream.read(bArr, i10, i11);
                    if (i12 != -1) {
                        this.f3800p += (long) i12;
                        c(i12);
                        return i12;
                    }
                }
            } else {
                InputStream inputStream2 = this.l;
                int i14 = d0.f1720a;
                i12 = inputStream2.read(bArr, i10, i11);
                if (i12 != -1) {
                    this.f3800p += (long) i12;
                    c(i12);
                    return i12;
                }
            }
            return -1;
        } catch (IOException e10) {
            int i15 = d0.f1720a;
            throw u.a(2, e10);
        }
    }
}
