package p583cj;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: cj.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC10370d {

    /* JADX INFO: renamed from: cj.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC10370d {

        /* JADX INFO: renamed from: a */
        public final String f37932a;

        /* JADX INFO: renamed from: b */
        public final String f37933b;

        public a(String name, String desc) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(desc, "desc");
            this.f37932a = name;
            this.f37933b = desc;
        }

        @Override // p583cj.AbstractC10370d
        /* JADX INFO: renamed from: a */
        public final String mo14859a() {
            return this.f37932a + ':' + this.f37933b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f37932a, aVar.f37932a) && C19981l.m26521c(this.f37933b, aVar.f37933b);
        }

        public final int hashCode() {
            return this.f37933b.hashCode() + (this.f37932a.hashCode() * 31);
        }
    }

    /* JADX INFO: renamed from: cj.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC10370d {

        /* JADX INFO: renamed from: a */
        public final String f37934a;

        /* JADX INFO: renamed from: b */
        public final String f37935b;

        public b(String name, String desc) {
            C19981l.m26525g(name, "name");
            C19981l.m26525g(desc, "desc");
            this.f37934a = name;
            this.f37935b = desc;
        }

        @Override // p583cj.AbstractC10370d
        /* JADX INFO: renamed from: a */
        public final String mo14859a() {
            return this.f37934a + this.f37935b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return C19981l.m26521c(this.f37934a, bVar.f37934a) && C19981l.m26521c(this.f37935b, bVar.f37935b);
        }

        public final int hashCode() {
            return this.f37935b.hashCode() + (this.f37934a.hashCode() * 31);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo14859a();

    public final String toString() {
        return mo14859a();
    }
}
