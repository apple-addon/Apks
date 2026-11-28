package p515Yi;

import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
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

/* JADX INFO: renamed from: Yi.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8008m extends AbstractC18320h.d<C8008m> {

    /* JADX INFO: renamed from: W */
    public static final C8008m f27600W;

    /* JADX INFO: renamed from: X */
    public static final a f27601X = new a();

    /* JADX INFO: renamed from: H */
    public int f27602H;

    /* JADX INFO: renamed from: L */
    public C8015t f27603L;

    /* JADX INFO: renamed from: M */
    public int f27604M;

    /* JADX INFO: renamed from: Q */
    public int f27605Q;

    /* JADX INFO: renamed from: T */
    public List<Integer> f27606T;

    /* JADX INFO: renamed from: U */
    public byte f27607U;

    /* JADX INFO: renamed from: V */
    public int f27608V;

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27609b;

    /* JADX INFO: renamed from: c */
    public int f27610c;

    /* JADX INFO: renamed from: d */
    public int f27611d;

    /* JADX INFO: renamed from: e */
    public int f27612e;

    /* JADX INFO: renamed from: f */
    public int f27613f;

    /* JADX INFO: renamed from: g */
    public C8011p f27614g;

    /* JADX INFO: renamed from: h */
    public int f27615h;

    /* JADX INFO: renamed from: j */
    public List<C8013r> f27616j;

    /* JADX INFO: renamed from: k */
    public C8011p f27617k;

    /* JADX INFO: renamed from: l */
    public int f27618l;

    /* JADX INFO: renamed from: x */
    public List<C8011p> f27619x;

    /* JADX INFO: renamed from: y */
    public List<Integer> f27620y;

    /* JADX INFO: renamed from: Yi.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8008m> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8008m(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.m$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.c<C8008m, b> {

        /* JADX INFO: renamed from: H */
        public List<Integer> f27621H;

        /* JADX INFO: renamed from: L */
        public C8015t f27622L;

        /* JADX INFO: renamed from: M */
        public int f27623M;

        /* JADX INFO: renamed from: Q */
        public int f27624Q;

        /* JADX INFO: renamed from: T */
        public List<Integer> f27625T;

        /* JADX INFO: renamed from: d */
        public int f27626d;

        /* JADX INFO: renamed from: e */
        public int f27627e = 518;

        /* JADX INFO: renamed from: f */
        public int f27628f = 2054;

        /* JADX INFO: renamed from: g */
        public int f27629g;

        /* JADX INFO: renamed from: h */
        public C8011p f27630h;

        /* JADX INFO: renamed from: j */
        public int f27631j;

        /* JADX INFO: renamed from: k */
        public List<C8013r> f27632k;

        /* JADX INFO: renamed from: l */
        public C8011p f27633l;

        /* JADX INFO: renamed from: x */
        public int f27634x;

        /* JADX INFO: renamed from: y */
        public List<C8011p> f27635y;

        public b() {
            C8011p c8011p = C8011p.f27665V;
            this.f27630h = c8011p;
            List list = Collections.EMPTY_LIST;
            this.f27632k = list;
            this.f27633l = c8011p;
            this.f27635y = list;
            this.f27621H = list;
            this.f27622L = C8015t.f27771x;
            this.f27625T = list;
        }

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10507i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8008m c8008mM10505g = m10505g();
            if (c8008mM10505g.isInitialized()) {
                return c8008mM10505g;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10506h(m10505g());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10506h(m10505g());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10507i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10506h((C8008m) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C8008m m10505g() {
            C8008m c8008m = new C8008m(this);
            int i10 = this.f27626d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c8008m.f27611d = this.f27627e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c8008m.f27612e = this.f27628f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c8008m.f27613f = this.f27629g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c8008m.f27614g = this.f27630h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c8008m.f27615h = this.f27631j;
            if ((i10 & 32) == 32) {
                this.f27632k = Collections.unmodifiableList(this.f27632k);
                this.f27626d &= -33;
            }
            c8008m.f27616j = this.f27632k;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c8008m.f27617k = this.f27633l;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            c8008m.f27618l = this.f27634x;
            if ((this.f27626d & 256) == 256) {
                this.f27635y = Collections.unmodifiableList(this.f27635y);
                this.f27626d &= -257;
            }
            c8008m.f27619x = this.f27635y;
            if ((this.f27626d & 512) == 512) {
                this.f27621H = Collections.unmodifiableList(this.f27621H);
                this.f27626d &= -513;
            }
            c8008m.f27620y = this.f27621H;
            if ((i10 & 1024) == 1024) {
                i11 |= 128;
            }
            c8008m.f27603L = this.f27622L;
            if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                i11 |= 256;
            }
            c8008m.f27604M = this.f27623M;
            if ((i10 & 4096) == 4096) {
                i11 |= 512;
            }
            c8008m.f27605Q = this.f27624Q;
            if ((this.f27626d & C16311C.ROLE_FLAG_EASY_TO_READ) == 8192) {
                this.f27625T = Collections.unmodifiableList(this.f27625T);
                this.f27626d &= -8193;
            }
            c8008m.f27606T = this.f27625T;
            c8008m.f27610c = i11;
            return c8008m;
        }

        /* JADX INFO: renamed from: h */
        public final void m10506h(C8008m c8008m) {
            C8015t c8015t;
            C8011p c8011p;
            C8011p c8011p2;
            if (c8008m == C8008m.f27600W) {
                return;
            }
            int i10 = c8008m.f27610c;
            if ((i10 & 1) == 1) {
                int i11 = c8008m.f27611d;
                this.f27626d = 1 | this.f27626d;
                this.f27627e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = c8008m.f27612e;
                this.f27626d = 2 | this.f27626d;
                this.f27628f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = c8008m.f27613f;
                this.f27626d = 4 | this.f27626d;
                this.f27629g = i13;
            }
            if ((i10 & 8) == 8) {
                C8011p c8011p3 = c8008m.f27614g;
                if ((this.f27626d & 8) != 8 || (c8011p2 = this.f27630h) == C8011p.f27665V) {
                    this.f27630h = c8011p3;
                } else {
                    C8011p.c cVarM10517l = C8011p.m10517l(c8011p2);
                    cVarM10517l.m10524h(c8011p3);
                    this.f27630h = cVarM10517l.m10523g();
                }
                this.f27626d |= 8;
            }
            if ((c8008m.f27610c & 16) == 16) {
                int i14 = c8008m.f27615h;
                this.f27626d = 16 | this.f27626d;
                this.f27631j = i14;
            }
            if (!c8008m.f27616j.isEmpty()) {
                if (this.f27632k.isEmpty()) {
                    this.f27632k = c8008m.f27616j;
                    this.f27626d &= -33;
                } else {
                    if ((this.f27626d & 32) != 32) {
                        this.f27632k = new ArrayList(this.f27632k);
                        this.f27626d |= 32;
                    }
                    this.f27632k.addAll(c8008m.f27616j);
                }
            }
            if ((c8008m.f27610c & 32) == 32) {
                C8011p c8011p4 = c8008m.f27617k;
                if ((this.f27626d & 64) != 64 || (c8011p = this.f27633l) == C8011p.f27665V) {
                    this.f27633l = c8011p4;
                } else {
                    C8011p.c cVarM10517l2 = C8011p.m10517l(c8011p);
                    cVarM10517l2.m10524h(c8011p4);
                    this.f27633l = cVarM10517l2.m10523g();
                }
                this.f27626d |= 64;
            }
            if ((c8008m.f27610c & 64) == 64) {
                int i15 = c8008m.f27618l;
                this.f27626d |= 128;
                this.f27634x = i15;
            }
            if (!c8008m.f27619x.isEmpty()) {
                if (this.f27635y.isEmpty()) {
                    this.f27635y = c8008m.f27619x;
                    this.f27626d &= -257;
                } else {
                    if ((this.f27626d & 256) != 256) {
                        this.f27635y = new ArrayList(this.f27635y);
                        this.f27626d |= 256;
                    }
                    this.f27635y.addAll(c8008m.f27619x);
                }
            }
            if (!c8008m.f27620y.isEmpty()) {
                if (this.f27621H.isEmpty()) {
                    this.f27621H = c8008m.f27620y;
                    this.f27626d &= -513;
                } else {
                    if ((this.f27626d & 512) != 512) {
                        this.f27621H = new ArrayList(this.f27621H);
                        this.f27626d |= 512;
                    }
                    this.f27621H.addAll(c8008m.f27620y);
                }
            }
            if ((c8008m.f27610c & 128) == 128) {
                C8015t c8015t2 = c8008m.f27603L;
                if ((this.f27626d & 1024) != 1024 || (c8015t = this.f27622L) == C8015t.f27771x) {
                    this.f27622L = c8015t2;
                } else {
                    C8015t.b bVar = new C8015t.b();
                    bVar.m10538h(c8015t);
                    bVar.m10538h(c8015t2);
                    this.f27622L = bVar.m10537g();
                }
                this.f27626d |= 1024;
            }
            int i16 = c8008m.f27610c;
            if ((i16 & 256) == 256) {
                int i17 = c8008m.f27604M;
                this.f27626d |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                this.f27623M = i17;
            }
            if ((i16 & 512) == 512) {
                int i18 = c8008m.f27605Q;
                this.f27626d |= 4096;
                this.f27624Q = i18;
            }
            if (!c8008m.f27606T.isEmpty()) {
                if (this.f27625T.isEmpty()) {
                    this.f27625T = c8008m.f27606T;
                    this.f27626d &= -8193;
                } else {
                    if ((this.f27626d & C16311C.ROLE_FLAG_EASY_TO_READ) != 8192) {
                        this.f27625T = new ArrayList(this.f27625T);
                        this.f27626d |= C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    this.f27625T.addAll(c8008m.f27606T);
                }
            }
            m24419f(c8008m);
            this.f58902a = this.f58902a.m24345e(c8008m.f27609b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: i */
        public final void m10507i(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8008m c8008m = null;
            try {
                try {
                    C8008m.f27601X.getClass();
                    m10506h(new C8008m(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8008m c8008m2 = (C8008m) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8008m = c8008m2;
                        if (c8008m != null) {
                            m10506h(c8008m);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8008m != null) {
                    m10506h(c8008m);
                }
                throw th;
            }
        }
    }

    static {
        C8008m c8008m = new C8008m(0);
        f27600W = c8008m;
        c8008m.m10504k();
    }

    public C8008m() {
        throw null;
    }

    public C8008m(b bVar) {
        super(bVar);
        this.f27602H = -1;
        this.f27607U = (byte) -1;
        this.f27608V = -1;
        this.f27609b = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        if ((this.f27610c & 2) == 2) {
            c18317e.m24387m(1, this.f27612e);
        }
        if ((this.f27610c & 4) == 4) {
            c18317e.m24387m(2, this.f27613f);
        }
        if ((this.f27610c & 8) == 8) {
            c18317e.m24389o(3, this.f27614g);
        }
        for (int i10 = 0; i10 < this.f27616j.size(); i10++) {
            c18317e.m24389o(4, this.f27616j.get(i10));
        }
        if ((this.f27610c & 32) == 32) {
            c18317e.m24389o(5, this.f27617k);
        }
        if ((this.f27610c & 128) == 128) {
            c18317e.m24389o(6, this.f27603L);
        }
        if ((this.f27610c & 256) == 256) {
            c18317e.m24387m(7, this.f27604M);
        }
        if ((this.f27610c & 512) == 512) {
            c18317e.m24387m(8, this.f27605Q);
        }
        if ((this.f27610c & 16) == 16) {
            c18317e.m24387m(9, this.f27615h);
        }
        if ((this.f27610c & 64) == 64) {
            c18317e.m24387m(10, this.f27618l);
        }
        if ((this.f27610c & 1) == 1) {
            c18317e.m24387m(11, this.f27611d);
        }
        for (int i11 = 0; i11 < this.f27619x.size(); i11++) {
            c18317e.m24389o(12, this.f27619x.get(i11));
        }
        if (this.f27620y.size() > 0) {
            c18317e.m24396v(106);
            c18317e.m24396v(this.f27602H);
        }
        for (int i12 = 0; i12 < this.f27620y.size(); i12++) {
            c18317e.m24388n(this.f27620y.get(i12).intValue());
        }
        for (int i13 = 0; i13 < this.f27606T.size(); i13++) {
            c18317e.m24387m(31, this.f27606T.get(i13).intValue());
        }
        aVar.m24427a(19000, c18317e);
        c18317e.m24392r(this.f27609b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27600W;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27608V;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27610c & 2) == 2 ? C18317e.m24376b(1, this.f27612e) : 0;
        if ((this.f27610c & 4) == 4) {
            iM24376b += C18317e.m24376b(2, this.f27613f);
        }
        if ((this.f27610c & 8) == 8) {
            iM24376b += C18317e.m24378d(3, this.f27614g);
        }
        for (int i11 = 0; i11 < this.f27616j.size(); i11++) {
            iM24376b += C18317e.m24378d(4, this.f27616j.get(i11));
        }
        if ((this.f27610c & 32) == 32) {
            iM24376b += C18317e.m24378d(5, this.f27617k);
        }
        if ((this.f27610c & 128) == 128) {
            iM24376b += C18317e.m24378d(6, this.f27603L);
        }
        if ((this.f27610c & 256) == 256) {
            iM24376b += C18317e.m24376b(7, this.f27604M);
        }
        if ((this.f27610c & 512) == 512) {
            iM24376b += C18317e.m24376b(8, this.f27605Q);
        }
        if ((this.f27610c & 16) == 16) {
            iM24376b += C18317e.m24376b(9, this.f27615h);
        }
        if ((this.f27610c & 64) == 64) {
            iM24376b += C18317e.m24376b(10, this.f27618l);
        }
        if ((this.f27610c & 1) == 1) {
            iM24376b += C18317e.m24376b(11, this.f27611d);
        }
        for (int i12 = 0; i12 < this.f27619x.size(); i12++) {
            iM24376b += C18317e.m24378d(12, this.f27619x.get(i12));
        }
        int iM24377c = 0;
        for (int i13 = 0; i13 < this.f27620y.size(); i13++) {
            iM24377c += C18317e.m24377c(this.f27620y.get(i13).intValue());
        }
        int iM24377c2 = iM24376b + iM24377c;
        if (!this.f27620y.isEmpty()) {
            iM24377c2 = iM24377c2 + 1 + C18317e.m24377c(iM24377c);
        }
        this.f27602H = iM24377c;
        int iM24377c3 = 0;
        for (int i14 = 0; i14 < this.f27606T.size(); i14++) {
            iM24377c3 += C18317e.m24377c(this.f27606T.get(i14).intValue());
        }
        int size = this.f27609b.size() + m24421e() + (this.f27606T.size() * 2) + iM24377c2 + iM24377c3;
        this.f27608V = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27607U;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f27610c;
        if ((i10 & 4) != 4) {
            this.f27607U = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f27614g.isInitialized()) {
            this.f27607U = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f27616j.size(); i11++) {
            if (!this.f27616j.get(i11).isInitialized()) {
                this.f27607U = (byte) 0;
                return false;
            }
        }
        if ((this.f27610c & 32) == 32 && !this.f27617k.isInitialized()) {
            this.f27607U = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f27619x.size(); i12++) {
            if (!this.f27619x.get(i12).isInitialized()) {
                this.f27607U = (byte) 0;
                return false;
            }
        }
        if ((this.f27610c & 128) == 128 && !this.f27603L.isInitialized()) {
            this.f27607U = (byte) 0;
            return false;
        }
        if (m24420d()) {
            this.f27607U = (byte) 1;
            return true;
        }
        this.f27607U = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m10504k() {
        this.f27611d = 518;
        this.f27612e = 2054;
        this.f27613f = 0;
        C8011p c8011p = C8011p.f27665V;
        this.f27614g = c8011p;
        this.f27615h = 0;
        List list = Collections.EMPTY_LIST;
        this.f27616j = list;
        this.f27617k = c8011p;
        this.f27618l = 0;
        this.f27619x = list;
        this.f27620y = list;
        this.f27603L = C8015t.f27771x;
        this.f27604M = 0;
        this.f27605Q = 0;
        this.f27606T = list;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10506h(this);
        return bVar;
    }

    public C8008m(int i10) {
        this.f27602H = -1;
        this.f27607U = (byte) -1;
        this.f27608V = -1;
        this.f27609b = AbstractC18315c.f58871a;
    }

    public C8008m(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27602H = -1;
        this.f27607U = (byte) -1;
        this.f27608V = -1;
        m10504k();
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        C8011p.c cVarM10517l = null;
                        C8015t.b bVar2 = null;
                        C8011p.c cVarM10517l2 = null;
                        switch (iM24369n) {
                            case 0:
                                break;
                            case 8:
                                this.f27610c |= 2;
                                this.f27612e = c18316d.m24366k();
                                continue;
                            case 16:
                                this.f27610c |= 4;
                                this.f27613f = c18316d.m24366k();
                                continue;
                            case 26:
                                if ((this.f27610c & 8) == 8) {
                                    C8011p c8011p = this.f27614g;
                                    c8011p.getClass();
                                    cVarM10517l = C8011p.m10517l(c8011p);
                                }
                                C8011p c8011p2 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                                this.f27614g = c8011p2;
                                if (cVarM10517l != null) {
                                    cVarM10517l.m10524h(c8011p2);
                                    this.f27614g = cVarM10517l.m10523g();
                                }
                                this.f27610c |= 8;
                                continue;
                            case 34:
                                int i11 = (i10 == true ? 1 : 0) & 32;
                                i10 = i10;
                                if (i11 != 32) {
                                    this.f27616j = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 32;
                                }
                                this.f27616j.add((C8013r) c18316d.m24362g(C8013r.f27739H, c18318f));
                                continue;
                            case 42:
                                if ((this.f27610c & 32) == 32) {
                                    C8011p c8011p3 = this.f27617k;
                                    c8011p3.getClass();
                                    cVarM10517l2 = C8011p.m10517l(c8011p3);
                                }
                                C8011p c8011p4 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                                this.f27617k = c8011p4;
                                if (cVarM10517l2 != null) {
                                    cVarM10517l2.m10524h(c8011p4);
                                    this.f27617k = cVarM10517l2.m10523g();
                                }
                                this.f27610c |= 32;
                                continue;
                            case 50:
                                if ((this.f27610c & 128) == 128) {
                                    C8015t c8015t = this.f27603L;
                                    c8015t.getClass();
                                    bVar2 = new C8015t.b();
                                    bVar2.m10538h(c8015t);
                                }
                                C8015t c8015t2 = (C8015t) c18316d.m24362g(C8015t.f27772y, c18318f);
                                this.f27603L = c8015t2;
                                if (bVar2 != null) {
                                    bVar2.m10538h(c8015t2);
                                    this.f27603L = bVar2.m10537g();
                                }
                                this.f27610c |= 128;
                                continue;
                            case 56:
                                this.f27610c |= 256;
                                this.f27604M = c18316d.m24366k();
                                continue;
                            case 64:
                                this.f27610c |= 512;
                                this.f27605Q = c18316d.m24366k();
                                continue;
                            case 72:
                                this.f27610c |= 16;
                                this.f27615h = c18316d.m24366k();
                                continue;
                            case 80:
                                this.f27610c |= 64;
                                this.f27618l = c18316d.m24366k();
                                continue;
                            case 88:
                                this.f27610c |= 1;
                                this.f27611d = c18316d.m24366k();
                                continue;
                            case 98:
                                int i12 = (i10 == true ? 1 : 0) & 256;
                                i10 = i10;
                                if (i12 != 256) {
                                    this.f27619x = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 256;
                                }
                                this.f27619x.add((C8011p) c18316d.m24362g(C8011p.f27666W, c18318f));
                                continue;
                            case 104:
                                int i13 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i13 != 512) {
                                    this.f27620y = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                                this.f27620y.add(Integer.valueOf(c18316d.m24366k()));
                                continue;
                            case 106:
                                int iM24359d = c18316d.m24359d(c18316d.m24366k());
                                int i14 = (i10 == true ? 1 : 0) & 512;
                                i10 = i10;
                                if (i14 != 512) {
                                    i10 = i10;
                                    if (c18316d.m24357b() > 0) {
                                        this.f27620y = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | 512;
                                    }
                                }
                                while (c18316d.m24357b() > 0) {
                                    this.f27620y.add(Integer.valueOf(c18316d.m24366k()));
                                }
                                c18316d.m24358c(iM24359d);
                                continue;
                            case C13449BR.isProfileEditMode /* 248 */:
                                int i15 = (i10 == true ? 1 : 0) & C16311C.ROLE_FLAG_EASY_TO_READ;
                                i10 = i10;
                                if (i15 != 8192) {
                                    this.f27606T = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | C16311C.ROLE_FLAG_EASY_TO_READ;
                                }
                                this.f27606T.add(Integer.valueOf(c18316d.m24366k()));
                                continue;
                            case C13449BR.isSeeAllInvisible /* 250 */:
                                int iM24359d2 = c18316d.m24359d(c18316d.m24366k());
                                int i16 = (i10 == true ? 1 : 0) & C16311C.ROLE_FLAG_EASY_TO_READ;
                                i10 = i10;
                                if (i16 != 8192) {
                                    i10 = i10;
                                    if (c18316d.m24357b() > 0) {
                                        this.f27606T = new ArrayList();
                                        i10 = (i10 == true ? 1 : 0) | C16311C.ROLE_FLAG_EASY_TO_READ;
                                    }
                                }
                                while (c18316d.m24357b() > 0) {
                                    this.f27606T.add(Integer.valueOf(c18316d.m24366k()));
                                }
                                c18316d.m24358c(iM24359d2);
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
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f27616j = Collections.unmodifiableList(this.f27616j);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f27619x = Collections.unmodifiableList(this.f27619x);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f27620y = Collections.unmodifiableList(this.f27620y);
                }
                if (((i10 == true ? 1 : 0) & C16311C.ROLE_FLAG_EASY_TO_READ) == 8192) {
                    this.f27606T = Collections.unmodifiableList(this.f27606T);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27609b = bVar.m24355c();
                }
                m24424h();
                throw th2;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f27616j = Collections.unmodifiableList(this.f27616j);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f27619x = Collections.unmodifiableList(this.f27619x);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f27620y = Collections.unmodifiableList(this.f27620y);
        }
        if (((i10 == true ? 1 : 0) & C16311C.ROLE_FLAG_EASY_TO_READ) == 8192) {
            this.f27606T = Collections.unmodifiableList(this.f27606T);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27609b = bVar.m24355c();
        }
        m24424h();
    }
}
