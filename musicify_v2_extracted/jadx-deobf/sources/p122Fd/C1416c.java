package p122Fd;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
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
import p000A.C0001b;
import p000A.C0002c;
import p064Ck.C0711q0;
import p101Ed.C1061c;
import p143Gd.AbstractC1656o;
import p143Gd.AbstractC1657p;
import p143Gd.AbstractC1664w;
import p143Gd.C1643b;
import p143Gd.C1644c;
import p143Gd.C1645d;
import p143Gd.C1646e;
import p143Gd.C1647f;
import p143Gd.C1648g;
import p143Gd.C1649h;
import p143Gd.C1650i;
import p143Gd.C1651j;
import p143Gd.C1652k;
import p143Gd.C1654m;
import p143Gd.EnumC1665x;
import p163Hd.AbstractC1953p;
import p163Hd.C1947j;
import p163Hd.C1952o;
import p184Id.AbstractC2375g;
import p184Id.C2369a;
import p184Id.C2370b;
import p184Id.InterfaceC2381m;
import p229Kg.C3317d;
import p246Ld.C3502a;
import p349Qd.InterfaceC4786a;

/* JADX INFO: renamed from: Fd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1416c implements InterfaceC2381m {

    /* JADX INFO: renamed from: a */
    public final C0711q0 f4401a;

    /* JADX INFO: renamed from: b */
    public final ConnectivityManager f4402b;

    /* JADX INFO: renamed from: c */
    public final Context f4403c;

    /* JADX INFO: renamed from: d */
    public final URL f4404d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC4786a f4405e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC4786a f4406f;

    /* JADX INFO: renamed from: g */
    public final int f4407g;

    /* JADX INFO: renamed from: Fd.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final URL f4408a;

        /* JADX INFO: renamed from: b */
        public final C1645d f4409b;

        /* JADX INFO: renamed from: c */
        public final String f4410c;

        public a(URL url, C1645d c1645d, String str) {
            this.f4408a = url;
            this.f4409b = c1645d;
            this.f4410c = str;
        }
    }

    /* JADX INFO: renamed from: Fd.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f4411a;

        /* JADX INFO: renamed from: b */
        public final URL f4412b;

        /* JADX INFO: renamed from: c */
        public final long f4413c;

        public b(int i10, URL url, long j10) {
            this.f4411a = i10;
            this.f4412b = url;
            this.f4413c = j10;
        }
    }

    public C1416c(Context context, InterfaceC4786a interfaceC4786a, InterfaceC4786a interfaceC4786a2) {
        C3317d c3317d = new C3317d();
        C1643b.f5338a.configure(c3317d);
        c3317d.f11142d = true;
        this.f4401a = new C0711q0(c3317d);
        this.f4403c = context;
        this.f4402b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f4404d = m2434c(C1414a.f4393c);
        this.f4405e = interfaceC4786a2;
        this.f4406f = interfaceC4786a;
        this.f4407g = 130000;
    }

    /* JADX INFO: renamed from: c */
    public static URL m2434c(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e10) {
            throw new IllegalArgumentException(C0001b.m5e("Invalid url: ", str), e10);
        }
    }

    @Override // p184Id.InterfaceC2381m
    /* JADX INFO: renamed from: a */
    public final C1947j mo2435a(C1947j c1947j) {
        int subtype;
        NetworkInfo activeNetworkInfo = this.f4402b.getActiveNetworkInfo();
        C1947j.a aVarM3262m = c1947j.m3262m();
        int i10 = Build.VERSION.SDK_INT;
        HashMap map = aVarM3262m.f6317f;
        if (map == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map.put("sdk-version", String.valueOf(i10));
        aVarM3262m.m3263a("model", Build.MODEL);
        aVarM3262m.m3263a("hardware", Build.HARDWARE);
        aVarM3262m.m3263a("device", Build.DEVICE);
        aVarM3262m.m3263a("product", Build.PRODUCT);
        aVarM3262m.m3263a("os-uild", Build.ID);
        aVarM3262m.m3263a("manufacturer", Build.MANUFACTURER);
        aVarM3262m.m3263a("fingerprint", Build.FINGERPRINT);
        Calendar.getInstance();
        long offset = TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
        HashMap map2 = aVarM3262m.f6317f;
        if (map2 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map2.put("tz-offset", String.valueOf(offset));
        int iM2797e = activeNetworkInfo == null ? AbstractC1664w.b.NONE.m2797e() : activeNetworkInfo.getType();
        HashMap map3 = aVarM3262m.f6317f;
        if (map3 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map3.put("net-type", String.valueOf(iM2797e));
        int i11 = -1;
        if (activeNetworkInfo == null) {
            subtype = AbstractC1664w.a.UNKNOWN_MOBILE_SUBTYPE.m2795e();
        } else {
            subtype = activeNetworkInfo.getSubtype();
            if (subtype == -1) {
                subtype = AbstractC1664w.a.COMBINED.m2795e();
            } else if (AbstractC1664w.a.m2794a(subtype) == null) {
                subtype = 0;
            }
        }
        HashMap map4 = aVarM3262m.f6317f;
        if (map4 == null) {
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }
        map4.put("mobile-subtype", String.valueOf(subtype));
        aVarM3262m.m3263a("country", Locale.getDefault().getCountry());
        aVarM3262m.m3263a("locale", Locale.getDefault().getLanguage());
        Context context = this.f4403c;
        String simOperator = ((TelephonyManager) context.getSystemService("phone")).getSimOperator();
        if (simOperator == null) {
            simOperator = "";
        }
        aVarM3262m.m3263a("mcc_mnc", simOperator);
        try {
            i11 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
        }
        aVarM3262m.m3263a("application_build", Integer.toString(i11));
        return aVarM3262m.m3248b();
    }

    @Override // p184Id.InterfaceC2381m
    /* JADX INFO: renamed from: b */
    public final C2370b mo2436b(C2369a c2369a) {
        String str;
        b bVarM2432b;
        String str2;
        Integer numValueOf;
        C1651j.a aVar;
        HashMap map = new HashMap();
        for (AbstractC1953p abstractC1953p : c2369a.f7675a) {
            String strMo3246k = abstractC1953p.mo3246k();
            if (map.containsKey(strMo3246k)) {
                ((List) map.get(strMo3246k)).add(abstractC1953p);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(abstractC1953p);
                map.put(strMo3246k, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            AbstractC1953p abstractC1953p2 = (AbstractC1953p) ((List) entry.getValue()).get(0);
            EnumC1665x enumC1665x = EnumC1665x.DEFAULT;
            long jMo501b = this.f4406f.mo501b();
            long jMo501b2 = this.f4405e.mo501b();
            C1646e c1646e = new C1646e(AbstractC1656o.a.ANDROID_FIREBASE, new C1644c(Integer.valueOf(abstractC1953p2.m3261h("sdk-version")), abstractC1953p2.m3260a("model"), abstractC1953p2.m3260a("hardware"), abstractC1953p2.m3260a("device"), abstractC1953p2.m3260a("product"), abstractC1953p2.m3260a("os-uild"), abstractC1953p2.m3260a("manufacturer"), abstractC1953p2.m3260a("fingerprint"), abstractC1953p2.m3260a("locale"), abstractC1953p2.m3260a("country"), abstractC1953p2.m3260a("mcc_mnc"), abstractC1953p2.m3260a("application_build")));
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
                AbstractC1953p abstractC1953p3 = (AbstractC1953p) it2.next();
                C1952o c1952oMo3240d = abstractC1953p3.mo3240d();
                C1061c c1061c = c1952oMo3240d.f6340a;
                Iterator it3 = it;
                Iterator it4 = it2;
                boolean zEquals = c1061c.equals(new C1061c("proto"));
                byte[] bArr = c1952oMo3240d.f6341b;
                if (zEquals) {
                    aVar = new C1651j.a();
                    aVar.f5422e = bArr;
                } else {
                    if (c1061c.equals(new C1061c("json"))) {
                        String str3 = new String(bArr, Charset.forName(C16311C.UTF8_NAME));
                        C1651j.a aVar2 = new C1651j.a();
                        aVar2.f5423f = str3;
                        aVar = aVar2;
                    } else if (Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 5)) {
                        new StringBuilder("Received event of unsupported encoding ").append(c1061c);
                    }
                    it = it3;
                    it2 = it4;
                }
                aVar.f5418a = Long.valueOf(abstractC1953p3.mo3241e());
                aVar.f5421d = Long.valueOf(abstractC1953p3.mo3247l());
                String str4 = abstractC1953p3.mo3238b().get("tz-offset");
                aVar.f5424g = Long.valueOf(str4 == null ? 0L : Long.valueOf(str4).longValue());
                aVar.f5425h = new C1654m(AbstractC1664w.b.m2796a(abstractC1953p3.m3261h("net-type")), AbstractC1664w.a.m2794a(abstractC1953p3.m3261h("mobile-subtype")));
                if (abstractC1953p3.mo3239c() != null) {
                    aVar.f5419b = abstractC1953p3.mo3239c();
                }
                if (abstractC1953p3.mo3244i() != null) {
                    aVar.f5420c = new C1647f(new C1650i(new C1649h(abstractC1953p3.mo3244i())), AbstractC1657p.a.EVENT_OVERRIDE);
                }
                if (abstractC1953p3.mo3242f() != null || abstractC1953p3.mo3243g() != null) {
                    aVar.f5426i = new C1648g(abstractC1953p3.mo3242f() != null ? abstractC1953p3.mo3242f() : null, abstractC1953p3.mo3243g() != null ? abstractC1953p3.mo3243g() : null);
                }
                String strM10d = aVar.f5418a == null ? " eventTimeMs" : "";
                if (aVar.f5421d == null) {
                    strM10d = strM10d.concat(" eventUptimeMs");
                }
                if (aVar.f5424g == null) {
                    strM10d = C0002c.m10d(strM10d, " timezoneOffsetSeconds");
                }
                if (!strM10d.isEmpty()) {
                    throw new IllegalStateException("Missing required properties:".concat(strM10d));
                }
                arrayList3.add(new C1651j(aVar.f5418a.longValue(), aVar.f5419b, aVar.f5420c, aVar.f5421d.longValue(), aVar.f5422e, aVar.f5423f, aVar.f5424g.longValue(), aVar.f5425h, aVar.f5426i));
                it = it3;
                it2 = it4;
            }
            arrayList2.add(new C1652k(jMo501b, jMo501b2, c1646e, numValueOf, str2, arrayList3, enumC1665x));
            it = it;
        }
        C1645d c1645d = new C1645d(arrayList2);
        byte[] bArr2 = c2369a.f7676b;
        URL urlM2434c = this.f4404d;
        if (bArr2 != null) {
            try {
                C1414a c1414aM2430a = C1414a.m2430a(bArr2);
                str = c1414aM2430a.f4398b;
                if (str == null) {
                    str = null;
                }
                String str5 = c1414aM2430a.f4397a;
                if (str5 != null) {
                    urlM2434c = m2434c(str5);
                }
            } catch (IllegalArgumentException unused2) {
                return new C2370b(AbstractC2375g.a.FATAL_ERROR, -1L);
            }
        } else {
            str = null;
        }
        try {
            a aVar3 = new a(urlM2434c, c1645d, str);
            C1415b c1415b = new C1415b(this, 0);
            int i10 = 5;
            do {
                bVarM2432b = c1415b.m2432b(aVar3);
                URL url = bVarM2432b.f4412b;
                if (url != null) {
                    C3502a.m5440a("CctTransportBackend", "Following redirect to: %s", url);
                    aVar3 = new a(url, aVar3.f4409b, aVar3.f4410c);
                } else {
                    aVar3 = null;
                }
                if (aVar3 == null) {
                    break;
                }
                i10--;
            } while (i10 >= 1);
            int i11 = bVarM2432b.f4411a;
            if (i11 == 200) {
                return new C2370b(AbstractC2375g.a.f7683OK, bVarM2432b.f4413c);
            }
            if (i11 < 500 && i11 != 404) {
                return i11 == 400 ? new C2370b(AbstractC2375g.a.INVALID_PAYLOAD, -1L) : new C2370b(AbstractC2375g.a.FATAL_ERROR, -1L);
            }
            return new C2370b(AbstractC2375g.a.TRANSIENT_ERROR, -1L);
        } catch (IOException unused3) {
            Log.isLoggable("TRuntime.".concat("CctTransportBackend"), 6);
            return new C2370b(AbstractC2375g.a.TRANSIENT_ERROR, -1L);
        }
    }
}
