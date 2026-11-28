package p237L3;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p150H.C1787a;
import p195J3.C2446B;
import p987z3.C25747z;

/* JADX INFO: renamed from: L3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3455n implements C25747z.a {

    /* JADX INFO: renamed from: a */
    public final String f11675a;

    /* JADX INFO: renamed from: b */
    public final String f11676b;

    /* JADX INFO: renamed from: c */
    public final List<a> f11677c;

    /* JADX INFO: renamed from: L3.n$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final int f11678a;

        /* JADX INFO: renamed from: b */
        public final int f11679b;

        /* JADX INFO: renamed from: c */
        public final String f11680c;

        /* JADX INFO: renamed from: d */
        public final String f11681d;

        /* JADX INFO: renamed from: e */
        public final String f11682e;

        /* JADX INFO: renamed from: f */
        public final String f11683f;

        /* JADX INFO: renamed from: g */
        public final String f11684g;

        /* JADX INFO: renamed from: h */
        public final String f11685h;

        /* JADX INFO: renamed from: i */
        public final String f11686i;

        /* JADX INFO: renamed from: j */
        public final int f11687j;

        public a(int i10, int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i12) {
            this.f11678a = i10;
            this.f11679b = i11;
            this.f11680c = str;
            this.f11681d = str2;
            this.f11682e = str3;
            this.f11683f = str4;
            this.f11684g = str5;
            this.f11685h = str6;
            this.f11686i = str7;
            this.f11687j = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f11678a == aVar.f11678a && this.f11679b == aVar.f11679b && TextUtils.equals(this.f11680c, aVar.f11680c) && TextUtils.equals(this.f11681d, aVar.f11681d) && TextUtils.equals(this.f11682e, aVar.f11682e) && TextUtils.equals(this.f11683f, aVar.f11683f) && TextUtils.equals(this.f11684g, aVar.f11684g) && TextUtils.equals(this.f11685h, aVar.f11685h) && TextUtils.equals(this.f11686i, aVar.f11686i) && this.f11687j == aVar.f11687j) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i10 = ((this.f11678a * 31) + this.f11679b) * 31;
            String str = this.f11680c;
            int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f11681d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f11682e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f11683f;
            int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.f11684g;
            int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.f11685h;
            int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.f11686i;
            return ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.f11687j;
        }
    }

    public C3455n(String str, String str2, List<a> list) {
        this.f11675a = str;
        this.f11676b = str2;
        this.f11677c = Collections.unmodifiableList(new ArrayList(list));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C3455n.class == obj.getClass()) {
            C3455n c3455n = (C3455n) obj;
            if (TextUtils.equals(this.f11675a, c3455n.f11675a) && TextUtils.equals(this.f11676b, c3455n.f11676b) && this.f11677c.equals(c3455n.f11677c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f11675a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f11676b;
        return this.f11677c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HlsTrackMetadataEntry");
        String str = this.f11675a;
        sb2.append(str != null ? C2446B.m3847a(C1787a.m3022h(" [", str, ", "), this.f11676b, "]") : "");
        return sb2.toString();
    }
}
