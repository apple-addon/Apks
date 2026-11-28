package bj;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p515Yi.C7996a;
import p515Yi.C7997b;
import p515Yi.C7998c;
import p515Yi.C8003h;
import p515Yi.C8006k;
import p515Yi.C8008m;
import p515Yi.C8011p;
import p515Yi.C8013r;
import p626ej.AbstractC18313a;
import p626ej.AbstractC18314b;
import p626ej.AbstractC18315c;
import p626ej.AbstractC18320h;
import p626ej.C18316d;
import p626ej.C18317e;
import p626ej.C18318f;
import p626ej.C18321i;
import p626ej.C18322j;
import p626ej.C18327o;
import p626ej.C18334v;
import p626ej.EnumC18336x;
import p626ej.InterfaceC18328p;
import p626ej.InterfaceC18329q;

/* JADX INFO: renamed from: bj.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10088a {

    /* JADX INFO: renamed from: a */
    public static final AbstractC18320h.f<C7998c, b> f36822a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC18320h.f<C8003h, b> f36823b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC18320h.f<C8003h, Integer> f36824c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC18320h.f<C8008m, c> f36825d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC18320h.f<C8008m, Integer> f36826e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC18320h.f<C8011p, List<C7996a>> f36827f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC18320h.f<C8011p, Boolean> f36828g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC18320h.f<C8013r, List<C7996a>> f36829h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC18320h.f<C7997b, Integer> f36830i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC18320h.f<C7997b, List<C8008m>> f36831j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC18320h.f<C7997b, Integer> f36832k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC18320h.f<C7997b, Integer> f36833l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC18320h.f<C8006k, Integer> f36834m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC18320h.f<C8006k, List<C8008m>> f36835n;

    static {
        C7998c c7998c = C7998c.f27466j;
        b bVar = b.f36847g;
        EnumC18336x enumC18336x = EnumC18336x.MESSAGE;
        f36822a = AbstractC18320h.m24418c(c7998c, bVar, bVar, 100, enumC18336x, b.class);
        C8003h c8003h = C8003h.f27532W;
        f36823b = AbstractC18320h.m24418c(c8003h, bVar, bVar, 100, enumC18336x, b.class);
        EnumC18336x enumC18336x2 = EnumC18336x.INT32;
        f36824c = AbstractC18320h.m24418c(c8003h, 0, null, 101, enumC18336x2, Integer.class);
        C8008m c8008m = C8008m.f27600W;
        c cVar = c.f36858k;
        f36825d = AbstractC18320h.m24418c(c8008m, cVar, cVar, 100, enumC18336x, c.class);
        f36826e = AbstractC18320h.m24418c(c8008m, 0, null, 101, enumC18336x2, Integer.class);
        C8011p c8011p = C8011p.f27665V;
        C7996a c7996a = C7996a.f27354g;
        f36827f = AbstractC18320h.m24417b(c8011p, c7996a, 100, enumC18336x, C7996a.class);
        f36828g = AbstractC18320h.m24418c(c8011p, Boolean.FALSE, null, 101, EnumC18336x.BOOL, Boolean.class);
        f36829h = AbstractC18320h.m24417b(C8013r.f27740y, c7996a, 100, enumC18336x, C7996a.class);
        C7997b c7997b = C7997b.f27405l0;
        f36830i = AbstractC18320h.m24418c(c7997b, 0, null, 101, enumC18336x2, Integer.class);
        f36831j = AbstractC18320h.m24417b(c7997b, c8008m, 102, enumC18336x, C8008m.class);
        f36832k = AbstractC18320h.m24418c(c7997b, 0, null, 103, enumC18336x2, Integer.class);
        f36833l = AbstractC18320h.m24418c(c7997b, 0, null, 104, enumC18336x2, Integer.class);
        C8006k c8006k = C8006k.f27568l;
        f36834m = AbstractC18320h.m24418c(c8006k, 0, null, 101, enumC18336x2, Integer.class);
        f36835n = AbstractC18320h.m24417b(c8006k, c8008m, 102, enumC18336x, C8008m.class);
    }

    /* JADX INFO: renamed from: bj.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC18320h implements InterfaceC18329q {

        /* JADX INFO: renamed from: g */
        public static final a f36836g;

        /* JADX INFO: renamed from: h */
        public static final C26132a f36837h = new C26132a();

        /* JADX INFO: renamed from: a */
        public final AbstractC18315c f36838a;

        /* JADX INFO: renamed from: b */
        public int f36839b;

        /* JADX INFO: renamed from: c */
        public int f36840c;

        /* JADX INFO: renamed from: d */
        public int f36841d;

        /* JADX INFO: renamed from: e */
        public byte f36842e;

        /* JADX INFO: renamed from: f */
        public int f36843f;

        /* JADX INFO: renamed from: bj.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26132a extends AbstractC18314b<a> {
            @Override // p626ej.InterfaceC18330r
            /* JADX INFO: renamed from: a */
            public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
                return new a(c18316d);
            }
        }

        /* JADX INFO: renamed from: bj.a$a$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC18320h.b<a, b> implements InterfaceC18329q {

            /* JADX INFO: renamed from: b */
            public int f36844b;

            /* JADX INFO: renamed from: c */
            public int f36845c;

            /* JADX INFO: renamed from: d */
            public int f36846d;

            @Override // p626ej.AbstractC18313a.a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m14473h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.InterfaceC18328p.a
            public final InterfaceC18328p build() {
                a aVarM14471f = m14471f();
                if (aVarM14471f.isInitialized()) {
                    return aVarM14471f;
                }
                throw new C18334v();
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: c */
            public final AbstractC18320h.b clone() {
                b bVar = new b();
                bVar.m14472g(m14471f());
                return bVar;
            }

            @Override // p626ej.AbstractC18320h.b
            public final Object clone() throws CloneNotSupportedException {
                b bVar = new b();
                bVar.m14472g(m14471f());
                return bVar;
            }

            @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
            /* JADX INFO: renamed from: d0 */
            public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m14473h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: e */
            public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
                m14472g((a) abstractC18320h);
                return this;
            }

            /* JADX INFO: renamed from: f */
            public final a m14471f() {
                a aVar = new a(this);
                int i10 = this.f36844b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                aVar.f36840c = this.f36845c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                aVar.f36841d = this.f36846d;
                aVar.f36839b = i11;
                return aVar;
            }

            /* JADX INFO: renamed from: g */
            public final void m14472g(a aVar) {
                if (aVar == a.f36836g) {
                    return;
                }
                int i10 = aVar.f36839b;
                if ((i10 & 1) == 1) {
                    int i11 = aVar.f36840c;
                    this.f36844b = 1 | this.f36844b;
                    this.f36845c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = aVar.f36841d;
                    this.f36844b = 2 | this.f36844b;
                    this.f36846d = i12;
                }
                this.f58902a = this.f58902a.m24345e(aVar.f36838a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            /* JADX INFO: renamed from: h */
            public final void m14473h(C18316d c18316d, C18318f c18318f) throws Throwable {
                a aVar = null;
                try {
                    try {
                        a.f36837h.getClass();
                        m14472g(new a(c18316d));
                    } catch (C18322j e10) {
                        a aVar2 = (a) e10.f58917a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            aVar = aVar2;
                            if (aVar != null) {
                                m14472g(aVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (aVar != null) {
                        m14472g(aVar);
                    }
                    throw th;
                }
            }
        }

        static {
            a aVar = new a();
            f36836g = aVar;
            aVar.f36840c = 0;
            aVar.f36841d = 0;
        }

        public a(b bVar) {
            this.f36842e = (byte) -1;
            this.f36843f = -1;
            this.f36838a = bVar.f58902a;
        }

        @Override // p626ej.InterfaceC18328p
        /* JADX INFO: renamed from: a */
        public final void mo10459a(C18317e c18317e) throws IOException {
            getSerializedSize();
            if ((this.f36839b & 1) == 1) {
                c18317e.m24387m(1, this.f36840c);
            }
            if ((this.f36839b & 2) == 2) {
                c18317e.m24387m(2, this.f36841d);
            }
            c18317e.m24392r(this.f36838a);
        }

        @Override // p626ej.InterfaceC18328p
        public final int getSerializedSize() {
            int i10 = this.f36843f;
            if (i10 != -1) {
                return i10;
            }
            int iM24376b = (this.f36839b & 1) == 1 ? C18317e.m24376b(1, this.f36840c) : 0;
            if ((this.f36839b & 2) == 2) {
                iM24376b += C18317e.m24376b(2, this.f36841d);
            }
            int size = this.f36838a.size() + iM24376b;
            this.f36843f = size;
            return size;
        }

        @Override // p626ej.InterfaceC18329q
        public final boolean isInitialized() {
            byte b10 = this.f36842e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f36842e = (byte) 1;
            return true;
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a newBuilderForType() {
            return new b();
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a toBuilder() {
            b bVar = new b();
            bVar.m14472g(this);
            return bVar;
        }

        public a() {
            this.f36842e = (byte) -1;
            this.f36843f = -1;
            this.f36838a = AbstractC18315c.f58871a;
        }

        public a(C18316d c18316d) throws C18322j {
            this.f36842e = (byte) -1;
            this.f36843f = -1;
            boolean z10 = false;
            this.f36840c = 0;
            this.f36841d = 0;
            AbstractC18315c.b bVar = new AbstractC18315c.b();
            C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            if (iM24369n == 8) {
                                this.f36839b |= 1;
                                this.f36840c = c18316d.m24366k();
                            } else if (iM24369n != 16) {
                                if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                }
                            } else {
                                this.f36839b |= 2;
                                this.f36841d = c18316d.m24366k();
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
                    try {
                        c18317eM24383j.m24384i();
                    } catch (IOException unused) {
                    } finally {
                        this.f36838a = bVar.m24355c();
                    }
                    throw th2;
                }
            }
            try {
                c18317eM24383j.m24384i();
            } catch (IOException unused2) {
            } finally {
                this.f36838a = bVar.m24355c();
            }
        }
    }

    /* JADX INFO: renamed from: bj.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h implements InterfaceC18329q {

        /* JADX INFO: renamed from: g */
        public static final b f36847g;

        /* JADX INFO: renamed from: h */
        public static final a f36848h = new a();

        /* JADX INFO: renamed from: a */
        public final AbstractC18315c f36849a;

        /* JADX INFO: renamed from: b */
        public int f36850b;

        /* JADX INFO: renamed from: c */
        public int f36851c;

        /* JADX INFO: renamed from: d */
        public int f36852d;

        /* JADX INFO: renamed from: e */
        public byte f36853e;

        /* JADX INFO: renamed from: f */
        public int f36854f;

        /* JADX INFO: renamed from: bj.a$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends AbstractC18314b<b> {
            @Override // p626ej.InterfaceC18330r
            /* JADX INFO: renamed from: a */
            public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
                return new b(c18316d);
            }
        }

        /* JADX INFO: renamed from: bj.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26133b extends AbstractC18320h.b<b, C26133b> implements InterfaceC18329q {

            /* JADX INFO: renamed from: b */
            public int f36855b;

            /* JADX INFO: renamed from: c */
            public int f36856c;

            /* JADX INFO: renamed from: d */
            public int f36857d;

            @Override // p626ej.AbstractC18313a.a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m14477h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.InterfaceC18328p.a
            public final InterfaceC18328p build() {
                b bVarM14475f = m14475f();
                if (bVarM14475f.isInitialized()) {
                    return bVarM14475f;
                }
                throw new C18334v();
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: c */
            public final AbstractC18320h.b clone() {
                C26133b c26133b = new C26133b();
                c26133b.m14476g(m14475f());
                return c26133b;
            }

            @Override // p626ej.AbstractC18320h.b
            public final Object clone() throws CloneNotSupportedException {
                C26133b c26133b = new C26133b();
                c26133b.m14476g(m14475f());
                return c26133b;
            }

            @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
            /* JADX INFO: renamed from: d0 */
            public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m14477h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: e */
            public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
                m14476g((b) abstractC18320h);
                return this;
            }

            /* JADX INFO: renamed from: f */
            public final b m14475f() {
                b bVar = new b(this);
                int i10 = this.f36855b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f36851c = this.f36856c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f36852d = this.f36857d;
                bVar.f36850b = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: g */
            public final void m14476g(b bVar) {
                if (bVar == b.f36847g) {
                    return;
                }
                int i10 = bVar.f36850b;
                if ((i10 & 1) == 1) {
                    int i11 = bVar.f36851c;
                    this.f36855b = 1 | this.f36855b;
                    this.f36856c = i11;
                }
                if ((i10 & 2) == 2) {
                    int i12 = bVar.f36852d;
                    this.f36855b = 2 | this.f36855b;
                    this.f36857d = i12;
                }
                this.f58902a = this.f58902a.m24345e(bVar.f36849a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            /* JADX INFO: renamed from: h */
            public final void m14477h(C18316d c18316d, C18318f c18318f) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b.f36848h.getClass();
                        m14476g(new b(c18316d));
                    } catch (C18322j e10) {
                        b bVar2 = (b) e10.f58917a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar = bVar2;
                            if (bVar != null) {
                                m14476g(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (bVar != null) {
                        m14476g(bVar);
                    }
                    throw th;
                }
            }
        }

        static {
            b bVar = new b();
            f36847g = bVar;
            bVar.f36851c = 0;
            bVar.f36852d = 0;
        }

        public b(C26133b c26133b) {
            this.f36853e = (byte) -1;
            this.f36854f = -1;
            this.f36849a = c26133b.f58902a;
        }

        /* JADX INFO: renamed from: d */
        public static C26133b m14474d(b bVar) {
            C26133b c26133b = new C26133b();
            c26133b.m14476g(bVar);
            return c26133b;
        }

        @Override // p626ej.InterfaceC18328p
        /* JADX INFO: renamed from: a */
        public final void mo10459a(C18317e c18317e) throws IOException {
            getSerializedSize();
            if ((this.f36850b & 1) == 1) {
                c18317e.m24387m(1, this.f36851c);
            }
            if ((this.f36850b & 2) == 2) {
                c18317e.m24387m(2, this.f36852d);
            }
            c18317e.m24392r(this.f36849a);
        }

        @Override // p626ej.InterfaceC18328p
        public final int getSerializedSize() {
            int i10 = this.f36854f;
            if (i10 != -1) {
                return i10;
            }
            int iM24376b = (this.f36850b & 1) == 1 ? C18317e.m24376b(1, this.f36851c) : 0;
            if ((this.f36850b & 2) == 2) {
                iM24376b += C18317e.m24376b(2, this.f36852d);
            }
            int size = this.f36849a.size() + iM24376b;
            this.f36854f = size;
            return size;
        }

        @Override // p626ej.InterfaceC18329q
        public final boolean isInitialized() {
            byte b10 = this.f36853e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f36853e = (byte) 1;
            return true;
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a newBuilderForType() {
            return new C26133b();
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a toBuilder() {
            return m14474d(this);
        }

        public b() {
            this.f36853e = (byte) -1;
            this.f36854f = -1;
            this.f36849a = AbstractC18315c.f58871a;
        }

        public b(C18316d c18316d) throws C18322j {
            this.f36853e = (byte) -1;
            this.f36854f = -1;
            boolean z10 = false;
            this.f36851c = 0;
            this.f36852d = 0;
            AbstractC18315c.b bVar = new AbstractC18315c.b();
            C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
            while (!z10) {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            if (iM24369n == 8) {
                                this.f36850b |= 1;
                                this.f36851c = c18316d.m24366k();
                            } else if (iM24369n != 16) {
                                if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                }
                            } else {
                                this.f36850b |= 2;
                                this.f36852d = c18316d.m24366k();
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
                    try {
                        c18317eM24383j.m24384i();
                    } catch (IOException unused) {
                    } finally {
                        this.f36849a = bVar.m24355c();
                    }
                    throw th2;
                }
            }
            try {
                c18317eM24383j.m24384i();
            } catch (IOException unused2) {
            } finally {
                this.f36849a = bVar.m24355c();
            }
        }
    }

    /* JADX INFO: renamed from: bj.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC18320h implements InterfaceC18329q {

        /* JADX INFO: renamed from: k */
        public static final c f36858k;

        /* JADX INFO: renamed from: l */
        public static final a f36859l = new a();

        /* JADX INFO: renamed from: a */
        public final AbstractC18315c f36860a;

        /* JADX INFO: renamed from: b */
        public int f36861b;

        /* JADX INFO: renamed from: c */
        public a f36862c;

        /* JADX INFO: renamed from: d */
        public b f36863d;

        /* JADX INFO: renamed from: e */
        public b f36864e;

        /* JADX INFO: renamed from: f */
        public b f36865f;

        /* JADX INFO: renamed from: g */
        public b f36866g;

        /* JADX INFO: renamed from: h */
        public byte f36867h;

        /* JADX INFO: renamed from: j */
        public int f36868j;

        /* JADX INFO: renamed from: bj.a$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends AbstractC18314b<c> {
            @Override // p626ej.InterfaceC18330r
            /* JADX INFO: renamed from: a */
            public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
                return new c(c18316d, c18318f);
            }
        }

        /* JADX INFO: renamed from: bj.a$c$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC18320h.b<c, b> implements InterfaceC18329q {

            /* JADX INFO: renamed from: b */
            public int f36869b;

            /* JADX INFO: renamed from: c */
            public a f36870c = a.f36836g;

            /* JADX INFO: renamed from: d */
            public b f36871d;

            /* JADX INFO: renamed from: e */
            public b f36872e;

            /* JADX INFO: renamed from: f */
            public b f36873f;

            /* JADX INFO: renamed from: g */
            public b f36874g;

            public b() {
                b bVar = b.f36847g;
                this.f36871d = bVar;
                this.f36872e = bVar;
                this.f36873f = bVar;
                this.f36874g = bVar;
            }

            @Override // p626ej.AbstractC18313a.a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m14480h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.InterfaceC18328p.a
            public final InterfaceC18328p build() {
                c cVarM14478f = m14478f();
                if (cVarM14478f.isInitialized()) {
                    return cVarM14478f;
                }
                throw new C18334v();
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: c */
            public final AbstractC18320h.b clone() {
                b bVar = new b();
                bVar.m14479g(m14478f());
                return bVar;
            }

            @Override // p626ej.AbstractC18320h.b
            public final Object clone() throws CloneNotSupportedException {
                b bVar = new b();
                bVar.m14479g(m14478f());
                return bVar;
            }

            @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
            /* JADX INFO: renamed from: d0 */
            public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m14480h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: e */
            public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
                m14479g((c) abstractC18320h);
                return this;
            }

            /* JADX INFO: renamed from: f */
            public final c m14478f() {
                c cVar = new c(this);
                int i10 = this.f36869b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f36862c = this.f36870c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f36863d = this.f36871d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.f36864e = this.f36872e;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                cVar.f36865f = this.f36873f;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                cVar.f36866g = this.f36874g;
                cVar.f36861b = i11;
                return cVar;
            }

            /* JADX INFO: renamed from: g */
            public final void m14479g(c cVar) {
                b bVar;
                b bVar2;
                b bVar3;
                b bVar4;
                a aVar;
                if (cVar == c.f36858k) {
                    return;
                }
                if ((cVar.f36861b & 1) == 1) {
                    a aVar2 = cVar.f36862c;
                    if ((this.f36869b & 1) != 1 || (aVar = this.f36870c) == a.f36836g) {
                        this.f36870c = aVar2;
                    } else {
                        a.b bVar5 = new a.b();
                        bVar5.m14472g(aVar);
                        bVar5.m14472g(aVar2);
                        this.f36870c = bVar5.m14471f();
                    }
                    this.f36869b |= 1;
                }
                if ((cVar.f36861b & 2) == 2) {
                    b bVar6 = cVar.f36863d;
                    if ((this.f36869b & 2) != 2 || (bVar4 = this.f36871d) == b.f36847g) {
                        this.f36871d = bVar6;
                    } else {
                        b.C26133b c26133bM14474d = b.m14474d(bVar4);
                        c26133bM14474d.m14476g(bVar6);
                        this.f36871d = c26133bM14474d.m14475f();
                    }
                    this.f36869b |= 2;
                }
                if ((cVar.f36861b & 4) == 4) {
                    b bVar7 = cVar.f36864e;
                    if ((this.f36869b & 4) != 4 || (bVar3 = this.f36872e) == b.f36847g) {
                        this.f36872e = bVar7;
                    } else {
                        b.C26133b c26133bM14474d2 = b.m14474d(bVar3);
                        c26133bM14474d2.m14476g(bVar7);
                        this.f36872e = c26133bM14474d2.m14475f();
                    }
                    this.f36869b |= 4;
                }
                if ((cVar.f36861b & 8) == 8) {
                    b bVar8 = cVar.f36865f;
                    if ((this.f36869b & 8) != 8 || (bVar2 = this.f36873f) == b.f36847g) {
                        this.f36873f = bVar8;
                    } else {
                        b.C26133b c26133bM14474d3 = b.m14474d(bVar2);
                        c26133bM14474d3.m14476g(bVar8);
                        this.f36873f = c26133bM14474d3.m14475f();
                    }
                    this.f36869b |= 8;
                }
                if ((cVar.f36861b & 16) == 16) {
                    b bVar9 = cVar.f36866g;
                    if ((this.f36869b & 16) != 16 || (bVar = this.f36874g) == b.f36847g) {
                        this.f36874g = bVar9;
                    } else {
                        b.C26133b c26133bM14474d4 = b.m14474d(bVar);
                        c26133bM14474d4.m14476g(bVar9);
                        this.f36874g = c26133bM14474d4.m14475f();
                    }
                    this.f36869b |= 16;
                }
                this.f58902a = this.f58902a.m24345e(cVar.f36860a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            /* JADX INFO: renamed from: h */
            public final void m14480h(C18316d c18316d, C18318f c18318f) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c.f36859l.getClass();
                        m14479g(new c(c18316d, c18318f));
                    } catch (C18322j e10) {
                        c cVar2 = (c) e10.f58917a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            cVar = cVar2;
                            if (cVar != null) {
                                m14479g(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (cVar != null) {
                        m14479g(cVar);
                    }
                    throw th;
                }
            }
        }

        static {
            c cVar = new c();
            f36858k = cVar;
            cVar.f36862c = a.f36836g;
            b bVar = b.f36847g;
            cVar.f36863d = bVar;
            cVar.f36864e = bVar;
            cVar.f36865f = bVar;
            cVar.f36866g = bVar;
        }

        public c(b bVar) {
            this.f36867h = (byte) -1;
            this.f36868j = -1;
            this.f36860a = bVar.f58902a;
        }

        @Override // p626ej.InterfaceC18328p
        /* JADX INFO: renamed from: a */
        public final void mo10459a(C18317e c18317e) throws IOException {
            getSerializedSize();
            if ((this.f36861b & 1) == 1) {
                c18317e.m24389o(1, this.f36862c);
            }
            if ((this.f36861b & 2) == 2) {
                c18317e.m24389o(2, this.f36863d);
            }
            if ((this.f36861b & 4) == 4) {
                c18317e.m24389o(3, this.f36864e);
            }
            if ((this.f36861b & 8) == 8) {
                c18317e.m24389o(4, this.f36865f);
            }
            if ((this.f36861b & 16) == 16) {
                c18317e.m24389o(5, this.f36866g);
            }
            c18317e.m24392r(this.f36860a);
        }

        @Override // p626ej.InterfaceC18328p
        public final int getSerializedSize() {
            int i10 = this.f36868j;
            if (i10 != -1) {
                return i10;
            }
            int iM24378d = (this.f36861b & 1) == 1 ? C18317e.m24378d(1, this.f36862c) : 0;
            if ((this.f36861b & 2) == 2) {
                iM24378d += C18317e.m24378d(2, this.f36863d);
            }
            if ((this.f36861b & 4) == 4) {
                iM24378d += C18317e.m24378d(3, this.f36864e);
            }
            if ((this.f36861b & 8) == 8) {
                iM24378d += C18317e.m24378d(4, this.f36865f);
            }
            if ((this.f36861b & 16) == 16) {
                iM24378d += C18317e.m24378d(5, this.f36866g);
            }
            int size = this.f36860a.size() + iM24378d;
            this.f36868j = size;
            return size;
        }

        @Override // p626ej.InterfaceC18329q
        public final boolean isInitialized() {
            byte b10 = this.f36867h;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f36867h = (byte) 1;
            return true;
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a newBuilderForType() {
            return new b();
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a toBuilder() {
            b bVar = new b();
            bVar.m14479g(this);
            return bVar;
        }

        public c() {
            this.f36867h = (byte) -1;
            this.f36868j = -1;
            this.f36860a = AbstractC18315c.f58871a;
        }

        public c(C18316d c18316d, C18318f c18318f) throws C18322j {
            this.f36867h = (byte) -1;
            this.f36868j = -1;
            this.f36862c = a.f36836g;
            b bVar = b.f36847g;
            this.f36863d = bVar;
            this.f36864e = bVar;
            this.f36865f = bVar;
            this.f36866g = bVar;
            AbstractC18315c.b bVar2 = new AbstractC18315c.b();
            C18317e c18317eM24383j = C18317e.m24383j(bVar2, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            b.C26133b c26133bM14474d = null;
                            a.b bVar3 = null;
                            b.C26133b c26133bM14474d2 = null;
                            b.C26133b c26133bM14474d3 = null;
                            b.C26133b c26133bM14474d4 = null;
                            if (iM24369n == 10) {
                                if ((this.f36861b & 1) == 1) {
                                    a aVar = this.f36862c;
                                    aVar.getClass();
                                    bVar3 = new a.b();
                                    bVar3.m14472g(aVar);
                                }
                                a aVar2 = (a) c18316d.m24362g(a.f36837h, c18318f);
                                this.f36862c = aVar2;
                                if (bVar3 != null) {
                                    bVar3.m14472g(aVar2);
                                    this.f36862c = bVar3.m14471f();
                                }
                                this.f36861b |= 1;
                            } else if (iM24369n == 18) {
                                if ((this.f36861b & 2) == 2) {
                                    b bVar4 = this.f36863d;
                                    bVar4.getClass();
                                    c26133bM14474d2 = b.m14474d(bVar4);
                                }
                                b bVar5 = (b) c18316d.m24362g(b.f36848h, c18318f);
                                this.f36863d = bVar5;
                                if (c26133bM14474d2 != null) {
                                    c26133bM14474d2.m14476g(bVar5);
                                    this.f36863d = c26133bM14474d2.m14475f();
                                }
                                this.f36861b |= 2;
                            } else if (iM24369n == 26) {
                                if ((this.f36861b & 4) == 4) {
                                    b bVar6 = this.f36864e;
                                    bVar6.getClass();
                                    c26133bM14474d3 = b.m14474d(bVar6);
                                }
                                b bVar7 = (b) c18316d.m24362g(b.f36848h, c18318f);
                                this.f36864e = bVar7;
                                if (c26133bM14474d3 != null) {
                                    c26133bM14474d3.m14476g(bVar7);
                                    this.f36864e = c26133bM14474d3.m14475f();
                                }
                                this.f36861b |= 4;
                            } else if (iM24369n == 34) {
                                if ((this.f36861b & 8) == 8) {
                                    b bVar8 = this.f36865f;
                                    bVar8.getClass();
                                    c26133bM14474d4 = b.m14474d(bVar8);
                                }
                                b bVar9 = (b) c18316d.m24362g(b.f36848h, c18318f);
                                this.f36865f = bVar9;
                                if (c26133bM14474d4 != null) {
                                    c26133bM14474d4.m14476g(bVar9);
                                    this.f36865f = c26133bM14474d4.m14475f();
                                }
                                this.f36861b |= 8;
                            } else if (iM24369n != 42) {
                                if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                }
                            } else {
                                if ((this.f36861b & 16) == 16) {
                                    b bVar10 = this.f36866g;
                                    bVar10.getClass();
                                    c26133bM14474d = b.m14474d(bVar10);
                                }
                                b bVar11 = (b) c18316d.m24362g(b.f36848h, c18318f);
                                this.f36866g = bVar11;
                                if (c26133bM14474d != null) {
                                    c26133bM14474d.m14476g(bVar11);
                                    this.f36866g = c26133bM14474d.m14475f();
                                }
                                this.f36861b |= 16;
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
                    try {
                        c18317eM24383j.m24384i();
                    } catch (IOException unused) {
                    } finally {
                        this.f36860a = bVar2.m24355c();
                    }
                    throw th2;
                }
            }
            try {
                c18317eM24383j.m24384i();
            } catch (IOException unused2) {
            } finally {
                this.f36860a = bVar2.m24355c();
            }
        }
    }

    /* JADX INFO: renamed from: bj.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC18320h implements InterfaceC18329q {

        /* JADX INFO: renamed from: g */
        public static final d f36875g;

        /* JADX INFO: renamed from: h */
        public static final a f36876h = new a();

        /* JADX INFO: renamed from: a */
        public final AbstractC18315c f36877a;

        /* JADX INFO: renamed from: b */
        public List<c> f36878b;

        /* JADX INFO: renamed from: c */
        public List<Integer> f36879c;

        /* JADX INFO: renamed from: d */
        public int f36880d;

        /* JADX INFO: renamed from: e */
        public byte f36881e;

        /* JADX INFO: renamed from: f */
        public int f36882f;

        /* JADX INFO: renamed from: bj.a$d$a */
        /* JADX INFO: compiled from: MusicApp */
        public static class a extends AbstractC18314b<d> {
            @Override // p626ej.InterfaceC18330r
            /* JADX INFO: renamed from: a */
            public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
                return new d(c18316d, c18318f);
            }
        }

        /* JADX INFO: renamed from: bj.a$d$b */
        /* JADX INFO: compiled from: MusicApp */
        public static final class b extends AbstractC18320h.b<d, b> implements InterfaceC18329q {

            /* JADX INFO: renamed from: b */
            public int f36883b;

            /* JADX INFO: renamed from: c */
            public List<c> f36884c;

            /* JADX INFO: renamed from: d */
            public List<Integer> f36885d;

            public b() {
                List list = Collections.EMPTY_LIST;
                this.f36884c = list;
                this.f36885d = list;
            }

            @Override // p626ej.AbstractC18313a.a
            /* JADX INFO: renamed from: b */
            public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m14483h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.InterfaceC18328p.a
            public final InterfaceC18328p build() {
                d dVarM14481f = m14481f();
                if (dVarM14481f.isInitialized()) {
                    return dVarM14481f;
                }
                throw new C18334v();
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: c */
            public final AbstractC18320h.b clone() {
                b bVar = new b();
                bVar.m14482g(m14481f());
                return bVar;
            }

            @Override // p626ej.AbstractC18320h.b
            public final Object clone() throws CloneNotSupportedException {
                b bVar = new b();
                bVar.m14482g(m14481f());
                return bVar;
            }

            @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
            /* JADX INFO: renamed from: d0 */
            public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                m14483h(c18316d, c18318f);
                return this;
            }

            @Override // p626ej.AbstractC18320h.b
            /* JADX INFO: renamed from: e */
            public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
                m14482g((d) abstractC18320h);
                return this;
            }

            /* JADX INFO: renamed from: f */
            public final d m14481f() {
                d dVar = new d(this);
                if ((this.f36883b & 1) == 1) {
                    this.f36884c = Collections.unmodifiableList(this.f36884c);
                    this.f36883b &= -2;
                }
                dVar.f36878b = this.f36884c;
                if ((this.f36883b & 2) == 2) {
                    this.f36885d = Collections.unmodifiableList(this.f36885d);
                    this.f36883b &= -3;
                }
                dVar.f36879c = this.f36885d;
                return dVar;
            }

            /* JADX INFO: renamed from: g */
            public final void m14482g(d dVar) {
                if (dVar == d.f36875g) {
                    return;
                }
                if (!dVar.f36878b.isEmpty()) {
                    if (this.f36884c.isEmpty()) {
                        this.f36884c = dVar.f36878b;
                        this.f36883b &= -2;
                    } else {
                        if ((this.f36883b & 1) != 1) {
                            this.f36884c = new ArrayList(this.f36884c);
                            this.f36883b |= 1;
                        }
                        this.f36884c.addAll(dVar.f36878b);
                    }
                }
                if (!dVar.f36879c.isEmpty()) {
                    if (this.f36885d.isEmpty()) {
                        this.f36885d = dVar.f36879c;
                        this.f36883b &= -3;
                    } else {
                        if ((this.f36883b & 2) != 2) {
                            this.f36885d = new ArrayList(this.f36885d);
                            this.f36883b |= 2;
                        }
                        this.f36885d.addAll(dVar.f36879c);
                    }
                }
                this.f58902a = this.f58902a.m24345e(dVar.f36877a);
            }

            /* JADX WARN: Code duplicated, block: B:14:0x001b  */
            /* JADX INFO: renamed from: h */
            public final void m14483h(C18316d c18316d, C18318f c18318f) throws Throwable {
                d dVar = null;
                try {
                    try {
                        d.f36876h.getClass();
                        m14482g(new d(c18316d, c18318f));
                    } catch (C18322j e10) {
                        d dVar2 = (d) e10.f58917a;
                        try {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            dVar = dVar2;
                            if (dVar != null) {
                                m14482g(dVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    if (dVar != null) {
                        m14482g(dVar);
                    }
                    throw th;
                }
            }
        }

        static {
            d dVar = new d();
            f36875g = dVar;
            List list = Collections.EMPTY_LIST;
            dVar.f36878b = list;
            dVar.f36879c = list;
        }

        public d(b bVar) {
            this.f36880d = -1;
            this.f36881e = (byte) -1;
            this.f36882f = -1;
            this.f36877a = bVar.f58902a;
        }

        @Override // p626ej.InterfaceC18328p
        /* JADX INFO: renamed from: a */
        public final void mo10459a(C18317e c18317e) throws IOException {
            getSerializedSize();
            for (int i10 = 0; i10 < this.f36878b.size(); i10++) {
                c18317e.m24389o(1, this.f36878b.get(i10));
            }
            if (this.f36879c.size() > 0) {
                c18317e.m24396v(42);
                c18317e.m24396v(this.f36880d);
            }
            for (int i11 = 0; i11 < this.f36879c.size(); i11++) {
                c18317e.m24388n(this.f36879c.get(i11).intValue());
            }
            c18317e.m24392r(this.f36877a);
        }

        @Override // p626ej.InterfaceC18328p
        public final int getSerializedSize() {
            int i10 = this.f36882f;
            if (i10 != -1) {
                return i10;
            }
            int iM24378d = 0;
            for (int i11 = 0; i11 < this.f36878b.size(); i11++) {
                iM24378d += C18317e.m24378d(1, this.f36878b.get(i11));
            }
            int iM24377c = 0;
            for (int i12 = 0; i12 < this.f36879c.size(); i12++) {
                iM24377c += C18317e.m24377c(this.f36879c.get(i12).intValue());
            }
            int iM24377c2 = iM24378d + iM24377c;
            if (!this.f36879c.isEmpty()) {
                iM24377c2 = iM24377c2 + 1 + C18317e.m24377c(iM24377c);
            }
            this.f36880d = iM24377c;
            int size = this.f36877a.size() + iM24377c2;
            this.f36882f = size;
            return size;
        }

        @Override // p626ej.InterfaceC18329q
        public final boolean isInitialized() {
            byte b10 = this.f36881e;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f36881e = (byte) 1;
            return true;
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a newBuilderForType() {
            return new b();
        }

        @Override // p626ej.InterfaceC18328p
        public final InterfaceC18328p.a toBuilder() {
            b bVar = new b();
            bVar.m14482g(this);
            return bVar;
        }

        /* JADX INFO: renamed from: bj.a$d$c */
        /* JADX INFO: compiled from: MusicApp */
        public static final class c extends AbstractC18320h implements InterfaceC18329q {

            /* JADX INFO: renamed from: H */
            public static final a f36886H = new a();

            /* JADX INFO: renamed from: y */
            public static final c f36887y;

            /* JADX INFO: renamed from: a */
            public final AbstractC18315c f36888a;

            /* JADX INFO: renamed from: b */
            public int f36889b;

            /* JADX INFO: renamed from: c */
            public int f36890c;

            /* JADX INFO: renamed from: d */
            public int f36891d;

            /* JADX INFO: renamed from: e */
            public Object f36892e;

            /* JADX INFO: renamed from: f */
            public EnumC26134c f36893f;

            /* JADX INFO: renamed from: g */
            public List<Integer> f36894g;

            /* JADX INFO: renamed from: h */
            public int f36895h;

            /* JADX INFO: renamed from: j */
            public List<Integer> f36896j;

            /* JADX INFO: renamed from: k */
            public int f36897k;

            /* JADX INFO: renamed from: l */
            public byte f36898l;

            /* JADX INFO: renamed from: x */
            public int f36899x;

            /* JADX INFO: renamed from: bj.a$d$c$a */
            /* JADX INFO: compiled from: MusicApp */
            public static class a extends AbstractC18314b<c> {
                @Override // p626ej.InterfaceC18330r
                /* JADX INFO: renamed from: a */
                public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
                    return new c(c18316d);
                }
            }

            /* JADX INFO: renamed from: bj.a$d$c$b */
            /* JADX INFO: compiled from: MusicApp */
            public static final class b extends AbstractC18320h.b<c, b> implements InterfaceC18329q {

                /* JADX INFO: renamed from: b */
                public int f36900b;

                /* JADX INFO: renamed from: d */
                public int f36902d;

                /* JADX INFO: renamed from: g */
                public List<Integer> f36905g;

                /* JADX INFO: renamed from: h */
                public List<Integer> f36906h;

                /* JADX INFO: renamed from: c */
                public int f36901c = 1;

                /* JADX INFO: renamed from: e */
                public Object f36903e = "";

                /* JADX INFO: renamed from: f */
                public EnumC26134c f36904f = EnumC26134c.NONE;

                public b() {
                    List<Integer> list = Collections.EMPTY_LIST;
                    this.f36905g = list;
                    this.f36906h = list;
                }

                @Override // p626ej.AbstractC18313a.a
                /* JADX INFO: renamed from: b */
                public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                    m14486h(c18316d, c18318f);
                    return this;
                }

                @Override // p626ej.InterfaceC18328p.a
                public final InterfaceC18328p build() {
                    c cVarM14484f = m14484f();
                    if (cVarM14484f.isInitialized()) {
                        return cVarM14484f;
                    }
                    throw new C18334v();
                }

                @Override // p626ej.AbstractC18320h.b
                /* JADX INFO: renamed from: c */
                public final AbstractC18320h.b clone() {
                    b bVar = new b();
                    bVar.m14485g(m14484f());
                    return bVar;
                }

                @Override // p626ej.AbstractC18320h.b
                public final Object clone() throws CloneNotSupportedException {
                    b bVar = new b();
                    bVar.m14485g(m14484f());
                    return bVar;
                }

                @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
                /* JADX INFO: renamed from: d0 */
                public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
                    m14486h(c18316d, c18318f);
                    return this;
                }

                @Override // p626ej.AbstractC18320h.b
                /* JADX INFO: renamed from: e */
                public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
                    m14485g((c) abstractC18320h);
                    return this;
                }

                /* JADX INFO: renamed from: f */
                public final c m14484f() {
                    c cVar = new c(this);
                    int i10 = this.f36900b;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f36890c = this.f36901c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f36891d = this.f36902d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f36892e = this.f36903e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f36893f = this.f36904f;
                    if ((i10 & 16) == 16) {
                        this.f36905g = Collections.unmodifiableList(this.f36905g);
                        this.f36900b &= -17;
                    }
                    cVar.f36894g = this.f36905g;
                    if ((this.f36900b & 32) == 32) {
                        this.f36906h = Collections.unmodifiableList(this.f36906h);
                        this.f36900b &= -33;
                    }
                    cVar.f36896j = this.f36906h;
                    cVar.f36889b = i11;
                    return cVar;
                }

                /* JADX INFO: renamed from: g */
                public final void m14485g(c cVar) {
                    if (cVar == c.f36887y) {
                        return;
                    }
                    int i10 = cVar.f36889b;
                    if ((i10 & 1) == 1) {
                        int i11 = cVar.f36890c;
                        this.f36900b = 1 | this.f36900b;
                        this.f36901c = i11;
                    }
                    if ((i10 & 2) == 2) {
                        int i12 = cVar.f36891d;
                        this.f36900b = 2 | this.f36900b;
                        this.f36902d = i12;
                    }
                    if ((i10 & 4) == 4) {
                        this.f36900b |= 4;
                        this.f36903e = cVar.f36892e;
                    }
                    if ((i10 & 8) == 8) {
                        EnumC26134c enumC26134c = cVar.f36893f;
                        enumC26134c.getClass();
                        this.f36900b = 8 | this.f36900b;
                        this.f36904f = enumC26134c;
                    }
                    if (!cVar.f36894g.isEmpty()) {
                        if (this.f36905g.isEmpty()) {
                            this.f36905g = cVar.f36894g;
                            this.f36900b &= -17;
                        } else {
                            if ((this.f36900b & 16) != 16) {
                                this.f36905g = new ArrayList(this.f36905g);
                                this.f36900b |= 16;
                            }
                            this.f36905g.addAll(cVar.f36894g);
                        }
                    }
                    if (!cVar.f36896j.isEmpty()) {
                        if (this.f36906h.isEmpty()) {
                            this.f36906h = cVar.f36896j;
                            this.f36900b &= -33;
                        } else {
                            if ((this.f36900b & 32) != 32) {
                                this.f36906h = new ArrayList(this.f36906h);
                                this.f36900b |= 32;
                            }
                            this.f36906h.addAll(cVar.f36896j);
                        }
                    }
                    this.f58902a = this.f58902a.m24345e(cVar.f36888a);
                }

                /* JADX WARN: Code duplicated, block: B:14:0x001b  */
                /* JADX INFO: renamed from: h */
                public final void m14486h(C18316d c18316d, C18318f c18318f) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c.f36886H.getClass();
                            m14485g(new c(c18316d));
                        } catch (C18322j e10) {
                            c cVar2 = (c) e10.f58917a;
                            try {
                                throw e10;
                            } catch (Throwable th2) {
                                th = th2;
                                cVar = cVar2;
                                if (cVar != null) {
                                    m14485g(cVar);
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        if (cVar != null) {
                            m14485g(cVar);
                        }
                        throw th;
                    }
                }
            }

            /* JADX INFO: renamed from: bj.a$d$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            public enum EnumC26134c implements C18321i.a {
                NONE(0),
                INTERNAL_TO_CLASS_ID(1),
                DESC_TO_CLASS_ID(2);

                private static C18321i.b<EnumC26134c> internalValueMap = new a();
                private final int value;

                /* JADX INFO: renamed from: bj.a$d$c$c$a */
                /* JADX INFO: compiled from: MusicApp */
                public static class a implements C18321i.b<EnumC26134c> {
                }

                EnumC26134c(int i10) {
                    this.value = i10;
                }

                @Override // p626ej.C18321i.a
                public final int getNumber() {
                    return this.value;
                }
            }

            static {
                c cVar = new c();
                f36887y = cVar;
                cVar.f36890c = 1;
                cVar.f36891d = 0;
                cVar.f36892e = "";
                cVar.f36893f = EnumC26134c.NONE;
                List<Integer> list = Collections.EMPTY_LIST;
                cVar.f36894g = list;
                cVar.f36896j = list;
            }

            public c(b bVar) {
                this.f36895h = -1;
                this.f36897k = -1;
                this.f36898l = (byte) -1;
                this.f36899x = -1;
                this.f36888a = bVar.f58902a;
            }

            @Override // p626ej.InterfaceC18328p
            /* JADX INFO: renamed from: a */
            public final void mo10459a(C18317e c18317e) throws IOException {
                AbstractC18315c c18327o;
                getSerializedSize();
                if ((this.f36889b & 1) == 1) {
                    c18317e.m24387m(1, this.f36890c);
                }
                if ((this.f36889b & 2) == 2) {
                    c18317e.m24387m(2, this.f36891d);
                }
                if ((this.f36889b & 8) == 8) {
                    c18317e.m24386l(3, this.f36893f.getNumber());
                }
                if (this.f36894g.size() > 0) {
                    c18317e.m24396v(34);
                    c18317e.m24396v(this.f36895h);
                }
                for (int i10 = 0; i10 < this.f36894g.size(); i10++) {
                    c18317e.m24388n(this.f36894g.get(i10).intValue());
                }
                if (this.f36896j.size() > 0) {
                    c18317e.m24396v(42);
                    c18317e.m24396v(this.f36897k);
                }
                for (int i11 = 0; i11 < this.f36896j.size(); i11++) {
                    c18317e.m24388n(this.f36896j.get(i11).intValue());
                }
                if ((this.f36889b & 4) == 4) {
                    Object obj = this.f36892e;
                    if (obj instanceof String) {
                        try {
                            c18327o = new C18327o(((String) obj).getBytes(C16311C.UTF8_NAME));
                            this.f36892e = c18327o;
                        } catch (UnsupportedEncodingException e10) {
                            throw new RuntimeException("UTF-8 not supported?", e10);
                        }
                    } else {
                        c18327o = (AbstractC18315c) obj;
                    }
                    c18317e.m24398x(6, 2);
                    c18317e.m24396v(c18327o.size());
                    c18317e.m24392r(c18327o);
                }
                c18317e.m24392r(this.f36888a);
            }

            @Override // p626ej.InterfaceC18328p
            public final int getSerializedSize() {
                AbstractC18315c c18327o;
                int i10 = this.f36899x;
                if (i10 != -1) {
                    return i10;
                }
                int iM24376b = (this.f36889b & 1) == 1 ? C18317e.m24376b(1, this.f36890c) : 0;
                if ((this.f36889b & 2) == 2) {
                    iM24376b += C18317e.m24376b(2, this.f36891d);
                }
                if ((this.f36889b & 8) == 8) {
                    iM24376b += C18317e.m24375a(3, this.f36893f.getNumber());
                }
                int iM24377c = 0;
                for (int i11 = 0; i11 < this.f36894g.size(); i11++) {
                    iM24377c += C18317e.m24377c(this.f36894g.get(i11).intValue());
                }
                int iM24377c2 = iM24376b + iM24377c;
                if (!this.f36894g.isEmpty()) {
                    iM24377c2 = iM24377c2 + 1 + C18317e.m24377c(iM24377c);
                }
                this.f36895h = iM24377c;
                int iM24377c3 = 0;
                for (int i12 = 0; i12 < this.f36896j.size(); i12++) {
                    iM24377c3 += C18317e.m24377c(this.f36896j.get(i12).intValue());
                }
                int size = iM24377c2 + iM24377c3;
                if (!this.f36896j.isEmpty()) {
                    size = size + 1 + C18317e.m24377c(iM24377c3);
                }
                this.f36897k = iM24377c3;
                if ((this.f36889b & 4) == 4) {
                    Object obj = this.f36892e;
                    if (obj instanceof String) {
                        try {
                            c18327o = new C18327o(((String) obj).getBytes(C16311C.UTF8_NAME));
                            this.f36892e = c18327o;
                        } catch (UnsupportedEncodingException e10) {
                            throw new RuntimeException("UTF-8 not supported?", e10);
                        }
                    } else {
                        c18327o = (AbstractC18315c) obj;
                    }
                    size += c18327o.size() + C18317e.m24380f(c18327o.size()) + C18317e.m24382h(6);
                }
                int size2 = this.f36888a.size() + size;
                this.f36899x = size2;
                return size2;
            }

            @Override // p626ej.InterfaceC18329q
            public final boolean isInitialized() {
                byte b10 = this.f36898l;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f36898l = (byte) 1;
                return true;
            }

            @Override // p626ej.InterfaceC18328p
            public final InterfaceC18328p.a newBuilderForType() {
                return new b();
            }

            @Override // p626ej.InterfaceC18328p
            public final InterfaceC18328p.a toBuilder() {
                b bVar = new b();
                bVar.m14485g(this);
                return bVar;
            }

            public c() {
                this.f36895h = -1;
                this.f36897k = -1;
                this.f36898l = (byte) -1;
                this.f36899x = -1;
                this.f36888a = AbstractC18315c.f58871a;
            }

            public c(C18316d c18316d) throws C18322j {
                EnumC26134c enumC26134c;
                this.f36895h = -1;
                this.f36897k = -1;
                this.f36898l = (byte) -1;
                this.f36899x = -1;
                this.f36890c = 1;
                boolean z10 = false;
                this.f36891d = 0;
                this.f36892e = "";
                this.f36893f = EnumC26134c.NONE;
                List<Integer> list = Collections.EMPTY_LIST;
                this.f36894g = list;
                this.f36896j = list;
                AbstractC18315c.b bVar = new AbstractC18315c.b();
                C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
                int i10 = 0;
                while (!z10) {
                    try {
                        try {
                            try {
                                int iM24369n = c18316d.m24369n();
                                if (iM24369n != 0) {
                                    if (iM24369n == 8) {
                                        this.f36889b |= 1;
                                        this.f36890c = c18316d.m24366k();
                                    } else if (iM24369n == 16) {
                                        this.f36889b |= 2;
                                        this.f36891d = c18316d.m24366k();
                                    } else if (iM24369n == 24) {
                                        int iM24366k = c18316d.m24366k();
                                        if (iM24366k == 0) {
                                            enumC26134c = EnumC26134c.NONE;
                                        } else if (iM24366k != 1) {
                                            enumC26134c = iM24366k != 2 ? null : EnumC26134c.DESC_TO_CLASS_ID;
                                        } else {
                                            enumC26134c = EnumC26134c.INTERNAL_TO_CLASS_ID;
                                        }
                                        if (enumC26134c == null) {
                                            c18317eM24383j.m24396v(iM24369n);
                                            c18317eM24383j.m24396v(iM24366k);
                                        } else {
                                            this.f36889b |= 8;
                                            this.f36893f = enumC26134c;
                                        }
                                    } else if (iM24369n == 32) {
                                        if ((i10 & 16) != 16) {
                                            this.f36894g = new ArrayList();
                                            i10 |= 16;
                                        }
                                        this.f36894g.add(Integer.valueOf(c18316d.m24366k()));
                                    } else if (iM24369n == 34) {
                                        int iM24359d = c18316d.m24359d(c18316d.m24366k());
                                        if ((i10 & 16) != 16 && c18316d.m24357b() > 0) {
                                            this.f36894g = new ArrayList();
                                            i10 |= 16;
                                        }
                                        while (c18316d.m24357b() > 0) {
                                            this.f36894g.add(Integer.valueOf(c18316d.m24366k()));
                                        }
                                        c18316d.m24358c(iM24359d);
                                    } else if (iM24369n == 40) {
                                        if ((i10 & 32) != 32) {
                                            this.f36896j = new ArrayList();
                                            i10 |= 32;
                                        }
                                        this.f36896j.add(Integer.valueOf(c18316d.m24366k()));
                                    } else if (iM24369n == 42) {
                                        int iM24359d2 = c18316d.m24359d(c18316d.m24366k());
                                        if ((i10 & 32) != 32 && c18316d.m24357b() > 0) {
                                            this.f36896j = new ArrayList();
                                            i10 |= 32;
                                        }
                                        while (c18316d.m24357b() > 0) {
                                            this.f36896j.add(Integer.valueOf(c18316d.m24366k()));
                                        }
                                        c18316d.m24358c(iM24359d2);
                                    } else if (iM24369n != 50) {
                                        if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                        }
                                    } else {
                                        C18327o c18327oM24360e = c18316d.m24360e();
                                        this.f36889b |= 4;
                                        this.f36892e = c18327oM24360e;
                                    }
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
                        if ((i10 & 16) == 16) {
                            this.f36894g = Collections.unmodifiableList(this.f36894g);
                        }
                        if ((i10 & 32) == 32) {
                            this.f36896j = Collections.unmodifiableList(this.f36896j);
                        }
                        try {
                            c18317eM24383j.m24384i();
                        } catch (IOException unused) {
                        } finally {
                            this.f36888a = bVar.m24355c();
                        }
                        throw th2;
                    }
                }
                if ((i10 & 16) == 16) {
                    this.f36894g = Collections.unmodifiableList(this.f36894g);
                }
                if ((i10 & 32) == 32) {
                    this.f36896j = Collections.unmodifiableList(this.f36896j);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused2) {
                } finally {
                    this.f36888a = bVar.m24355c();
                }
            }
        }

        public d() {
            this.f36880d = -1;
            this.f36881e = (byte) -1;
            this.f36882f = -1;
            this.f36877a = AbstractC18315c.f58871a;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        public d(C18316d c18316d, C18318f c18318f) throws C18322j {
            this.f36880d = -1;
            this.f36881e = (byte) -1;
            this.f36882f = -1;
            List list = Collections.EMPTY_LIST;
            this.f36878b = list;
            this.f36879c = list;
            AbstractC18315c.b bVar = new AbstractC18315c.b();
            C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
            boolean z10 = false;
            int i10 = 0;
            while (!z10) {
                try {
                    try {
                        int iM24369n = c18316d.m24369n();
                        if (iM24369n != 0) {
                            if (iM24369n == 10) {
                                if ((i10 & 1) != 1) {
                                    this.f36878b = new ArrayList();
                                    i10 |= 1;
                                }
                                this.f36878b.add((c) c18316d.m24362g(c.f36886H, c18318f));
                            } else if (iM24369n == 40) {
                                if ((i10 & 2) != 2) {
                                    this.f36879c = new ArrayList();
                                    i10 |= 2;
                                }
                                this.f36879c.add(Integer.valueOf(c18316d.m24366k()));
                            } else if (iM24369n != 42) {
                                if (!c18316d.m24372q(iM24369n, c18317eM24383j)) {
                                }
                            } else {
                                int iM24359d = c18316d.m24359d(c18316d.m24366k());
                                if ((i10 & 2) != 2 && c18316d.m24357b() > 0) {
                                    this.f36879c = new ArrayList();
                                    i10 |= 2;
                                }
                                while (c18316d.m24357b() > 0) {
                                    this.f36879c.add(Integer.valueOf(c18316d.m24366k()));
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
                    if ((i10 & 1) == 1) {
                        this.f36878b = Collections.unmodifiableList(this.f36878b);
                    }
                    if ((i10 & 2) == 2) {
                        this.f36879c = Collections.unmodifiableList(this.f36879c);
                    }
                    try {
                        c18317eM24383j.m24384i();
                    } catch (IOException unused) {
                    } finally {
                        this.f36877a = bVar.m24355c();
                    }
                    throw th2;
                }
            }
            if ((i10 & 1) == 1) {
                this.f36878b = Collections.unmodifiableList(this.f36878b);
            }
            if ((i10 & 2) == 2) {
                this.f36879c = Collections.unmodifiableList(this.f36879c);
            }
            try {
                c18317eM24383j.m24384i();
            } catch (IOException unused2) {
            } finally {
                this.f36877a = bVar.m24355c();
            }
        }
    }
}
