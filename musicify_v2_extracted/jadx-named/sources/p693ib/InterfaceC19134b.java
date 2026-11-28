package p693ib;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.C19981l;
import p138G8.C1592m;
import p170I.C2084W;
import p195J3.C2446B;
import p195J3.C2448C;
import p438V0.C7017y;

/* JADX INFO: renamed from: ib.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC19134b {

    /* JADX INFO: renamed from: ib.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC19134b {

        /* JADX INFO: renamed from: a */
        public final String f61316a;

        /* JADX INFO: renamed from: b */
        public final String f61317b;

        /* JADX INFO: renamed from: c */
        public final String f61318c;

        public a(String str, String str2, String str3) {
            this.f61316a = str;
            this.f61317b = str2;
            this.f61318c = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f61316a, aVar.f61316a) && C19981l.m26521c(this.f61317b, aVar.f61317b) && C19981l.m26521c(this.f61318c, aVar.f61318c);
        }

        public final int hashCode() {
            String str = this.f61316a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f61317b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f61318c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AiTrait(kind=");
            sb2.append(this.f61316a);
            sb2.append(", title=");
            sb2.append(this.f61317b);
            sb2.append(", subtitle=");
            return C2446B.m3847a(sb2, this.f61318c, ")");
        }
    }

    /* JADX INFO: renamed from: ib.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC19134b {

        /* JADX INFO: renamed from: a */
        public final int f61319a;

        /* JADX INFO: renamed from: b */
        public final int f61320b;

        /* JADX INFO: renamed from: c */
        public final int f61321c;

        public b(int i10, int i11, int i12) {
            this.f61319a = i10;
            this.f61320b = i11;
            this.f61321c = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f61319a == bVar.f61319a && this.f61320b == bVar.f61320b && this.f61321c == bVar.f61321c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f61321c) + C2084W.m3470a(this.f61320b, Integer.hashCode(this.f61319a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AudioTrait(drawableRes=");
            sb2.append(this.f61319a);
            sb2.append(", titleRes=");
            sb2.append(this.f61320b);
            sb2.append(", subtitleRes=");
            return C1592m.m2677b(this.f61321c, ")", sb2);
        }
    }

    /* JADX INFO: renamed from: ib.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC19134b {

        /* JADX INFO: renamed from: a */
        public final String f61322a;

        /* JADX INFO: renamed from: b */
        public final MediaEntity f61323b;

        /* JADX INFO: renamed from: c */
        public final String f61324c;

        /* JADX INFO: renamed from: d */
        public final String f61325d;

        /* JADX INFO: renamed from: e */
        public final C7017y f61326e;

        /* JADX INFO: renamed from: f */
        public final String f61327f;

        /* JADX INFO: renamed from: g */
        public final String f61328g;

        public c(String str, MediaEntity mediaEntity, String str2, String str3, C7017y c7017y, String str4, String str5) {
            this.f61322a = str;
            this.f61323b = mediaEntity;
            this.f61324c = str2;
            this.f61325d = str3;
            this.f61326e = c7017y;
            this.f61327f = str4;
            this.f61328g = str5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f61322a, cVar.f61322a) && C19981l.m26521c(this.f61323b, cVar.f61323b) && C19981l.m26521c(this.f61324c, cVar.f61324c) && C19981l.m26521c(this.f61325d, cVar.f61325d) && C19981l.m26521c(this.f61326e, cVar.f61326e) && C19981l.m26521c(this.f61327f, cVar.f61327f) && C19981l.m26521c(this.f61328g, cVar.f61328g);
        }

        public final int hashCode() {
            String str = this.f61322a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            MediaEntity mediaEntity = this.f61323b;
            int iM3853a = C2448C.m3853a((iHashCode + (mediaEntity == null ? 0 : mediaEntity.hashCode())) * 31, 31, this.f61324c);
            String str2 = this.f61325d;
            int iHashCode2 = (iM3853a + (str2 == null ? 0 : str2.hashCode())) * 31;
            C7017y c7017y = this.f61326e;
            int iHashCode3 = (iHashCode2 + (c7017y == null ? 0 : Long.hashCode(c7017y.f23614a))) * 31;
            String str3 = this.f61327f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f61328g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CreditArtist(creditArtistId=");
            sb2.append(this.f61322a);
            sb2.append(", associatedArtist=");
            sb2.append(this.f61323b);
            sb2.append(", songId=");
            sb2.append(this.f61324c);
            sb2.append(", artworkUrl=");
            sb2.append(this.f61325d);
            sb2.append(", bgColor=");
            sb2.append(this.f61326e);
            sb2.append(", title=");
            sb2.append(this.f61327f);
            sb2.append(", subtitle=");
            return C2446B.m3847a(sb2, this.f61328g, ")");
        }
    }
}
