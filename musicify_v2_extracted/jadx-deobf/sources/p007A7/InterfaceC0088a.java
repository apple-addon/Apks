package p007A7;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p118F9.C1364j;

/* JADX INFO: renamed from: A7.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0088a {

    /* JADX INFO: renamed from: A7.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0088a {

        /* JADX INFO: renamed from: a */
        public final int f310a;

        /* JADX INFO: renamed from: b */
        public final long f311b;

        /* JADX INFO: renamed from: c */
        public final boolean f312c;

        /* JADX INFO: renamed from: d */
        public final String f313d;

        /* JADX INFO: renamed from: e */
        public final String f314e;

        /* JADX INFO: renamed from: f */
        public final ArrayList f315f;

        public a(int i10, long j10, boolean z10, String str, String str2, ArrayList arrayList) {
            this.f310a = i10;
            this.f311b = j10;
            this.f312c = z10;
            this.f313d = str;
            this.f314e = str2;
            this.f315f = arrayList;
        }

        @Override // p007A7.InterfaceC0088a
        /* JADX INFO: renamed from: a */
        public final long mo227a() {
            return this.f311b;
        }

        @Override // p007A7.InterfaceC0088a
        /* JADX INFO: renamed from: b */
        public final int mo228b() {
            return this.f310a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f310a == aVar.f310a && this.f311b == aVar.f311b && this.f312c == aVar.f312c && C19981l.m26521c(this.f313d, aVar.f313d) && C19981l.m26521c(this.f314e, aVar.f314e) && C19981l.m26521c(this.f315f, aVar.f315f);
        }

        public final int hashCode() {
            int iM2296b = C1364j.m2296b(C1362h.m2292b(Integer.hashCode(this.f310a) * 31, 31, this.f311b), 31, this.f312c);
            String str = this.f313d;
            int iHashCode = (iM2296b + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f314e;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            ArrayList arrayList = this.f315f;
            return iHashCode2 + (arrayList != null ? arrayList.hashCode() : 0);
        }

        public final String toString() {
            return "AlbumFooter(trackCount=" + this.f310a + ", durationInMillis=" + this.f311b + ", isDigitalMasters=" + this.f312c + ", releaseDate=" + this.f313d + ", copyright=" + this.f314e + ", recordLabels=" + this.f315f + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    long mo227a();

    /* JADX INFO: renamed from: b */
    int mo228b();
}
