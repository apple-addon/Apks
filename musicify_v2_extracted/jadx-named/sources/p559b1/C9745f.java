package p559b1;

import ai.C8535l;
import ai.EnumC8536m;
import android.graphics.PathMeasure;
import bi.C10085x;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p438V0.AbstractC7014v;
import p438V0.C7000k;
import p438V0.C7002l;
import p438V0.C7004m;
import p438V0.InterfaceC6977X;
import p438V0.InterfaceC6978Y;
import p478X0.C7573j;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: b1.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9745f extends AbstractC9748i {

    /* JADX INFO: renamed from: b */
    public AbstractC7014v f35393b;

    /* JADX INFO: renamed from: c */
    public float f35394c = 1.0f;

    /* JADX INFO: renamed from: d */
    public Object f35395d;

    /* JADX INFO: renamed from: e */
    public float f35396e;

    /* JADX INFO: renamed from: f */
    public float f35397f;

    /* JADX INFO: renamed from: g */
    public AbstractC7014v f35398g;

    /* JADX INFO: renamed from: h */
    public int f35399h;

    /* JADX INFO: renamed from: i */
    public int f35400i;

    /* JADX INFO: renamed from: j */
    public float f35401j;

    /* JADX INFO: renamed from: k */
    public float f35402k;

    /* JADX INFO: renamed from: l */
    public float f35403l;

    /* JADX INFO: renamed from: m */
    public float f35404m;

    /* JADX INFO: renamed from: n */
    public boolean f35405n;

    /* JADX INFO: renamed from: o */
    public boolean f35406o;

    /* JADX INFO: renamed from: p */
    public boolean f35407p;

    /* JADX INFO: renamed from: q */
    public C7573j f35408q;

    /* JADX INFO: renamed from: r */
    public final C7000k f35409r;

    /* JADX INFO: renamed from: s */
    public C7000k f35410s;

    /* JADX INFO: renamed from: t */
    public C7000k f35411t;

    /* JADX INFO: renamed from: u */
    public final Object f35412u;

    /* JADX INFO: renamed from: b1.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21222a<InterfaceC6978Y> {

        /* JADX INFO: renamed from: a */
        public static final a f35413a = new a(0);

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC6978Y invoke() {
            return new C7002l(new PathMeasure());
        }
    }

    public C9745f() {
        int i10 = C9751l.f35502a;
        this.f35395d = C10085x.f36819a;
        this.f35396e = 1.0f;
        this.f35399h = 0;
        this.f35400i = 0;
        this.f35401j = 4.0f;
        this.f35403l = 1.0f;
        this.f35405n = true;
        this.f35406o = true;
        C7000k c7000kM9449a = C7004m.m9449a();
        this.f35409r = c7000kM9449a;
        this.f35410s = c7000kM9449a;
        this.f35412u = C8535l.m11030a(EnumC8536m.NONE, a.f35413a);
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object, java.util.List] */
    @Override // p559b1.AbstractC9748i
    /* JADX INFO: renamed from: a */
    public final void mo14043a(InterfaceC7568e interfaceC7568e) {
        C7573j c7573j;
        if (this.f35405n) {
            C9747h.m14062b(this.f35395d, this.f35409r);
            m14060e();
        } else if (this.f35407p) {
            m14060e();
        }
        this.f35405n = false;
        this.f35407p = false;
        AbstractC7014v abstractC7014v = this.f35393b;
        if (abstractC7014v != null) {
            InterfaceC7568e.m10036A(interfaceC7568e, this.f35410s, abstractC7014v, this.f35394c, null, null, 0, 56);
        }
        AbstractC7014v abstractC7014v2 = this.f35398g;
        if (abstractC7014v2 != null) {
            C7573j c7573j2 = this.f35408q;
            if (this.f35406o || c7573j2 == null) {
                C7573j c7573j3 = new C7573j(this.f35399h, this.f35400i, this.f35397f, this.f35401j, 16);
                this.f35408q = c7573j3;
                this.f35406o = false;
                c7573j = c7573j3;
            } else {
                c7573j = c7573j2;
            }
            InterfaceC7568e.m10036A(interfaceC7568e, this.f35410s, abstractC7014v2, this.f35396e, c7573j, null, 0, 48);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [ai.k, java.lang.Object] */
    /* JADX INFO: renamed from: e */
    public final void m14060e() {
        float f10 = this.f35402k;
        C7000k c7000k = this.f35409r;
        if (f10 == 0.0f && this.f35403l == 1.0f) {
            this.f35410s = c7000k;
            return;
        }
        if (C19981l.m26521c(this.f35410s, c7000k)) {
            this.f35410s = C7004m.m9449a();
        } else {
            int iMo9391I = this.f35410s.mo9391I();
            this.f35410s.mo9396t();
            this.f35410s.mo9401y(iMo9391I);
        }
        ?? r10 = this.f35412u;
        ((InterfaceC6978Y) r10.getValue()).mo9404b(c7000k);
        float length = ((InterfaceC6978Y) r10.getValue()).getLength();
        float f11 = this.f35402k;
        float f12 = this.f35404m;
        float f13 = ((f11 + f12) % 1.0f) * length;
        float f14 = ((this.f35403l + f12) % 1.0f) * length;
        if (f13 <= f14) {
            ((InterfaceC6978Y) r10.getValue()).mo9403a(f13, f14, this.f35410s);
            return;
        }
        C7000k c7000kM9449a = this.f35411t;
        if (c7000kM9449a == null) {
            c7000kM9449a = C7004m.m9449a();
            this.f35411t = c7000kM9449a;
        }
        c7000kM9449a.reset();
        ((InterfaceC6978Y) r10.getValue()).mo9403a(f13, length, c7000kM9449a);
        InterfaceC6977X.m9383B(this.f35410s, c7000kM9449a);
        c7000kM9449a.reset();
        ((InterfaceC6978Y) r10.getValue()).mo9403a(0.0f, f14, c7000kM9449a);
        InterfaceC6977X.m9383B(this.f35410s, c7000kM9449a);
    }

    public final String toString() {
        return this.f35409r.toString();
    }
}
