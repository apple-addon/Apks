package p540a1;

import kotlin.jvm.internal.C19981l;
import p108F.C1184K;
import p118F9.C1361g;
import p118F9.C1362h;
import p295O1.EnumC4300n;
import p419U0.C6546f;
import p438V0.C6981a0;
import p438V0.InterfaceC6991f0;
import p478X0.InterfaceC7568e;

/* JADX INFO: renamed from: a1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8366a implements InterfaceC8376k, InterfaceC8371f, InterfaceC8374i {

    /* JADX INFO: renamed from: c */
    public C1184K<a, C8370e> f29044c;

    /* JADX INFO: renamed from: d */
    public C1184K<a, C8373h> f29045d;

    /* JADX INFO: renamed from: e */
    public a f29046e;

    /* JADX INFO: renamed from: a1.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public InterfaceC6991f0 f29047a;

        /* JADX INFO: renamed from: b */
        public long f29048b;

        /* JADX INFO: renamed from: c */
        public EnumC4300n f29049c;

        /* JADX INFO: renamed from: d */
        public float f29050d;

        /* JADX INFO: renamed from: e */
        public C8375j f29051e;

        public a(InterfaceC6991f0 interfaceC6991f0, long j10, EnumC4300n enumC4300n, float f10, C8375j c8375j) {
            this.f29047a = interfaceC6991f0;
            this.f29048b = j10;
            this.f29049c = enumC4300n;
            this.f29050d = f10;
            this.f29051e = c8375j;
        }

        /* JADX INFO: renamed from: a */
        public static a m10890a(a aVar) {
            return new a(aVar.f29047a, aVar.f29048b, aVar.f29049c, aVar.f29050d, aVar.f29051e);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f29047a, aVar.f29047a) && C6546f.m8832a(this.f29048b, aVar.f29048b) && this.f29049c == aVar.f29049c && Float.compare(this.f29050d, aVar.f29050d) == 0 && C19981l.m26521c(this.f29051e, aVar.f29051e);
        }

        public final int hashCode() {
            int iM2290b = C1361g.m2290b(this.f29050d, (this.f29049c.hashCode() + C1362h.m2292b(this.f29047a.hashCode() * 31, 31, this.f29048b)) * 31, 31);
            C8375j c8375j = this.f29051e;
            return iM2290b + (c8375j == null ? 0 : c8375j.hashCode());
        }

        public final String toString() {
            return "ShadowKey(shape=" + this.f29047a + ", size=" + ((Object) C6546f.m8838g(this.f29048b)) + ", layoutDirection=" + this.f29049c + ", density=" + this.f29050d + ", shadow=" + this.f29051e + ')';
        }
    }

    @Override // p540a1.InterfaceC8376k
    /* JADX INFO: renamed from: a */
    public final C8372g mo10886a(InterfaceC6991f0 interfaceC6991f0, C8375j c8375j) {
        return new C8372g(interfaceC6991f0, c8375j, this);
    }

    @Override // p540a1.InterfaceC8374i
    /* JADX INFO: renamed from: b */
    public final C8373h mo10887b(InterfaceC6991f0 interfaceC6991f0, long j10, EnumC4300n enumC4300n, InterfaceC7568e interfaceC7568e, C8375j c8375j) {
        C8373h c8373hM2072d;
        synchronized (this) {
            a aVar = this.f29046e;
            if (aVar == null) {
                a aVar2 = new a(C6981a0.f23513a, 0L, EnumC4300n.Ltr, 1.0f, null);
                this.f29046e = aVar2;
                aVar = aVar2;
            }
            aVar.f29047a = interfaceC6991f0;
            aVar.f29048b = j10;
            aVar.f29049c = enumC4300n;
            aVar.f29050d = interfaceC7568e.getDensity();
            aVar.f29051e = c8375j;
            C1184K<a, C8373h> c1184k = this.f29045d;
            if (c1184k == null) {
                c1184k = new C1184K<>((Object) null);
                this.f29045d = c1184k;
            }
            c8373hM2072d = c1184k.m2072d(aVar);
            if (c8373hM2072d == null) {
                c8373hM2072d = new C8373h(c8375j, interfaceC6991f0.mo4869a(j10, enumC4300n, interfaceC7568e));
                C1184K<a, C8373h> c1184k2 = this.f29045d;
                if (c1184k2 == null) {
                    c1184k2 = new C1184K<>((Object) null);
                    this.f29045d = c1184k2;
                }
                c1184k2.m2046m(a.m10890a(aVar), c8373hM2072d);
            }
        }
        return c8373hM2072d;
    }

    @Override // p540a1.InterfaceC8376k
    /* JADX INFO: renamed from: c */
    public final C8369d mo10888c(InterfaceC6991f0 interfaceC6991f0, C8375j c8375j) {
        return new C8369d(interfaceC6991f0, c8375j, this);
    }

    @Override // p540a1.InterfaceC8371f
    /* JADX INFO: renamed from: d */
    public final C8370e mo10889d(InterfaceC6991f0 interfaceC6991f0, long j10, EnumC4300n enumC4300n, InterfaceC7568e interfaceC7568e, C8375j c8375j) {
        C8370e c8370eM2072d;
        synchronized (this) {
            a aVar = this.f29046e;
            if (aVar == null) {
                a aVar2 = new a(C6981a0.f23513a, 0L, EnumC4300n.Ltr, 1.0f, null);
                this.f29046e = aVar2;
                aVar = aVar2;
            }
            aVar.f29047a = interfaceC6991f0;
            aVar.f29048b = j10;
            aVar.f29049c = enumC4300n;
            aVar.f29050d = interfaceC7568e.getDensity();
            aVar.f29051e = new C8375j(c8375j.f29074a, c8375j.f29075b, 0L, c8375j.f29078e, c8375j.f29079f, c8375j.f29077d);
            C1184K<a, C8370e> c1184k = this.f29044c;
            if (c1184k == null) {
                c1184k = new C1184K<>((Object) null);
                this.f29044c = c1184k;
            }
            c8370eM2072d = c1184k.m2072d(aVar);
            if (c8370eM2072d == null) {
                c8370eM2072d = new C8370e(c8375j, interfaceC6991f0.mo4869a(j10, enumC4300n, interfaceC7568e));
                C1184K<a, C8370e> c1184k2 = this.f29044c;
                if (c1184k2 == null) {
                    c1184k2 = new C1184K<>((Object) null);
                    this.f29044c = c1184k2;
                }
                c1184k2.m2046m(a.m10890a(aVar), c8370eM2072d);
            }
        }
        return c8370eM2072d;
    }
}
