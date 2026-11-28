package p301O7;

import android.util.Patterns;
import com.google.android.exoplayer2.C16311C;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.HttpsURLConnection;
import p1003zk.InterfaceC25950b;
import p1003zk.InterfaceC25951c;
import p689i7.C19116a;
import p689i7.C19120e;
import p689i7.C19124i;
import p689i7.EnumC19117b;
import p911v6.C23670a;

/* JADX INFO: renamed from: O7.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4404e implements InterfaceC25950b<C23670a.a> {

    /* JADX INFO: renamed from: a */
    public InterfaceC25951c f14975a;

    /* JADX INFO: renamed from: a */
    public static void m6730a(long j10, String str) {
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
                        C19116a.m25338p(url.toString(), j10, inputStream);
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
    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: c */
    public final void mo3785c(C23670a.a aVar) {
        C19124i c19124iM25327e;
        C19124i c19124iM25327e2;
        Object[] objArr;
        int i10;
        C23670a.a aVar2 = aVar;
        C19116a.m25335m(aVar2.f79155d);
        if (C19120e.m25344e(aVar2.f79153b)) {
            long j10 = aVar2.f79155d;
            String str = aVar2.f79153b;
            List list = null;
            if (str != null) {
                if (C19120e.m25344e(str) ? C19116a.m25330h(j10) : C19116a.m25331i(j10)) {
                    list = Collections.EMPTY_LIST;
                } else {
                    EnumC19117b[] enumC19117bArrValues = EnumC19117b.values();
                    ArrayList arrayList = new ArrayList();
                    if (C19120e.m25344e(str) && (c19124iM25327e2 = C19116a.m25327e(str)) != null) {
                        if (!C19116a.m25331i(j10)) {
                            objArr = false;
                        } else if (C19120e.m25344e(str) ? C19116a.m25330h(j10) : C19116a.m25331i(j10)) {
                            objArr = false;
                        } else {
                            objArr = true;
                        }
                        File[] fileArrListFiles = objArr == true ? C19116a.m25326d(j10).listFiles() : null;
                        int i11 = c19124iM25327e2.f61283a;
                        float f10 = (i11 <= 0 || (i10 = c19124iM25327e2.f61284b) <= 0) ? 1.0f : i10 / i11;
                        if (C19116a.m25336n(1, 1, str) == null) {
                            arrayList.add(str);
                        } else {
                            for (EnumC19117b enumC19117b : enumC19117bArrValues) {
                                int iM25339a = enumC19117b.m25339a();
                                int i12 = (int) (iM25339a * f10);
                                String strM25323a = C19116a.m25323a(iM25339a, i12, c19124iM25327e2.f61285c);
                                if (objArr != true) {
                                    arrayList.add(C19116a.m25336n(iM25339a, i12, str));
                                    break;
                                    break;
                                }
                                int length = fileArrListFiles.length;
                                int i13 = 0;
                                while (true) {
                                    if (i13 >= length) {
                                        arrayList.add(C19116a.m25336n(iM25339a, i12, str));
                                        break;
                                    } else if (fileArrListFiles[i13].getName().equals(strM25323a)) {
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
                    m6730a(aVar2.f79155d, (String) it.next());
                }
            }
        } else {
            String str2 = aVar2.f79153b;
            if (str2 != null && (c19124iM25327e = C19116a.m25327e(str2)) != null && c19124iM25327e.f61283a > 0 && c19124iM25327e.f61284b > 0) {
                m6730a(aVar2.f79155d, aVar2.f79153b);
            } else {
                long j11 = aVar2.f79155d;
                try {
                    URL url = new URL(aVar2.f79153b.replaceFirst("^http:", "https:"));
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
                                    byte[] bArr = new byte[C16311C.ROLE_FLAG_EASY_TO_READ];
                                    int i14 = 0;
                                    while (true) {
                                        int i15 = inputStream.read(bArr);
                                        if (i15 <= 0) {
                                            inputStream.close();
                                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                                            int length2 = byteArray.length;
                                            C19116a.m25337o(j11, byteArray);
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
        this.f14975a.mo3783s(1L);
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: d */
    public final void mo3781d(InterfaceC25951c interfaceC25951c) {
        this.f14975a = interfaceC25951c;
        interfaceC25951c.mo3783s(1L);
    }

    @Override // p1003zk.InterfaceC25950b
    /* JADX INFO: renamed from: b */
    public final void mo3780b() {
    }

    @Override // p1003zk.InterfaceC25950b
    public final void onError(Throwable th2) {
    }
}
