package B7;

import I.W;
import V0.C2558y;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: B7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0013a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f919a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f920b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C2558y f921c;

        public C0013a(String str, String str2, C2558y c2558y) {
            this.f919a = str;
            this.f920b = str2;
            this.f921c = c2558y;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0013a)) {
                return false;
            }
            C0013a c0013a = (C0013a) obj;
            return l.c(this.f919a, c0013a.f919a) && l.c(this.f920b, c0013a.f920b) && l.c(this.f921c, c0013a.f921c);
        }

        public final int hashCode() {
            int iHashCode = this.f919a.hashCode() * 31;
            String str = this.f920b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            C2558y c2558y = this.f921c;
            return iHashCode2 + (c2558y != null ? Long.hashCode(c2558y.f23313a) : 0);
        }

        public final String toString() {
            return "Motion(videoUrl=" + this.f919a + ", freezeFrameUrl=" + this.f920b + ", bgColor=" + this.f921c + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f922a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f923b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C2558y f924c;

        public b(String str, int i10, C2558y c2558y) {
            this.f922a = str;
            this.f923b = i10;
            this.f924c = c2558y;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f922a, bVar.f922a) && this.f923b == bVar.f923b && l.c(this.f924c, bVar.f924c);
        }

        public final int hashCode() {
            String str = this.f922a;
            int iA = W.a(this.f923b, (str == null ? 0 : str.hashCode()) * 31, 31);
            C2558y c2558y = this.f924c;
            return iA + (c2558y != null ? Long.hashCode(c2558y.f23313a) : 0);
        }

        public final String toString() {
            return "Static(url=" + this.f922a + ", placeholderResId=" + this.f923b + ", bgColor=" + this.f924c + ")";
        }
    }
}
