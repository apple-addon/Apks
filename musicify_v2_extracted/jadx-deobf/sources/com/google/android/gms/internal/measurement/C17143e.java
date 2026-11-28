package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import p150H.C1787a;
import p434Uf.AbstractC6772L;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17143e {

    /* JADX INFO: renamed from: d */
    public static final AbstractC6772L<String> f55160d = AbstractC6772L.m9152u(3, "_syn", "_err", "_el");

    /* JADX INFO: renamed from: a */
    public String f55161a;

    /* JADX INFO: renamed from: b */
    public final long f55162b;

    /* JADX INFO: renamed from: c */
    public final HashMap f55163c;

    public C17143e(String str, long j10, HashMap map) {
        this.f55161a = str;
        this.f55162b = j10;
        HashMap map2 = new HashMap();
        this.f55163c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m21409a(String str, Object obj, Object obj2) {
        if (f55160d.contains(str) && (obj2 instanceof Double)) {
            return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
        }
        if (str.startsWith("_")) {
            if (!(obj instanceof String) && obj != null) {
                return obj;
            }
        } else {
            if (obj instanceof Double) {
                return obj2;
            }
            if (obj instanceof Long) {
                return Long.valueOf(Math.round(((Double) obj2).doubleValue()));
            }
            if (obj instanceof String) {
                return obj2.toString();
            }
        }
        return obj2;
    }

    public final /* synthetic */ Object clone() throws CloneNotSupportedException {
        return new C17143e(this.f55161a, this.f55162b, new HashMap(this.f55163c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17143e)) {
            return false;
        }
        C17143e c17143e = (C17143e) obj;
        if (this.f55162b == c17143e.f55162b && this.f55161a.equals(c17143e.f55161a)) {
            return this.f55163c.equals(c17143e.f55163c);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f55161a.hashCode() * 31;
        long j10 = this.f55162b;
        return this.f55163c.hashCode() + ((iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f55161a;
        String strValueOf = String.valueOf(this.f55163c);
        StringBuilder sbM3022h = C1787a.m3022h("Event{name='", str, "', timestamp=");
        sbM3022h.append(this.f55162b);
        sbM3022h.append(", params=");
        sbM3022h.append(strValueOf);
        sbM3022h.append("}");
        return sbM3022h.toString();
    }
}
