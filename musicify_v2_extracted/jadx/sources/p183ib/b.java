package p183ib;

import G8.m;
import I.W;
import J3.B;
import J3.C;
import V0.C2558y;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f59748a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f59749b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f59750c;

        public a(String str, String str2, String str3) {
            this.f59748a = str;
            this.f59749b = str2;
            this.f59750c = str3;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f59748a, aVar.f59748a) && l.c(this.f59749b, aVar.f59749b) && l.c(this.f59750c, aVar.f59750c);
        }

        public final int hashCode() {
            String str = this.f59748a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f59749b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f59750c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AiTrait(kind=");
            sb2.append(this.f59748a);
            sb2.append(", title=");
            sb2.append(this.f59749b);
            sb2.append(", subtitle=");
            return B.a(sb2, this.f59750c, ")");
        }
    }

    /* JADX INFO: renamed from: ib.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0706b implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f59751a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f59752b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f59753c;

        public C0706b(int i10, int i11, int i12) {
            this.f59751a = i10;
            this.f59752b = i11;
            this.f59753c = i12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0706b)) {
                return false;
            }
            C0706b c0706b = (C0706b) obj;
            return this.f59751a == c0706b.f59751a && this.f59752b == c0706b.f59752b && this.f59753c == c0706b.f59753c;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f59753c) + W.a(this.f59752b, Integer.hashCode(this.f59751a) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AudioTrait(drawableRes=");
            sb2.append(this.f59751a);
            sb2.append(", titleRes=");
            sb2.append(this.f59752b);
            sb2.append(", subtitleRes=");
            return m.b(this.f59753c, ")", sb2);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f59754a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final MediaEntity f59755b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f59756c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f59757d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final C2558y f59758e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f59759f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final String f59760g;

        public c(String str, MediaEntity mediaEntity, String str2, String str3, C2558y c2558y, String str4, String str5) {
            this.f59754a = str;
            this.f59755b = mediaEntity;
            this.f59756c = str2;
            this.f59757d = str3;
            this.f59758e = c2558y;
            this.f59759f = str4;
            this.f59760g = str5;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f59754a, cVar.f59754a) && l.c(this.f59755b, cVar.f59755b) && l.c(this.f59756c, cVar.f59756c) && l.c(this.f59757d, cVar.f59757d) && l.c(this.f59758e, cVar.f59758e) && l.c(this.f59759f, cVar.f59759f) && l.c(this.f59760g, cVar.f59760g);
        }

        public final int hashCode() {
            String str = this.f59754a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            MediaEntity mediaEntity = this.f59755b;
            int iA = C.a((iHashCode + (mediaEntity == null ? 0 : mediaEntity.hashCode())) * 31, 31, this.f59756c);
            String str2 = this.f59757d;
            int iHashCode2 = (iA + (str2 == null ? 0 : str2.hashCode())) * 31;
            C2558y c2558y = this.f59758e;
            int iHashCode3 = (iHashCode2 + (c2558y == null ? 0 : Long.hashCode(c2558y.f23313a))) * 31;
            String str3 = this.f59759f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f59760g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CreditArtist(creditArtistId=");
            sb2.append(this.f59754a);
            sb2.append(", associatedArtist=");
            sb2.append(this.f59755b);
            sb2.append(", songId=");
            sb2.append(this.f59756c);
            sb2.append(", artworkUrl=");
            sb2.append(this.f59757d);
            sb2.append(", bgColor=");
            sb2.append(this.f59758e);
            sb2.append(", title=");
            sb2.append(this.f59759f);
            sb2.append(", subtitle=");
            return B.a(sb2, this.f59760g, ")");
        }
    }
}
