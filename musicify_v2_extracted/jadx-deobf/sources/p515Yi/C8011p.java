package p515Yi;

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
import p626ej.C18321i;
import p626ej.C18322j;
import p626ej.C18334v;
import p626ej.InterfaceC18328p;
import p626ej.InterfaceC18329q;

/* JADX INFO: renamed from: Yi.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8011p extends AbstractC18320h.d<C8011p> {

    /* JADX INFO: renamed from: V */
    public static final C8011p f27665V;

    /* JADX INFO: renamed from: W */
    public static final a f27666W = new a();

    /* JADX INFO: renamed from: H */
    public int f27667H;

    /* JADX INFO: renamed from: L */
    public C8011p f27668L;

    /* JADX INFO: renamed from: M */
    public int f27669M;

    /* JADX INFO: renamed from: Q */
    public int f27670Q;

    /* JADX INFO: renamed from: T */
    public byte f27671T;

    /* JADX INFO: renamed from: U */
    public int f27672U;

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27673b;

    /* JADX INFO: renamed from: c */
    public int f27674c;

    /* JADX INFO: renamed from: d */
    public List<b> f27675d;

    /* JADX INFO: renamed from: e */
    public boolean f27676e;

    /* JADX INFO: renamed from: f */
    public int f27677f;

    /* JADX INFO: renamed from: g */
    public C8011p f27678g;

    /* JADX INFO: renamed from: h */
    public int f27679h;

    /* JADX INFO: renamed from: j */
    public int f27680j;

    /* JADX INFO: renamed from: k */
    public int f27681k;

    /* JADX INFO: renamed from: l */
    public int f27682l;

    /* JADX INFO: renamed from: x */
    public int f27683x;

    /* JADX INFO: renamed from: y */
    public C8011p f27684y;

    /* JADX INFO: renamed from: Yi.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8011p> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8011p(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.p$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC18320h.c<C8011p, c> {

        /* JADX INFO: renamed from: H */
        public C8011p f27699H;

        /* JADX INFO: renamed from: L */
        public int f27700L;

        /* JADX INFO: renamed from: M */
        public C8011p f27701M;

        /* JADX INFO: renamed from: Q */
        public int f27702Q;

        /* JADX INFO: renamed from: T */
        public int f27703T;

        /* JADX INFO: renamed from: d */
        public int f27704d;

        /* JADX INFO: renamed from: e */
        public List<b> f27705e = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: f */
        public boolean f27706f;

        /* JADX INFO: renamed from: g */
        public int f27707g;

        /* JADX INFO: renamed from: h */
        public C8011p f27708h;

        /* JADX INFO: renamed from: j */
        public int f27709j;

        /* JADX INFO: renamed from: k */
        public int f27710k;

        /* JADX INFO: renamed from: l */
        public int f27711l;

        /* JADX INFO: renamed from: x */
        public int f27712x;

        /* JADX INFO: renamed from: y */
        public int f27713y;

        public c() {
            C8011p c8011p = C8011p.f27665V;
            this.f27708h = c8011p;
            this.f27699H = c8011p;
            this.f27701M = c8011p;
        }

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10525i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8011p c8011pM10523g = m10523g();
            if (c8011pM10523g.isInitialized()) {
                return c8011pM10523g;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            c cVar = new c();
            cVar.m10524h(m10523g());
            return cVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            c cVar = new c();
            cVar.m10524h(m10523g());
            return cVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10525i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10524h((C8011p) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C8011p m10523g() {
            C8011p c8011p = new C8011p(this);
            int i10 = this.f27704d;
            if ((i10 & 1) == 1) {
                this.f27705e = Collections.unmodifiableList(this.f27705e);
                this.f27704d &= -2;
            }
            c8011p.f27675d = this.f27705e;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            c8011p.f27676e = this.f27706f;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            c8011p.f27677f = this.f27707g;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            c8011p.f27678g = this.f27708h;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            c8011p.f27679h = this.f27709j;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            c8011p.f27680j = this.f27710k;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c8011p.f27681k = this.f27711l;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            c8011p.f27682l = this.f27712x;
            if ((i10 & 256) == 256) {
                i11 |= 128;
            }
            c8011p.f27683x = this.f27713y;
            if ((i10 & 512) == 512) {
                i11 |= 256;
            }
            c8011p.f27684y = this.f27699H;
            if ((i10 & 1024) == 1024) {
                i11 |= 512;
            }
            c8011p.f27667H = this.f27700L;
            if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                i11 |= 1024;
            }
            c8011p.f27668L = this.f27701M;
            if ((i10 & 4096) == 4096) {
                i11 |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            c8011p.f27669M = this.f27702Q;
            if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 8192) {
                i11 |= 4096;
            }
            c8011p.f27670Q = this.f27703T;
            c8011p.f27674c = i11;
            return c8011p;
        }

        /* JADX INFO: renamed from: h */
        public final c m10524h(C8011p c8011p) {
            C8011p c8011p2;
            C8011p c8011p3;
            C8011p c8011p4;
            C8011p c8011p5 = C8011p.f27665V;
            if (c8011p == c8011p5) {
                return this;
            }
            if (!c8011p.f27675d.isEmpty()) {
                if (this.f27705e.isEmpty()) {
                    this.f27705e = c8011p.f27675d;
                    this.f27704d &= -2;
                } else {
                    if ((this.f27704d & 1) != 1) {
                        this.f27705e = new ArrayList(this.f27705e);
                        this.f27704d |= 1;
                    }
                    this.f27705e.addAll(c8011p.f27675d);
                }
            }
            int i10 = c8011p.f27674c;
            if ((i10 & 1) == 1) {
                boolean z10 = c8011p.f27676e;
                this.f27704d |= 2;
                this.f27706f = z10;
            }
            if ((i10 & 2) == 2) {
                int i11 = c8011p.f27677f;
                this.f27704d |= 4;
                this.f27707g = i11;
            }
            if ((i10 & 4) == 4) {
                C8011p c8011p6 = c8011p.f27678g;
                if ((this.f27704d & 8) != 8 || (c8011p4 = this.f27708h) == c8011p5) {
                    this.f27708h = c8011p6;
                } else {
                    c cVarM10517l = C8011p.m10517l(c8011p4);
                    cVarM10517l.m10524h(c8011p6);
                    this.f27708h = cVarM10517l.m10523g();
                }
                this.f27704d |= 8;
            }
            int i12 = c8011p.f27674c;
            if ((i12 & 8) == 8) {
                int i13 = c8011p.f27679h;
                this.f27704d |= 16;
                this.f27709j = i13;
            }
            if ((i12 & 16) == 16) {
                int i14 = c8011p.f27680j;
                this.f27704d |= 32;
                this.f27710k = i14;
            }
            if ((i12 & 32) == 32) {
                int i15 = c8011p.f27681k;
                this.f27704d |= 64;
                this.f27711l = i15;
            }
            if ((i12 & 64) == 64) {
                int i16 = c8011p.f27682l;
                this.f27704d |= 128;
                this.f27712x = i16;
            }
            if ((i12 & 128) == 128) {
                int i17 = c8011p.f27683x;
                this.f27704d |= 256;
                this.f27713y = i17;
            }
            if ((i12 & 256) == 256) {
                C8011p c8011p7 = c8011p.f27684y;
                if ((this.f27704d & 512) != 512 || (c8011p3 = this.f27699H) == c8011p5) {
                    this.f27699H = c8011p7;
                } else {
                    c cVarM10517l2 = C8011p.m10517l(c8011p3);
                    cVarM10517l2.m10524h(c8011p7);
                    this.f27699H = cVarM10517l2.m10523g();
                }
                this.f27704d |= 512;
            }
            int i18 = c8011p.f27674c;
            if ((i18 & 512) == 512) {
                int i19 = c8011p.f27667H;
                this.f27704d |= 1024;
                this.f27700L = i19;
            }
            if ((i18 & 1024) == 1024) {
                C8011p c8011p8 = c8011p.f27668L;
                if ((this.f27704d & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 2048 || (c8011p2 = this.f27701M) == c8011p5) {
                    this.f27701M = c8011p8;
                } else {
                    c cVarM10517l3 = C8011p.m10517l(c8011p2);
                    cVarM10517l3.m10524h(c8011p8);
                    this.f27701M = cVarM10517l3.m10523g();
                }
                this.f27704d |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            int i20 = c8011p.f27674c;
            if ((i20 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                int i21 = c8011p.f27669M;
                this.f27704d |= 4096;
                this.f27702Q = i21;
            }
            if ((i20 & 4096) == 4096) {
                int i22 = c8011p.f27670Q;
                this.f27704d |= C16311C.ROLE_FLAG_EASY_TO_READ;
                this.f27703T = i22;
            }
            m24419f(c8011p);
            this.f58902a = this.f58902a.m24345e(c8011p.f27673b);
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: i */
        public final void m10525i(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8011p c8011p = null;
            try {
                try {
                    C8011p.f27666W.getClass();
                    m10524h(new C8011p(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8011p c8011p2 = (C8011p) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8011p = c8011p2;
                        if (c8011p != null) {
                            m10524h(c8011p);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8011p != null) {
                    m10524h(c8011p);
                }
                throw th;
            }
        }
    }

    static {
        C8011p c8011p = new C8011p(0);
        f27665V = c8011p;
        c8011p.m10518k();
    }

    public C8011p() {
        throw null;
    }

    public C8011p(c cVar) {
        super(cVar);
        this.f27671T = (byte) -1;
        this.f27672U = -1;
        this.f27673b = cVar.f58902a;
    }

    /* JADX INFO: renamed from: l */
    public static c m10517l(C8011p c8011p) {
        c cVar = new c();
        cVar.m10524h(c8011p);
        return cVar;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        if ((this.f27674c & 4096) == 4096) {
            c18317e.m24387m(1, this.f27670Q);
        }
        for (int i10 = 0; i10 < this.f27675d.size(); i10++) {
            c18317e.m24389o(2, this.f27675d.get(i10));
        }
        if ((this.f27674c & 1) == 1) {
            boolean z10 = this.f27676e;
            c18317e.m24398x(3, 0);
            c18317e.m24391q(z10 ? 1 : 0);
        }
        if ((this.f27674c & 2) == 2) {
            c18317e.m24387m(4, this.f27677f);
        }
        if ((this.f27674c & 4) == 4) {
            c18317e.m24389o(5, this.f27678g);
        }
        if ((this.f27674c & 16) == 16) {
            c18317e.m24387m(6, this.f27680j);
        }
        if ((this.f27674c & 32) == 32) {
            c18317e.m24387m(7, this.f27681k);
        }
        if ((this.f27674c & 8) == 8) {
            c18317e.m24387m(8, this.f27679h);
        }
        if ((this.f27674c & 64) == 64) {
            c18317e.m24387m(9, this.f27682l);
        }
        if ((this.f27674c & 256) == 256) {
            c18317e.m24389o(10, this.f27684y);
        }
        if ((this.f27674c & 512) == 512) {
            c18317e.m24387m(11, this.f27667H);
        }
        if ((this.f27674c & 128) == 128) {
            c18317e.m24387m(12, this.f27683x);
        }
        if ((this.f27674c & 1024) == 1024) {
            c18317e.m24389o(13, this.f27668L);
        }
        if ((this.f27674c & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
            c18317e.m24387m(14, this.f27669M);
        }
        aVar.m24427a(200, c18317e);
        c18317e.m24392r(this.f27673b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27665V;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27672U;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27674c & 4096) == 4096 ? C18317e.m24376b(1, this.f27670Q) : 0;
        for (int i11 = 0; i11 < this.f27675d.size(); i11++) {
            iM24376b += C18317e.m24378d(2, this.f27675d.get(i11));
        }
        if ((this.f27674c & 1) == 1) {
            iM24376b += C18317e.m24382h(3) + 1;
        }
        if ((this.f27674c & 2) == 2) {
            iM24376b += C18317e.m24376b(4, this.f27677f);
        }
        if ((this.f27674c & 4) == 4) {
            iM24376b += C18317e.m24378d(5, this.f27678g);
        }
        if ((this.f27674c & 16) == 16) {
            iM24376b += C18317e.m24376b(6, this.f27680j);
        }
        if ((this.f27674c & 32) == 32) {
            iM24376b += C18317e.m24376b(7, this.f27681k);
        }
        if ((this.f27674c & 8) == 8) {
            iM24376b += C18317e.m24376b(8, this.f27679h);
        }
        if ((this.f27674c & 64) == 64) {
            iM24376b += C18317e.m24376b(9, this.f27682l);
        }
        if ((this.f27674c & 256) == 256) {
            iM24376b += C18317e.m24378d(10, this.f27684y);
        }
        if ((this.f27674c & 512) == 512) {
            iM24376b += C18317e.m24376b(11, this.f27667H);
        }
        if ((this.f27674c & 128) == 128) {
            iM24376b += C18317e.m24376b(12, this.f27683x);
        }
        if ((this.f27674c & 1024) == 1024) {
            iM24376b += C18317e.m24378d(13, this.f27668L);
        }
        if ((this.f27674c & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
            iM24376b += C18317e.m24376b(14, this.f27669M);
        }
        int size = this.f27673b.size() + m24421e() + iM24376b;
        this.f27672U = size;
        return size;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27671T;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f27675d.size(); i10++) {
            if (!this.f27675d.get(i10).isInitialized()) {
                this.f27671T = (byte) 0;
                return false;
            }
        }
        if ((this.f27674c & 4) == 4 && !this.f27678g.isInitialized()) {
            this.f27671T = (byte) 0;
            return false;
        }
        if ((this.f27674c & 256) == 256 && !this.f27684y.isInitialized()) {
            this.f27671T = (byte) 0;
            return false;
        }
        if ((this.f27674c & 1024) == 1024 && !this.f27668L.isInitialized()) {
            this.f27671T = (byte) 0;
            return false;
        }
        if (m24420d()) {
            this.f27671T = (byte) 1;
            return true;
        }
        this.f27671T = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m10518k() {
        this.f27675d = Collections.EMPTY_LIST;
        this.f27676e = false;
        this.f27677f = 0;
        C8011p c8011p = f27665V;
        this.f27678g = c8011p;
        this.f27679h = 0;
        this.f27680j = 0;
        this.f27681k = 0;
        this.f27682l = 0;
        this.f27683x = 0;
        this.f27684y = c8011p;
        this.f27667H = 0;
        this.f27668L = c8011p;
        this.f27669M = 0;
        this.f27670Q = 0;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final c toBuilder() {
        return m10517l(this);
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new c();
    }

    /* JADX INFO: renamed from: Yi.p$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h implements InterfaceC18329q {

        /* JADX INFO: renamed from: h */
        public static final b f27685h;

        /* JADX INFO: renamed from: j */
        public static final a f27686j = new a();

        /* JADX INFO: renamed from: a */
        public final AbstractC18315c f27687a;

        /* JADX INFO: renamed from: b */
        public int f27688b;

        /* JADX INFO: renamed from: c */
        public c f27689c;

        /* JADX INFO: renamed from: d */
        public C8011p f27690d;

        /* JADX INFO: renamed from: e */
        public int f27691e;

        /* JADX INFO: renamed from: f */
        public byte f27692f;

        /* JADX INFO: renamed from: g */
        public int f27693g;

        /* JADX INFO: renamed from: Yi.p$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends AbstractC18314b<b> {
            @Override // p626ej.InterfaceC18330r
            /* JADX INFO: renamed from: a */
            public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
                return new b(c18316d, c18318f);
            }
        }

        /* JADX INFO: renamed from: Yi.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26077b extends AbstractC18320h.b<b, C26077b> implements InterfaceC18329q {

            /* JADX INFO: renamed from: b */
            public int f27694b;

            /* JADX INFO: renamed from: c */
            public c f27695c = c.INV;

            /* JADX INFO: renamed from: d */
            public C8011p f27696d = C8011p.f27665V;

            /* JADX INFO: renamed from: e */
            public int f27697e;

            @Override // p626ej.AbstractC18313a.a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m10522h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.InterfaceC18328p.a
            public final InterfaceC18328p build() {
                b bVarM10520f = m10520f();
                if (bVarM10520f.isInitialized()) {
                    return bVarM10520f;
                }
                throw new C18334v();
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: c */
            public final AbstractC18320h.b clone() {
                C26077b c26077b = new C26077b();
                c26077b.m10521g(m10520f());
                return c26077b;
            }

            @Override // p626ej.AbstractC18320h.b
            public final Object clone() throws CloneNotSupportedException {
                C26077b c26077b = new C26077b();
                c26077b.m10521g(m10520f());
                return c26077b;
            }

            @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
            /* JADX INFO: renamed from: d0 */
            public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m10522h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: e */
            public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
                m10521g((b) abstractC18320h);
                return this;
            }

            /* JADX INFO: renamed from: f */
            public final b m10520f() {
                b bVar = new b(this);
                int i10 = this.f27694b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f27689c = this.f27695c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f27690d = this.f27696d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                bVar.f27691e = this.f27697e;
                bVar.f27688b = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: g */
            public final void m10521g(b bVar) {
                C8011p c8011p;
                if (bVar == b.f27685h) {
                    return;
                }
                if ((bVar.f27688b & 1) == 1) {
                    c cVar = bVar.f27689c;
                    cVar.getClass();
                    this.f27694b = 1 | this.f27694b;
                    this.f27695c = cVar;
                }
                if ((bVar.f27688b & 2) == 2) {
                    C8011p c8011p2 = bVar.f27690d;
                    if ((this.f27694b & 2) != 2 || (c8011p = this.f27696d) == C8011p.f27665V) {
                        this.f27696d = c8011p2;
                    } else {
                        c cVarM10517l = C8011p.m10517l(c8011p);
                        cVarM10517l.m10524h(c8011p2);
                        this.f27696d = cVarM10517l.m10523g();
                    }
                    this.f27694b |= 2;
                }
                if ((bVar.f27688b & 4) == 4) {
                    int i10 = bVar.f27691e;
                    this.f27694b = 4 | this.f27694b;
                    this.f27697e = i10;
                }
                this.f58902a = this.f58902a.m24345e(bVar.f27687a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            /* JADX INFO: renamed from: h */
            public final void m10522h(C18316d c18316d, C18318f c18318f) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b.f27686j.getClass();
                        m10521g(new b(c18316d, c18318f));
                    } catch (C18322j e10) {
                        b bVar2 = (b) e10.f58917a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar = bVar2;
                            if (bVar != null) {
                                m10521g(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (bVar != null) {
                        m10521g(bVar);
                    }
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: Yi.p$b$c */
        /* JADX INFO: compiled from: MusicApp */
        public enum c implements C18321i.a {
            IN(0),
            OUT(1),
            INV(2),
            STAR(3);

            private static C18321i.b<c> internalValueMap = new a();
            private final int value;

            /* JADX INFO: renamed from: Yi.p$b$c$a */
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
            b bVar = new b();
            f27685h = bVar;
            bVar.f27689c = c.INV;
            bVar.f27690d = C8011p.f27665V;
            bVar.f27691e = 0;
        }

        public b(C26077b c26077b) {
            this.f27692f = (byte) -1;
            this.f27693g = -1;
            this.f27687a = c26077b.f58902a;
        }

        @Override // p626ej.InterfaceC18328p
        /* JADX INFO: renamed from: a */
        public final void mo10459a(C18317e c18317e) throws IOException {
            getSerializedSize();
            if ((this.f27688b & 1) == 1) {
                c18317e.m24386l(1, this.f27689c.getNumber());
            }
            if ((this.f27688b & 2) == 2) {
                c18317e.m24389o(2, this.f27690d);
            }
            if ((this.f27688b & 4) == 4) {
                c18317e.m24387m(3, this.f27691e);
            }
            c18317e.m24392r(this.f27687a);
        }

        @Override // p626ej.InterfaceC18328p
        public final int getSerializedSize() {
            int i10 = this.f27693g;
            if (i10 != -1) {
                return i10;
            }
            int iM24375a = (this.f27688b & 1) == 1 ? C18317e.m24375a(1, this.f27689c.getNumber()) : 0;
            if ((this.f27688b & 2) == 2) {
                iM24375a += C18317e.m24378d(2, this.f27690d);
            }
            if ((this.f27688b & 4) == 4) {
                iM24375a += C18317e.m24376b(3, this.f27691e);
            }
            int size = this.f27687a.size() + iM24375a;
            this.f27693g = size;
            return size;
        }

        @Override // p626ej.InterfaceC18329q
        public final boolean isInitialized() {
            byte b10 = this.f27692f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if ((this.f27688b & 2) != 2 || this.f27690d.isInitialized()) {
                this.f27692f = (byte) 1;
                return true;
            }
            this.f27692f = (byte) 0;
            return false;
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a newBuilderForType() {
            return new C26077b();
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a toBuilder() {
            C26077b c26077b = new C26077b();
            c26077b.m10521g(this);
            return c26077b;
        }

        public b() {
            this.f27692f = (byte) -1;
            this.f27693g = -1;
            this.f27687a = AbstractC18315c.f58871a;
        }

        public b(C18316d c18316d, C18318f c18318f) throws C18322j {
            this.f27692f = (byte) -1;
            this.f27693g = -1;
            this.f27689c = c.INV;
            this.f27690d = C8011p.f27665V;
            boolean z10 = false;
            this.f27691e = 0;
            AbstractC18315c.b bVar = new AbstractC18315c.b();
            C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        try {
                            int iM24369n = c18316d.m24369n();
                            if (iM24369n != 0) {
                                c cVarM10517l = null;
                                c cVar = null;
                                if (iM24369n == 8) {
                                    int iM24366k = c18316d.m24366k();
                                    if (iM24366k == 0) {
                                        cVar = c.IN;
                                    } else if (iM24366k == 1) {
                                        cVar = c.OUT;
                                    } else if (iM24366k == 2) {
                                        cVar = c.INV;
                                    } else if (iM24366k == 3) {
                                        cVar = c.STAR;
                                    }
                                    if (cVar == null) {
                                        c18317eM24383j.m24396v(iM24369n);
                                        c18317eM24383j.m24396v(iM24366k);
                                    } else {
                                        this.f27688b |= 1;
                                        this.f27689c = cVar;
                                    }
                                } else if (iM24369n == 18) {
                                    if ((this.f27688b & 2) == 2) {
                                        C8011p c8011p = this.f27690d;
                                        c8011p.getClass();
                                        cVarM10517l = C8011p.m10517l(c8011p);
                                    }
                                    C8011p c8011p2 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                                    this.f27690d = c8011p2;
                                    if (cVarM10517l != null) {
                                        cVarM10517l.m10524h(c8011p2);
                                        this.f27690d = cVarM10517l.m10523g();
                                    }
                                    this.f27688b |= 2;
                                } else if (iM24369n != 24) {
                                    if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                    }
                                } else {
                                    this.f27688b |= 4;
                                    this.f27691e = c18316d.m24366k();
                                }
                            }
                            z10 = true;
                        } catch (C18322j e10) {
                            e10.f58917a = this;
                            throw e10;
                        }
                    } catch (IOException e11) {
                        C18322j c18322j = new C18322j(e11.getMessage());
                        c18322j.f58917a = this;
                        throw c18322j;
                    }
                } catch (Throwable th2) {
                    try {
                        c18317eM24383j.m24384i();
                    } catch (IOException unused) {
                    } finally {
                        this.f27687a = bVar.m24355c();
                    }
                    throw th2;
                }
            }
            try {
                c18317eM24383j.m24384i();
            } catch (IOException unused2) {
            } finally {
                this.f27687a = bVar.m24355c();
            }
        }
    }

    public C8011p(int i10) {
        this.f27671T = (byte) -1;
        this.f27672U = -1;
        this.f27673b = AbstractC18315c.f58871a;
    }

    public C8011p(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27671T = (byte) -1;
        this.f27672U = -1;
        m10518k();
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    a aVar = f27666W;
                    c cVarM10517l = null;
                    switch (iM24369n) {
                        case 0:
                            break;
                        case 8:
                            this.f27674c |= 4096;
                            this.f27670Q = c18316d.m24366k();
                            continue;
                        case 18:
                            if (!z11) {
                                this.f27675d = new ArrayList();
                                z11 = true;
                            }
                            this.f27675d.add((b) c18316d.m24362g(b.f27686j, c18318f));
                            continue;
                        case 24:
                            this.f27674c |= 1;
                            this.f27676e = c18316d.m24367l() != 0;
                            continue;
                        case 32:
                            this.f27674c |= 2;
                            this.f27677f = c18316d.m24366k();
                            continue;
                        case 42:
                            if ((this.f27674c & 4) == 4) {
                                C8011p c8011p = this.f27678g;
                                c8011p.getClass();
                                cVarM10517l = m10517l(c8011p);
                            }
                            C8011p c8011p2 = (C8011p) c18316d.m24362g(aVar, c18318f);
                            this.f27678g = c8011p2;
                            if (cVarM10517l != null) {
                                cVarM10517l.m10524h(c8011p2);
                                this.f27678g = cVarM10517l.m10523g();
                            }
                            this.f27674c |= 4;
                            continue;
                        case 48:
                            this.f27674c |= 16;
                            this.f27680j = c18316d.m24366k();
                            continue;
                        case 56:
                            this.f27674c |= 32;
                            this.f27681k = c18316d.m24366k();
                            continue;
                        case 64:
                            this.f27674c |= 8;
                            this.f27679h = c18316d.m24366k();
                            continue;
                        case 72:
                            this.f27674c |= 64;
                            this.f27682l = c18316d.m24366k();
                            continue;
                        case 82:
                            if ((this.f27674c & 256) == 256) {
                                C8011p c8011p3 = this.f27684y;
                                c8011p3.getClass();
                                cVarM10517l = m10517l(c8011p3);
                            }
                            C8011p c8011p4 = (C8011p) c18316d.m24362g(aVar, c18318f);
                            this.f27684y = c8011p4;
                            if (cVarM10517l != null) {
                                cVarM10517l.m10524h(c8011p4);
                                this.f27684y = cVarM10517l.m10523g();
                            }
                            this.f27674c |= 256;
                            continue;
                        case 88:
                            this.f27674c |= 512;
                            this.f27667H = c18316d.m24366k();
                            continue;
                        case 96:
                            this.f27674c |= 128;
                            this.f27683x = c18316d.m24366k();
                            continue;
                        case 106:
                            if ((this.f27674c & 1024) == 1024) {
                                C8011p c8011p5 = this.f27668L;
                                c8011p5.getClass();
                                cVarM10517l = m10517l(c8011p5);
                            }
                            C8011p c8011p6 = (C8011p) c18316d.m24362g(aVar, c18318f);
                            this.f27668L = c8011p6;
                            if (cVarM10517l != null) {
                                cVarM10517l.m10524h(c8011p6);
                                this.f27668L = cVarM10517l.m10523g();
                            }
                            this.f27674c |= 1024;
                            continue;
                        case 112:
                            this.f27674c |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                            this.f27669M = c18316d.m24366k();
                            continue;
                        default:
                            if (!m24425i(c18316d, c18317eM24383j, c18318f, iM24369n)) {
                                break;
                            }
                            break;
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
                if (z11) {
                    this.f27675d = Collections.unmodifiableList(this.f27675d);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27673b = bVar.m24355c();
                }
                m24424h();
                throw th2;
            }
        }
        if (z11) {
            this.f27675d = Collections.unmodifiableList(this.f27675d);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27673b = bVar.m24355c();
        }
        m24424h();
    }
}
