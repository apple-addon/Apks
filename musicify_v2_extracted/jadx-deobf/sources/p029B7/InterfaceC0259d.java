package p029B7;

import kotlin.jvm.internal.C19981l;
import p118F9.C1364j;
import p195J3.C2448C;
import p195J3.C2501h;

/* JADX INFO: renamed from: B7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0259d {

    /* JADX INFO: renamed from: B7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0259d {

        /* JADX INFO: renamed from: a */
        public final String f914a;

        /* JADX INFO: renamed from: b */
        public final String f915b;

        /* JADX INFO: renamed from: c */
        public final String f916c;

        /* JADX INFO: renamed from: d */
        public final String f917d;

        /* JADX INFO: renamed from: e */
        public final boolean f918e;

        /* JADX INFO: renamed from: f */
        public final String f919f;

        /* JADX INFO: renamed from: g */
        public final Integer f920g;

        /* JADX INFO: renamed from: h */
        public final boolean f921h;

        public a(String str, String str2, String str3, String str4, boolean z10, String str5, Integer num, boolean z11) {
            this.f914a = str;
            this.f915b = str2;
            this.f916c = str3;
            this.f917d = str4;
            this.f918e = z10;
            this.f919f = str5;
            this.f920g = num;
            this.f921h = z11;
        }

        @Override // p029B7.InterfaceC0259d
        /* JADX INFO: renamed from: a */
        public final String mo519a() {
            return this.f919f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f914a, aVar.f914a) && C19981l.m26521c(this.f915b, aVar.f915b) && C19981l.m26521c(this.f916c, aVar.f916c) && C19981l.m26521c(this.f917d, aVar.f917d) && this.f918e == aVar.f918e && C19981l.m26521c(this.f919f, aVar.f919f) && C19981l.m26521c(this.f920g, aVar.f920g) && this.f921h == aVar.f921h;
        }

        @Override // p029B7.InterfaceC0259d
        public final Integer getAudioTraits() {
            return this.f920g;
        }

        @Override // p029B7.InterfaceC0259d
        public final String getSubtitle() {
            return this.f915b;
        }

        @Override // p029B7.InterfaceC0259d
        public final String getTitle() {
            return this.f914a;
        }

        public final int hashCode() {
            int iM3853a = C2448C.m3853a(this.f914a.hashCode() * 31, 31, this.f915b);
            String str = this.f916c;
            int iHashCode = (iM3853a + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f917d;
            int iM2296b = C1364j.m2296b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f918e);
            String str3 = this.f919f;
            int iHashCode2 = (iM2296b + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.f920g;
            return Boolean.hashCode(this.f921h) + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31);
        }

        @Override // p029B7.InterfaceC0259d
        public final boolean isExplicit() {
            return this.f921h;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Album(title=");
            sb2.append(this.f914a);
            sb2.append(", subtitle=");
            sb2.append(this.f915b);
            sb2.append(", genre=");
            sb2.append(this.f916c);
            sb2.append(", releaseYear=");
            sb2.append(this.f917d);
            sb2.append(", isUpcoming=");
            sb2.append(this.f918e);
            sb2.append(", editorialNotes=");
            sb2.append(this.f919f);
            sb2.append(", audioTraits=");
            sb2.append(this.f920g);
            sb2.append(", isExplicit=");
            return C2501h.m3991b(sb2, this.f921h, ")");
        }
    }

    /* JADX INFO: renamed from: a */
    String mo519a();

    Integer getAudioTraits();

    String getSubtitle();

    String getTitle();

    boolean isExplicit();
}
