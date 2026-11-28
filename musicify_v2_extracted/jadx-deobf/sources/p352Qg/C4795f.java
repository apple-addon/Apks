package p352Qg;

import android.annotation.SuppressLint;
import android.net.TrafficStats;
import android.text.TextUtils;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import kg.C19945f;
import ne.C20856m;
import org.json.JSONException;
import org.json.JSONObject;
import p003A3.RunnableC0047b;
import p306Oc.C4446c;
import p331Pg.InterfaceC4662b;
import p393Sg.C6201a;
import p393Sg.C6202b;
import p393Sg.C6203c;
import p414Tg.AbstractC6482d;
import p414Tg.AbstractC6484f;
import p414Tg.C6479a;
import p414Tg.C6480b;
import p414Tg.C6481c;
import p414Tg.C6483e;
import p452Ve.C7190F;
import p452Ve.C7202l;
import p452Ve.C7204n;
import p835qg.ExecutorC22826o;
import pg.C21654p;

/* JADX INFO: renamed from: Qg.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4795f implements InterfaceC4796g {

    /* JADX INFO: renamed from: m */
    public static final Object f16031m = new Object();

    /* JADX INFO: renamed from: a */
    public final C19945f f16032a;

    /* JADX INFO: renamed from: b */
    public final C6481c f16033b;

    /* JADX INFO: renamed from: c */
    public final C6203c f16034c;

    /* JADX INFO: renamed from: d */
    public final C4803n f16035d;

    /* JADX INFO: renamed from: e */
    public final C21654p<C6202b> f16036e;

    /* JADX INFO: renamed from: f */
    public final C4801l f16037f;

    /* JADX INFO: renamed from: g */
    public final Object f16038g;

    /* JADX INFO: renamed from: h */
    public final ExecutorService f16039h;

    /* JADX INFO: renamed from: i */
    public final ExecutorC22826o f16040i;

    /* JADX INFO: renamed from: j */
    public String f16041j;

    /* JADX INFO: renamed from: k */
    public final HashSet f16042k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f16043l;

    /* JADX INFO: renamed from: Qg.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16044a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f16045b;

        static {
            int[] iArr = new int[AbstractC6484f.b.values().length];
            f16045b = iArr;
            try {
                iArr[AbstractC6484f.b.f21804OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16045b[AbstractC6484f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16045b[AbstractC6484f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[AbstractC6482d.a.values().length];
            f16044a = iArr2;
            try {
                iArr2[AbstractC6482d.a.f21798OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16044a[AbstractC6482d.a.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        new AtomicInteger(1);
    }

    @SuppressLint({"ThreadPoolCreation"})
    public C4795f() {
        throw null;
    }

    @SuppressLint({"ThreadPoolCreation"})
    public C4795f(final C19945f c19945f, InterfaceC4662b interfaceC4662b, ExecutorService executorService, ExecutorC22826o executorC22826o) {
        c19945f.m26416a();
        C6481c c6481c = new C6481c(c19945f.f64510a, interfaceC4662b);
        C6203c c6203c = new C6203c(c19945f);
        if (C4446c.f15117b == null) {
            C4446c.f15117b = new C4446c(3);
        }
        C4446c c4446c = C4446c.f15117b;
        if (C4803n.f16053d == null) {
            C4803n.f16053d = new C4803n(c4446c);
        }
        C4803n c4803n = C4803n.f16053d;
        C21654p<C6202b> c21654p = new C21654p<>(new InterfaceC4662b() { // from class: Qg.c
            @Override // p331Pg.InterfaceC4662b
            public final Object get() {
                return new C6202b(c19945f);
            }
        });
        C4801l c4801l = new C4801l();
        this.f16038g = new Object();
        this.f16042k = new HashSet();
        this.f16043l = new ArrayList();
        this.f16032a = c19945f;
        this.f16033b = c6481c;
        this.f16034c = c6203c;
        this.f16035d = c4803n;
        this.f16036e = c21654p;
        this.f16037f = c4801l;
        this.f16039h = executorService;
        this.f16040i = executorC22826o;
    }

    /* JADX INFO: renamed from: a */
    public final void m7073a() {
        C6201a c6201aM8479c;
        synchronized (f16031m) {
            try {
                C19945f c19945f = this.f16032a;
                c19945f.m26416a();
                C4791b c4791bM7069c = C4791b.m7069c(c19945f.f64510a);
                try {
                    c6201aM8479c = this.f16034c.m8479c();
                    C6203c.a aVar = C6203c.a.NOT_GENERATED;
                    C6203c.a aVar2 = c6201aM8479c.f20889c;
                    if (aVar2 == aVar || aVar2 == C6203c.a.ATTEMPT_MIGRATION) {
                        String strM7076d = m7076d(c6201aM8479c);
                        C6203c c6203c = this.f16034c;
                        C6201a.a aVarM8473h = c6201aM8479c.m8473h();
                        aVarM8473h.f20895a = strM7076d;
                        aVarM8473h.m8475b(C6203c.a.UNREGISTERED);
                        c6201aM8479c = aVarM8473h.m8474a();
                        c6203c.m8478b(c6201aM8479c);
                    }
                    if (c4791bM7069c != null) {
                        c4791bM7069c.m7072d();
                    }
                } catch (Throwable th2) {
                    if (c4791bM7069c != null) {
                        c4791bM7069c.m7072d();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        m7079g(c6201aM8479c);
        this.f16040i.execute(new RunnableC4794e(this, 0));
    }

    /* JADX INFO: renamed from: b */
    public final C6201a m7074b(C6201a c6201a) throws C4797h {
        HttpURLConnection httpURLConnectionM8723c;
        C6480b c6480bM8719f;
        C19945f c19945f = this.f16032a;
        c19945f.m26416a();
        String str = c19945f.f64512c.f64523a;
        String str2 = c6201a.f20888b;
        C19945f c19945f2 = this.f16032a;
        c19945f2.m26416a();
        String str3 = c19945f2.f64512c.f64529g;
        String str4 = c6201a.f20891e;
        C6481c c6481c = this.f16033b;
        C6483e c6483e = c6481c.f21797c;
        if (!c6483e.m8724a()) {
            throw new C4797h("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlM8715a = C6481c.m8715a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i10 = 0;
        while (true) {
            if (i10 > 1) {
                throw new C4797h("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            httpURLConnectionM8723c = c6481c.m8723c(urlM8715a, str);
            try {
                try {
                    httpURLConnectionM8723c.setRequestMethod("POST");
                    httpURLConnectionM8723c.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM8723c.setDoOutput(true);
                    C6481c.m8721h(httpURLConnectionM8723c);
                    int responseCode = httpURLConnectionM8723c.getResponseCode();
                    c6483e.m8725b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        c6480bM8719f = C6481c.m8719f(httpURLConnectionM8723c);
                        break;
                    }
                    C6481c.m8716b(httpURLConnectionM8723c, null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        C6480b.a aVarM8726a = AbstractC6484f.m8726a();
                        aVarM8726a.f21792c = AbstractC6484f.b.AUTH_ERROR;
                        c6480bM8719f = aVarM8726a.m8714a();
                        break;
                    }
                    if (responseCode == 429) {
                        throw new C4797h("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        C6480b.a aVarM8726a2 = AbstractC6484f.m8726a();
                        aVarM8726a2.f21792c = AbstractC6484f.b.BAD_CONFIG;
                        c6480bM8719f = aVarM8726a2.m8714a();
                        break;
                    }
                    httpURLConnectionM8723c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i10++;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th2) {
                httpURLConnectionM8723c.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        httpURLConnectionM8723c.disconnect();
        TrafficStats.clearThreadStatsTag();
        int i11 = a.f16045b[c6480bM8719f.f21789c.ordinal()];
        if (i11 == 1) {
            C4803n c4803n = this.f16035d;
            c4803n.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            c4803n.f16054a.getClass();
            long seconds = timeUnit.toSeconds(System.currentTimeMillis());
            C6201a.a aVarM8473h = c6201a.m8473h();
            aVarM8473h.f20897c = c6480bM8719f.f21787a;
            aVarM8473h.f20899e = Long.valueOf(c6480bM8719f.f21788b);
            aVarM8473h.f20900f = Long.valueOf(seconds);
            return aVarM8473h.m8474a();
        }
        if (i11 == 2) {
            C6201a.a aVarM8473h2 = c6201a.m8473h();
            aVarM8473h2.f20901g = "BAD CONFIG";
            aVarM8473h2.m8475b(C6203c.a.REGISTER_ERROR);
            return aVarM8473h2.m8474a();
        }
        if (i11 != 3) {
            throw new C4797h("Firebase Installations Service is unavailable. Please try again later.");
        }
        synchronized (this) {
            this.f16041j = null;
        }
        C6201a.a aVarM8473h3 = c6201a.m8473h();
        aVarM8473h3.m8475b(C6203c.a.NOT_GENERATED);
        return aVarM8473h3.m8474a();
    }

    /* JADX INFO: renamed from: c */
    public final void m7075c() {
        C19945f c19945f = this.f16032a;
        c19945f.m26416a();
        C20856m.m27425f(c19945f.f64512c.f64524b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c19945f.m26416a();
        C20856m.m27425f(c19945f.f64512c.f64529g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c19945f.m26416a();
        C20856m.m27425f(c19945f.f64512c.f64523a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        c19945f.m26416a();
        String str = c19945f.f64512c.f64524b;
        Pattern pattern = C4803n.f16052c;
        C20856m.m27420a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        c19945f.m26416a();
        C20856m.m27420a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", C4803n.f16052c.matcher(c19945f.f64512c.f64523a).matches());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e A[Catch: all -> 0x0040, DONT_GENERATE, TRY_ENTER, TryCatch #0 {all -> 0x0040, blocks: (B:10:0x002f, B:11:0x0031, B:15:0x003e, B:19:0x0042, B:20:0x0046, B:28:0x005a, B:12:0x0032, B:13:0x003b), top: B:33:0x002f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0042 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:10:0x002f, B:11:0x0031, B:15:0x003e, B:19:0x0042, B:20:0x0046, B:28:0x005a, B:12:0x0032, B:13:0x003b), top: B:33:0x002f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    /* JADX INFO: renamed from: d */
    public final String m7076d(C6201a c6201a) {
        C6202b c6202b;
        String string;
        C19945f c19945f = this.f16032a;
        c19945f.m26416a();
        if (!c19945f.f64511b.equals("CHIME_ANDROID_SDK")) {
            C19945f c19945f2 = this.f16032a;
            c19945f2.m26416a();
            if ("[DEFAULT]".equals(c19945f2.f64511b)) {
                if (c6201a.f20889c == C6203c.a.ATTEMPT_MIGRATION) {
                    c6202b = this.f16036e.get();
                    synchronized (c6202b.f20903a) {
                        try {
                            synchronized (c6202b.f20903a) {
                                string = c6202b.f20903a.getString("|S|id", null);
                            }
                            if (string != null) {
                                string = c6202b.m8476a();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    this.f16037f.getClass();
                    return C4801l.m7082a();
                }
            }
        } else if (c6201a.f20889c == C6203c.a.ATTEMPT_MIGRATION) {
            c6202b = this.f16036e.get();
            synchronized (c6202b.f20903a) {
                synchronized (c6202b.f20903a) {
                    string = c6202b.f20903a.getString("|S|id", null);
                    if (string != null) {
                        string = c6202b.m8476a();
                    }
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    this.f16037f.getClass();
                    return C4801l.m7082a();
                }
            }
        }
        this.f16037f.getClass();
        return C4801l.m7082a();
    }

    /* JADX INFO: renamed from: e */
    public final C6201a m7077e(C6201a c6201a) throws C4797h {
        C6479a c6479aM8718e;
        String str = c6201a.f20888b;
        String string = null;
        if (str != null && str.length() == 11) {
            C6202b c6202b = this.f16036e.get();
            synchronized (c6202b.f20903a) {
                try {
                    String[] strArr = C6202b.f20902c;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= 4) {
                            break;
                        }
                        String str2 = strArr[i10];
                        String string2 = c6202b.f20903a.getString("|T|" + c6202b.f20904b + "|" + str2, null);
                        if (string2 != null && !string2.isEmpty()) {
                            if (string2.startsWith("{")) {
                                try {
                                    string = new JSONObject(string2).getString(MVPDLinkQueryParameters.TOKEN);
                                } catch (JSONException unused) {
                                }
                            } else {
                                string = string2;
                            }
                            break;
                        }
                        i10++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        C6481c c6481c = this.f16033b;
        C19945f c19945f = this.f16032a;
        c19945f.m26416a();
        String str3 = c19945f.f64512c.f64523a;
        String str4 = c6201a.f20888b;
        C19945f c19945f2 = this.f16032a;
        c19945f2.m26416a();
        String str5 = c19945f2.f64512c.f64529g;
        C19945f c19945f3 = this.f16032a;
        c19945f3.m26416a();
        String str6 = c19945f3.f64512c.f64524b;
        C6483e c6483e = c6481c.f21797c;
        if (!c6483e.m8724a()) {
            throw new C4797h("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlM8715a = C6481c.m8715a("projects/" + str5 + "/installations");
        int i11 = 0;
        while (true) {
            if (i11 > 1) {
                throw new C4797h("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM8723c = c6481c.m8723c(urlM8715a, str3);
            try {
                try {
                    httpURLConnectionM8723c.setRequestMethod("POST");
                    httpURLConnectionM8723c.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionM8723c.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    C6481c.m8720g(httpURLConnectionM8723c, str4, str6);
                    int responseCode = httpURLConnectionM8723c.getResponseCode();
                    c6483e.m8725b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        c6479aM8718e = C6481c.m8718e(httpURLConnectionM8723c);
                        httpURLConnectionM8723c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    C6481c.m8716b(httpURLConnectionM8723c, str6, str3, str5);
                    if (responseCode == 429) {
                        throw new C4797h("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        C6479a c6479a = new C6479a(null, null, null, null, AbstractC6482d.a.BAD_CONFIG);
                        httpURLConnectionM8723c.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        c6479aM8718e = c6479a;
                        break;
                    }
                    httpURLConnectionM8723c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i11++;
                } catch (Throwable th3) {
                    httpURLConnectionM8723c.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th3;
                }
            } catch (IOException | AssertionError unused2) {
            }
        }
        int i12 = a.f16044a[c6479aM8718e.f21786e.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                throw new C4797h("Firebase Installations Service is unavailable. Please try again later.");
            }
            C6201a.a aVarM8473h = c6201a.m8473h();
            aVarM8473h.f20901g = "BAD CONFIG";
            aVarM8473h.m8475b(C6203c.a.REGISTER_ERROR);
            return aVarM8473h.m8474a();
        }
        String str7 = c6479aM8718e.f21783b;
        String str8 = c6479aM8718e.f21784c;
        C4803n c4803n = this.f16035d;
        c4803n.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c4803n.f16054a.getClass();
        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
        C6480b c6480b = c6479aM8718e.f21785d;
        String str9 = c6480b.f21787a;
        long j10 = c6480b.f21788b;
        C6201a.a aVarM8473h2 = c6201a.m8473h();
        aVarM8473h2.f20895a = str7;
        aVarM8473h2.m8475b(C6203c.a.REGISTERED);
        aVarM8473h2.f20897c = str9;
        aVarM8473h2.f20898d = str8;
        aVarM8473h2.f20899e = Long.valueOf(j10);
        aVarM8473h2.f20900f = Long.valueOf(seconds);
        return aVarM8473h2.m8474a();
    }

    /* JADX INFO: renamed from: f */
    public final void m7078f(Exception exc) {
        synchronized (this.f16038g) {
            try {
                Iterator it = this.f16043l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC4802m) it.next()).mo7080a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7079g(C6201a c6201a) {
        synchronized (this.f16038g) {
            try {
                Iterator it = this.f16043l.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC4802m) it.next()).mo7081b(c6201a)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p352Qg.InterfaceC4796g
    public final C7190F getId() {
        String str;
        m7075c();
        synchronized (this) {
            str = this.f16041j;
        }
        if (str != null) {
            return C7204n.m9693e(str);
        }
        C7202l c7202l = new C7202l();
        C4799j c4799j = new C4799j(c7202l);
        synchronized (this.f16038g) {
            this.f16043l.add(c4799j);
        }
        C7190F c7190f = c7202l.f24506a;
        this.f16039h.execute(new RunnableC0047b(this, 2));
        return c7190f;
    }

    @Override // p352Qg.InterfaceC4796g
    public final C7190F getToken() {
        m7075c();
        C7202l c7202l = new C7202l();
        C4798i c4798i = new C4798i(this.f16035d, c7202l);
        synchronized (this.f16038g) {
            this.f16043l.add(c4798i);
        }
        this.f16039h.execute(new RunnableC4793d(this, 0));
        return c7202l.f24506a;
    }
}
