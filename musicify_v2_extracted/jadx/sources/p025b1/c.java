package p025b1;

import H.C1151a;
import V0.AbstractC2555v;
import V0.C2545k;
import V0.C2547m;
import V0.C2558y;
import V0.T;
import V0.i0;
import X0.b;
import X0.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p042bi.x;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float[] f34802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f34803c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f34804d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f34805e = C2558y.f23311i;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List<? extends g> f34806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f34807g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C2545k f34808h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public n f34809i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f34810j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f34811k;
    public float l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f34812m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f34813n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f34814o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f34815p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f34816q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f34817r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f34818s;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends n implements l<i, Unit> {
        public a() {
            super(1);
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.jvm.internal.n, oi.l] */
        @Override // p308oi.l
        public final Unit invoke(i iVar) {
            i iVar2 = iVar;
            c cVar = c.this;
            cVar.g(iVar2);
            ?? r10 = cVar.f34809i;
            if (r10 != 0) {
                r10.invoke(iVar2);
            }
            return Unit.f62964a;
        }
    }

    public c() {
        int i10 = l.f34960a;
        this.f34806f = x.f36258a;
        this.f34807g = true;
        this.f34810j = new a();
        this.f34811k = "";
        this.f34814o = 1.0f;
        this.f34815p = 1.0f;
        this.f34818s = true;
    }

    @Override // p025b1.i
    public final void a(e eVar) {
        if (this.f34818s) {
            float[] fArrA = this.f34802b;
            if (fArrA == null) {
                fArrA = T.a();
                this.f34802b = fArrA;
            } else {
                T.d(fArrA);
            }
            T.f(fArrA, this.f34816q + this.f34812m, this.f34817r + this.f34813n);
            float f10 = this.l;
            if (fArrA.length >= 16) {
                double d10 = ((double) f10) * 0.017453292519943295d;
                float fSin = (float) Math.sin(d10);
                float fCos = (float) Math.cos(d10);
                float f11 = fArrA[0];
                float f12 = fArrA[4];
                float f13 = (fSin * f12) + (fCos * f11);
                float f14 = -fSin;
                float f15 = (f12 * fCos) + (f11 * f14);
                float f16 = fArrA[1];
                float f17 = fArrA[5];
                float f18 = (fSin * f17) + (fCos * f16);
                float f19 = (f17 * fCos) + (f16 * f14);
                float f20 = fArrA[2];
                float f21 = fArrA[6];
                float f22 = (fSin * f21) + (fCos * f20);
                float f23 = (f21 * fCos) + (f20 * f14);
                float f24 = fArrA[3];
                float f25 = fArrA[7];
                float f26 = (fSin * f25) + (fCos * f24);
                fArrA[0] = f13;
                fArrA[1] = f18;
                fArrA[2] = f22;
                fArrA[3] = f26;
                fArrA[4] = f15;
                fArrA[5] = f19;
                fArrA[6] = f23;
                fArrA[7] = (fCos * f25) + (f14 * f24);
            }
            float f27 = this.f34814o;
            float f28 = this.f34815p;
            if (fArrA.length >= 16) {
                fArrA[0] = fArrA[0] * f27;
                fArrA[1] = fArrA[1] * f27;
                fArrA[2] = fArrA[2] * f27;
                fArrA[3] = fArrA[3] * f27;
                fArrA[4] = fArrA[4] * f28;
                fArrA[5] = fArrA[5] * f28;
                fArrA[6] = fArrA[6] * f28;
                fArrA[7] = fArrA[7] * f28;
                fArrA[8] = fArrA[8] * 1.0f;
                fArrA[9] = fArrA[9] * 1.0f;
                fArrA[10] = fArrA[10] * 1.0f;
                fArrA[11] = fArrA[11] * 1.0f;
            }
            T.f(fArrA, -this.f34812m, -this.f34813n);
            this.f34818s = false;
        }
        if (this.f34807g) {
            if (!this.f34806f.isEmpty()) {
                C2545k c2545kA = this.f34808h;
                if (c2545kA == null) {
                    c2545kA = C2547m.a();
                    this.f34808h = c2545kA;
                }
                h.b(this.f34806f, c2545kA);
            }
            this.f34807g = false;
        }
        X0.a.b bVarE1 = eVar.E1();
        long jD = bVarE1.d();
        bVarE1.a().save();
        try {
            b bVar = bVarE1.f25374a;
            float[] fArr = this.f34802b;
            if (fArr != null) {
                bVar.f25377a.a().q(fArr);
            }
            C2545k c2545k = this.f34808h;
            if (!this.f34806f.isEmpty() && c2545k != null) {
                bVar.f(c2545k, 1);
            }
            ArrayList arrayList = this.f34803c;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((i) arrayList.get(i10)).a(eVar);
            }
        } finally {
            C1151a.i(bVarE1, jD);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [kotlin.jvm.internal.n, oi.l<b1.i, kotlin.Unit>] */
    @Override // p025b1.i
    public final l<i, Unit> b() {
        return this.f34809i;
    }

    @Override // p025b1.i
    public final void d(a aVar) {
        this.f34809i = aVar;
    }

    public final void e(int i10, i iVar) {
        ArrayList arrayList = this.f34803c;
        if (i10 < arrayList.size()) {
            arrayList.set(i10, iVar);
        } else {
            arrayList.add(iVar);
        }
        g(iVar);
        iVar.d(this.f34810j);
        c();
    }

    public final void f(long j10) {
        if (this.f34804d && j10 != 16) {
            long j11 = this.f34805e;
            if (j11 == 16) {
                this.f34805e = j10;
                return;
            }
            int i10 = l.f34960a;
            if (C2558y.h(j11) == C2558y.h(j10) && C2558y.g(j11) == C2558y.g(j10) && C2558y.e(j11) == C2558y.e(j10)) {
                return;
            }
            this.f34804d = false;
            this.f34805e = C2558y.f23311i;
        }
    }

    public final void g(i iVar) {
        if (!(iVar instanceof f)) {
            if (iVar instanceof c) {
                c cVar = (c) iVar;
                if (cVar.f34804d && this.f34804d) {
                    f(cVar.f34805e);
                    return;
                } else {
                    this.f34804d = false;
                    this.f34805e = C2558y.f23311i;
                    return;
                }
            }
            return;
        }
        f fVar = (f) iVar;
        AbstractC2555v abstractC2555v = fVar.f34853b;
        if (this.f34804d && abstractC2555v != null) {
            if (abstractC2555v instanceof i0) {
                f(((i0) abstractC2555v).f23277a);
            } else {
                this.f34804d = false;
                this.f34805e = C2558y.f23311i;
            }
        }
        AbstractC2555v abstractC2555v2 = fVar.f34858g;
        if (this.f34804d && abstractC2555v2 != null) {
            if (abstractC2555v2 instanceof i0) {
                f(((i0) abstractC2555v2).f23277a);
            } else {
                this.f34804d = false;
                this.f34805e = C2558y.f23311i;
            }
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("VGroup: ");
        sb2.append(this.f34811k);
        ArrayList arrayList = this.f34803c;
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            i iVar = (i) arrayList.get(i10);
            sb2.append("\t");
            sb2.append(iVar.toString());
            sb2.append("\n");
        }
        return sb2.toString();
    }
}
