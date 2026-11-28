package p015ad;

import Ic.f;
import Ic.h;
import Ic.i;
import Ic.m;
import Kc.l;
import P0.o;
import Rc.j;
import Rc.n;
import Rc.p;
import Rc.r;
import Tc.e;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.g;
import com.google.android.exoplayer2.C;
import p015ad.a;
import p081dd.c;
import p103ed.b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T extends a<T>> implements Cloneable {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f28989L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public Resources.Theme f28990M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f28991Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public boolean f28992T;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public boolean f28994V;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f28995a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f28998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f28999e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f29004k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l f28996b = l.f10848c;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g f28997c = g.NORMAL;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f29000f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f29001g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f29002h = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f29003j = c.f56743b;
    public boolean l = true;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public i f29005x = new i();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public b f29006y = new b();

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Class<?> f28988H = Object.class;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public boolean f28993U = true;

    public static boolean m(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public T A(boolean z10) {
        if (this.f28991Q) {
            return (T) clone().A(true);
        }
        this.f29000f = !z10;
        this.f28995a |= 256;
        x();
        return this;
    }

    public T B(Resources.Theme theme) {
        if (this.f28991Q) {
            return (T) clone().B(theme);
        }
        this.f28990M = theme;
        if (theme != null) {
            this.f28995a |= 32768;
            return (T) y(e.f21452b, theme);
        }
        this.f28995a &= -32769;
        return (T) w(e.f21452b);
    }

    public T C(int i10) {
        return (T) y(Pc.b.f15371b, Integer.valueOf(i10));
    }

    public T D(m<Bitmap> mVar) {
        return (T) E(mVar, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final T E(m<Bitmap> mVar, boolean z10) {
        if (this.f28991Q) {
            return (T) clone().E(mVar, z10);
        }
        p pVar = new p(mVar, z10);
        G(Bitmap.class, mVar, z10);
        G(Drawable.class, pVar, z10);
        G(BitmapDrawable.class, pVar, z10);
        G(Vc.c.class, new Vc.e(mVar), z10);
        x();
        return this;
    }

    public final a F(Rc.m mVar, Rc.f fVar) {
        if (this.f28991Q) {
            return clone().F(mVar, fVar);
        }
        h(mVar);
        return D(fVar);
    }

    public final <Y> T G(Class<Y> cls, m<Y> mVar, boolean z10) {
        if (this.f28991Q) {
            return (T) clone().G(cls, mVar, z10);
        }
        o.g(mVar);
        this.f29006y.put(cls, mVar);
        int i10 = this.f28995a;
        this.l = true;
        this.f28995a = 67584 | i10;
        this.f28993U = false;
        if (z10) {
            this.f28995a = i10 | 198656;
            this.f29004k = true;
        }
        x();
        return this;
    }

    public a H() {
        if (this.f28991Q) {
            return clone().H();
        }
        this.f28994V = true;
        this.f28995a |= 1048576;
        x();
        return this;
    }

    public T a(a<?> aVar) {
        if (this.f28991Q) {
            return (T) clone().a(aVar);
        }
        int i10 = aVar.f28995a;
        if (m(aVar.f28995a, 1048576)) {
            this.f28994V = aVar.f28994V;
        }
        if (m(aVar.f28995a, 4)) {
            this.f28996b = aVar.f28996b;
        }
        if (m(aVar.f28995a, 8)) {
            this.f28997c = aVar.f28997c;
        }
        if (m(aVar.f28995a, 16)) {
            this.f28998d = aVar.f28998d;
            this.f28999e = 0;
            this.f28995a &= -33;
        }
        if (m(aVar.f28995a, 32)) {
            this.f28999e = aVar.f28999e;
            this.f28998d = null;
            this.f28995a &= -17;
        }
        if (m(aVar.f28995a, 64)) {
            this.f28995a &= -129;
        }
        if (m(aVar.f28995a, 128)) {
            this.f28995a &= -65;
        }
        if (m(aVar.f28995a, 256)) {
            this.f29000f = aVar.f29000f;
        }
        if (m(aVar.f28995a, 512)) {
            this.f29002h = aVar.f29002h;
            this.f29001g = aVar.f29001g;
        }
        if (m(aVar.f28995a, 1024)) {
            this.f29003j = aVar.f29003j;
        }
        if (m(aVar.f28995a, 4096)) {
            this.f28988H = aVar.f28988H;
        }
        if (m(aVar.f28995a, C.ROLE_FLAG_EASY_TO_READ)) {
            this.f28995a &= -16385;
        }
        if (m(aVar.f28995a, C.ROLE_FLAG_HAS_CHAPTER_TRACK)) {
            this.f28995a &= -8193;
        }
        if (m(aVar.f28995a, 32768)) {
            this.f28990M = aVar.f28990M;
        }
        if (m(aVar.f28995a, C.DEFAULT_BUFFER_SEGMENT_SIZE)) {
            this.l = aVar.l;
        }
        if (m(aVar.f28995a, 131072)) {
            this.f29004k = aVar.f29004k;
        }
        if (m(aVar.f28995a, C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY)) {
            this.f29006y.putAll(aVar.f29006y);
            this.f28993U = aVar.f28993U;
        }
        if (m(aVar.f28995a, 524288)) {
            this.f28992T = aVar.f28992T;
        }
        if (!this.l) {
            this.f29006y.clear();
            int i11 = this.f28995a;
            this.f29004k = false;
            this.f28995a = i11 & (-133121);
            this.f28993U = true;
        }
        this.f28995a |= aVar.f28995a;
        this.f29005x.f7594b.i(aVar.f29005x.f7594b);
        x();
        return this;
    }

    public T b() {
        if (this.f28989L && !this.f28991Q) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f28991Q = true;
        return (T) n();
    }

    public T c() {
        return (T) F(Rc.m.f17120c, new Rc.i());
    }

    @Override // 
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t9 = (T) super.clone();
            i iVar = new i();
            t9.f29005x = iVar;
            iVar.f7594b.i(this.f29005x.f7594b);
            b bVar = new b();
            t9.f29006y = bVar;
            bVar.putAll(this.f29006y);
            t9.f28989L = false;
            t9.f28991Q = false;
            return t9;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            return l((a) obj);
        }
        return false;
    }

    public T f(Class<?> cls) {
        if (this.f28991Q) {
            return (T) clone().f(cls);
        }
        this.f28988H = cls;
        this.f28995a |= 4096;
        x();
        return this;
    }

    public T g(l lVar) {
        if (this.f28991Q) {
            return (T) clone().g(lVar);
        }
        o.h(lVar, "Argument must not be null");
        this.f28996b = lVar;
        this.f28995a |= 4;
        x();
        return this;
    }

    public T h(Rc.m mVar) {
        h hVar = Rc.m.f17123f;
        o.h(mVar, "Argument must not be null");
        return (T) y(hVar, mVar);
    }

    public int hashCode() {
        char[] cArr = p103ed.l.f57242a;
        return p103ed.l.h(p103ed.l.h(p103ed.l.h(p103ed.l.h(p103ed.l.h(p103ed.l.h(p103ed.l.h(p103ed.l.g(this.f28992T ? 1 : 0, p103ed.l.g(0, p103ed.l.g(this.l ? 1 : 0, p103ed.l.g(this.f29004k ? 1 : 0, p103ed.l.g(this.f29002h, p103ed.l.g(this.f29001g, p103ed.l.g(this.f29000f ? 1 : 0, p103ed.l.h(p103ed.l.g(0, p103ed.l.h(p103ed.l.g(0, p103ed.l.h(p103ed.l.g(this.f28999e, p103ed.l.g(Float.floatToIntBits(1.0f), 17)), this.f28998d)), null)), null)))))))), this.f28996b), this.f28997c), this.f29005x), this.f29006y), this.f28988H), this.f29003j), this.f28990M);
    }

    public T i(int i10) {
        if (this.f28991Q) {
            return (T) clone().i(i10);
        }
        this.f28999e = i10;
        int i11 = this.f28995a | 32;
        this.f28998d = null;
        this.f28995a = i11 & (-17);
        x();
        return this;
    }

    public T j(Drawable drawable) {
        if (this.f28991Q) {
            return (T) clone().j(drawable);
        }
        this.f28998d = drawable;
        int i10 = this.f28995a | 16;
        this.f28999e = 0;
        this.f28995a = i10 & (-33);
        x();
        return this;
    }

    public T k(Ic.b bVar) {
        o.g(bVar);
        return (T) y(n.f17125f, bVar).y(Vc.h.f24153a, bVar);
    }

    public final boolean l(a<?> aVar) {
        aVar.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && this.f28999e == aVar.f28999e && p103ed.l.b(this.f28998d, aVar.f28998d) && this.f29000f == aVar.f29000f && this.f29001g == aVar.f29001g && this.f29002h == aVar.f29002h && this.f29004k == aVar.f29004k && this.l == aVar.l && this.f28992T == aVar.f28992T && this.f28996b.equals(aVar.f28996b) && this.f28997c == aVar.f28997c && this.f29005x.equals(aVar.f29005x) && this.f29006y.equals(aVar.f29006y) && this.f28988H.equals(aVar.f28988H) && p103ed.l.b(this.f29003j, aVar.f29003j) && p103ed.l.b(this.f28990M, aVar.f28990M);
    }

    public T n() {
        this.f28989L = true;
        return this;
    }

    public a o() {
        if (this.f28991Q) {
            return clone().o();
        }
        this.f28992T = true;
        this.f28995a |= 524288;
        x();
        return this;
    }

    public T p() {
        return (T) s(Rc.m.f17120c, new Rc.i());
    }

    public T q() {
        T t9 = (T) s(Rc.m.f17119b, new j());
        t9.f28993U = true;
        return t9;
    }

    public T r() {
        T t9 = (T) s(Rc.m.f17118a, new r());
        t9.f28993U = true;
        return t9;
    }

    public final a s(Rc.m mVar, Rc.f fVar) {
        if (this.f28991Q) {
            return clone().s(mVar, fVar);
        }
        h(mVar);
        return E(fVar, false);
    }

    public T t(int i10, int i11) {
        if (this.f28991Q) {
            return (T) clone().t(i10, i11);
        }
        this.f29002h = i10;
        this.f29001g = i11;
        this.f28995a |= 512;
        x();
        return this;
    }

    public T v(g gVar) {
        if (this.f28991Q) {
            return (T) clone().v(gVar);
        }
        o.h(gVar, "Argument must not be null");
        this.f28997c = gVar;
        this.f28995a |= 8;
        x();
        return this;
    }

    public final T w(h<?> hVar) {
        if (this.f28991Q) {
            return (T) clone().w(hVar);
        }
        this.f29005x.f7594b.remove(hVar);
        x();
        return this;
    }

    public final void x() {
        if (this.f28989L) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    public <Y> T y(h<Y> hVar, Y y10) {
        if (this.f28991Q) {
            return (T) clone().y(hVar, y10);
        }
        o.g(hVar);
        o.g(y10);
        this.f29005x.f7594b.put(hVar, y10);
        x();
        return this;
    }

    public T z(f fVar) {
        if (this.f28991Q) {
            return (T) clone().z(fVar);
        }
        this.f29003j = fVar;
        this.f28995a |= 1024;
        x();
        return this;
    }
}
