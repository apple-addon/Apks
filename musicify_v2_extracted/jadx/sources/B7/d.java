package B7;

import F9.j;
import J3.C;
import J3.C1340h;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f934c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f935d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f936e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f937f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Integer f938g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final boolean f939h;

        public a(String str, String str2, String str3, String str4, boolean z10, String str5, Integer num, boolean z11) {
            this.f932a = str;
            this.f933b = str2;
            this.f934c = str3;
            this.f935d = str4;
            this.f936e = z10;
            this.f937f = str5;
            this.f938g = num;
            this.f939h = z11;
        }

        @Override // B7.d
        public final String a() {
            return this.f937f;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f932a, aVar.f932a) && l.c(this.f933b, aVar.f933b) && l.c(this.f934c, aVar.f934c) && l.c(this.f935d, aVar.f935d) && this.f936e == aVar.f936e && l.c(this.f937f, aVar.f937f) && l.c(this.f938g, aVar.f938g) && this.f939h == aVar.f939h;
        }

        @Override // B7.d
        public final Integer getAudioTraits() {
            return this.f938g;
        }

        @Override // B7.d
        public final String getSubtitle() {
            return this.f933b;
        }

        @Override // B7.d
        public final String getTitle() {
            return this.f932a;
        }

        public final int hashCode() {
            int iA = C.a(this.f932a.hashCode() * 31, 31, this.f933b);
            String str = this.f934c;
            int iHashCode = (iA + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f935d;
            int iB = j.b((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.f936e);
            String str3 = this.f937f;
            int iHashCode2 = (iB + (str3 == null ? 0 : str3.hashCode())) * 31;
            Integer num = this.f938g;
            return Boolean.hashCode(this.f939h) + ((iHashCode2 + (num != null ? num.hashCode() : 0)) * 31);
        }

        @Override // B7.d
        public final boolean isExplicit() {
            return this.f939h;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Album(title=");
            sb2.append(this.f932a);
            sb2.append(", subtitle=");
            sb2.append(this.f933b);
            sb2.append(", genre=");
            sb2.append(this.f934c);
            sb2.append(", releaseYear=");
            sb2.append(this.f935d);
            sb2.append(", isUpcoming=");
            sb2.append(this.f936e);
            sb2.append(", editorialNotes=");
            sb2.append(this.f937f);
            sb2.append(", audioTraits=");
            sb2.append(this.f938g);
            sb2.append(", isExplicit=");
            return C1340h.b(sb2, this.f939h, ")");
        }
    }

    String a();

    Integer getAudioTraits();

    String getSubtitle();

    String getTitle();

    boolean isExplicit();
}
