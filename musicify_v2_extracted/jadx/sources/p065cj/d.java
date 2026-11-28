package p065cj;

import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f37349a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f37350b;

        public a(String name, String desc) {
            l.g(name, "name");
            l.g(desc, "desc");
            this.f37349a = name;
            this.f37350b = desc;
        }

        @Override // p065cj.d
        public final String a() {
            return this.f37349a + ':' + this.f37350b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f37349a, aVar.f37349a) && l.c(this.f37350b, aVar.f37350b);
        }

        public final int hashCode() {
            return this.f37350b.hashCode() + (this.f37349a.hashCode() * 31);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f37351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f37352b;

        public b(String name, String desc) {
            l.g(name, "name");
            l.g(desc, "desc");
            this.f37351a = name;
            this.f37352b = desc;
        }

        @Override // p065cj.d
        public final String a() {
            return this.f37351a + this.f37352b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f37351a, bVar.f37351a) && l.c(this.f37352b, bVar.f37352b);
        }

        public final int hashCode() {
            return this.f37352b.hashCode() + (this.f37351a.hashCode() * 31);
        }
    }

    public abstract String a();

    public final String toString() {
        return a();
    }
}
