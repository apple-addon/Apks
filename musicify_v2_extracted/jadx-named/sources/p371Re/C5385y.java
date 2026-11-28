package p371Re;

import android.os.Bundle;
import com.apple.android.music.playback.C13449BR;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: renamed from: Re.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5385y {

    /* JADX INFO: renamed from: f */
    public static final C5385y f18453f = new C5385y((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a */
    public final int f18454a;

    /* JADX INFO: renamed from: b */
    public final String f18455b;

    /* JADX INFO: renamed from: c */
    public final Boolean f18456c;

    /* JADX INFO: renamed from: d */
    public final String f18457d;

    /* JADX INFO: renamed from: e */
    public final EnumMap<C5387y1.a, EnumC5115A1> f18458e;

    public C5385y(Boolean bool, int i10, Boolean bool2, String str) {
        EnumMap<C5387y1.a, EnumC5115A1> enumMap = new EnumMap<>(C5387y1.a.class);
        this.f18458e = enumMap;
        enumMap.put(C5387y1.a.AD_USER_DATA, bool == null ? EnumC5115A1.UNINITIALIZED : bool.booleanValue() ? EnumC5115A1.GRANTED : EnumC5115A1.DENIED);
        this.f18454a = i10;
        this.f18455b = m7998e();
        this.f18456c = bool2;
        this.f18457d = str;
    }

    /* JADX INFO: renamed from: a */
    public static C5385y m7994a(int i10, Bundle bundle) {
        if (bundle == null) {
            return new C5385y((Boolean) null, i10, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(C5387y1.a.class);
        for (C5387y1.a aVar : EnumC5392z1.DMA.m8021a()) {
            enumMap.put(aVar, C5387y1.m8005f(bundle.getString(aVar.zze)));
        }
        return new C5385y((EnumMap<C5387y1.a, EnumC5115A1>) enumMap, i10, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    /* JADX INFO: renamed from: b */
    public static C5385y m7995b(String str) {
        if (str == null || str.length() <= 0) {
            return f18453f;
        }
        String[] strArrSplit = str.split(":");
        int i10 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(C5387y1.a.class);
        C5387y1.a[] aVarArrM8021a = EnumC5392z1.DMA.m8021a();
        int length = aVarArrM8021a.length;
        int i11 = 1;
        int i12 = 0;
        while (i12 < length) {
            enumMap.put(aVarArrM8021a[i12], C5387y1.m8004e(strArrSplit[i11].charAt(0)));
            i12++;
            i11++;
        }
        return new C5385y((EnumMap<C5387y1.a, EnumC5115A1>) enumMap, i10, (Boolean) null, (String) null);
    }

    /* JADX INFO: renamed from: c */
    public static Boolean m7996c(Bundle bundle) {
        EnumC5115A1 enumC5115A1M8005f;
        if (bundle == null || (enumC5115A1M8005f = C5387y1.m8005f(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i10 = C5118B.f17398a[enumC5115A1M8005f.ordinal()];
        if (i10 == 3) {
            return Boolean.FALSE;
        }
        if (i10 != 4) {
            return null;
        }
        return Boolean.TRUE;
    }

    /* JADX INFO: renamed from: d */
    public final EnumC5115A1 m7997d() {
        EnumC5115A1 enumC5115A1 = this.f18458e.get(C5387y1.a.AD_USER_DATA);
        return enumC5115A1 == null ? EnumC5115A1.UNINITIALIZED : enumC5115A1;
    }

    /* JADX INFO: renamed from: e */
    public final String m7998e() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18454a);
        for (C5387y1.a aVar : EnumC5392z1.DMA.m8021a()) {
            sb2.append(":");
            sb2.append(C5387y1.m8001a(this.f18458e.get(aVar)));
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C5385y)) {
            return false;
        }
        C5385y c5385y = (C5385y) obj;
        if (this.f18455b.equalsIgnoreCase(c5385y.f18455b) && Objects.equals(this.f18456c, c5385y.f18456c)) {
            return Objects.equals(this.f18457d, c5385y.f18457d);
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        Boolean bool = this.f18456c;
        if (bool == null) {
            i10 = 3;
        } else {
            i10 = bool.booleanValue() ? 7 : 13;
        }
        String str = this.f18457d;
        return ((str == null ? 17 : str.hashCode()) * C13449BR.explicit) + (i10 * 29) + this.f18455b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(C5387y1.m8006g(this.f18454a));
        for (C5387y1.a aVar : EnumC5392z1.DMA.m8021a()) {
            sb2.append(",");
            sb2.append(aVar.zze);
            sb2.append("=");
            EnumC5115A1 enumC5115A1 = this.f18458e.get(aVar);
            if (enumC5115A1 == null) {
                sb2.append("uninitialized");
            } else {
                int i10 = C5118B.f17398a[enumC5115A1.ordinal()];
                if (i10 == 1) {
                    sb2.append("uninitialized");
                } else if (i10 == 2) {
                    sb2.append("eu_consent_policy");
                } else if (i10 == 3) {
                    sb2.append("denied");
                } else if (i10 == 4) {
                    sb2.append("granted");
                }
            }
        }
        Boolean bool = this.f18456c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f18457d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }

    public C5385y(EnumMap<C5387y1.a, EnumC5115A1> enumMap, int i10, Boolean bool, String str) {
        EnumMap<C5387y1.a, EnumC5115A1> enumMap2 = new EnumMap<>(C5387y1.a.class);
        this.f18458e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f18454a = i10;
        this.f18455b = m7998e();
        this.f18456c = bool;
        this.f18457d = str;
    }
}
