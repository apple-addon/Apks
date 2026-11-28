package D7;

import J3.C1340h;
import java.util.List;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface p {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2731a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<s> f2732b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2733c;

        public a(int i10, List<s> rowIds, boolean z10) {
            kotlin.jvm.internal.l.g(rowIds, "rowIds");
            this.f2731a = i10;
            this.f2732b = rowIds;
            this.f2733c = z10;
        }

        @Override // D7.p
        public final String a() {
            return A.b.e("disc_", ((s) v.b0(this.f2732b)).f2744c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2731a == aVar.f2731a && kotlin.jvm.internal.l.c(this.f2732b, aVar.f2732b) && this.f2733c == aVar.f2733c;
        }

        @Override // D7.p
        public final String getContentType() {
            return "disc_header";
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f2733c) + F9.i.d(Integer.hashCode(this.f2731a) * 31, 31, this.f2732b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("DiscHeader(discNumber=");
            sb2.append(this.f2731a);
            sb2.append(", rowIds=");
            sb2.append(this.f2732b);
            sb2.append(", showTopSpacer=");
            return C1340h.b(sb2, this.f2733c, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final h f2734a;

        public b(h displayItem) {
            kotlin.jvm.internal.l.g(displayItem, "displayItem");
            this.f2734a = displayItem;
        }

        @Override // D7.p
        public final String a() {
            return this.f2734a.f2691a.f2744c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && kotlin.jvm.internal.l.c(this.f2734a, ((b) obj).f2734a);
        }

        @Override // D7.p
        public final String getContentType() {
            return "track";
        }

        public final int hashCode() {
            return this.f2734a.hashCode();
        }

        public final String toString() {
            return "Track(displayItem=" + this.f2734a + ")";
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final D7.a f2735a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<s> f2736b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f2737c;

        public c(D7.a work, List<s> rowIds, boolean z10) {
            kotlin.jvm.internal.l.g(work, "work");
            kotlin.jvm.internal.l.g(rowIds, "rowIds");
            this.f2735a = work;
            this.f2736b = rowIds;
            this.f2737c = z10;
        }

        @Override // D7.p
        public final String a() {
            return A.b.e("work_", ((s) v.b0(this.f2736b)).f2744c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.jvm.internal.l.c(this.f2735a, cVar.f2735a) && kotlin.jvm.internal.l.c(this.f2736b, cVar.f2736b) && this.f2737c == cVar.f2737c;
        }

        @Override // D7.p
        public final String getContentType() {
            return "work_header";
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f2737c) + F9.i.d(this.f2735a.hashCode() * 31, 31, this.f2736b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("WorkHeader(work=");
            sb2.append(this.f2735a);
            sb2.append(", rowIds=");
            sb2.append(this.f2736b);
            sb2.append(", showTopSpacer=");
            return C1340h.b(sb2, this.f2737c, ")");
        }
    }

    String a();

    String getContentType();
}
