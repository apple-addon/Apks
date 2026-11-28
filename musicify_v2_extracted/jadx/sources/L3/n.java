package L3;

import H.C1151a;
import J3.B;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n implements z.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<a> f11545c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f11546a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f11547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f11548c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f11549d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f11550e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f11551f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f11552g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final String f11553h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final String f11554i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f11555j;

        public a(int i10, int i11, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i12) {
            this.f11546a = i10;
            this.f11547b = i11;
            this.f11548c = str;
            this.f11549d = str2;
            this.f11550e = str3;
            this.f11551f = str4;
            this.f11552g = str5;
            this.f11553h = str6;
            this.f11554i = str7;
            this.f11555j = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f11546a == aVar.f11546a && this.f11547b == aVar.f11547b && TextUtils.equals(this.f11548c, aVar.f11548c) && TextUtils.equals(this.f11549d, aVar.f11549d) && TextUtils.equals(this.f11550e, aVar.f11550e) && TextUtils.equals(this.f11551f, aVar.f11551f) && TextUtils.equals(this.f11552g, aVar.f11552g) && TextUtils.equals(this.f11553h, aVar.f11553h) && TextUtils.equals(this.f11554i, aVar.f11554i) && this.f11555j == aVar.f11555j) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            int i10 = ((this.f11546a * 31) + this.f11547b) * 31;
            String str = this.f11548c;
            int iHashCode = (i10 + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.f11549d;
            int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
            String str3 = this.f11550e;
            int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
            String str4 = this.f11551f;
            int iHashCode4 = (iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31;
            String str5 = this.f11552g;
            int iHashCode5 = (iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31;
            String str6 = this.f11553h;
            int iHashCode6 = (iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31;
            String str7 = this.f11554i;
            return ((iHashCode6 + (str7 != null ? str7.hashCode() : 0)) * 31) + this.f11555j;
        }
    }

    public n(String str, String str2, List<a> list) {
        this.f11543a = str;
        this.f11544b = str2;
        this.f11545c = Collections.unmodifiableList(new ArrayList(list));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && n.class == obj.getClass()) {
            n nVar = (n) obj;
            if (TextUtils.equals(this.f11543a, nVar.f11543a) && TextUtils.equals(this.f11544b, nVar.f11544b) && this.f11545c.equals(nVar.f11545c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f11543a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f11544b;
        return this.f11545c.hashCode() + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("HlsTrackMetadataEntry");
        String str = this.f11543a;
        sb2.append(str != null ? B.a(C1151a.h(" [", str, ", "), this.f11544b, "]") : "");
        return sb2.toString();
    }
}
