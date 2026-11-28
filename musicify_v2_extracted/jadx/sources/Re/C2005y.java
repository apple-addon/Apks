package Re;

import android.os.Bundle;
import com.apple.android.music.playback.BR;
import java.util.EnumMap;
import java.util.Objects;

/* JADX INFO: renamed from: Re.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2005y {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2005y f18217f = new C2005y((Boolean) null, 100, (Boolean) null, (String) null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f18218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f18220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f18221d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final EnumMap<C2007y1.a, A1> f18222e;

    public C2005y(Boolean bool, int i10, Boolean bool2, String str) {
        EnumMap<C2007y1.a, A1> enumMap = new EnumMap<>(C2007y1.a.class);
        this.f18222e = enumMap;
        enumMap.put(C2007y1.a.AD_USER_DATA, bool == null ? A1.UNINITIALIZED : bool.booleanValue() ? A1.GRANTED : A1.DENIED);
        this.f18218a = i10;
        this.f18219b = e();
        this.f18220c = bool2;
        this.f18221d = str;
    }

    public static C2005y a(int i10, Bundle bundle) {
        if (bundle == null) {
            return new C2005y((Boolean) null, i10, (Boolean) null, (String) null);
        }
        EnumMap enumMap = new EnumMap(C2007y1.a.class);
        for (C2007y1.a aVar : EnumC2012z1.DMA.a()) {
            enumMap.put(aVar, C2007y1.f(bundle.getString(aVar.zze)));
        }
        return new C2005y((EnumMap<C2007y1.a, A1>) enumMap, i10, bundle.containsKey("is_dma_region") ? Boolean.valueOf(bundle.getString("is_dma_region")) : null, bundle.getString("cps_display_str"));
    }

    public static C2005y b(String str) {
        if (str == null || str.length() <= 0) {
            return f18217f;
        }
        String[] strArrSplit = str.split(":");
        int i10 = Integer.parseInt(strArrSplit[0]);
        EnumMap enumMap = new EnumMap(C2007y1.a.class);
        C2007y1.a[] aVarArrA = EnumC2012z1.DMA.a();
        int length = aVarArrA.length;
        int i11 = 1;
        int i12 = 0;
        while (i12 < length) {
            enumMap.put(aVarArrA[i12], C2007y1.e(strArrSplit[i11].charAt(0)));
            i12++;
            i11++;
        }
        return new C2005y((EnumMap<C2007y1.a, A1>) enumMap, i10, (Boolean) null, (String) null);
    }

    public static Boolean c(Bundle bundle) {
        A1 a1F;
        if (bundle == null || (a1F = C2007y1.f(bundle.getString("ad_personalization"))) == null) {
            return null;
        }
        int i10 = B.f17179a[a1F.ordinal()];
        if (i10 == 3) {
            return Boolean.FALSE;
        }
        if (i10 != 4) {
            return null;
        }
        return Boolean.TRUE;
    }

    public final A1 d() {
        A1 a10 = this.f18222e.get(C2007y1.a.AD_USER_DATA);
        return a10 == null ? A1.UNINITIALIZED : a10;
    }

    public final String e() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f18218a);
        for (C2007y1.a aVar : EnumC2012z1.DMA.a()) {
            sb2.append(":");
            sb2.append(C2007y1.a(this.f18222e.get(aVar)));
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2005y)) {
            return false;
        }
        C2005y c2005y = (C2005y) obj;
        if (this.f18219b.equalsIgnoreCase(c2005y.f18219b) && Objects.equals(this.f18220c, c2005y.f18220c)) {
            return Objects.equals(this.f18221d, c2005y.f18221d);
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        Boolean bool = this.f18220c;
        if (bool == null) {
            i10 = 3;
        } else {
            i10 = bool.booleanValue() ? 7 : 13;
        }
        String str = this.f18221d;
        return ((str == null ? 17 : str.hashCode()) * BR.explicit) + (i10 * 29) + this.f18219b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("source=");
        sb2.append(C2007y1.g(this.f18218a));
        for (C2007y1.a aVar : EnumC2012z1.DMA.a()) {
            sb2.append(",");
            sb2.append(aVar.zze);
            sb2.append("=");
            A1 a10 = this.f18222e.get(aVar);
            if (a10 == null) {
                sb2.append("uninitialized");
            } else {
                int i10 = B.f17179a[a10.ordinal()];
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
        Boolean bool = this.f18220c;
        if (bool != null) {
            sb2.append(",isDmaRegion=");
            sb2.append(bool);
        }
        String str = this.f18221d;
        if (str != null) {
            sb2.append(",cpsDisplayStr=");
            sb2.append(str);
        }
        return sb2.toString();
    }

    public C2005y(EnumMap<C2007y1.a, A1> enumMap, int i10, Boolean bool, String str) {
        EnumMap<C2007y1.a, A1> enumMap2 = new EnumMap<>(C2007y1.a.class);
        this.f18222e = enumMap2;
        enumMap2.putAll(enumMap);
        this.f18218a = i10;
        this.f18219b = e();
        this.f18220c = bool;
        this.f18221d = str;
    }
}
