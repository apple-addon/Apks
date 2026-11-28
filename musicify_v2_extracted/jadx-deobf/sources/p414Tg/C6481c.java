package p414Tg;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import android.util.JsonReader;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.exoplayer2.C16311C;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import ne.C20856m;
import org.json.JSONException;
import org.json.JSONObject;
import p289Ng.InterfaceC3997g;
import p331Pg.InterfaceC4662b;
import p352Qg.C4797h;
import p452Ve.C7204n;
import p899ue.C23514c;
import se.C23189c;

/* JADX INFO: renamed from: Tg.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6481c {

    /* JADX INFO: renamed from: d */
    public static final Pattern f21793d = Pattern.compile("[0-9]+s");

    /* JADX INFO: renamed from: e */
    public static final Charset f21794e = Charset.forName(C16311C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    public final Context f21795a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC4662b<InterfaceC3997g> f21796b;

    /* JADX INFO: renamed from: c */
    public final C6483e f21797c = new C6483e();

    public C6481c(Context context, InterfaceC4662b<InterfaceC3997g> interfaceC4662b) {
        this.f21795a = context;
        this.f21796b = interfaceC4662b;
    }

    /* JADX INFO: renamed from: a */
    public static URL m8715a(String str) throws C4797h {
        try {
            return new URL("https://firebaseinstallations.googleapis.com/v1/" + str);
        } catch (MalformedURLException e10) {
            throw new C4797h(e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m8716b(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        String str4 = null;
        if (errorStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f21794e));
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line);
                    sb2.append('\n');
                }
                str4 = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb2);
            } catch (IOException unused) {
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (IOException unused2) {
                }
                throw th2;
            }
            try {
                bufferedReader.close();
            } catch (IOException unused3) {
            }
        }
        if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str)) {
            return;
        }
        new StringBuilder(", ").append(str);
    }

    /* JADX INFO: renamed from: d */
    public static long m8717d(String str) {
        C20856m.m27420a("Invalid Expiration Timestamp.", f21793d.matcher(str).matches());
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* JADX INFO: renamed from: e */
    public static C6479a m8718e(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f21794e));
        C6480b.a aVarM8726a = AbstractC6484f.m8726a();
        jsonReader.beginObject();
        String strNextString = null;
        String strNextString2 = null;
        String strNextString3 = null;
        C6480b c6480b = null;
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                strNextString = jsonReader.nextString();
            } else if (strNextName.equals("fid")) {
                strNextString2 = jsonReader.nextString();
            } else if (strNextName.equals("refreshToken")) {
                strNextString3 = jsonReader.nextString();
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals(MVPDLinkQueryParameters.TOKEN)) {
                        aVarM8726a.f21790a = jsonReader.nextString();
                    } else if (strNextName2.equals("expiresIn")) {
                        aVarM8726a.f21791b = Long.valueOf(m8717d(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                C6480b c6480bM8714a = aVarM8726a.m8714a();
                jsonReader.endObject();
                c6480b = c6480bM8714a;
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return new C6479a(strNextString, strNextString2, strNextString3, c6480b, AbstractC6482d.a.f21798OK);
    }

    /* JADX INFO: renamed from: f */
    public static C6480b m8719f(HttpURLConnection httpURLConnection) throws IOException, AssertionError {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f21794e));
        C6480b.a aVarM8726a = AbstractC6484f.m8726a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals(MVPDLinkQueryParameters.TOKEN)) {
                aVarM8726a.f21790a = jsonReader.nextString();
            } else if (strNextName.equals("expiresIn")) {
                aVarM8726a.f21791b = Long.valueOf(m8717d(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        aVarM8726a.f21792c = AbstractC6484f.b.f21804OK;
        return aVarM8726a.m8714a();
    }

    /* JADX INFO: renamed from: g */
    public static void m8720g(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:18.0.0");
            m8722i(httpURLConnection, jSONObject.toString().getBytes(C16311C.UTF8_NAME));
        } catch (JSONException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m8721h(HttpURLConnection httpURLConnection) throws IOException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:18.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            m8722i(httpURLConnection, jSONObject2.toString().getBytes(C16311C.UTF8_NAME));
        } catch (JSONException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static void m8722i(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = httpURLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x008f  */
    /* JADX INFO: renamed from: c */
    public final HttpURLConnection m8723c(URL url, String str) throws C4797h {
        byte[] bArrDigest;
        MessageDigest messageDigest;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
            httpURLConnection.addRequestProperty("Accept", AppleHeaderName.ContentTypeApplicationJson);
            httpURLConnection.addRequestProperty("Content-Encoding", AppleHeaderName.ContentTypeGzip);
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            Context context = this.f21795a;
            httpURLConnection.addRequestProperty("X-Android-Package", context.getPackageName());
            InterfaceC3997g interfaceC3997g = this.f21796b.get();
            if (interfaceC3997g != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) C7204n.m9689a(interfaceC3997g.mo6071a()));
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException unused2) {
                }
            }
            String string = null;
            try {
                PackageInfo packageInfoM29836b = C23514c.m29838a(context).m29836b(64, context.getPackageName());
                Signature[] signatureArr = packageInfoM29836b.signatures;
                if (signatureArr == null || signatureArr.length != 1) {
                    bArrDigest = null;
                } else {
                    int i10 = 0;
                    while (true) {
                        if (i10 >= 2) {
                            messageDigest = null;
                            break;
                        }
                        try {
                            messageDigest = MessageDigest.getInstance("SHA1");
                            if (messageDigest != null) {
                                break;
                            }
                            i10++;
                        } catch (NoSuchAlgorithmException unused3) {
                        }
                    }
                    if (messageDigest == null) {
                        bArrDigest = null;
                    } else {
                        bArrDigest = messageDigest.digest(packageInfoM29836b.signatures[0].toByteArray());
                    }
                }
                if (bArrDigest == null) {
                    context.getPackageName();
                } else {
                    int length = bArrDigest.length;
                    StringBuilder sb2 = new StringBuilder(length + length);
                    for (int i11 = 0; i11 < length; i11++) {
                        char[] cArr = C23189c.f77414a;
                        sb2.append(cArr[(bArrDigest[i11] & 240) >>> 4]);
                        sb2.append(cArr[bArrDigest[i11] & 15]);
                    }
                    string = sb2.toString();
                }
            } catch (PackageManager.NameNotFoundException unused4) {
                context.getPackageName();
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", string);
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused5) {
            throw new C4797h("Firebase Installations Service is unavailable. Please try again later.");
        }
    }
}
