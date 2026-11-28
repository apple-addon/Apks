package Qg;

import Ve.F;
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
import org.json.JSONException;
import org.json.JSONObject;
import p283ne.C5538m;
import p326pg.p;
import p345qg.o;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements g {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object f15835m = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p229kg.f f15836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Tg.c f15837b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Sg.c f15838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f15839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p<Sg.b> f15840e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final l f15841f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f15842g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ExecutorService f15843h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o f15844i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f15845j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f15846k;
    public final ArrayList l;

    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f15848b;

        static {
            int[] iArr = new int[Tg.f.b.values().length];
            f15848b = iArr;
            try {
                iArr[Tg.f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15848b[Tg.f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15848b[Tg.f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[Tg.d.a.values().length];
            f15847a = iArr2;
            try {
                iArr2[Tg.d.a.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15847a[Tg.d.a.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static {
        new AtomicInteger(1);
    }

    @SuppressLint({"ThreadPoolCreation"})
    public f() {
        throw null;
    }

    @SuppressLint({"ThreadPoolCreation"})
    public f(final p229kg.f fVar, Pg.b bVar, ExecutorService executorService, o oVar) {
        fVar.a();
        Tg.c cVar = new Tg.c(fVar.f62893a, bVar);
        Sg.c cVar2 = new Sg.c(fVar);
        if (Oc.c.f14928b == null) {
            Oc.c.f14928b = new Oc.c(3);
        }
        Oc.c cVar3 = Oc.c.f14928b;
        if (n.f15856d == null) {
            n.f15856d = new n(cVar3);
        }
        n nVar = n.f15856d;
        p<Sg.b> pVar = new p<>(new Pg.b() { // from class: Qg.c
            @Override // Pg.b
            public final Object get() {
                return new Sg.b(fVar);
            }
        });
        l lVar = new l();
        this.f15842g = new Object();
        this.f15846k = new HashSet();
        this.l = new ArrayList();
        this.f15836a = fVar;
        this.f15837b = cVar;
        this.f15838c = cVar2;
        this.f15839d = nVar;
        this.f15840e = pVar;
        this.f15841f = lVar;
        this.f15843h = executorService;
        this.f15844i = oVar;
    }

    public final void a() {
        Sg.a aVarC;
        synchronized (f15835m) {
            try {
                p229kg.f fVar = this.f15836a;
                fVar.a();
                b bVarC = b.c(fVar.f62893a);
                try {
                    aVarC = this.f15838c.c();
                    Sg.c.a aVar = Sg.c.a.NOT_GENERATED;
                    Sg.c.a aVar2 = aVarC.f20627c;
                    if (aVar2 == aVar || aVar2 == Sg.c.a.ATTEMPT_MIGRATION) {
                        String strD = d(aVarC);
                        Sg.c cVar = this.f15838c;
                        Sg.a.C0206a c0206aH = aVarC.h();
                        c0206aH.f20633a = strD;
                        c0206aH.b(Sg.c.a.UNREGISTERED);
                        aVarC = c0206aH.a();
                        cVar.b(aVarC);
                    }
                    if (bVarC != null) {
                        bVarC.d();
                    }
                } catch (Throwable th2) {
                    if (bVarC != null) {
                        bVarC.d();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        g(aVarC);
        this.f15844i.execute(new e(this, 0));
    }

    public final Sg.a b(Sg.a aVar) throws h {
        HttpURLConnection httpURLConnectionC;
        Tg.b bVarF;
        p229kg.f fVar = this.f15836a;
        fVar.a();
        String str = fVar.f62895c.f62906a;
        String str2 = aVar.f20626b;
        p229kg.f fVar2 = this.f15836a;
        fVar2.a();
        String str3 = fVar2.f62895c.f62912g;
        String str4 = aVar.f20629e;
        Tg.c cVar = this.f15837b;
        Tg.e eVar = cVar.f21531c;
        if (!eVar.a()) {
            throw new h("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = Tg.c.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i10 = 0;
        while (true) {
            if (i10 > 1) {
                throw new h("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            httpURLConnectionC = cVar.c(urlA, str);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionC.setDoOutput(true);
                    Tg.c.h(httpURLConnectionC);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    eVar.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        bVarF = Tg.c.f(httpURLConnectionC);
                        break;
                    }
                    Tg.c.b(httpURLConnectionC, null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        Tg.b.a aVarA = Tg.f.a();
                        aVarA.f21526c = Tg.f.b.AUTH_ERROR;
                        bVarF = aVarA.a();
                        break;
                    }
                    if (responseCode == 429) {
                        throw new h("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Tg.b.a aVarA2 = Tg.f.a();
                        aVarA2.f21526c = Tg.f.b.BAD_CONFIG;
                        bVarF = aVarA2.a();
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i10++;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th2) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th2;
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int i11 = a.f15848b[bVarF.f21523c.ordinal()];
        if (i11 == 1) {
            n nVar = this.f15839d;
            nVar.getClass();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            nVar.f15857a.getClass();
            long seconds = timeUnit.toSeconds(System.currentTimeMillis());
            Sg.a.C0206a c0206aH = aVar.h();
            c0206aH.f20635c = bVarF.f21521a;
            c0206aH.f20637e = Long.valueOf(bVarF.f21522b);
            c0206aH.f20638f = Long.valueOf(seconds);
            return c0206aH.a();
        }
        if (i11 == 2) {
            Sg.a.C0206a c0206aH2 = aVar.h();
            c0206aH2.f20639g = "BAD CONFIG";
            c0206aH2.b(Sg.c.a.REGISTER_ERROR);
            return c0206aH2.a();
        }
        if (i11 != 3) {
            throw new h("Firebase Installations Service is unavailable. Please try again later.");
        }
        synchronized (this) {
            this.f15845j = null;
        }
        Sg.a.C0206a c0206aH3 = aVar.h();
        c0206aH3.b(Sg.c.a.NOT_GENERATED);
        return c0206aH3.a();
    }

    public final void c() {
        p229kg.f fVar = this.f15836a;
        fVar.a();
        C5538m.f(fVar.f62895c.f62907b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fVar.a();
        C5538m.f(fVar.f62895c.f62912g, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fVar.a();
        C5538m.f(fVar.f62895c.f62906a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        fVar.a();
        String str = fVar.f62895c.f62907b;
        Pattern pattern = n.f15855c;
        C5538m.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        fVar.a();
        C5538m.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", n.f15855c.matcher(fVar.f62895c.f62906a).matches());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003e A[Catch: all -> 0x0040, DONT_GENERATE, TRY_ENTER, TryCatch #0 {all -> 0x0040, blocks: (B:10:0x002f, B:11:0x0031, B:15:0x003e, B:19:0x0042, B:20:0x0046, B:28:0x005a, B:12:0x0032, B:13:0x003b), top: B:33:0x002f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0042 A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:10:0x002f, B:11:0x0031, B:15:0x003e, B:19:0x0042, B:20:0x0046, B:28:0x005a, B:12:0x0032, B:13:0x003b), top: B:33:0x002f, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x002f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    /* JADX WARN: Code duplicated, block: B:8:0x0024  */
    public final String d(Sg.a aVar) {
        Sg.b bVar;
        String string;
        p229kg.f fVar = this.f15836a;
        fVar.a();
        if (!fVar.f62894b.equals("CHIME_ANDROID_SDK")) {
            p229kg.f fVar2 = this.f15836a;
            fVar2.a();
            if ("[DEFAULT]".equals(fVar2.f62894b)) {
                if (aVar.f20627c == Sg.c.a.ATTEMPT_MIGRATION) {
                    bVar = this.f15840e.get();
                    synchronized (bVar.f20641a) {
                        try {
                            synchronized (bVar.f20641a) {
                                string = bVar.f20641a.getString("|S|id", null);
                            }
                            if (string != null) {
                                string = bVar.a();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    this.f15841f.getClass();
                    return l.a();
                }
            }
        } else if (aVar.f20627c == Sg.c.a.ATTEMPT_MIGRATION) {
            bVar = this.f15840e.get();
            synchronized (bVar.f20641a) {
                synchronized (bVar.f20641a) {
                    string = bVar.f20641a.getString("|S|id", null);
                    if (string != null) {
                        string = bVar.a();
                    }
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    this.f15841f.getClass();
                    return l.a();
                }
            }
        }
        this.f15841f.getClass();
        return l.a();
    }

    public final Sg.a e(Sg.a aVar) throws h {
        Tg.a aVarE;
        String str = aVar.f20626b;
        String string = null;
        if (str != null && str.length() == 11) {
            Sg.b bVar = this.f15840e.get();
            synchronized (bVar.f20641a) {
                try {
                    String[] strArr = Sg.b.f20640c;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= 4) {
                            break;
                        }
                        String str2 = strArr[i10];
                        String string2 = bVar.f20641a.getString("|T|" + bVar.f20642b + "|" + str2, null);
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
        Tg.c cVar = this.f15837b;
        p229kg.f fVar = this.f15836a;
        fVar.a();
        String str3 = fVar.f62895c.f62906a;
        String str4 = aVar.f20626b;
        p229kg.f fVar2 = this.f15836a;
        fVar2.a();
        String str5 = fVar2.f62895c.f62912g;
        p229kg.f fVar3 = this.f15836a;
        fVar3.a();
        String str6 = fVar3.f62895c.f62907b;
        Tg.e eVar = cVar.f21531c;
        if (!eVar.a()) {
            throw new h("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = Tg.c.a("projects/" + str5 + "/installations");
        int i11 = 0;
        while (true) {
            if (i11 > 1) {
                throw new h("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionC = cVar.c(urlA, str3);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (string != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", string);
                    }
                    Tg.c.g(httpURLConnectionC, str4, str6);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    eVar.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        aVarE = Tg.c.e(httpURLConnectionC);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        break;
                    }
                    Tg.c.b(httpURLConnectionC, str6, str3, str5);
                    if (responseCode == 429) {
                        throw new h("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Tg.a aVar2 = new Tg.a(null, null, null, null, Tg.d.a.BAD_CONFIG);
                        httpURLConnectionC.disconnect();
                        TrafficStats.clearThreadStatsTag();
                        aVarE = aVar2;
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i11++;
                } catch (Throwable th3) {
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th3;
                }
            } catch (IOException | AssertionError unused2) {
            }
        }
        int i12 = a.f15847a[aVarE.f21520e.ordinal()];
        if (i12 != 1) {
            if (i12 != 2) {
                throw new h("Firebase Installations Service is unavailable. Please try again later.");
            }
            Sg.a.C0206a c0206aH = aVar.h();
            c0206aH.f20639g = "BAD CONFIG";
            c0206aH.b(Sg.c.a.REGISTER_ERROR);
            return c0206aH.a();
        }
        String str7 = aVarE.f21517b;
        String str8 = aVarE.f21518c;
        n nVar = this.f15839d;
        nVar.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        nVar.f15857a.getClass();
        long seconds = timeUnit.toSeconds(System.currentTimeMillis());
        Tg.b bVar2 = aVarE.f21519d;
        String str9 = bVar2.f21521a;
        long j10 = bVar2.f21522b;
        Sg.a.C0206a c0206aH2 = aVar.h();
        c0206aH2.f20633a = str7;
        c0206aH2.b(Sg.c.a.REGISTERED);
        c0206aH2.f20635c = str9;
        c0206aH2.f20636d = str8;
        c0206aH2.f20637e = Long.valueOf(j10);
        c0206aH2.f20638f = Long.valueOf(seconds);
        return c0206aH2.a();
    }

    public final void f(Exception exc) {
        synchronized (this.f15842g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((m) it.next()).a(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void g(Sg.a aVar) {
        synchronized (this.f15842g) {
            try {
                Iterator it = this.l.iterator();
                while (it.hasNext()) {
                    if (((m) it.next()).b(aVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Qg.g
    public final F getId() {
        String str;
        c();
        synchronized (this) {
            str = this.f15845j;
        }
        if (str != null) {
            return Ve.n.e(str);
        }
        Ve.l lVar = new Ve.l();
        j jVar = new j(lVar);
        synchronized (this.f15842g) {
            this.l.add(jVar);
        }
        F f10 = lVar.f24187a;
        this.f15843h.execute(new A3.b(this, 2));
        return f10;
    }

    @Override // Qg.g
    public final F getToken() {
        c();
        Ve.l lVar = new Ve.l();
        i iVar = new i(this.f15839d, lVar);
        synchronized (this.f15842g) {
            this.l.add(iVar);
        }
        this.f15843h.execute(new d(this, 0));
        return lVar.f24187a;
    }
}
