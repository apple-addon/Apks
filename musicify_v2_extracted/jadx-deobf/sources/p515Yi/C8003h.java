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

/* JADX INFO: renamed from: Yi.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C8003h extends AbstractC18320h.d<C8003h> {

    /* JADX INFO: renamed from: W */
    public static final C8003h f27532W;

    /* JADX INFO: renamed from: X */
    public static final a f27533X = new a();

    /* JADX INFO: renamed from: H */
    public int f27534H;

    /* JADX INFO: renamed from: L */
    public List<C8015t> f27535L;

    /* JADX INFO: renamed from: M */
    public C8014s f27536M;

    /* JADX INFO: renamed from: Q */
    public List<Integer> f27537Q;

    /* JADX INFO: renamed from: T */
    public C7999d f27538T;

    /* JADX INFO: renamed from: U */
    public byte f27539U;

    /* JADX INFO: renamed from: V */
    public int f27540V;

    /* JADX INFO: renamed from: b */
    public final AbstractC18315c f27541b;

    /* JADX INFO: renamed from: c */
    public int f27542c;

    /* JADX INFO: renamed from: d */
    public int f27543d;

    /* JADX INFO: renamed from: e */
    public int f27544e;

    /* JADX INFO: renamed from: f */
    public int f27545f;

    /* JADX INFO: renamed from: g */
    public C8011p f27546g;

    /* JADX INFO: renamed from: h */
    public int f27547h;

    /* JADX INFO: renamed from: j */
    public List<C8013r> f27548j;

    /* JADX INFO: renamed from: k */
    public C8011p f27549k;

    /* JADX INFO: renamed from: l */
    public int f27550l;

    /* JADX INFO: renamed from: x */
    public List<C8011p> f27551x;

    /* JADX INFO: renamed from: y */
    public List<Integer> f27552y;

    /* JADX INFO: renamed from: Yi.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends AbstractC18314b<C8003h> {
        @Override // p626ej.InterfaceC18330r
        /* JADX INFO: renamed from: a */
        public final Object mo10460a(C18316d c18316d, C18318f c18318f) throws C18322j {
            return new C8003h(c18316d, c18318f);
        }
    }

    /* JADX INFO: renamed from: Yi.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC18320h.c<C8003h, b> {

        /* JADX INFO: renamed from: H */
        public List<Integer> f27553H;

        /* JADX INFO: renamed from: L */
        public List<C8015t> f27554L;

        /* JADX INFO: renamed from: M */
        public C8014s f27555M;

        /* JADX INFO: renamed from: Q */
        public List<Integer> f27556Q;

        /* JADX INFO: renamed from: T */
        public C7999d f27557T;

        /* JADX INFO: renamed from: d */
        public int f27558d;

        /* JADX INFO: renamed from: e */
        public int f27559e = 6;

        /* JADX INFO: renamed from: f */
        public int f27560f = 6;

        /* JADX INFO: renamed from: g */
        public int f27561g;

        /* JADX INFO: renamed from: h */
        public C8011p f27562h;

        /* JADX INFO: renamed from: j */
        public int f27563j;

        /* JADX INFO: renamed from: k */
        public List<C8013r> f27564k;

        /* JADX INFO: renamed from: l */
        public C8011p f27565l;

        /* JADX INFO: renamed from: x */
        public int f27566x;

        /* JADX INFO: renamed from: y */
        public List<C8011p> f27567y;

        public b() {
            C8011p c8011p = C8011p.f27665V;
            this.f27562h = c8011p;
            List list = Collections.EMPTY_LIST;
            this.f27564k = list;
            this.f27565l = c8011p;
            this.f27567y = list;
            this.f27553H = list;
            this.f27554L = list;
            this.f27555M = C8014s.f27760g;
            this.f27556Q = list;
            this.f27557T = C7999d.f27479e;
        }

        @Override // p626ej.AbstractC18313a.a
        /* JADX INFO: renamed from: b */
        public final /* bridge */ /* synthetic */ AbstractC18313a.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10497i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.InterfaceC18328p.a
        public final InterfaceC18328p build() {
            C8003h c8003hM10495g = m10495g();
            if (c8003hM10495g.isInitialized()) {
                return c8003hM10495g;
            }
            throw new C18334v();
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: c */
        public final AbstractC18320h.b clone() {
            b bVar = new b();
            bVar.m10496h(m10495g());
            return bVar;
        }

        @Override // p626ej.AbstractC18320h.b
        public final Object clone() throws CloneNotSupportedException {
            b bVar = new b();
            bVar.m10496h(m10495g());
            return bVar;
        }

        @Override // p626ej.AbstractC18313a.a, p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: d0 */
        public final /* bridge */ /* synthetic */ InterfaceC18328p.a mo10463d0(C18316d c18316d, C18318f c18318f) throws Throwable {
            m10497i(c18316d, c18318f);
            return this;
        }

        @Override // p626ej.AbstractC18320h.b
        /* JADX INFO: renamed from: e */
        public final /* bridge */ /* synthetic */ AbstractC18320h.b mo10464e(AbstractC18320h abstractC18320h) {
            m10496h((C8003h) abstractC18320h);
            return this;
        }

        /* JADX INFO: renamed from: g */
        public final C8003h m10495g() {
            C8003h c8003h = new C8003h(this);
            int i10 = this.f27558d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c8003h.f27543d = this.f27559e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c8003h.f27544e = this.f27560f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c8003h.f27545f = this.f27561g;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c8003h.f27546g = this.f27562h;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c8003h.f27547h = this.f27563j;
            if ((i10 & 32) == 32) {
                this.f27564k = Collections.unmodifiableList(this.f27564k);
                this.f27558d &= -33;
            }
            c8003h.f27548j = this.f27564k;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c8003h.f27549k = this.f27565l;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            c8003h.f27550l = this.f27566x;
            if ((this.f27558d & 256) == 256) {
                this.f27567y = Collections.unmodifiableList(this.f27567y);
                this.f27558d &= -257;
            }
            c8003h.f27551x = this.f27567y;
            if ((this.f27558d & 512) == 512) {
                this.f27553H = Collections.unmodifiableList(this.f27553H);
                this.f27558d &= -513;
            }
            c8003h.f27552y = this.f27553H;
            if ((this.f27558d & 1024) == 1024) {
                this.f27554L = Collections.unmodifiableList(this.f27554L);
                this.f27558d &= -1025;
            }
            c8003h.f27535L = this.f27554L;
            if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 2048) {
                i11 |= 128;
            }
            c8003h.f27536M = this.f27555M;
            if ((this.f27558d & 4096) == 4096) {
                this.f27556Q = Collections.unmodifiableList(this.f27556Q);
                this.f27558d &= -4097;
            }
            c8003h.f27537Q = this.f27556Q;
            if ((i10 & C16311C.ROLE_FLAG_EASY_TO_READ) == 8192) {
                i11 |= 256;
            }
            c8003h.f27538T = this.f27557T;
            c8003h.f27542c = i11;
            return c8003h;
        }

        /* JADX INFO: renamed from: h */
        public final void m10496h(C8003h c8003h) {
            C7999d c7999d;
            C8014s c8014s;
            C8011p c8011p;
            C8011p c8011p2;
            if (c8003h == C8003h.f27532W) {
                return;
            }
            int i10 = c8003h.f27542c;
            if ((i10 & 1) == 1) {
                int i11 = c8003h.f27543d;
                this.f27558d = 1 | this.f27558d;
                this.f27559e = i11;
            }
            if ((i10 & 2) == 2) {
                int i12 = c8003h.f27544e;
                this.f27558d = 2 | this.f27558d;
                this.f27560f = i12;
            }
            if ((i10 & 4) == 4) {
                int i13 = c8003h.f27545f;
                this.f27558d = 4 | this.f27558d;
                this.f27561g = i13;
            }
            if ((i10 & 8) == 8) {
                C8011p c8011p3 = c8003h.f27546g;
                if ((this.f27558d & 8) != 8 || (c8011p2 = this.f27562h) == C8011p.f27665V) {
                    this.f27562h = c8011p3;
                } else {
                    C8011p.c cVarM10517l = C8011p.m10517l(c8011p2);
                    cVarM10517l.m10524h(c8011p3);
                    this.f27562h = cVarM10517l.m10523g();
                }
                this.f27558d |= 8;
            }
            if ((c8003h.f27542c & 16) == 16) {
                int i14 = c8003h.f27547h;
                this.f27558d = 16 | this.f27558d;
                this.f27563j = i14;
            }
            if (!c8003h.f27548j.isEmpty()) {
                if (this.f27564k.isEmpty()) {
                    this.f27564k = c8003h.f27548j;
                    this.f27558d &= -33;
                } else {
                    if ((this.f27558d & 32) != 32) {
                        this.f27564k = new ArrayList(this.f27564k);
                        this.f27558d |= 32;
                    }
                    this.f27564k.addAll(c8003h.f27548j);
                }
            }
            if ((c8003h.f27542c & 32) == 32) {
                C8011p c8011p4 = c8003h.f27549k;
                if ((this.f27558d & 64) != 64 || (c8011p = this.f27565l) == C8011p.f27665V) {
                    this.f27565l = c8011p4;
                } else {
                    C8011p.c cVarM10517l2 = C8011p.m10517l(c8011p);
                    cVarM10517l2.m10524h(c8011p4);
                    this.f27565l = cVarM10517l2.m10523g();
                }
                this.f27558d |= 64;
            }
            if ((c8003h.f27542c & 64) == 64) {
                int i15 = c8003h.f27550l;
                this.f27558d |= 128;
                this.f27566x = i15;
            }
            if (!c8003h.f27551x.isEmpty()) {
                if (this.f27567y.isEmpty()) {
                    this.f27567y = c8003h.f27551x;
                    this.f27558d &= -257;
                } else {
                    if ((this.f27558d & 256) != 256) {
                        this.f27567y = new ArrayList(this.f27567y);
                        this.f27558d |= 256;
                    }
                    this.f27567y.addAll(c8003h.f27551x);
                }
            }
            if (!c8003h.f27552y.isEmpty()) {
                if (this.f27553H.isEmpty()) {
                    this.f27553H = c8003h.f27552y;
                    this.f27558d &= -513;
                } else {
                    if ((this.f27558d & 512) != 512) {
                        this.f27553H = new ArrayList(this.f27553H);
                        this.f27558d |= 512;
                    }
                    this.f27553H.addAll(c8003h.f27552y);
                }
            }
            if (!c8003h.f27535L.isEmpty()) {
                if (this.f27554L.isEmpty()) {
                    this.f27554L = c8003h.f27535L;
                    this.f27558d &= -1025;
                } else {
                    if ((this.f27558d & 1024) != 1024) {
                        this.f27554L = new ArrayList(this.f27554L);
                        this.f27558d |= 1024;
                    }
                    this.f27554L.addAll(c8003h.f27535L);
                }
            }
            if ((c8003h.f27542c & 128) == 128) {
                C8014s c8014s2 = c8003h.f27536M;
                if ((this.f27558d & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 2048 || (c8014s = this.f27555M) == C8014s.f27760g) {
                    this.f27555M = c8014s2;
                } else {
                    C8014s.b bVarM10532d = C8014s.m10532d(c8014s);
                    bVarM10532d.m10535g(c8014s2);
                    this.f27555M = bVarM10532d.m10534f();
                }
                this.f27558d |= C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            }
            if (!c8003h.f27537Q.isEmpty()) {
                if (this.f27556Q.isEmpty()) {
                    this.f27556Q = c8003h.f27537Q;
                    this.f27558d &= -4097;
                } else {
                    if ((this.f27558d & 4096) != 4096) {
                        this.f27556Q = new ArrayList(this.f27556Q);
                        this.f27558d |= 4096;
                    }
                    this.f27556Q.addAll(c8003h.f27537Q);
                }
            }
            if ((c8003h.f27542c & 256) == 256) {
                C7999d c7999d2 = c8003h.f27538T;
                if ((this.f27558d & C16311C.ROLE_FLAG_EASY_TO_READ) != 8192 || (c7999d = this.f27557T) == C7999d.f27479e) {
                    this.f27557T = c7999d2;
                } else {
                    C7999d.b bVar = new C7999d.b();
                    bVar.m10484g(c7999d);
                    bVar.m10484g(c7999d2);
                    this.f27557T = bVar.m10483f();
                }
                this.f27558d |= C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            m24419f(c8003h);
            this.f58902a = this.f58902a.m24345e(c8003h.f27541b);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x001b  */
        /* JADX INFO: renamed from: i */
        public final void m10497i(C18316d c18316d, C18318f c18318f) throws Throwable {
            C8003h c8003h = null;
            try {
                try {
                    C8003h.f27533X.getClass();
                    m10496h(new C8003h(c18316d, c18318f));
                } catch (C18322j e10) {
                    C8003h c8003h2 = (C8003h) e10.f58917a;
                    try {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        c8003h = c8003h2;
                        if (c8003h != null) {
                            m10496h(c8003h);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                if (c8003h != null) {
                    m10496h(c8003h);
                }
                throw th;
            }
        }
    }

    static {
        C8003h c8003h = new C8003h(0);
        f27532W = c8003h;
        c8003h.m10494k();
    }

    public C8003h() {
        throw null;
    }

    public C8003h(b bVar) {
        super(bVar);
        this.f27534H = -1;
        this.f27539U = (byte) -1;
        this.f27540V = -1;
        this.f27541b = bVar.f58902a;
    }

    @Override // p626ej.InterfaceC18328p
    /* JADX INFO: renamed from: a */
    public final void mo10459a(C18317e c18317e) throws IOException {
        getSerializedSize();
        AbstractC18320h.d.a aVar = new AbstractC18320h.d.a(this);
        if ((this.f27542c & 2) == 2) {
            c18317e.m24387m(1, this.f27544e);
        }
        if ((this.f27542c & 4) == 4) {
            c18317e.m24387m(2, this.f27545f);
        }
        if ((this.f27542c & 8) == 8) {
            c18317e.m24389o(3, this.f27546g);
        }
        for (int i10 = 0; i10 < this.f27548j.size(); i10++) {
            c18317e.m24389o(4, this.f27548j.get(i10));
        }
        if ((this.f27542c & 32) == 32) {
            c18317e.m24389o(5, this.f27549k);
        }
        for (int i11 = 0; i11 < this.f27535L.size(); i11++) {
            c18317e.m24389o(6, this.f27535L.get(i11));
        }
        if ((this.f27542c & 16) == 16) {
            c18317e.m24387m(7, this.f27547h);
        }
        if ((this.f27542c & 64) == 64) {
            c18317e.m24387m(8, this.f27550l);
        }
        if ((this.f27542c & 1) == 1) {
            c18317e.m24387m(9, this.f27543d);
        }
        for (int i12 = 0; i12 < this.f27551x.size(); i12++) {
            c18317e.m24389o(10, this.f27551x.get(i12));
        }
        if (this.f27552y.size() > 0) {
            c18317e.m24396v(90);
            c18317e.m24396v(this.f27534H);
        }
        for (int i13 = 0; i13 < this.f27552y.size(); i13++) {
            c18317e.m24388n(this.f27552y.get(i13).intValue());
        }
        if ((this.f27542c & 128) == 128) {
            c18317e.m24389o(30, this.f27536M);
        }
        for (int i14 = 0; i14 < this.f27537Q.size(); i14++) {
            c18317e.m24387m(31, this.f27537Q.get(i14).intValue());
        }
        if ((this.f27542c & 256) == 256) {
            c18317e.m24389o(32, this.f27538T);
        }
        aVar.m24427a(19000, c18317e);
        c18317e.m24392r(this.f27541b);
    }

    @Override // p626ej.InterfaceC18329q
    public final InterfaceC18328p getDefaultInstanceForType() {
        return f27532W;
    }

    @Override // p626ej.InterfaceC18328p
    public final int getSerializedSize() {
        int i10 = this.f27540V;
        if (i10 != -1) {
            return i10;
        }
        int iM24376b = (this.f27542c & 2) == 2 ? C18317e.m24376b(1, this.f27544e) : 0;
        if ((this.f27542c & 4) == 4) {
            iM24376b += C18317e.m24376b(2, this.f27545f);
        }
        if ((this.f27542c & 8) == 8) {
            iM24376b += C18317e.m24378d(3, this.f27546g);
        }
        for (int i11 = 0; i11 < this.f27548j.size(); i11++) {
            iM24376b += C18317e.m24378d(4, this.f27548j.get(i11));
        }
        if ((this.f27542c & 32) == 32) {
            iM24376b += C18317e.m24378d(5, this.f27549k);
        }
        for (int i12 = 0; i12 < this.f27535L.size(); i12++) {
            iM24376b += C18317e.m24378d(6, this.f27535L.get(i12));
        }
        if ((this.f27542c & 16) == 16) {
            iM24376b += C18317e.m24376b(7, this.f27547h);
        }
        if ((this.f27542c & 64) == 64) {
            iM24376b += C18317e.m24376b(8, this.f27550l);
        }
        if ((this.f27542c & 1) == 1) {
            iM24376b += C18317e.m24376b(9, this.f27543d);
        }
        for (int i13 = 0; i13 < this.f27551x.size(); i13++) {
            iM24376b += C18317e.m24378d(10, this.f27551x.get(i13));
        }
        int iM24377c = 0;
        for (int i14 = 0; i14 < this.f27552y.size(); i14++) {
            iM24377c += C18317e.m24377c(this.f27552y.get(i14).intValue());
        }
        int iM24378d = iM24376b + iM24377c;
        if (!this.f27552y.isEmpty()) {
            iM24378d = iM24378d + 1 + C18317e.m24377c(iM24377c);
        }
        this.f27534H = iM24377c;
        if ((this.f27542c & 128) == 128) {
            iM24378d += C18317e.m24378d(30, this.f27536M);
        }
        int iM24377c2 = 0;
        for (int i15 = 0; i15 < this.f27537Q.size(); i15++) {
            iM24377c2 += C18317e.m24377c(this.f27537Q.get(i15).intValue());
        }
        int size = (this.f27537Q.size() * 2) + iM24378d + iM24377c2;
        if ((this.f27542c & 256) == 256) {
            size += C18317e.m24378d(32, this.f27538T);
        }
        int size2 = this.f27541b.size() + m24421e() + size;
        this.f27540V = size2;
        return size2;
    }

    @Override // p626ej.InterfaceC18329q
    public final boolean isInitialized() {
        byte b10 = this.f27539U;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        int i10 = this.f27542c;
        if ((i10 & 4) != 4) {
            this.f27539U = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f27546g.isInitialized()) {
            this.f27539U = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f27548j.size(); i11++) {
            if (!this.f27548j.get(i11).isInitialized()) {
                this.f27539U = (byte) 0;
                return false;
            }
        }
        if ((this.f27542c & 32) == 32 && !this.f27549k.isInitialized()) {
            this.f27539U = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f27551x.size(); i12++) {
            if (!this.f27551x.get(i12).isInitialized()) {
                this.f27539U = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f27535L.size(); i13++) {
            if (!this.f27535L.get(i13).isInitialized()) {
                this.f27539U = (byte) 0;
                return false;
            }
        }
        if ((this.f27542c & 128) == 128 && !this.f27536M.isInitialized()) {
            this.f27539U = (byte) 0;
            return false;
        }
        if ((this.f27542c & 256) == 256 && !this.f27538T.isInitialized()) {
            this.f27539U = (byte) 0;
            return false;
        }
        if (m24420d()) {
            this.f27539U = (byte) 1;
            return true;
        }
        this.f27539U = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final void m10494k() {
        this.f27543d = 6;
        this.f27544e = 6;
        this.f27545f = 0;
        C8011p c8011p = C8011p.f27665V;
        this.f27546g = c8011p;
        this.f27547h = 0;
        List list = Collections.EMPTY_LIST;
        this.f27548j = list;
        this.f27549k = c8011p;
        this.f27550l = 0;
        this.f27551x = list;
        this.f27552y = list;
        this.f27535L = list;
        this.f27536M = C8014s.f27760g;
        this.f27537Q = list;
        this.f27538T = C7999d.f27479e;
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a newBuilderForType() {
        return new b();
    }

    @Override // p626ej.InterfaceC18328p
    public final InterfaceC18328p.a toBuilder() {
        b bVar = new b();
        bVar.m10496h(this);
        return bVar;
    }

    public C8003h(int i10) {
        this.f27534H = -1;
        this.f27539U = (byte) -1;
        this.f27540V = -1;
        this.f27541b = AbstractC18315c.f58871a;
    }

    public C8003h(C18316d c18316d, C18318f c18318f) throws C18322j {
        this.f27534H = -1;
        this.f27539U = (byte) -1;
        this.f27540V = -1;
        m10494k();
        AbstractC18315c.b bVar = new AbstractC18315c.b();
        C18317e c18317eM24383j = C18317e.m24383j(bVar, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iM24369n = c18316d.m24369n();
                    C8011p.c cVarM10517l = null;
                    C7999d.b bVar2 = null;
                    C8014s.b bVarM10532d = null;
                    C8011p.c cVarM10517l2 = null;
                    switch (iM24369n) {
                        case 0:
                            break;
                        case 8:
                            this.f27542c |= 2;
                            this.f27544e = c18316d.m24366k();
                            continue;
                        case 16:
                            this.f27542c |= 4;
                            this.f27545f = c18316d.m24366k();
                            continue;
                        case 26:
                            if ((this.f27542c & 8) == 8) {
                                C8011p c8011p = this.f27546g;
                                c8011p.getClass();
                                cVarM10517l = C8011p.m10517l(c8011p);
                            }
                            C8011p c8011p2 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                            this.f27546g = c8011p2;
                            if (cVarM10517l != null) {
                                cVarM10517l.m10524h(c8011p2);
                                this.f27546g = cVarM10517l.m10523g();
                            }
                            this.f27542c |= 8;
                            continue;
                        case 34:
                            int i11 = (i10 == true ? 1 : 0) & 32;
                            i10 = i10;
                            if (i11 != 32) {
                                this.f27548j = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 32;
                            }
                            this.f27548j.add((C8013r) c18316d.m24362g(C8013r.f27739H, c18318f));
                            continue;
                        case 42:
                            if ((this.f27542c & 32) == 32) {
                                C8011p c8011p3 = this.f27549k;
                                c8011p3.getClass();
                                cVarM10517l2 = C8011p.m10517l(c8011p3);
                            }
                            C8011p c8011p4 = (C8011p) c18316d.m24362g(C8011p.f27666W, c18318f);
                            this.f27549k = c8011p4;
                            if (cVarM10517l2 != null) {
                                cVarM10517l2.m10524h(c8011p4);
                                this.f27549k = cVarM10517l2.m10523g();
                            }
                            this.f27542c |= 32;
                            continue;
                        case 50:
                            int i12 = (i10 == true ? 1 : 0) & 1024;
                            i10 = i10;
                            if (i12 != 1024) {
                                this.f27535L = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1024;
                            }
                            this.f27535L.add((C8015t) c18316d.m24362g(C8015t.f27772y, c18318f));
                            continue;
                        case 56:
                            this.f27542c |= 16;
                            this.f27547h = c18316d.m24366k();
                            continue;
                        case 64:
                            this.f27542c |= 64;
                            this.f27550l = c18316d.m24366k();
                            continue;
                        case 72:
                            this.f27542c |= 1;
                            this.f27543d = c18316d.m24366k();
                            continue;
                        case 82:
                            int i13 = (i10 == true ? 1 : 0) & 256;
                            i10 = i10;
                            if (i13 != 256) {
                                this.f27551x = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 256;
                            }
                            this.f27551x.add((C8011p) c18316d.m24362g(C8011p.f27666W, c18318f));
                            continue;
                        case 88:
                            int i14 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i14 != 512) {
                                this.f27552y = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 512;
                            }
                            this.f27552y.add(Integer.valueOf(c18316d.m24366k()));
                            continue;
                        case 90:
                            int iM24359d = c18316d.m24359d(c18316d.m24366k());
                            int i15 = (i10 == true ? 1 : 0) & 512;
                            i10 = i10;
                            if (i15 != 512) {
                                i10 = i10;
                                if (c18316d.m24357b() > 0) {
                                    this.f27552y = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 512;
                                }
                            }
                            while (c18316d.m24357b() > 0) {
                                this.f27552y.add(Integer.valueOf(c18316d.m24366k()));
                            }
                            c18316d.m24358c(iM24359d);
                            continue;
                        case C13449BR.isPiP /* 242 */:
                            if ((this.f27542c & 128) == 128) {
                                C8014s c8014s = this.f27536M;
                                c8014s.getClass();
                                bVarM10532d = C8014s.m10532d(c8014s);
                            }
                            C8014s c8014s2 = (C8014s) c18316d.m24362g(C8014s.f27761h, c18318f);
                            this.f27536M = c8014s2;
                            if (bVarM10532d != null) {
                                bVarM10532d.m10535g(c8014s2);
                                this.f27536M = bVarM10532d.m10534f();
                            }
                            this.f27542c |= 128;
                            continue;
                        case C13449BR.isProfileEditMode /* 248 */:
                            int i16 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i16 != 4096) {
                                this.f27537Q = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4096;
                            }
                            this.f27537Q.add(Integer.valueOf(c18316d.m24366k()));
                            continue;
                        case C13449BR.isSeeAllInvisible /* 250 */:
                            int iM24359d2 = c18316d.m24359d(c18316d.m24366k());
                            int i17 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i17 != 4096) {
                                i10 = i10;
                                if (c18316d.m24357b() > 0) {
                                    this.f27537Q = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 4096;
                                }
                            }
                            while (c18316d.m24357b() > 0) {
                                this.f27537Q.add(Integer.valueOf(c18316d.m24366k()));
                            }
                            c18316d.m24358c(iM24359d2);
                            continue;
                        case C13449BR.isTableTopPosture /* 258 */:
                            if ((this.f27542c & 256) == 256) {
                                C7999d c7999d = this.f27538T;
                                c7999d.getClass();
                                bVar2 = new C7999d.b();
                                bVar2.m10484g(c7999d);
                            }
                            C7999d c7999d2 = (C7999d) c18316d.m24362g(C7999d.f27480f, c18318f);
                            this.f27538T = c7999d2;
                            if (bVar2 != null) {
                                bVar2.m10484g(c7999d2);
                                this.f27538T = bVar2.m10483f();
                            }
                            this.f27542c |= 256;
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
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f27548j = Collections.unmodifiableList(this.f27548j);
                }
                if (((i10 == true ? 1 : 0) & 1024) == 1024) {
                    this.f27535L = Collections.unmodifiableList(this.f27535L);
                }
                if (((i10 == true ? 1 : 0) & 256) == 256) {
                    this.f27551x = Collections.unmodifiableList(this.f27551x);
                }
                if (((i10 == true ? 1 : 0) & 512) == 512) {
                    this.f27552y = Collections.unmodifiableList(this.f27552y);
                }
                if (((i10 == true ? 1 : 0) & 4096) == 4096) {
                    this.f27537Q = Collections.unmodifiableList(this.f27537Q);
                }
                try {
                    c18317eM24383j.m24384i();
                } catch (IOException unused) {
                } finally {
                    this.f27541b = bVar.m24355c();
                }
                m24424h();
                throw th2;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f27548j = Collections.unmodifiableList(this.f27548j);
        }
        if (((i10 == true ? 1 : 0) & 1024) == 1024) {
            this.f27535L = Collections.unmodifiableList(this.f27535L);
        }
        if (((i10 == true ? 1 : 0) & 256) == 256) {
            this.f27551x = Collections.unmodifiableList(this.f27551x);
        }
        if (((i10 == true ? 1 : 0) & 512) == 512) {
            this.f27552y = Collections.unmodifiableList(this.f27552y);
        }
        if (((i10 == true ? 1 : 0) & 4096) == 4096) {
            this.f27537Q = Collections.unmodifiableList(this.f27537Q);
        }
        try {
            c18317eM24383j.m24384i();
        } catch (IOException unused2) {
        } finally {
            this.f27541b = bVar.m24355c();
        }
        m24424h();
    }
}
