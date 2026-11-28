package p507z1;

import H.C1151a;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: z1.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7027o implements C7015c.a {

    /* JADX INFO: renamed from: z1.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC7027o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f86384a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S f86385b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC7028p f86386c;

        public a(String str, S s10, InterfaceC7028p interfaceC7028p) {
            this.f86384a = str;
            this.f86385b = s10;
            this.f86386c = interfaceC7028p;
        }

        @Override // p507z1.AbstractC7027o
        public final InterfaceC7028p a() {
            return this.f86386c;
        }

        @Override // p507z1.AbstractC7027o
        public final S b() {
            return this.f86385b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!l.c(this.f86384a, aVar.f86384a)) {
                return false;
            }
            if (l.c(this.f86385b, aVar.f86385b)) {
                return l.c(this.f86386c, aVar.f86386c);
            }
            return false;
        }

        public final int hashCode() {
            int iHashCode = this.f86384a.hashCode() * 31;
            S s10 = this.f86385b;
            int iHashCode2 = (iHashCode + (s10 != null ? s10.hashCode() : 0)) * 31;
            InterfaceC7028p interfaceC7028p = this.f86386c;
            return iHashCode2 + (interfaceC7028p != null ? interfaceC7028p.hashCode() : 0);
        }

        public final String toString() {
            return C1151a.f(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f86384a, ')');
        }
    }

    public abstract InterfaceC7028p a();

    public abstract S b();

    /* JADX INFO: renamed from: z1.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC7027o {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f86387a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final S f86388b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final InterfaceC7028p f86389c;

        public b(String str, S s10, InterfaceC7028p interfaceC7028p) {
            this.f86387a = str;
            this.f86388b = s10;
            this.f86389c = interfaceC7028p;
        }

        @Override // p507z1.AbstractC7027o
        public final InterfaceC7028p a() {
            return this.f86389c;
        }

        @Override // p507z1.AbstractC7027o
        public final S b() {
            return this.f86388b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!l.c(this.f86387a, bVar.f86387a)) {
                return false;
            }
            if (l.c(this.f86388b, bVar.f86388b)) {
                return l.c(this.f86389c, bVar.f86389c);
            }
            return false;
        }

        public final int hashCode() {
            int iHashCode = this.f86387a.hashCode() * 31;
            S s10 = this.f86388b;
            int iHashCode2 = (iHashCode + (s10 != null ? s10.hashCode() : 0)) * 31;
            InterfaceC7028p interfaceC7028p = this.f86389c;
            return iHashCode2 + (interfaceC7028p != null ? interfaceC7028p.hashCode() : 0);
        }

        public final String toString() {
            return C1151a.f(new StringBuilder("LinkAnnotation.Url(url="), this.f86387a, ')');
        }

        public /* synthetic */ b(String str, S s10, int i10) {
            this(str, (i10 & 2) != 0 ? null : s10, (InterfaceC7028p) null);
        }
    }
}
