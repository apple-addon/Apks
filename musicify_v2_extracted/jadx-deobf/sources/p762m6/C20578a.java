package p762m6;

import p523Z5.EnumC8219f;
import p564b6.C9795a;
import p688i6.AbstractC19103h;
import p688i6.C19100e;
import p688i6.C19110o;

/* JADX INFO: renamed from: m6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20578a implements InterfaceC20580c {

    /* JADX INFO: renamed from: a */
    public final InterfaceC20581d f66756a;

    /* JADX INFO: renamed from: b */
    public final AbstractC19103h f66757b;

    /* JADX INFO: renamed from: c */
    public final int f66758c;

    /* JADX INFO: renamed from: m6.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20580c.a {

        /* JADX INFO: renamed from: b */
        public final int f66759b;

        public a() {
            this(0, 3);
        }

        @Override // p762m6.InterfaceC20580c.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC20580c mo27125a(InterfaceC20581d interfaceC20581d, AbstractC19103h abstractC19103h) {
            if (abstractC19103h instanceof C19110o) {
                return ((C19110o) abstractC19103h).f61227c == EnumC8219f.MEMORY_CACHE ? new C20579b(interfaceC20581d, abstractC19103h) : new C20578a(interfaceC20581d, abstractC19103h, this.f66759b);
            }
            return new C20579b(interfaceC20581d, abstractC19103h);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return this.f66759b == ((a) obj).f66759b;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(false) + (this.f66759b * 31);
        }

        public a(int i10, int i11) {
            i10 = (i11 & 1) != 0 ? 100 : i10;
            this.f66759b = i10;
            if (i10 <= 0) {
                throw new IllegalArgumentException("durationMillis must be > 0.");
            }
        }
    }

    public C20578a(InterfaceC20581d interfaceC20581d, AbstractC19103h abstractC19103h, int i10) {
        this.f66756a = interfaceC20581d;
        this.f66757b = abstractC19103h;
        this.f66758c = i10;
        if (i10 <= 0) {
            throw new IllegalArgumentException("durationMillis must be > 0.");
        }
    }

    @Override // p762m6.InterfaceC20580c
    /* JADX INFO: renamed from: a */
    public final void mo27124a() {
        InterfaceC20581d interfaceC20581d = this.f66756a;
        interfaceC20581d.getClass();
        AbstractC19103h abstractC19103h = this.f66757b;
        boolean z10 = abstractC19103h instanceof C19110o;
        C9795a c9795a = new C9795a(null, abstractC19103h.mo25307a(), abstractC19103h.mo25308b().f61176x, this.f66758c, (z10 && ((C19110o) abstractC19103h).f61231g) ? false : true);
        if (z10) {
            interfaceC20581d.mo10386a(c9795a);
        } else {
            boolean z11 = abstractC19103h instanceof C19100e;
        }
    }
}
