package ad;

import ad.AbstractC8481a;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.EnumC16271g;
import com.google.android.exoplayer2.C16311C;
import p183Ic.C2363h;
import p183Ic.C2364i;
import p183Ic.EnumC2357b;
import p183Ic.InterfaceC2361f;
import p183Ic.InterfaceC2368m;
import p225Kc.AbstractC3271l;
import p315P0.C4569o;
import p327Pc.C4606b;
import p369Rc.AbstractC5091f;
import p369Rc.AbstractC5098m;
import p369Rc.C5094i;
import p369Rc.C5095j;
import p369Rc.C5099n;
import p369Rc.C5101p;
import p369Rc.C5103r;
import p410Tc.C6444e;
import p450Vc.C7175c;
import p450Vc.C7177e;
import p450Vc.C7180h;
import p604dd.C18095c;
import p622ed.C18269b;
import p622ed.C18279l;

/* JADX INFO: renamed from: ad.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8481a<T extends AbstractC8481a<T>> implements Cloneable {

    /* JADX INFO: renamed from: L */
    public boolean f29400L;

    /* JADX INFO: renamed from: M */
    public Resources.Theme f29401M;

    /* JADX INFO: renamed from: Q */
    public boolean f29402Q;

    /* JADX INFO: renamed from: T */
    public boolean f29403T;

    /* JADX INFO: renamed from: V */
    public boolean f29405V;

    /* JADX INFO: renamed from: a */
    public int f29406a;

    /* JADX INFO: renamed from: d */
    public Drawable f29409d;

    /* JADX INFO: renamed from: e */
    public int f29410e;

    /* JADX INFO: renamed from: k */
    public boolean f29415k;

    /* JADX INFO: renamed from: b */
    public AbstractC3271l f29407b = AbstractC3271l.f10972c;

    /* JADX INFO: renamed from: c */
    public EnumC16271g f29408c = EnumC16271g.NORMAL;

    /* JADX INFO: renamed from: f */
    public boolean f29411f = true;

    /* JADX INFO: renamed from: g */
    public int f29412g = -1;

    /* JADX INFO: renamed from: h */
    public int f29413h = -1;

    /* JADX INFO: renamed from: j */
    public InterfaceC2361f f29414j = C18095c.f58249b;

    /* JADX INFO: renamed from: l */
    public boolean f29416l = true;

    /* JADX INFO: renamed from: x */
    public C2364i f29417x = new C2364i();

    /* JADX INFO: renamed from: y */
    public C18269b f29418y = new C18269b();

    /* JADX INFO: renamed from: H */
    public Class<?> f29399H = Object.class;

    /* JADX INFO: renamed from: U */
    public boolean f29404U = true;

    /* JADX INFO: renamed from: m */
    public static boolean m10976m(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    /* JADX INFO: renamed from: A */
    public T mo9556A(boolean z10) {
        if (this.f29402Q) {
            return (T) clone().mo9556A(true);
        }
        this.f29411f = !z10;
        this.f29406a |= 256;
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: B */
    public T mo9557B(Resources.Theme theme) {
        if (this.f29402Q) {
            return (T) clone().mo9557B(theme);
        }
        this.f29401M = theme;
        if (theme != null) {
            this.f29406a |= 32768;
            return (T) mo9578y(C6444e.f21718b, theme);
        }
        this.f29406a &= -32769;
        return (T) m10982w(C6444e.f21718b);
    }

    /* JADX INFO: renamed from: C */
    public T mo9558C(int i10) {
        return (T) mo9578y(C4606b.f15561b, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: D */
    public T mo9559D(InterfaceC2368m<Bitmap> interfaceC2368m) {
        return (T) m10977E(interfaceC2368m, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: E */
    public final T m10977E(InterfaceC2368m<Bitmap> interfaceC2368m, boolean z10) {
        if (this.f29402Q) {
            return (T) clone().m10977E(interfaceC2368m, z10);
        }
        C5101p c5101p = new C5101p(interfaceC2368m, z10);
        m10979G(Bitmap.class, interfaceC2368m, z10);
        m10979G(Drawable.class, c5101p, z10);
        m10979G(BitmapDrawable.class, c5101p, z10);
        m10979G(C7175c.class, new C7177e(interfaceC2368m), z10);
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: F */
    public final AbstractC8481a m10978F(AbstractC5098m abstractC5098m, AbstractC5091f abstractC5091f) {
        if (this.f29402Q) {
            return clone().m10978F(abstractC5098m, abstractC5091f);
        }
        mo9568h(abstractC5098m);
        return mo9559D(abstractC5091f);
    }

    /* JADX INFO: renamed from: G */
    public final <Y> T m10979G(Class<Y> cls, InterfaceC2368m<Y> interfaceC2368m, boolean z10) {
        if (this.f29402Q) {
            return (T) clone().m10979G(cls, interfaceC2368m, z10);
        }
        C4569o.m6866g(interfaceC2368m);
        this.f29418y.put(cls, interfaceC2368m);
        int i10 = this.f29406a;
        this.f29416l = true;
        this.f29406a = 67584 | i10;
        this.f29404U = false;
        if (z10) {
            this.f29406a = i10 | 198656;
            this.f29415k = true;
        }
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: H */
    public AbstractC8481a mo9560H() {
        if (this.f29402Q) {
            return clone().mo9560H();
        }
        this.f29405V = true;
        this.f29406a |= 1048576;
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: a */
    public T mo9562a(AbstractC8481a<?> abstractC8481a) {
        if (this.f29402Q) {
            return (T) clone().mo9562a(abstractC8481a);
        }
        int i10 = abstractC8481a.f29406a;
        if (m10976m(abstractC8481a.f29406a, 1048576)) {
            this.f29405V = abstractC8481a.f29405V;
        }
        if (m10976m(abstractC8481a.f29406a, 4)) {
            this.f29407b = abstractC8481a.f29407b;
        }
        if (m10976m(abstractC8481a.f29406a, 8)) {
            this.f29408c = abstractC8481a.f29408c;
        }
        if (m10976m(abstractC8481a.f29406a, 16)) {
            this.f29409d = abstractC8481a.f29409d;
            this.f29410e = 0;
            this.f29406a &= -33;
        }
        if (m10976m(abstractC8481a.f29406a, 32)) {
            this.f29410e = abstractC8481a.f29410e;
            this.f29409d = null;
            this.f29406a &= -17;
        }
        if (m10976m(abstractC8481a.f29406a, 64)) {
            this.f29406a &= -129;
        }
        if (m10976m(abstractC8481a.f29406a, 128)) {
            this.f29406a &= -65;
        }
        if (m10976m(abstractC8481a.f29406a, 256)) {
            this.f29411f = abstractC8481a.f29411f;
        }
        if (m10976m(abstractC8481a.f29406a, 512)) {
            this.f29413h = abstractC8481a.f29413h;
            this.f29412g = abstractC8481a.f29412g;
        }
        if (m10976m(abstractC8481a.f29406a, 1024)) {
            this.f29414j = abstractC8481a.f29414j;
        }
        if (m10976m(abstractC8481a.f29406a, 4096)) {
            this.f29399H = abstractC8481a.f29399H;
        }
        if (m10976m(abstractC8481a.f29406a, C16311C.ROLE_FLAG_EASY_TO_READ)) {
            this.f29406a &= -16385;
        }
        if (m10976m(abstractC8481a.f29406a, C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK)) {
            this.f29406a &= -8193;
        }
        if (m10976m(abstractC8481a.f29406a, 32768)) {
            this.f29401M = abstractC8481a.f29401M;
        }
        if (m10976m(abstractC8481a.f29406a, C16311C.DEFAULT_BUFFER_SEGMENT_SIZE)) {
            this.f29416l = abstractC8481a.f29416l;
        }
        if (m10976m(abstractC8481a.f29406a, 131072)) {
            this.f29415k = abstractC8481a.f29415k;
        }
        if (m10976m(abstractC8481a.f29406a, C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY)) {
            this.f29418y.putAll(abstractC8481a.f29418y);
            this.f29404U = abstractC8481a.f29404U;
        }
        if (m10976m(abstractC8481a.f29406a, 524288)) {
            this.f29403T = abstractC8481a.f29403T;
        }
        if (!this.f29416l) {
            this.f29418y.clear();
            int i11 = this.f29406a;
            this.f29415k = false;
            this.f29406a = i11 & (-133121);
            this.f29404U = true;
        }
        this.f29406a |= abstractC8481a.f29406a;
        this.f29417x.f7674b.mo2096i(abstractC8481a.f29417x.f7674b);
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: b */
    public T mo9563b() {
        if (this.f29400L && !this.f29402Q) {
            throw new IllegalStateException("You cannot auto lock an already locked options object, try clone() first");
        }
        this.f29402Q = true;
        return (T) mo9571n();
    }

    /* JADX INFO: renamed from: c */
    public T mo9564c() {
        return (T) m10978F(AbstractC5098m.f17338c, new C5094i());
    }

    @Override // 
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public T clone() {
        try {
            T t9 = (T) super.clone();
            C2364i c2364i = new C2364i();
            t9.f29417x = c2364i;
            c2364i.f7674b.mo2096i(this.f29417x.f7674b);
            C18269b c18269b = new C18269b();
            t9.f29418y = c18269b;
            c18269b.putAll(this.f29418y);
            t9.f29400L = false;
            t9.f29402Q = false;
            return t9;
        } catch (CloneNotSupportedException e10) {
            throw new RuntimeException(e10);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof AbstractC8481a) {
            return m10980l((AbstractC8481a) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public T mo9566f(Class<?> cls) {
        if (this.f29402Q) {
            return (T) clone().mo9566f(cls);
        }
        this.f29399H = cls;
        this.f29406a |= 4096;
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: g */
    public T mo9567g(AbstractC3271l abstractC3271l) {
        if (this.f29402Q) {
            return (T) clone().mo9567g(abstractC3271l);
        }
        C4569o.m6867h(abstractC3271l, "Argument must not be null");
        this.f29407b = abstractC3271l;
        this.f29406a |= 4;
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: h */
    public T mo9568h(AbstractC5098m abstractC5098m) {
        C2363h c2363h = AbstractC5098m.f17341f;
        C4569o.m6867h(abstractC5098m, "Argument must not be null");
        return (T) mo9578y(c2363h, abstractC5098m);
    }

    public int hashCode() {
        char[] cArr = C18279l.f58759a;
        return C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(C18279l.m24295h(C18279l.m24294g(this.f29403T ? 1 : 0, C18279l.m24294g(0, C18279l.m24294g(this.f29416l ? 1 : 0, C18279l.m24294g(this.f29415k ? 1 : 0, C18279l.m24294g(this.f29413h, C18279l.m24294g(this.f29412g, C18279l.m24294g(this.f29411f ? 1 : 0, C18279l.m24295h(C18279l.m24294g(0, C18279l.m24295h(C18279l.m24294g(0, C18279l.m24295h(C18279l.m24294g(this.f29410e, C18279l.m24294g(Float.floatToIntBits(1.0f), 17)), this.f29409d)), null)), null)))))))), this.f29407b), this.f29408c), this.f29417x), this.f29418y), this.f29399H), this.f29414j), this.f29401M);
    }

    /* JADX INFO: renamed from: i */
    public T mo9569i(int i10) {
        if (this.f29402Q) {
            return (T) clone().mo9569i(i10);
        }
        this.f29410e = i10;
        int i11 = this.f29406a | 32;
        this.f29409d = null;
        this.f29406a = i11 & (-17);
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: j */
    public T mo9570j(Drawable drawable) {
        if (this.f29402Q) {
            return (T) clone().mo9570j(drawable);
        }
        this.f29409d = drawable;
        int i10 = this.f29406a | 16;
        this.f29410e = 0;
        this.f29406a = i10 & (-33);
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: k */
    public T mo9589k(EnumC2357b enumC2357b) {
        C4569o.m6866g(enumC2357b);
        return (T) mo9578y(C5099n.f17343f, enumC2357b).mo9578y(C7180h.f24472a, enumC2357b);
    }

    /* JADX INFO: renamed from: l */
    public final boolean m10980l(AbstractC8481a<?> abstractC8481a) {
        abstractC8481a.getClass();
        return Float.compare(1.0f, 1.0f) == 0 && this.f29410e == abstractC8481a.f29410e && C18279l.m24289b(this.f29409d, abstractC8481a.f29409d) && this.f29411f == abstractC8481a.f29411f && this.f29412g == abstractC8481a.f29412g && this.f29413h == abstractC8481a.f29413h && this.f29415k == abstractC8481a.f29415k && this.f29416l == abstractC8481a.f29416l && this.f29403T == abstractC8481a.f29403T && this.f29407b.equals(abstractC8481a.f29407b) && this.f29408c == abstractC8481a.f29408c && this.f29417x.equals(abstractC8481a.f29417x) && this.f29418y.equals(abstractC8481a.f29418y) && this.f29399H.equals(abstractC8481a.f29399H) && C18279l.m24289b(this.f29414j, abstractC8481a.f29414j) && C18279l.m24289b(this.f29401M, abstractC8481a.f29401M);
    }

    /* JADX INFO: renamed from: n */
    public T mo9571n() {
        this.f29400L = true;
        return this;
    }

    /* JADX INFO: renamed from: o */
    public AbstractC8481a mo9572o() {
        if (this.f29402Q) {
            return clone().mo9572o();
        }
        this.f29403T = true;
        this.f29406a |= 524288;
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: p */
    public T mo9573p() {
        return (T) m10981s(AbstractC5098m.f17338c, new C5094i());
    }

    /* JADX INFO: renamed from: q */
    public T mo9574q() {
        T t9 = (T) m10981s(AbstractC5098m.f17337b, new C5095j());
        t9.f29404U = true;
        return t9;
    }

    /* JADX INFO: renamed from: r */
    public T mo9575r() {
        T t9 = (T) m10981s(AbstractC5098m.f17336a, new C5103r());
        t9.f29404U = true;
        return t9;
    }

    /* JADX INFO: renamed from: s */
    public final AbstractC8481a m10981s(AbstractC5098m abstractC5098m, AbstractC5091f abstractC5091f) {
        if (this.f29402Q) {
            return clone().m10981s(abstractC5098m, abstractC5091f);
        }
        mo9568h(abstractC5098m);
        return m10977E(abstractC5091f, false);
    }

    /* JADX INFO: renamed from: t */
    public T mo9576t(int i10, int i11) {
        if (this.f29402Q) {
            return (T) clone().mo9576t(i10, i11);
        }
        this.f29413h = i10;
        this.f29412g = i11;
        this.f29406a |= 512;
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: v */
    public T mo9577v(EnumC16271g enumC16271g) {
        if (this.f29402Q) {
            return (T) clone().mo9577v(enumC16271g);
        }
        C4569o.m6867h(enumC16271g, "Argument must not be null");
        this.f29408c = enumC16271g;
        this.f29406a |= 8;
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: w */
    public final T m10982w(C2363h<?> c2363h) {
        if (this.f29402Q) {
            return (T) clone().m10982w(c2363h);
        }
        this.f29417x.f7674b.remove(c2363h);
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: x */
    public final void m10983x() {
        if (this.f29400L) {
            throw new IllegalStateException("You cannot modify locked T, consider clone()");
        }
    }

    /* JADX INFO: renamed from: y */
    public <Y> T mo9578y(C2363h<Y> c2363h, Y y10) {
        if (this.f29402Q) {
            return (T) clone().mo9578y(c2363h, y10);
        }
        C4569o.m6866g(c2363h);
        C4569o.m6866g(y10);
        this.f29417x.f7674b.put(c2363h, y10);
        m10983x();
        return this;
    }

    /* JADX INFO: renamed from: z */
    public T mo9579z(InterfaceC2361f interfaceC2361f) {
        if (this.f29402Q) {
            return (T) clone().mo9579z(interfaceC2361f);
        }
        this.f29414j = interfaceC2361f;
        this.f29406a |= 1024;
        m10983x();
        return this;
    }
}
