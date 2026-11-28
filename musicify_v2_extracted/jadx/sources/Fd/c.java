package Fd;

import Ck.q0;
import Gd.e;
import Gd.f;
import Gd.g;
import Gd.h;
import Gd.i;
import Gd.k;
import Gd.o;
import Gd.w;
import Gd.x;
import Hd.j;
import Hd.p;
import Id.m;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q0 f4381a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f4382b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4383c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final URL f4384d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Qd.a f4385e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Qd.a f4386f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4387g;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final URL f4388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Gd.d f4389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f4390c;

        public a(URL url, Gd.d dVar, String str) {
            this.f4388a = url;
            this.f4389b = dVar;
            this.f4390c = str;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4391a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final URL f4392b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f4393c;

        public b(int i10, URL url, long j10) {
            this.f4391a = i10;
            this.f4392b = url;
            this.f4393c = j10;
        }
    }

    public c(Context context, Qd.a aVar, Qd.a aVar2) {
        Kg.d dVar = new Kg.d();
        Gd.b.f5299a.configure(dVar);
        dVar.f11017d = true;
        this.f4381a = new q0(dVar);
        this.f4383c = context;
        this.f4382b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f4384d = c(Fd.a.f4373c);
        this.f4385e = aVar2;
        this.f4386f = aVar;
        this.f4387g = 130000;
    }

    public static URL c(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException(A.b.e("Invalid url: ", str), e10);
        }
    }

    @Override // Id.m
    public final j a(j jVar) {
        int subtype;
        NetworkInfo activeNetworkInfo = this.f4382b.getActiveNetworkInfo();
        j.a aVarM = jVar.m();
        int i10 = Build.VERSION.SDK_INT;
        HashMap map = aVarM.f6263f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("sdk-version", String.valueOf(i10));
        aVarM.a("model", Build.MODEL);
        aVarM.a("hardware", Build.HARDWARE);
        aVarM.a("device", Build.DEVICE);
        aVarM.a("product", Build.PRODUCT);
        aVarM.a("os-uild", Build.ID);
        aVarM.a("manufacturer", Build.MANUFACTURER);
        aVarM.a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        HashMap map2 = aVarM.f6263f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("tz-offset", String.valueOf(offset));
        int iE = activeNetworkInfo == null ? w.b.NONE.e() : activeNetworkInfo.getType();
        HashMap map3 = aVarM.f6263f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("net-type", String.valueOf(iE));
        int i11 = -1;
        if (activeNetworkInfo == null) {
            subtype = w.a.UNKNOWN_MOBILE_SUBTYPE.e();
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                subtype = w.a.COMBINED.e();
            } else if (w.a.a(subtype) == null) {
                subtype = 0;
            }
        }
        HashMap map4 = aVarM.f6263f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("mobile-subtype", String.valueOf(subtype));
        aVarM.a("country", Locale.getDefault().getCountry());
        aVarM.a("locale", Locale.getDefault().getLanguage());
        Context context = this.f4383c;
        String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        aVarM.a("mcc_mnc", simOperator);
        try {
            i11 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
        }
        aVarM.a("application_build", Integer.toString(i11));
        return aVarM.b();
    }

    @Override // Id.m
    public final Id.b b(Id.a aVar) {
        String str;
        b bVarB;
        String str2;
        Integer numValueOf;
        Gd.j.a aVar2;
        HashMap map = new HashMap();
        for (p pVar : aVar.f7595a) {
            String strK = pVar.k();
            if (map.containsKey(strK)) {
                ((List) map.get(strK)).add(pVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(pVar);
                map.put(strK, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            p pVar2 = (p) ((List) entry.getValue()).get(0);
            x xVar = x.DEFAULT;
            long jB = this.f4386f.b();
            long jB2 = this.f4385e.b();
            e eVar = new e(o.a.ANDROID_FIREBASE, new Gd.c(Integer.valueOf(pVar2.h("sdk-version")), pVar2.a("model"), pVar2.a("hardware"), pVar2.a("device"), pVar2.a("product"), pVar2.a("os-uild"), pVar2.a("manufacturer"), pVar2.a("fingerprint"), pVar2.a("locale"), pVar2.a("country"), pVar2.a("mcc_mnc"), pVar2.a("application_build")));
            try {
                numValueOf = Integer.valueOf(Integer.parseInt((String) entry.getKey()));
                str2 = null;
            } catch (NumberFormatException unused) {
                str2 = (String) entry.getKey();
                numValueOf = null;
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = ((List) entry.getValue()).iterator();
            while (it2.hasNext()) {
                p pVar3 = (p) it2.next();
                Hd.o oVarD = pVar3.d();
                Ed.c cVar = oVarD.f6286a;
                Iterator it3 = it;
                Iterator it4 = it2;
                boolean zEquals = cVar.equals(new Ed.c("proto"));
                byte[] bArr = oVarD.f6287b;
                if (zEquals) {
                    aVar2 = new Gd.j.a();
                    aVar2.f5381e = bArr;
                } else {
                    if (cVar.equals(new Ed.c("json"))) {
                        String str3 = new String(bArr, Charset.forName(C.UTF8_NAME));
                        Gd.j.a aVar3 = new Gd.j.a();
                        aVar3.f5382f = str3;
                        aVar2 = aVar3;
                    } else if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 5)) {
                        new StringBuilder("Received event of unsupported encoding ").append(cVar);
                    }
                    it = it3;
                    it2 = it4;
                }
                aVar2.f5377a = Long.valueOf(pVar3.e());
                aVar2.f5380d = Long.valueOf(pVar3.l());
                String str4 = pVar3.b().get("tz-offset");
                aVar2.f5383g = Long.valueOf(str4 == null ? 0L : Long.valueOf(str4).longValue());
                aVar2.f5384h = new Gd.m(w.b.a(pVar3.h("net-type")), w.a.a(pVar3.h("mobile-subtype")));
                if (pVar3.c() != null) {
                    aVar2.f5378b = pVar3.c();
                }
                if (pVar3.i() != null) {
                    aVar2.f5379c = new f(new i(new h(pVar3.i())), Gd.p.a.EVENT_OVERRIDE);
                }
                if (pVar3.f() != null || pVar3.g() != null) {
                    aVar2.f5385i = new g(pVar3.f() != null ? pVar3.f() : null, pVar3.g() != null ? pVar3.g() : null);
                }
                String strD = aVar2.f5377a == null ? " eventTimeMs" : "";
                if (aVar2.f5380d == null) {
                    strD = strD.concat(" eventUptimeMs");
                }
                if (aVar2.f5383g == null) {
                    strD = A.c.d(strD, " timezoneOffsetSeconds");
                }
                if (!strD.isEmpty()) {
                    throw new IllegalStateException("Missing required properties:".concat(strD));
                }
                arrayList3.add(new Gd.j(aVar2.f5377a.longValue(), aVar2.f5378b, aVar2.f5379c, aVar2.f5380d.longValue(), aVar2.f5381e, aVar2.f5382f, aVar2.f5383g.longValue(), aVar2.f5384h, aVar2.f5385i));
                it = it3;
                it2 = it4;
            }
            arrayList2.add(new k(jB, jB2, eVar, numValueOf, str2, arrayList3, xVar));
            it = it;
        }
        Gd.d dVar = new Gd.d(arrayList2);
        byte[] bArr2 = aVar.f7596b;
        URL urlC = this.f4384d;
        if (bArr2 != null) {
            try {
                Fd.a aVarA = Fd.a.a(bArr2);
                str = aVarA.f4378b;
                if (str == null) {
                    str = null;
                }
                String str5 = aVarA.f4377a;
                if (str5 != null) {
                    urlC = c(str5);
                }
            } catch (IllegalArgumentException unused2) {
                return new Id.b(Id.g.a.FATAL_ERROR, -1L);
            }
        } else {
            str = null;
        }
        try {
            a aVar4 = new a(urlC, dVar, str);
            Fd.b bVar = new Fd.b(this, 0);
            int i10 = 5;
            do {
                bVarB = bVar.b(aVar4);
                URL url = bVarB.f4392b;
                if (url != null) {
                    Ld.a.a("CctTransportBackend", "Following redirect to: %s", url);
                    aVar4 = new a(url, aVar4.f4389b, aVar4.f4390c);
                } else {
                    aVar4 = null;
                }
                if (aVar4 == null) {
                    break;
                }
                i10--;
            } while (i10 >= 1);
            int i11 = bVarB.f4391a;
            if (i11 == 200) {
                return new Id.b(Id.g.a.OK, bVarB.f4393c);
            }
            if (i11 < 500 && i11 != 404) {
                return i11 == 400 ? new Id.b(Id.g.a.INVALID_PAYLOAD, -1L) : new Id.b(Id.g.a.FATAL_ERROR, -1L);
            }
            return new Id.b(Id.g.a.TRANSIENT_ERROR, -1L);
        } catch (IOException unused3) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            return new Id.b(Id.g.a.TRANSIENT_ERROR, -1L);
        }
    }
}
