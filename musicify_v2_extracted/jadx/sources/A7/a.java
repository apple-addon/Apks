package A7;

import F9.h;
import F9.j;
import java.util.ArrayList;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: A7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0004a implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f348b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f349c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f350d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f351e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final ArrayList f352f;

        public C0004a(int i10, long j10, boolean z10, String str, String str2, ArrayList arrayList) {
            this.f347a = i10;
            this.f348b = j10;
            this.f349c = z10;
            this.f350d = str;
            this.f351e = str2;
            this.f352f = arrayList;
        }

        @Override // A7.a
        public final long a() {
            return this.f348b;
        }

        @Override // A7.a
        public final int b() {
            return this.f347a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0004a)) {
                return false;
            }
            C0004a c0004a = (C0004a) obj;
            return this.f347a == c0004a.f347a && this.f348b == c0004a.f348b && this.f349c == c0004a.f349c && l.c(this.f350d, c0004a.f350d) && l.c(this.f351e, c0004a.f351e) && l.c(this.f352f, c0004a.f352f);
        }

        public final int hashCode() {
            int iB = j.b(h.b(Integer.hashCode(this.f347a) * 31, 31, this.f348b), 31, this.f349c);
            String str = this.f350d;
            int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f351e;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            ArrayList arrayList = this.f352f;
            return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
        }

        public final String toString() {
            return "AlbumFooter(trackCount=" + this.f347a + ", durationInMillis=" + this.f348b + ", isDigitalMasters=" + this.f349c + ", releaseDate=" + this.f350d + ", copyright=" + this.f351e + ", recordLabels=" + this.f352f + ")";
        }
    }

    long a();

    int b();
}
