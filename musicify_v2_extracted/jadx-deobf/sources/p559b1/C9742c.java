package p559b1;

import bi.C10085x;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p150H.C1787a;
import p438V0.AbstractC7014v;
import p438V0.C6973T;
import p438V0.C6997i0;
import p438V0.C7000k;
import p438V0.C7004m;
import p438V0.C7017y;
import p478X0.C7564a;
import p478X0.C7565b;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: b1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9742c extends AbstractC9748i {

    /* JADX INFO: renamed from: b */
    public float[] f35340b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f35341c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public boolean f35342d = true;

    /* JADX INFO: renamed from: e */
    public long f35343e = C7017y.f23612i;

    /* JADX INFO: renamed from: f */
    public List<? extends AbstractC9746g> f35344f;

    /* JADX INFO: renamed from: g */
    public boolean f35345g;

    /* JADX INFO: renamed from: h */
    public C7000k f35346h;

    /* JADX INFO: renamed from: i */
    public AbstractC19983n f35347i;

    /* JADX INFO: renamed from: j */
    public final a f35348j;

    /* JADX INFO: renamed from: k */
    public String f35349k;

    /* JADX INFO: renamed from: l */
    public float f35350l;

    /* JADX INFO: renamed from: m */
    public float f35351m;

    /* JADX INFO: renamed from: n */
    public float f35352n;

    /* JADX INFO: renamed from: o */
    public float f35353o;

    /* JADX INFO: renamed from: p */
    public float f35354p;

    /* JADX INFO: renamed from: q */
    public float f35355q;

    /* JADX INFO: renamed from: r */
    public float f35356r;

    /* JADX INFO: renamed from: s */
    public boolean f35357s;

    /* JADX INFO: renamed from: b1.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<AbstractC9748i, Unit> {
        public a() {
            super(1);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.n, oi.l] */
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(AbstractC9748i abstractC9748i) {
            AbstractC9748i abstractC9748i2 = abstractC9748i;
            C9742c c9742c = C9742c.this;
            c9742c.m14048g(abstractC9748i2);
            ?? r10 = c9742c.f35347i;
            if (r10 != 0) {
                r10.invoke(abstractC9748i2);
            }
            return Unit.f64582a;
        }
    }

    public C9742c() {
        int i10 = C9751l.f35502a;
        this.f35344f = C10085x.f36819a;
        this.f35345g = true;
        this.f35348j = new a();
        this.f35349k = "";
        this.f35353o = 1.0f;
        this.f35354p = 1.0f;
        this.f35357s = true;
    }

    @Override // p559b1.AbstractC9748i
    /* JADX INFO: renamed from: a */
    public final void mo14043a(InterfaceC7568e interfaceC7568e) {
        if (this.f35357s) {
            float[] fArrM9363a = this.f35340b;
            if (fArrM9363a == null) {
                fArrM9363a = C6973T.m9363a();
                this.f35340b = fArrM9363a;
            } else {
                C6973T.m9366d(fArrM9363a);
            }
            C6973T.m9368f(fArrM9363a, this.f35355q + this.f35351m, this.f35356r + this.f35352n);
            float f10 = this.f35350l;
            if (fArrM9363a.length >= 16) {
                double d10 = ((double) f10) * 0.017453292519943295d;
                float fSin = (float) Math.sin(d10);
                float fCos = (float) Math.cos(d10);
                float f11 = fArrM9363a[0];
                float f12 = fArrM9363a[4];
                float f13 = (fSin * f12) + (fCos * f11);
                float f14 = -fSin;
                float f15 = (f12 * fCos) + (f11 * f14);
                float f16 = fArrM9363a[1];
                float f17 = fArrM9363a[5];
                float f18 = (fSin * f17) + (fCos * f16);
                float f19 = (f17 * fCos) + (f16 * f14);
                float f20 = fArrM9363a[2];
                float f21 = fArrM9363a[6];
                float f22 = (fSin * f21) + (fCos * f20);
                float f23 = (f21 * fCos) + (f20 * f14);
                float f24 = fArrM9363a[3];
                float f25 = fArrM9363a[7];
                float f26 = (fSin * f25) + (fCos * f24);
                fArrM9363a[0] = f13;
                fArrM9363a[1] = f18;
                fArrM9363a[2] = f22;
                fArrM9363a[3] = f26;
                fArrM9363a[4] = f15;
                fArrM9363a[5] = f19;
                fArrM9363a[6] = f23;
                fArrM9363a[7] = (fCos * f25) + (f14 * f24);
            }
            float f27 = this.f35353o;
            float f28 = this.f35354p;
            if (fArrM9363a.length >= 16) {
                fArrM9363a[0] = fArrM9363a[0] * f27;
                fArrM9363a[1] = fArrM9363a[1] * f27;
                fArrM9363a[2] = fArrM9363a[2] * f27;
                fArrM9363a[3] = fArrM9363a[3] * f27;
                fArrM9363a[4] = fArrM9363a[4] * f28;
                fArrM9363a[5] = fArrM9363a[5] * f28;
                fArrM9363a[6] = fArrM9363a[6] * f28;
                fArrM9363a[7] = fArrM9363a[7] * f28;
                fArrM9363a[8] = fArrM9363a[8] * 1.0f;
                fArrM9363a[9] = fArrM9363a[9] * 1.0f;
                fArrM9363a[10] = fArrM9363a[10] * 1.0f;
                fArrM9363a[11] = fArrM9363a[11] * 1.0f;
            }
            C6973T.m9368f(fArrM9363a, -this.f35351m, -this.f35352n);
            this.f35357s = false;
        }
        if (this.f35345g) {
            if (!this.f35344f.isEmpty()) {
                C7000k c7000kM9449a = this.f35346h;
                if (c7000kM9449a == null) {
                    c7000kM9449a = C7004m.m9449a();
                    this.f35346h = c7000kM9449a;
                }
                C9747h.m14062b(this.f35344f, c7000kM9449a);
            }
            this.f35345g = false;
        }
        C7564a.b bVarMo10004E1 = interfaceC7568e.mo10004E1();
        long jM10022d = bVarMo10004E1.m10022d();
        bVarMo10004E1.m10019a().save();
        try {
            C7565b c7565b = bVarMo10004E1.f25717a;
            float[] fArr = this.f35340b;
            if (fArr != null) {
                c7565b.f25720a.m10019a().mo9422q(fArr);
            }
            C7000k c7000k = this.f35346h;
            if (!this.f35344f.isEmpty() && c7000k != null) {
                c7565b.m10031f(c7000k, 1);
            }
            ArrayList arrayList = this.f35341c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC9748i) arrayList.get(i10)).mo14043a(interfaceC7568e);
            }
        } finally {
            C1787a.m3023i(bVarMo10004E1, jM10022d);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, oi.l<b1.i, kotlin.Unit>] */
    @Override // p559b1.AbstractC9748i
    /* JADX INFO: renamed from: b */
    public final InterfaceC21233l<AbstractC9748i, Unit> mo14044b() {
        return this.f35347i;
    }

    @Override // p559b1.AbstractC9748i
    /* JADX INFO: renamed from: d */
    public final void mo14045d(a aVar) {
        this.f35347i = aVar;
    }

    /* JADX INFO: renamed from: e */
    public final void m14046e(int i10, AbstractC9748i abstractC9748i) {
        ArrayList arrayList = this.f35341c;
        if (i10 < arrayList.size()) {
            arrayList.set(i10, abstractC9748i);
        } else {
            arrayList.add(abstractC9748i);
        }
        m14048g(abstractC9748i);
        abstractC9748i.mo14045d(this.f35348j);
        m14063c();
    }

    /* JADX INFO: renamed from: f */
    public final void m14047f(long j10) {
        if (this.f35342d && j10 != 16) {
            long j11 = this.f35343e;
            if (j11 == 16) {
                this.f35343e = j10;
                return;
            }
            int i10 = C9751l.f35502a;
            if (C7017y.m9475h(j11) == C7017y.m9475h(j10) && C7017y.m9474g(j11) == C7017y.m9474g(j10) && C7017y.m9472e(j11) == C7017y.m9472e(j10)) {
                return;
            }
            this.f35342d = false;
            this.f35343e = C7017y.f23612i;
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m14048g(AbstractC9748i abstractC9748i) {
        if (!(abstractC9748i instanceof C9745f)) {
            if (abstractC9748i instanceof C9742c) {
                C9742c c9742c = (C9742c) abstractC9748i;
                if (c9742c.f35342d && this.f35342d) {
                    m14047f(c9742c.f35343e);
                    return;
                } else {
                    this.f35342d = false;
                    this.f35343e = C7017y.f23612i;
                    return;
                }
            }
            return;
        }
        C9745f c9745f = (C9745f) abstractC9748i;
        AbstractC7014v abstractC7014v = c9745f.f35393b;
        if (this.f35342d && abstractC7014v != null) {
            if (abstractC7014v instanceof C6997i0) {
                m14047f(((C6997i0) abstractC7014v).f23578a);
            } else {
                this.f35342d = false;
                this.f35343e = C7017y.f23612i;
            }
        }
        AbstractC7014v abstractC7014v2 = c9745f.f35398g;
        if (this.f35342d && abstractC7014v2 != null) {
            if (abstractC7014v2 instanceof C6997i0) {
                m14047f(((C6997i0) abstractC7014v2).f23578a);
            } else {
                this.f35342d = false;
                this.f35343e = C7017y.f23612i;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VGroup: ");
        sb2.append(this.f35349k);
        ArrayList arrayList = this.f35341c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC9748i abstractC9748i = (AbstractC9748i) arrayList.get(i10);
            sb2.append("\t");
            sb2.append(abstractC9748i.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
