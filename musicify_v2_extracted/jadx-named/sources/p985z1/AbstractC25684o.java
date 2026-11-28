package p985z1;

import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: renamed from: z1.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC25684o implements C25672c.a {

    /* JADX INFO: renamed from: z1.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC25684o {

        /* JADX INFO: renamed from: a */
        public final String f88302a;

        /* JADX INFO: renamed from: b */
        public final C25660S f88303b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC25685p f88304c;

        public a(String str, C25660S c25660s, InterfaceC25685p interfaceC25685p) {
            this.f88302a = str;
            this.f88303b = c25660s;
            this.f88304c = interfaceC25685p;
        }

        @Override // p985z1.AbstractC25684o
        /* JADX INFO: renamed from: a */
        public final InterfaceC25685p mo32032a() {
            return this.f88304c;
        }

        @Override // p985z1.AbstractC25684o
        /* JADX INFO: renamed from: b */
        public final C25660S mo32033b() {
            return this.f88303b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (!C19981l.m26521c(this.f88302a, aVar.f88302a)) {
                return false;
            }
            if (C19981l.m26521c(this.f88303b, aVar.f88303b)) {
                return C19981l.m26521c(this.f88304c, aVar.f88304c);
            }
            return false;
        }

        public final int hashCode() {
            int iHashCode = this.f88302a.hashCode() * 31;
            C25660S c25660s = this.f88303b;
            int iHashCode2 = (iHashCode + (c25660s != null ? c25660s.hashCode() : 0)) * 31;
            InterfaceC25685p interfaceC25685p = this.f88304c;
            return iHashCode2 + (interfaceC25685p != null ? interfaceC25685p.hashCode() : 0);
        }

        public final String toString() {
            return C1787a.m3020f(new StringBuilder("LinkAnnotation.Clickable(tag="), this.f88302a, ')');
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC25685p mo32032a();

    /* JADX INFO: renamed from: b */
    public abstract C25660S mo32033b();

    /* JADX INFO: renamed from: z1.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC25684o {

        /* JADX INFO: renamed from: a */
        public final String f88305a;

        /* JADX INFO: renamed from: b */
        public final C25660S f88306b;

        /* JADX INFO: renamed from: c */
        public final InterfaceC25685p f88307c;

        public b(String str, C25660S c25660s, InterfaceC25685p interfaceC25685p) {
            this.f88305a = str;
            this.f88306b = c25660s;
            this.f88307c = interfaceC25685p;
        }

        @Override // p985z1.AbstractC25684o
        /* JADX INFO: renamed from: a */
        public final InterfaceC25685p mo32032a() {
            return this.f88307c;
        }

        @Override // p985z1.AbstractC25684o
        /* JADX INFO: renamed from: b */
        public final C25660S mo32033b() {
            return this.f88306b;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (!C19981l.m26521c(this.f88305a, bVar.f88305a)) {
                return false;
            }
            if (C19981l.m26521c(this.f88306b, bVar.f88306b)) {
                return C19981l.m26521c(this.f88307c, bVar.f88307c);
            }
            return false;
        }

        public final int hashCode() {
            int iHashCode = this.f88305a.hashCode() * 31;
            C25660S c25660s = this.f88306b;
            int iHashCode2 = (iHashCode + (c25660s != null ? c25660s.hashCode() : 0)) * 31;
            InterfaceC25685p interfaceC25685p = this.f88307c;
            return iHashCode2 + (interfaceC25685p != null ? interfaceC25685p.hashCode() : 0);
        }

        public final String toString() {
            return C1787a.m3020f(new StringBuilder("LinkAnnotation.Url(url="), this.f88305a, ')');
        }

        public /* synthetic */ b(String str, C25660S c25660s, int i10) {
            this(str, (i10 & 2) != 0 ? null : c25660s, (InterfaceC25685p) null);
        }
    }
}
