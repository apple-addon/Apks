package com.google.android.gms.internal.measurement;

import H.C1151a;
import java.util.HashMap;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4587e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Uf.L<String> f53716d = Uf.L.u(3, "_syn", "_err", "_el");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f53717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f53718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f53719c;

    public C4587e(String str, long j10, HashMap map) {
        this.f53717a = str;
        this.f53718b = j10;
        HashMap map2 = new HashMap();
        this.f53719c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public static Object a(String str, Object obj, Object obj2) {
        if (f53716d.contains(str) && (obj2 instanceof Double)) {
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
        return new C4587e(this.f53717a, this.f53718b, new HashMap(this.f53719c));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4587e)) {
            return false;
        }
        C4587e c4587e = (C4587e) obj;
        if (this.f53718b == c4587e.f53718b && this.f53717a.equals(c4587e.f53717a)) {
            return this.f53719c.equals(c4587e.f53719c);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f53717a.hashCode() * 31;
        long j10 = this.f53718b;
        return this.f53719c.hashCode() + ((iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31);
    }

    public final String toString() {
        String str = this.f53717a;
        String strValueOf = String.valueOf(this.f53719c);
        StringBuilder sbH = C1151a.h("Event{name='", str, "', timestamp=");
        sbH.append(this.f53718b);
        sbH.append(", params=");
        sbH.append(strValueOf);
        sbH.append("}");
        return sbH.toString();
    }
}
