package O7;

import android.util.Patterns;
import com.google.android.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import p179i7.i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements zk.b<p434v6.a.C0853a> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public zk.c f14786a;

    public static void a(long j10, String str) {
        try {
            URL url = new URL(str.replaceFirst("^http:", "https:"));
            url.getProtocol();
            url.toString();
            if (!Patterns.WEB_URL.matcher(url.toString()).matches()) {
                url.toString();
                return;
            }
            HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
            try {
                httpsURLConnection.setRequestMethod("GET");
                httpsURLConnection.setConnectTimeout(5000);
                httpsURLConnection.setReadTimeout(5000);
                httpsURLConnection.setUseCaches(false);
                int responseCode = httpsURLConnection.getResponseCode();
                if (httpsURLConnection.getContentLengthLong() <= 10485760 && responseCode == 200) {
                    url.toString();
                    InputStream inputStream = httpsURLConnection.getInputStream();
                    try {
                        p179i7.a.p(url.toString(), j10, inputStream);
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (Throwable th2) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                            }
                        }
                        throw th2;
                    }
                } else {
                    url.toString();
                }
                httpsURLConnection.disconnect();
            } catch (Throwable th4) {
                httpsURLConnection.disconnect();
                throw th4;
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0069  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // zk.b
    public final void c(p434v6.a.C0853a c0853a) {
        i iVarE;
        i iVarE2;
        Object[] objArr;
        int i10;
        p434v6.a.C0853a c0853a2 = c0853a;
        p179i7.a.m(c0853a2.f77398d);
        if (p179i7.e.e(c0853a2.f77396b)) {
            long j10 = c0853a2.f77398d;
            String str = c0853a2.f77396b;
            List list = null;
            if (str != null) {
                if (p179i7.e.e(str) ? p179i7.a.h(j10) : p179i7.a.i(j10)) {
                    list = Collections.EMPTY_LIST;
                } else {
                    p179i7.b[] bVarArrValues = p179i7.b.values();
                    ArrayList arrayList = new ArrayList();
                    if (p179i7.e.e(str) && (iVarE2 = p179i7.a.e(str)) != null) {
                        if (!p179i7.a.i(j10)) {
                            objArr = false;
                        } else if (p179i7.e.e(str) ? p179i7.a.h(j10) : p179i7.a.i(j10)) {
                            objArr = false;
                        } else {
                            objArr = true;
                        }
                        File[] fileArrListFiles = objArr == true ? p179i7.a.d(j10).listFiles() : null;
                        int i11 = iVarE2.f59715a;
                        float f10 = (i11 <= 0 || (i10 = iVarE2.f59716b) <= 0) ? 1.0f : i10 / i11;
                        if (p179i7.a.n(1, 1, str) == null) {
                            arrayList.add(str);
                        } else {
                            for (p179i7.b bVar : bVarArrValues) {
                                int iA = bVar.a();
                                int i12 = (int) (iA * f10);
                                String strA = p179i7.a.a(iA, i12, iVarE2.f59717c);
                                if (objArr != true) {
                                    arrayList.add(p179i7.a.n(iA, i12, str));
                                    break;
                                    break;
                                }
                                int length = fileArrListFiles.length;
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= length) {
                                        arrayList.add(p179i7.a.n(iA, i12, str));
                                        break;
                                    } else if (fileArrListFiles[i13].getName().equals(strA)) {
                                        break;
                                    } else {
                                        i13++;
                                    }
                                }
                            }
                        }
                    } else {
                        arrayList.add(str);
                    }
                    list = arrayList;
                }
            }
            if (list != null) {
                list.size();
                list.toString();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    a(c0853a2.f77398d, (String) it.next());
                }
            }
        } else {
            String str2 = c0853a2.f77396b;
            if (str2 != null && (iVarE = p179i7.a.e(str2)) != null && iVarE.f59715a > 0 && iVarE.f59716b > 0) {
                a(c0853a2.f77398d, c0853a2.f77396b);
            } else {
                long j11 = c0853a2.f77398d;
                try {
                    URL url = new URL(c0853a2.f77396b.replaceFirst("^http:", "https:"));
                    if (Patterns.WEB_URL.matcher(url.toString()).matches()) {
                        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) url.openConnection();
                        try {
                            httpsURLConnection.setRequestMethod("GET");
                            httpsURLConnection.setConnectTimeout(5000);
                            httpsURLConnection.setReadTimeout(5000);
                            httpsURLConnection.setUseCaches(false);
                            if (httpsURLConnection.getResponseCode() != 200) {
                                url.toString();
                            } else if (httpsURLConnection.getContentLengthLong() <= 10485760) {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                InputStream inputStream = httpsURLConnection.getInputStream();
                                try {
                                    byte[] bArr = new byte[C.ROLE_FLAG_EASY_TO_READ];
                                    int i14 = 0;
                                    while (true) {
                                        int i15 = inputStream.read(bArr);
                                        if (i15 <= 0) {
                                            inputStream.close();
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            int length2 = byteArray.length;
                                            p179i7.a.o(j11, byteArray);
                                            break;
                                        }
                                        i14 += i15;
                                        if (i14 > 10485760) {
                                            inputStream.close();
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i15);
                                        httpsURLConnection.disconnect();
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    if (inputStream == null) {
                                        throw th2;
                                    }
                                    try {
                                        inputStream.close();
                                        throw th2;
                                    } catch (Throwable th3) {
                                        th2.addSuppressed(th3);
                                        throw th2;
                                    }
                                }
                            }
                            httpsURLConnection.disconnect();
                        } catch (Throwable th4) {
                            httpsURLConnection.disconnect();
                            throw th4;
                        }
                    } else {
                        url.toString();
                    }
                } catch (Exception unused) {
                }
            }
        }
        this.f14786a.s(1L);
    }

    @Override // zk.b
    public final void d(zk.c cVar) {
        this.f14786a = cVar;
        cVar.s(1L);
    }

    @Override // zk.b
    public final void b() {
    }

    @Override // zk.b
    public final void onError(Throwable th2) {
    }
}
