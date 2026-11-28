package p515Yi;

import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p626ej.AbstractC18313a;
import p626ej.AbstractC18314b;
import p626ej.AbstractC18315c;
import p626ej.AbstractC18320h;
import p626ej.C18316d;
import p626ej.C18317e;
import p626ej.C18318f;
import p626ej.C18321i;
import p626ej.C18322j;
import p626ej.C18334v;
import p626ej.InterfaceC18328p;

/* JADX INFO: renamed from: Yi.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8013r extends AbstractC18320h.d<C8013r> {

    /* JADX INFO: renamed from: H */
    public static final a f27739H = new a();

    /* JADX INFO: renamed from: y */
    public static final C8013r f27740y;

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27741b;

    /* JADX INFO: renamed from: c */
    public int f27742c;

    /* JADX INFO: renamed from: d */
    public int f27743d;

    /* JADX INFO: renamed from: e */
    public int f27744e;

    /* JADX INFO: renamed from: f */
    public boolean f27745f;

    /* JADX INFO: renamed from: g */
    public c f27746g;

    /* JADX INFO: renamed from: h */
    public List<C8011p> f27747h;

    /* JADX INFO: renamed from: j */
    public List<Integer> f27748j;

    /* JADX INFO: renamed from: k */
    public int f27749k;

    /* JADX INFO: renamed from: l */
    public byte f27750l;

    /* JADX INFO: renamed from: x */
    public int f27751x;

    /* JADX INFO: renamed from: Yi.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8013r> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8013r(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.c<C8013r, b> {

        /* JADX INFO: renamed from: d */
        public int f27752d;

        /* JADX INFO: renamed from: e */
        public int f27753e;

        /* JADX INFO: renamed from: f */
        public int f27754f;

        /* JADX INFO: renamed from: g */
        public boolean f27755g;

        /* JADX INFO: renamed from: h */
        public c f27756h = c.INV;

        /* JADX INFO: renamed from: j */
        public List<C8011p> f27757j;

        /* JADX INFO: renamed from: k */
        public List<Integer> f27758k;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.f27757j = list;
            this.f27758k = list;
        }

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10531i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8013r c8013rM10529g = m10529g();
            if (c8013rM10529g.isInitialized()) {
                return c8013rM10529g;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10530h(m10529g());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10530h(m10529g());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10531i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10530h((C8013r) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C8013r m10529g() {
            C8013r c8013r = new C8013r(this);
            int i10 = this.f27752d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c8013r.f27743d = this.f27753e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c8013r.f27744e = this.f27754f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c8013r.f27745f = this.f27755g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c8013r.f27746g = this.f27756h;
            if ((i10 & 16) == 16) {
                this.f27757j = Collections.unmodifiableList(this.f27757j);
                this.f27752d &= -17;
            }
            c8013r.f27747h = this.f27757j;
            if ((this.f27752d & 32) == 32) {
                this.f27758k = Collections.unmodifiableList(this.f27758k);
                this.f27752d &= -33;
            }
            c8013r.f27748j = this.f27758k;
            c8013r.f27742c = i11;
            return c8013r;
        }

        /* JADX INFO: renamed from: h */
        public final void m10530h(C8013r c8013r) {
            if (c8013r == C8013r.f27740y) {
                return;
            }
            int i10 = c8013r.f27742c;
            if ((i10 & 1) == 1) {
                int i11 = c8013r.f27743d;
                this.f27752d = 1 | this.f27752d;
                this.f27753e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = c8013r.f27744e;
                this.f27752d = 2 | this.f27752d;
                this.f27754f = i12;
            }
            if ((i10 & 4) == 4) {
                boolean z10 = c8013r.f27745f;
                this.f27752d = 4 | this.f27752d;
                this.f27755g = z10;
            }
            if ((i10 & 8) == 8) {
                c cVar = c8013r.f27746g;
                cVar.getClass();
                this.f27752d = 8 | this.f27752d;
                this.f27756h = cVar;
            }
            if (!c8013r.f27747h.isEmpty()) {
                if (this.f27757j.isEmpty()) {
                    this.f27757j = c8013r.f27747h;
                    this.f27752d &= -17;
                } else {
                    if ((this.f27752d & 16) != 16) {
                        this.f27757j = new ArrayList(this.f27757j);
                        this.f27752d |= 16;
                    }
                    this.f27757j.addAll(c8013r.f27747h);
                }
            }
            if (!c8013r.f27748j.isEmpty()) {
                if (this.f27758k.isEmpty()) {
                    this.f27758k = c8013r.f27748j;
                    this.f27752d &= -33;
                } else {
                    if ((this.f27752d & 32) != 32) {
                        this.f27758k = new ArrayList(this.f27758k);
                        this.f27752d |= 32;
                    }
                    this.f27758k.addAll(c8013r.f27748j);
                }
            }
            m24419f(c8013r);
            this.f58902a = this.f58902a.m24345e(c8013r.f27741b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: i */
        public final void m10531i(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8013r c8013r = null;
            try {
                try {
                    C8013r.f27739H.getClass();
                    m10530h(new C8013r(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8013r c8013r2 = (C8013r) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8013r = c8013r2;
                        if (c8013r != null) {
                            m10530h(c8013r);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8013r != null) {
                    m10530h(c8013r);
                }
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Yi.r$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum c implements C18321i.a {
        IN(0),
        OUT(1),
        INV(2);

        private static C18321i.b<c> internalValueMap = new a();
        private final int value;

        /* JADX INFO: renamed from: Yi.r$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a implements C18321i.b<c> {
        }

        c(int i10) {
            this.value = i10;
        }

        @Override // p626ej.C18321i.a
        public final int getNumber() {
            return this.value;
        }
    }

    static {
        C8013r c8013r = new C8013r(0);
        f27740y = c8013r;
        c8013r.f27743d = 0;
        c8013r.f27744e = 0;
        c8013r.f27745f = false;
        c8013r.f27746g = c.INV;
        List list = Collections.EMPTY_LIST;
        c8013r.f27747h = list;
        c8013r.f27748j = list;
    }

    public C8013r() {
        throw null;
    }

    public C8013r(b bVar) {
        super(bVar);
        this.f27749k = -1;
        this.f27750l = (byte) -1;
        this.f27751x = -1;
        this.f27741b = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        if ((this.f27742c & 1) == 1) {
            c18317e.m24387m(1, this.f27743d);
        }
        if ((this.f27742c & 2) == 2) {
            c18317e.m24387m(2, this.f27744e);
        }
        if ((this.f27742c & 4) == 4) {
            boolean z10 = this.f27745f;
            c18317e.m24398x(3, 0);
            c18317e.m24391q(z10 ? 1 : 0);
        }
        if ((this.f27742c & 8) == 8) {
            c18317e.m24386l(4, this.f27746g.getNumber());
        }
        for (int i10 = 0; i10 < this.f27747h.size(); i10++) {
            c18317e.m24389o(5, this.f27747h.get(i10));
        }
        if (this.f27748j.size() > 0) {
            c18317e.m24396v(50);
            c18317e.m24396v(this.f27749k);
        }
        for (int i11 = 0; i11 < this.f27748j.size(); i11++) {
            c18317e.m24388n(this.f27748j.get(i11).intValue());
        }
        aVar.m24427a(ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, c18317e);
        c18317e.m24392r(this.f27741b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27740y;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27751x;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27742c & 1) == 1 ? C18317e.m24376b(1, this.f27743d) : 0;
        if ((this.f27742c & 2) == 2) {
            iM24376b += C18317e.m24376b(2, this.f27744e);
        }
        if ((this.f27742c & 4) == 4) {
            iM24376b += C18317e.m24382h(3) + 1;
        }
        if ((this.f27742c & 8) == 8) {
            iM24376b += C18317e.m24375a(4, this.f27746g.getNumber());
        }
        for (int i11 = 0; i11 < this.f27747h.size(); i11++) {
            iM24376b += C18317e.m24378d(5, this.f27747h.get(i11));
        }
        int iM24377c = 0;
        for (int i12 = 0; i12 < this.f27748j.size(); i12++) {
            iM24377c += C18317e.m24377c(this.f27748j.get(i12).intValue());
        }
        int iM24377c2 = iM24376b + iM24377c;
        if (!this.f27748j.isEmpty()) {
            iM24377c2 = iM24377c2 + 1 + C18317e.m24377c(iM24377c);
        }
        this.f27749k = iM24377c;
        int size = this.f27741b.size() + m24421e() + iM24377c2;
        this.f27751x = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27750l;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f27742c;
        if ((i10 & 1) != 1) {
            this.f27750l = (byte) 0;
            return false;
        }
        if ((i10 & 2) != 2) {
            this.f27750l = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f27747h.size(); i11++) {
            if (!this.f27747h.get(i11).isInitialized()) {
                this.f27750l = (byte) 0;
                return false;
            }
        }
        if (m24420d()) {
            this.f27750l = (byte) 1;
            return true;
        }
        this.f27750l = (byte) 0;
        return false;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10530h(this);
        return bVar;
    }

    public C8013r(int i10) {
        this.f27749k = -1;
        this.f27750l = (byte) -1;
        this.f27751x = -1;
        this.f27741b = AbstractC18315c.f58871a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public C8013r(C18316d c18316d, C18318f c18318f) throws C18322j {
        c cVar;
        this.f27749k = -1;
        this.f27750l = (byte) -1;
        this.f27751x = -1;
        this.f27743d = 0;
        this.f27744e = 0;
        this.f27745f = false;
        this.f27746g = c.INV;
        List list = Collections.EMPTY_LIST;
        this.f27747h = list;
        this.f27748j = list;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    if (iM24369n != 0) {
                        if (iM24369n == 8) {
                            this.f27742c |= 1;
                            this.f27743d = c18316d.m24366k();
                        } else if (iM24369n == 16) {
                            this.f27742c |= 2;
                            this.f27744e = c18316d.m24366k();
                        } else if (iM24369n == 24) {
                            this.f27742c |= 4;
                            this.f27745f = c18316d.m24367l() != 0;
                        } else if (iM24369n == 32) {
                            int iM24366k = c18316d.m24366k();
                            if (iM24366k == 0) {
                                cVar = c.IN;
                            } else if (iM24366k != 1) {
                                cVar = iM24366k != 2 ? null : c.INV;
                            } else {
                                cVar = c.OUT;
                            }
                            if (cVar == null) {
                                c18317eM24383j.m24396v(iM24369n);
                                c18317eM24383j.m24396v(iM24366k);
                            } else {
                                this.f27742c |= 8;
                                this.f27746g = cVar;
                            }
                        } else if (iM24369n == 42) {
                            if ((i10 & 16) != 16) {
                                this.f27747h = new ArrayList();
                                i10 |= 16;
                            }
                            this.f27747h.add((C8011p) c18316d.m24362g(C8011p.f27666W, c18318f));
                        } else if (iM24369n == 48) {
                            if ((i10 & 32) != 32) {
                                this.f27748j = new ArrayList();
                                i10 |= 32;
                            }
                            this.f27748j.add(Integer.valueOf(c18316d.m24366k()));
                        } else if (iM24369n != 50) {
                            if (!m24425i(c18316d, c18317eM24383j, c18318f, iM24369n)) {
                            }
                        } else {
                            int iM24359d = c18316d.m24359d(c18316d.m24366k());
                            if ((i10 & 32) != 32 && c18316d.m24357b() > 0) {
                                this.f27748j = new ArrayList();
                                i10 |= 32;
                            }
                            while (c18316d.m24357b() > 0) {
                                this.f27748j.add(Integer.valueOf(c18316d.m24366k()));
                            }
                            c18316d.m24358c(iM24359d);
                        }
                    }
                    z10 = true;
                } catch (C18322j e10) {
                    e10.f58917a = this;
                    throw e10;
                } catch (IOException e11) {
                    C18322j c18322j = new C18322j(e11.getMessage());
                    c18322j.f58917a = this;
                    throw c18322j;
                }
            } catch (Throwable th2) {
                if ((i10 & 16) == 16) {
                    this.f27747h = Collections.unmodifiableList(this.f27747h);
                }
                if ((i10 & 32) == 32) {
                    this.f27748j = Collections.unmodifiableList(this.f27748j);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27741b = bVar.m24355c();
                }
                m24424h();
                throw th2;
            }
        }
        if ((i10 & 16) == 16) {
            this.f27747h = Collections.unmodifiableList(this.f27747h);
        }
        if ((i10 & 32) == 32) {
            this.f27748j = Collections.unmodifiableList(this.f27748j);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27741b = bVar.m24355c();
        }
        m24424h();
    }
}
