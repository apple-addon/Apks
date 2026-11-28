package p029B7;

import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p438V0.C7017y;

/* JADX INFO: renamed from: B7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0256a {

    /* JADX INFO: renamed from: B7.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0256a {

        /* JADX INFO: renamed from: a */
        public final String f901a;

        /* JADX INFO: renamed from: b */
        public final String f902b;

        /* JADX INFO: renamed from: c */
        public final C7017y f903c;

        public a(String str, String str2, C7017y c7017y) {
            this.f901a = str;
            this.f902b = str2;
            this.f903c = c7017y;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f901a, aVar.f901a) && C19981l.m26521c(this.f902b, aVar.f902b) && C19981l.m26521c(this.f903c, aVar.f903c);
        }

        public final int hashCode() {
            int iHashCode = this.f901a.hashCode() * 31;
            String str = this.f902b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            C7017y c7017y = this.f903c;
            return iHashCode2 + (c7017y != null ? Long.hashCode(c7017y.f23614a) : 0);
        }

        public final String toString() {
            return "Motion(videoUrl=" + this.f901a + ", freezeFrameUrl=" + this.f902b + ", bgColor=" + this.f903c + ")";
        }
    }

    /* JADX INFO: renamed from: B7.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0256a {

        /* JADX INFO: renamed from: a */
        public final String f904a;

        /* JADX INFO: renamed from: b */
        public final int f905b;

        /* JADX INFO: renamed from: c */
        public final C7017y f906c;

        public b(String str, int i10, C7017y c7017y) {
            this.f904a = str;
            this.f905b = i10;
            this.f906c = c7017y;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f904a, bVar.f904a) && this.f905b == bVar.f905b && C19981l.m26521c(this.f906c, bVar.f906c);
        }

        public final int hashCode() {
            String str = this.f904a;
            int iM3470a = C2084W.m3470a(this.f905b, (str == null ? 0 : str.hashCode()) * 31, 31);
            C7017y c7017y = this.f906c;
            return iM3470a + (c7017y != null ? Long.hashCode(c7017y.f23614a) : 0);
        }

        public final String toString() {
            return "Static(url=" + this.f904a + ", placeholderResId=" + this.f905b + ", bgColor=" + this.f906c + ")";
        }
    }
}
