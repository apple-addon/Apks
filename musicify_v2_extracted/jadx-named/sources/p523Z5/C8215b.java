package p523Z5;

import ai.C8541r;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import p292Nj.C4101g;
import p292Nj.C4118o0;
import p537Zj.C8354i;
import p537Zj.C8355j;
import p537Zj.InterfaceC8350e;
import p577c6.C10147m;
import p625ei.C18311f;
import p688i6.C19106k;
import p939wk.AbstractC24750n;
import p939wk.C24742f;

/* JADX INFO: renamed from: Z5.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8215b implements InterfaceC8222i {

    /* JADX INFO: renamed from: a */
    public final AbstractC8229p f28552a;

    /* JADX INFO: renamed from: b */
    public final C19106k f28553b;

    /* JADX INFO: renamed from: c */
    public final C8354i f28554c;

    /* JADX INFO: renamed from: d */
    public final EnumC8225l f28555d;

    /* JADX INFO: renamed from: Z5.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC24750n {

        /* JADX INFO: renamed from: b */
        public Exception f28556b;

        @Override // p939wk.AbstractC24750n, p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: m0 */
        public final long mo395m0(C24742f c24742f, long j10) throws Exception {
            try {
                return super.mo395m0(c24742f, j10);
            } catch (Exception e10) {
                this.f28556b = e10;
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: Z5.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC8222i.a {

        /* JADX INFO: renamed from: a */
        public final EnumC8225l f28557a;

        /* JADX INFO: renamed from: b */
        public final C8354i f28558b;

        public b(int i10, EnumC8225l enumC8225l) {
            this.f28557a = enumC8225l;
            int i11 = C8355j.f29029a;
            this.f28558b = new C8354i(i10, 0);
        }

        @Override // p523Z5.InterfaceC8222i.a
        /* JADX INFO: renamed from: a */
        public final C8215b mo10760a(C10147m c10147m, C19106k c19106k) {
            return new C8215b(c10147m.f37167a, c19106k, this.f28558b, this.f28557a);
        }

        public final boolean equals(Object obj) {
            return obj instanceof b;
        }

        public final int hashCode() {
            return b.class.hashCode();
        }
    }

    public C8215b(AbstractC8229p abstractC8229p, C19106k c19106k, C8354i c8354i, EnumC8225l enumC8225l) {
        this.f28552a = abstractC8229p;
        this.f28553b = c19106k;
        this.f28554c = c8354i;
        this.f28555d = enumC8225l;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p523Z5.InterfaceC8222i
    /* JADX INFO: renamed from: a */
    public final Object mo10759a(AbstractC18775c abstractC18775c) throws Throwable {
        C8216c c8216c;
        C8354i c8354i;
        Throwable th2;
        InterfaceC8350e interfaceC8350e;
        if (abstractC18775c instanceof C8216c) {
            c8216c = (C8216c) abstractC18775c;
            int i10 = c8216c.f28563e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c8216c.f28563e = i10 - Integer.MIN_VALUE;
            } else {
                c8216c = new C8216c(this, abstractC18775c);
            }
        } else {
            c8216c = new C8216c(this, abstractC18775c);
        }
        Object obj = c8216c.f28561c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c8216c.f28563e;
        try {
            if (i11 == 0) {
                C8541r.m11034b(obj);
                c8216c.f28559a = this;
                c8354i = this.f28554c;
                c8216c.f28560b = c8354i;
                c8216c.f28563e = 1;
                if (c8354i.m10878c(c8216c) != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC8350e = (InterfaceC8350e) c8216c.f28559a;
                try {
                    C8541r.m11034b(obj);
                    C8220g c8220g = (C8220g) obj;
                    interfaceC8350e.release();
                    return c8220g;
                } catch (Throwable th3) {
                    th2 = th3;
                    interfaceC8350e.release();
                    throw th2;
                }
            }
            C8354i c8354i2 = c8216c.f28560b;
            C8215b c8215b = (C8215b) c8216c.f28559a;
            C8541r.m11034b(obj);
            c8354i = c8354i2;
            this = c8215b;
            C8217d c8217d = new C8217d(this);
            c8216c.f28559a = c8354i;
            c8216c.f28560b = null;
            c8216c.f28563e = 2;
            Object objM6224f = C4101g.m6224f(C18311f.f58862a, new C4118o0(c8217d, null), c8216c);
            if (objM6224f != enumC18475a) {
                C8354i c8354i3 = c8354i;
                obj = objM6224f;
                interfaceC8350e = c8354i3;
                C8220g c8220g2 = (C8220g) obj;
                interfaceC8350e.release();
                return c8220g2;
            }
            return enumC18475a;
        } catch (Throwable th4) {
            C8354i c8354i4 = c8354i;
            th2 = th4;
            interfaceC8350e = c8354i4;
            interfaceC8350e.release();
            throw th2;
        }
    }
}
