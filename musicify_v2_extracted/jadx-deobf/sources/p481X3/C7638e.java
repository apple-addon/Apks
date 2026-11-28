package p481X3;

import android.view.Surface;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayDeque;
import java.util.List;
import java.util.concurrent.Executor;
import p047C3.C0498L;
import p047C3.C0503Q;
import p047C3.C0505T;
import p047C3.C0552z;
import p112F3.C1255m;
import p174I3.C2226k;
import p533Zf.EnumC8288h;
import p987z3.C25721W;
import p987z3.C25739r;

/* JADX INFO: renamed from: X3.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7638e implements InterfaceC7633J {

    /* JADX INFO: renamed from: a */
    public final C7648o f25925a;

    /* JADX INFO: renamed from: b */
    public final C7649p f25926b;

    /* JADX INFO: renamed from: c */
    public final C7658y f25927c;

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f25928d;

    /* JADX INFO: renamed from: e */
    public Surface f25929e;

    /* JADX INFO: renamed from: f */
    public C25739r f25930f;

    /* JADX INFO: renamed from: g */
    public long f25931g;

    /* JADX INFO: renamed from: h */
    public InterfaceC7633J.a f25932h;

    /* JADX INFO: renamed from: i */
    public Executor f25933i;

    /* JADX INFO: renamed from: j */
    public InterfaceC7647n f25934j;

    /* JADX INFO: renamed from: X3.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a {

        /* JADX INFO: renamed from: a */
        public C25739r f25935a;

        public a() {
        }
    }

    public C7638e(C7648o c7648o, C7649p c7649p, C0503Q c0503q) {
        this.f25925a = c7648o;
        this.f25926b = c7649p;
        c7648o.f26082l = c0503q;
        this.f25927c = new C7658y(new a(), c7648o, c7649p);
        this.f25928d = new ArrayDeque();
        this.f25930f = new C25739r(new C25739r.a());
        this.f25931g = C16311C.TIME_UNSET;
        this.f25932h = InterfaceC7633J.a.f25919a;
        this.f25933i = new ExecutorC7635b();
        this.f25934j = new C7636c();
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: b */
    public final void mo10112b() {
        throw new UnsupportedOperationException();
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: c */
    public final Surface mo10113c() {
        Surface surface = this.f25929e;
        surface.getClass();
        return surface;
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: e */
    public final void mo10114e(long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: f */
    public final void mo10115f() {
        C7658y c7658y = this.f25927c;
        if (c7658y.f26125h == C16311C.TIME_UNSET) {
            c7658y.f26125h = Long.MIN_VALUE;
            c7658y.f26126i = Long.MIN_VALUE;
        }
        c7658y.f26127j = c7658y.f26125h;
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: g */
    public final void mo10116g(List<Object> list) {
        throw new UnsupportedOperationException();
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: h */
    public final boolean mo10117h(boolean z10) {
        return this.f25925a.m10173b(z10);
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: i */
    public final void mo10118i() {
        C7648o c7648o = this.f25925a;
        if (c7648o.f26075e == 0) {
            c7648o.f26075e = 1;
        }
    }

    @Override // p481X3.InterfaceC7633J
    public final boolean isEnded() {
        C7658y c7658y = this.f25927c;
        long j10 = c7658y.f26127j;
        return j10 != C16311C.TIME_UNSET && c7658y.f26126i == j10;
    }

    @Override // p481X3.InterfaceC7633J
    public final boolean isInitialized() {
        return true;
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: j */
    public final void mo10119j(float f10) {
        this.f25925a.m10179h(f10);
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: k */
    public final void mo10120k(C25739r c25739r, long j10, int i10, List list) {
        C1255m.m2211y(list.isEmpty());
        int i11 = c25739r.f88854v;
        C25739r c25739r2 = this.f25930f;
        int i12 = c25739r2.f88854v;
        C7658y c7658y = this.f25927c;
        int i13 = c25739r.f88855w;
        if (i11 != i12 || i13 != c25739r2.f88855w) {
            long j11 = c7658y.f26125h;
            c7658y.f26121d.m921a(j11 == C16311C.TIME_UNSET ? 0L : j11 + 1, new C25721W(i11, i13));
        }
        float f10 = this.f25930f.f88858z;
        float f11 = c25739r.f88858z;
        if (f11 != f10) {
            this.f25925a.m10177f(f11);
        }
        this.f25930f = c25739r;
        if (j10 != this.f25931g) {
            if (c7658y.f26123f.f1831c == 0) {
                c7658y.f26119b.m10176e(i10);
                c7658y.f26129l = j10;
            } else {
                long j12 = c7658y.f26125h;
                c7658y.f26122e.m921a(j12 == C16311C.TIME_UNSET ? -4611686018427387904L : j12 + 1, Long.valueOf(j10));
            }
            this.f25931g = j10;
        }
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: l */
    public final void mo10121l() {
        this.f25926b.m10181b();
        C7648o c7648o = this.f25925a;
        c7648o.f26074d = false;
        c7648o.f26079i = C16311C.TIME_UNSET;
        C7650q c7650q = c7648o.f26072b;
        c7650q.f26095d = false;
        C7650q.a aVar = c7650q.f26094c;
        if (aVar != null) {
            aVar.mo10188b();
        }
        c7650q.m10183a();
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: m */
    public final void mo10122m() {
        this.f25926b.m10181b();
        this.f25925a.m10175d();
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: n */
    public final void mo10123n(int i10) {
        C7650q c7650q = this.f25925a.f26072b;
        if (c7650q.f26101j == i10) {
            return;
        }
        c7650q.f26101j = i10;
        c7650q.m10186d(true);
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: o */
    public final void mo10124o() {
        this.f25929e = null;
        this.f25925a.m10178g(null);
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: p */
    public final void mo10125p(Surface surface, C0498L c0498l) {
        this.f25929e = surface;
        this.f25925a.m10178g(surface);
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: q */
    public final void mo10126q(boolean z10) {
        if (z10) {
            C7648o c7648o = this.f25925a;
            c7648o.f26072b.m10184b();
            c7648o.f26078h = C16311C.TIME_UNSET;
            c7648o.f26076f = C16311C.TIME_UNSET;
            c7648o.f26075e = Math.min(c7648o.f26075e, 1);
            c7648o.f26079i = C16311C.TIME_UNSET;
            c7648o.f26084n = false;
        }
        this.f25926b.m10181b();
        C7658y c7658y = this.f25927c;
        C0552z c0552z = c7658y.f26123f;
        c0552z.f1829a = 0;
        c0552z.f1830b = -1;
        c0552z.f1831c = 0;
        c7658y.f26125h = C16311C.TIME_UNSET;
        c7658y.f26126i = C16311C.TIME_UNSET;
        c7658y.f26127j = C16311C.TIME_UNSET;
        C0505T<Long> c0505t = c7658y.f26122e;
        if (c0505t.m928h() > 0) {
            C1255m.m2200n(c0505t.m928h() > 0);
            while (c0505t.m928h() > 1) {
                c0505t.m925e();
            }
            Long lM925e = c0505t.m925e();
            lM925e.getClass();
            c7658y.f26129l = lM925e.longValue();
        }
        C0505T<C25721W> c0505t2 = c7658y.f26121d;
        if (c0505t2.m928h() > 0) {
            C1255m.m2200n(c0505t2.m928h() > 0);
            while (c0505t2.m928h() > 1) {
                c0505t2.m925e();
            }
            C25721W c25721wM925e = c0505t2.m925e();
            c25721wM925e.getClass();
            c0505t2.m921a(0L, c25721wM925e);
        }
        this.f25928d.clear();
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: r */
    public final boolean mo10127r(long j10, C7642i.a aVar) {
        this.f25928d.add(aVar);
        C7658y c7658y = this.f25927c;
        C0552z c0552z = c7658y.f26123f;
        int i10 = c0552z.f1831c;
        long[] jArr = c0552z.f1832d;
        if (i10 == jArr.length) {
            int length = jArr.length << 1;
            if (length < 0) {
                throw new IllegalStateException();
            }
            long[] jArr2 = new long[length];
            int length2 = jArr.length;
            int i11 = c0552z.f1829a;
            int i12 = length2 - i11;
            System.arraycopy(jArr, i11, jArr2, 0, i12);
            System.arraycopy(c0552z.f1832d, 0, jArr2, i12, i11);
            c0552z.f1829a = 0;
            c0552z.f1830b = c0552z.f1831c - 1;
            c0552z.f1832d = jArr2;
            c0552z.f1833e = length - 1;
        }
        int i13 = (c0552z.f1830b + 1) & c0552z.f1833e;
        c0552z.f1830b = i13;
        c0552z.f1832d[i13] = j10;
        c0552z.f1831c++;
        c7658y.f26125h = j10;
        c7658y.f26127j = C16311C.TIME_UNSET;
        this.f25933i.execute(new RunnableC7637d(this, 0));
        return true;
    }

    @Override // p481X3.InterfaceC7633J
    public final void render(long j10, long j11) throws InterfaceC7633J.c {
        try {
            this.f25927c.m10197a(j10, j11);
        } catch (C2226k e10) {
            throw new InterfaceC7633J.c(e10, this.f25930f);
        }
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: s */
    public final void mo10128s(C7641h c7641h, EnumC8288h enumC8288h) {
        this.f25932h = c7641h;
        this.f25933i = enumC8288h;
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: t */
    public final void mo10129t(InterfaceC7647n interfaceC7647n) {
        this.f25934j = interfaceC7647n;
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: u */
    public final boolean mo10130u(C25739r c25739r) {
        return true;
    }

    @Override // p481X3.InterfaceC7633J
    /* JADX INFO: renamed from: v */
    public final void mo10131v(boolean z10) {
        this.f25925a.m10174c(z10);
    }

    @Override // p481X3.InterfaceC7633J
    public final void release() {
    }
}
