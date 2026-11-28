package p550ab;

import com.apple.android.music.model.SocialProfileStatus;
import kotlin.jvm.internal.C19981l;
import p195J3.C2446B;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: ab.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8467a {

    /* JADX INFO: renamed from: ab.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC8467a {

        /* JADX INFO: renamed from: a */
        public final String f29341a;

        /* JADX INFO: renamed from: b */
        public final String f29342b;

        /* JADX INFO: renamed from: c */
        public final String f29343c;

        /* JADX INFO: renamed from: d */
        public final String f29344d;

        /* JADX INFO: renamed from: e */
        public final String f29345e;

        /* JADX INFO: renamed from: f */
        public final String f29346f;

        /* JADX INFO: renamed from: g */
        public final SocialProfileStatus f29347g;

        /* JADX INFO: renamed from: h */
        public final boolean f29348h;

        public a(String key, String str, String str2, String str3, String str4, String str5, SocialProfileStatus followStatus, boolean z10) {
            C19981l.m26525g(key, "key");
            C19981l.m26525g(followStatus, "followStatus");
            this.f29341a = key;
            this.f29342b = str;
            this.f29343c = str2;
            this.f29344d = str3;
            this.f29345e = str4;
            this.f29346f = str5;
            this.f29347g = followStatus;
            this.f29348h = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f29341a, aVar.f29341a) && C19981l.m26521c(this.f29342b, aVar.f29342b) && C19981l.m26521c(this.f29343c, aVar.f29343c) && C19981l.m26521c(this.f29344d, aVar.f29344d) && C19981l.m26521c(this.f29345e, aVar.f29345e) && C19981l.m26521c(this.f29346f, aVar.f29346f) && this.f29347g == aVar.f29347g && this.f29348h == aVar.f29348h;
        }

        public final int hashCode() {
            int iM3853a = C2448C.m3853a(C2448C.m3853a(this.f29341a.hashCode() * 31, 31, this.f29342b), 31, this.f29343c);
            String str = this.f29344d;
            int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f29345e;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f29346f;
            return Boolean.hashCode(this.f29348h) + ((this.f29347g.hashCode() + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Contact(key=");
            sb2.append(this.f29341a);
            sb2.append(", id=");
            sb2.append(this.f29342b);
            sb2.append(", name=");
            sb2.append(this.f29343c);
            sb2.append(", email=");
            sb2.append(this.f29344d);
            sb2.append(", subtitle=");
            sb2.append(this.f29345e);
            sb2.append(", imageUrl=");
            sb2.append(this.f29346f);
            sb2.append(", followStatus=");
            sb2.append(this.f29347g);
            sb2.append(", isPrivate=");
            return C2501h.m3991b(sb2, this.f29348h, ")");
        }
    }

    /* JADX INFO: renamed from: ab.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC8467a {

        /* JADX INFO: renamed from: a */
        public final String f29349a;

        public b(String text) {
            C19981l.m26525g(text, "text");
            this.f29349a = text;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f29349a, ((b) obj).f29349a);
        }

        public final int hashCode() {
            return this.f29349a.hashCode();
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("SectionHeader(text="), this.f29349a, ")");
        }
    }
}
