package p515Yi;

import com.apple.android.music.playback.C13449BR;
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
import p626ej.C18322j;
import p626ej.C18334v;
import p626ej.InterfaceC18328p;

/* JADX INFO: renamed from: Yi.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8012q extends AbstractC18320h.d<C8012q> {

    /* JADX INFO: renamed from: L */
    public static final C8012q f27714L;

    /* JADX INFO: renamed from: M */
    public static final a f27715M = new a();

    /* JADX INFO: renamed from: H */
    public int f27716H;

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27717b;

    /* JADX INFO: renamed from: c */
    public int f27718c;

    /* JADX INFO: renamed from: d */
    public int f27719d;

    /* JADX INFO: renamed from: e */
    public int f27720e;

    /* JADX INFO: renamed from: f */
    public List<C8013r> f27721f;

    /* JADX INFO: renamed from: g */
    public C8011p f27722g;

    /* JADX INFO: renamed from: h */
    public int f27723h;

    /* JADX INFO: renamed from: j */
    public C8011p f27724j;

    /* JADX INFO: renamed from: k */
    public int f27725k;

    /* JADX INFO: renamed from: l */
    public List<C7996a> f27726l;

    /* JADX INFO: renamed from: x */
    public List<Integer> f27727x;

    /* JADX INFO: renamed from: y */
    public byte f27728y;

    /* JADX INFO: renamed from: Yi.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8012q> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8012q(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.c<C8012q, b> {

        /* JADX INFO: renamed from: d */
        public int f27729d;

        /* JADX INFO: renamed from: e */
        public int f27730e = 6;

        /* JADX INFO: renamed from: f */
        public int f27731f;

        /* JADX INFO: renamed from: g */
        public List<C8013r> f27732g;

        /* JADX INFO: renamed from: h */
        public C8011p f27733h;

        /* JADX INFO: renamed from: j */
        public int f27734j;

        /* JADX INFO: renamed from: k */
        public C8011p f27735k;

        /* JADX INFO: renamed from: l */
        public int f27736l;

        /* JADX INFO: renamed from: x */
        public List<C7996a> f27737x;

        /* JADX INFO: renamed from: y */
        public List<Integer> f27738y;

        public b() {
            List list = Collections.EMPTY_LIST;
            this.f27732g = list;
            C8011p c8011p = C8011p.f27665V;
            this.f27733h = c8011p;
            this.f27735k = c8011p;
            this.f27737x = list;
            this.f27738y = list;
        }

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10528i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8012q c8012qM10526g = m10526g();
            if (c8012qM10526g.isInitialized()) {
                return c8012qM10526g;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10527h(m10526g());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10527h(m10526g());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10528i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10527h((C8012q) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C8012q m10526g() {
            C8012q c8012q = new C8012q(this);
            int i10 = this.f27729d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c8012q.f27719d = this.f27730e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c8012q.f27720e = this.f27731f;
            if ((i10 & 4) == 4) {
                this.f27732g = Collections.unmodifiableList(this.f27732g);
                this.f27729d &= -5;
            }
            c8012q.f27721f = this.f27732g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            c8012q.f27722g = this.f27733h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            c8012q.f27723h = this.f27734j;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            c8012q.f27724j = this.f27735k;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c8012q.f27725k = this.f27736l;
            if ((this.f27729d & 128) == 128) {
                this.f27737x = Collections.unmodifiableList(this.f27737x);
                this.f27729d &= -129;
            }
            c8012q.f27726l = this.f27737x;
            if ((this.f27729d & 256) == 256) {
                this.f27738y = Collections.unmodifiableList(this.f27738y);
                this.f27729d &= -257;
            }
            c8012q.f27727x = this.f27738y;
            c8012q.f27718c = i11;
            return c8012q;
        }

        /* JADX INFO: renamed from: h */
        public final void m10527h(C8012q c8012q) {
            C8011p c8011p;
            C8011p c8011p2;
            if (c8012q == C8012q.f27714L) {
                return;
            }
            int i10 = c8012q.f27718c;
            if ((i10 & 1) == 1) {
                int i11 = c8012q.f27719d;
                this.f27729d = 1 | this.f27729d;
                this.f27730e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = c8012q.f27720e;
                this.f27729d = 2 | this.f27729d;
                this.f27731f = i12;
            }
            if (!c8012q.f27721f.isEmpty()) {
                if (this.f27732g.isEmpty()) {
                    this.f27732g = c8012q.f27721f;
                    this.f27729d &= -5;
                } else {
                    if ((this.f27729d & 4) != 4) {
                        this.f27732g = new ArrayList(this.f27732g);
                        this.f27729d |= 4;
                    }
                    this.f27732g.addAll(c8012q.f27721f);
                }
            }
            if ((c8012q.f27718c & 4) == 4) {
                C8011p c8011p3 = c8012q.f27722g;
                if ((this.f27729d & 8) != 8 || (c8011p2 = this.f27733h) == C8011p.f27665V) {
                    this.f27733h = c8011p3;
                } else {
                    C8011p.c cVarM10517l = C8011p.m10517l(c8011p2);
                    cVarM10517l.m10524h(c8011p3);
                    this.f27733h = cVarM10517l.m10523g();
                }
                this.f27729d |= 8;
            }
            int i13 = c8012q.f27718c;
            if ((i13 & 8) == 8) {
                int i14 = c8012q.f27723h;
                this.f27729d |= 16;
                this.f27734j = i14;
            }
            if ((i13 & 16) == 16) {
                C8011p c8011p4 = c8012q.f27724j;
                if ((this.f27729d & 32) != 32 || (c8011p = this.f27735k) == C8011p.f27665V) {
                    this.f27735k = c8011p4;
                } else {
                    C8011p.c cVarM10517l2 = C8011p.m10517l(c8011p);
                    cVarM10517l2.m10524h(c8011p4);
                    this.f27735k = cVarM10517l2.m10523g();
                }
                this.f27729d |= 32;
            }
            if ((c8012q.f27718c & 32) == 32) {
                int i15 = c8012q.f27725k;
                this.f27729d |= 64;
                this.f27736l = i15;
            }
            if (!c8012q.f27726l.isEmpty()) {
                if (this.f27737x.isEmpty()) {
                    this.f27737x = c8012q.f27726l;
                    this.f27729d &= -129;
                } else {
                    if ((this.f27729d & 128) != 128) {
                        this.f27737x = new ArrayList(this.f27737x);
                        this.f27729d |= 128;
                    }
                    this.f27737x.addAll(c8012q.f27726l);
                }
            }
            if (!c8012q.f27727x.isEmpty()) {
                if (this.f27738y.isEmpty()) {
                    this.f27738y = c8012q.f27727x;
                    this.f27729d &= -257;
                } else {
                    if ((this.f27729d & 256) != 256) {
                        this.f27738y = new ArrayList(this.f27738y);
                        this.f27729d |= 256;
                    }
                    this.f27738y.addAll(c8012q.f27727x);
                }
            }
            m24419f(c8012q);
            this.f58902a = this.f58902a.m24345e(c8012q.f27717b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: i */
        public final void m10528i(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8012q c8012q = null;
            try {
                try {
                    C8012q.f27715M.getClass();
                    m10527h(new C8012q(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8012q c8012q2 = (C8012q) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8012q = c8012q2;
                        if (c8012q != null) {
                            m10527h(c8012q);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8012q != null) {
                    m10527h(c8012q);
                }
                throw th;
            }
        }
    }

    static {
        C8012q c8012q = new C8012q(0);
        f27714L = c8012q;
        c8012q.f27719d = 6;
        c8012q.f27720e = 0;
        List list = Collections.EMPTY_LIST;
        c8012q.f27721f = list;
        C8011p c8011p = C8011p.f27665V;
        c8012q.f27722g = c8011p;
        c8012q.f27723h = 0;
        c8012q.f27724j = c8011p;
        c8012q.f27725k = 0;
        c8012q.f27726l = list;
        c8012q.f27727x = list;
    }

    public C8012q() {
        throw null;
    }

    public C8012q(b bVar) {
        super(bVar);
        this.f27728y = (byte) -1;
        this.f27716H = -1;
        this.f27717b = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        if ((this.f27718c & 1) == 1) {
            c18317e.m24387m(1, this.f27719d);
        }
        if ((this.f27718c & 2) == 2) {
            c18317e.m24387m(2, this.f27720e);
        }
        for (int i10 = 0; i10 < this.f27721f.size(); i10++) {
            c18317e.m24389o(3, this.f27721f.get(i10));
        }
        if ((this.f27718c & 4) == 4) {
            c18317e.m24389o(4, this.f27722g);
        }
        if ((this.f27718c & 8) == 8) {
            c18317e.m24387m(5, this.f27723h);
        }
        if ((this.f27718c & 16) == 16) {
            c18317e.m24389o(6, this.f27724j);
        }
        if ((this.f27718c & 32) == 32) {
            c18317e.m24387m(7, this.f27725k);
        }
        for (int i11 = 0; i11 < this.f27726l.size(); i11++) {
            c18317e.m24389o(8, this.f27726l.get(i11));
        }
        for (int i12 = 0; i12 < this.f27727x.size(); i12++) {
            c18317e.m24387m(31, this.f27727x.get(i12).intValue());
        }
        aVar.m24427a(200, c18317e);
        c18317e.m24392r(this.f27717b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27714L;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27716H;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27718c & 1) == 1 ? C18317e.m24376b(1, this.f27719d) : 0;
        if ((this.f27718c & 2) == 2) {
            iM24376b += C18317e.m24376b(2, this.f27720e);
        }
        for (int i11 = 0; i11 < this.f27721f.size(); i11++) {
            iM24376b += C18317e.m24378d(3, this.f27721f.get(i11));
        }
        if ((this.f27718c & 4) == 4) {
            iM24376b += C18317e.m24378d(4, this.f27722g);
        }
        if ((this.f27718c & 8) == 8) {
            iM24376b += C18317e.m24376b(5, this.f27723h);
        }
        if ((this.f27718c & 16) == 16) {
            iM24376b += C18317e.m24378d(6, this.f27724j);
        }
        if ((this.f27718c & 32) == 32) {
            iM24376b += C18317e.m24376b(7, this.f27725k);
        }
        for (int i12 = 0; i12 < this.f27726l.size(); i12++) {
            iM24376b += C18317e.m24378d(8, this.f27726l.get(i12));
        }
        int iM24377c = 0;
        for (int i13 = 0; i13 < this.f27727x.size(); i13++) {
            iM24377c += C18317e.m24377c(this.f27727x.get(i13).intValue());
        }
        int size = this.f27717b.size() + m24421e() + (this.f27727x.size() * 2) + iM24376b + iM24377c;
        this.f27716H = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27728y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if ((this.f27718c & 2) != 2) {
            this.f27728y = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f27721f.size(); i10++) {
            if (!this.f27721f.get(i10).isInitialized()) {
                this.f27728y = (byte) 0;
                return false;
            }
        }
        if ((this.f27718c & 4) == 4 && !this.f27722g.isInitialized()) {
            this.f27728y = (byte) 0;
            return false;
        }
        if ((this.f27718c & 16) == 16 && !this.f27724j.isInitialized()) {
            this.f27728y = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f27726l.size(); i11++) {
            if (!this.f27726l.get(i11).isInitialized()) {
                this.f27728y = (byte) 0;
                return false;
            }
        }
        if (m24420d()) {
            this.f27728y = (byte) 1;
            return true;
        }
        this.f27728y = (byte) 0;
        return false;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10527h(this);
        return bVar;
    }

    public C8012q(int i10) {
        this.f27728y = (byte) -1;
        this.f27716H = -1;
        this.f27717b = AbstractC18315c.f58871a;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public C8012q(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27728y = (byte) -1;
        this.f27716H = -1;
        this.f27719d = 6;
        boolean z10 = false;
        this.f27720e = 0;
        List list = Collections.EMPTY_LIST;
        this.f27721f = list;
        C8011p c8011p = C8011p.f27665V;
        this.f27722g = c8011p;
        this.f27723h = 0;
        this.f27724j = c8011p;
        this.f27725k = 0;
        this.f27726l = list;
        this.f27727x = list;
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        C8011p.c cVarM10517l = null;
                        switch (iM24369n) {
                            case 0:
                                break;
                            case 8:
                                this.f27718c |= 1;
                                this.f27719d = c18316d.m24366k();
                                continue;
                            case 16:
                                this.f27718c |= 2;
                                this.f27720e = c18316d.m24366k();
                                continue;
                            case 26:
                                if ((i10 & 4) != 4) {
                                    this.f27721f = new ArrayList();
                                    i10 |= 4;
                                }
                                this.f27721f.add((C8013r) c18316d.m24362g(C8013r.f27739H, c18318f));
                                continue;
                            case 34:
                                if ((this.f27718c & 4) == 4) {
                                    C8011p c8011p2 = this.f27722g;
                                    c8011p2.getClass();
                                    cVarM10517l = C8011p.m10517l(c8011p2);
                                }
                                C8011p c8011p3 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                                this.f27722g = c8011p3;
                                if (cVarM10517l != null) {
                                    cVarM10517l.m10524h(c8011p3);
                                    this.f27722g = cVarM10517l.m10523g();
                                }
                                this.f27718c |= 4;
                                continue;
                            case 40:
                                this.f27718c |= 8;
                                this.f27723h = c18316d.m24366k();
                                continue;
                            case 50:
                                if ((this.f27718c & 16) == 16) {
                                    C8011p c8011p4 = this.f27724j;
                                    c8011p4.getClass();
                                    cVarM10517l = C8011p.m10517l(c8011p4);
                                }
                                C8011p c8011p5 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                                this.f27724j = c8011p5;
                                if (cVarM10517l != null) {
                                    cVarM10517l.m10524h(c8011p5);
                                    this.f27724j = cVarM10517l.m10523g();
                                }
                                this.f27718c |= 16;
                                continue;
                            case 56:
                                this.f27718c |= 32;
                                this.f27725k = c18316d.m24366k();
                                continue;
                            case 66:
                                if ((i10 & 128) != 128) {
                                    this.f27726l = new ArrayList();
                                    i10 |= 128;
                                }
                                this.f27726l.add((C7996a) c18316d.m24362g(C7996a.f27355h, c18318f));
                                continue;
                            case C13449BR.isProfileEditMode /* 248 */:
                                if ((i10 & 256) != 256) {
                                    this.f27727x = new ArrayList();
                                    i10 |= 256;
                                }
                                this.f27727x.add(Integer.valueOf(c18316d.m24366k()));
                                continue;
                            case C13449BR.isSeeAllInvisible /* 250 */:
                                int iM24359d = c18316d.m24359d(c18316d.m24366k());
                                if ((i10 & 256) != 256 && c18316d.m24357b() > 0) {
                                    this.f27727x = new ArrayList();
                                    i10 |= 256;
                                }
                                while (c18316d.m24357b() > 0) {
                                    this.f27727x.add(Integer.valueOf(c18316d.m24366k()));
                                }
                                c18316d.m24358c(iM24359d);
                                continue;
                            default:
                                if (!m24425i(c18316d, c18317eM24383j, c18318f, iM24369n)) {
                                    break;
                                }
                                break;
                        }
                        z10 = true;
                    } catch (IOException e10) {
                        C18322j c18322j = new C18322j(e10.getMessage());
                        c18322j.f58917a = this;
                        throw c18322j;
                    }
                } catch (C18322j e11) {
                    e11.f58917a = this;
                    throw e11;
                }
            } catch (Throwable th2) {
                if ((i10 & 4) == 4) {
                    this.f27721f = Collections.unmodifiableList(this.f27721f);
                }
                if ((i10 & 128) == 128) {
                    this.f27726l = Collections.unmodifiableList(this.f27726l);
                }
                if ((i10 & 256) == 256) {
                    this.f27727x = Collections.unmodifiableList(this.f27727x);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27717b = bVar.m24355c();
                }
                m24424h();
                throw th2;
            }
        }
        if ((i10 & 4) == 4) {
            this.f27721f = Collections.unmodifiableList(this.f27721f);
        }
        if ((i10 & 128) == 128) {
            this.f27726l = Collections.unmodifiableList(this.f27726l);
        }
        if ((i10 & 256) == 256) {
            this.f27727x = Collections.unmodifiableList(this.f27727x);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27717b = bVar.m24355c();
        }
        m24424h();
    }
}
