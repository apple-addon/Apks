package p013ab;

import J3.B;
import J3.C;
import J3.C1340h;
import com.apple.android.music.model.SocialProfileStatus;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: ab.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0333a extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f28930a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f28931b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f28932c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f28933d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f28934e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f28935f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final SocialProfileStatus f28936g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f28937h;

        public C0333a(String key, String str, String str2, String str3, String str4, String str5, SocialProfileStatus followStatus, boolean z10) {
            l.g(key, "key");
            l.g(followStatus, "followStatus");
            this.f28930a = key;
            this.f28931b = str;
            this.f28932c = str2;
            this.f28933d = str3;
            this.f28934e = str4;
            this.f28935f = str5;
            this.f28936g = followStatus;
            this.f28937h = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0333a)) {
                return false;
            }
            C0333a c0333a = (C0333a) obj;
            return l.c(this.f28930a, c0333a.f28930a) && l.c(this.f28931b, c0333a.f28931b) && l.c(this.f28932c, c0333a.f28932c) && l.c(this.f28933d, c0333a.f28933d) && l.c(this.f28934e, c0333a.f28934e) && l.c(this.f28935f, c0333a.f28935f) && this.f28936g == c0333a.f28936g && this.f28937h == c0333a.f28937h;
        }

        public final int hashCode() {
            int iA = C.a(C.a(this.f28930a.hashCode() * 31, 31, this.f28931b), 31, this.f28932c);
            String str = this.f28933d;
            int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f28934e;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f28935f;
            return Boolean.hashCode(this.f28937h) + ((this.f28936g.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Contact(key=");
            sb2.append(this.f28930a);
            sb2.append(", id=");
            sb2.append(this.f28931b);
            sb2.append(", name=");
            sb2.append(this.f28932c);
            sb2.append(", email=");
            sb2.append(this.f28933d);
            sb2.append(", subtitle=");
            sb2.append(this.f28934e);
            sb2.append(", imageUrl=");
            sb2.append(this.f28935f);
            sb2.append(", followStatus=");
            sb2.append(this.f28936g);
            sb2.append(", isPrivate=");
            return C1340h.b(sb2, this.f28937h, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f28938a;

        public b(String text) {
            l.g(text, "text");
            this.f28938a = text;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && l.c(this.f28938a, ((b) obj).f28938a);
        }

        public final int hashCode() {
            return this.f28938a.hashCode();
        }

        public final String toString() {
            return B.a(new StringBuilder("SectionHeader(text="), this.f28938a, ")");
        }
    }
}
