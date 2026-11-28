package p073D7;

import bi.C10083v;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p118F9.C1363i;
import p195J3.C2501h;

/* JADX INFO: renamed from: D7.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0810p {

    /* JADX INFO: renamed from: D7.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC0810p {

        /* JADX INFO: renamed from: a */
        public final int f2733a;

        /* JADX INFO: renamed from: b */
        public final List<C0813s> f2734b;

        /* JADX INFO: renamed from: c */
        public final boolean f2735c;

        public a(int i10, List<C0813s> rowIds, boolean z10) {
            C19981l.m26525g(rowIds, "rowIds");
            this.f2733a = i10;
            this.f2734b = rowIds;
            this.f2735c = z10;
        }

        @Override // p073D7.InterfaceC0810p
        /* JADX INFO: renamed from: a */
        public final String mo1460a() {
            return C0001b.m5e("disc_", ((C0813s) C10083v.m14446b0(this.f2734b)).f2746c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f2733a == aVar.f2733a && C19981l.m26521c(this.f2734b, aVar.f2734b) && this.f2735c == aVar.f2735c;
        }

        @Override // p073D7.InterfaceC0810p
        public final String getContentType() {
            return "disc_header";
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f2735c) + C1363i.m2293d(Integer.hashCode(this.f2733a) * 31, 31, this.f2734b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("DiscHeader(discNumber=");
            sb2.append(this.f2733a);
            sb2.append(", rowIds=");
            sb2.append(this.f2734b);
            sb2.append(", showTopSpacer=");
            return C2501h.m3991b(sb2, this.f2735c, ")");
        }
    }

    /* JADX INFO: renamed from: D7.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC0810p {

        /* JADX INFO: renamed from: a */
        public final C0802h f2736a;

        public b(C0802h displayItem) {
            C19981l.m26525g(displayItem, "displayItem");
            this.f2736a = displayItem;
        }

        @Override // p073D7.InterfaceC0810p
        /* JADX INFO: renamed from: a */
        public final String mo1460a() {
            return this.f2736a.f2693a.f2746c;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && C19981l.m26521c(this.f2736a, ((b) obj).f2736a);
        }

        @Override // p073D7.InterfaceC0810p
        public final String getContentType() {
            return "track";
        }

        public final int hashCode() {
            return this.f2736a.hashCode();
        }

        public final String toString() {
            return "Track(displayItem=" + this.f2736a + ")";
        }
    }

    /* JADX INFO: renamed from: D7.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC0810p {

        /* JADX INFO: renamed from: a */
        public final C0795a f2737a;

        /* JADX INFO: renamed from: b */
        public final List<C0813s> f2738b;

        /* JADX INFO: renamed from: c */
        public final boolean f2739c;

        public c(C0795a work, List<C0813s> rowIds, boolean z10) {
            C19981l.m26525g(work, "work");
            C19981l.m26525g(rowIds, "rowIds");
            this.f2737a = work;
            this.f2738b = rowIds;
            this.f2739c = z10;
        }

        @Override // p073D7.InterfaceC0810p
        /* JADX INFO: renamed from: a */
        public final String mo1460a() {
            return C0001b.m5e("work_", ((C0813s) C10083v.m14446b0(this.f2738b)).f2746c);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return C19981l.m26521c(this.f2737a, cVar.f2737a) && C19981l.m26521c(this.f2738b, cVar.f2738b) && this.f2739c == cVar.f2739c;
        }

        @Override // p073D7.InterfaceC0810p
        public final String getContentType() {
            return "work_header";
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f2739c) + C1363i.m2293d(this.f2737a.hashCode() * 31, 31, this.f2738b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("WorkHeader(work=");
            sb2.append(this.f2737a);
            sb2.append(", rowIds=");
            sb2.append(this.f2738b);
            sb2.append(", showTopSpacer=");
            return C2501h.m3991b(sb2, this.f2739c, ")");
        }
    }

    /* JADX INFO: renamed from: a */
    String mo1460a();

    String getContentType();
}
