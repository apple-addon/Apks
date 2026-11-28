package p984z0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0212c;
import p048C4.C0558f;
import p108F.C1180G;
import p108F.C1188O;
import p151H0.C1854j;
import p151H0.C1860p;
import p253M0.AbstractC3574g;
import p253M0.AbstractC3591x;
import p253M0.AbstractC3592y;
import p253M0.C3581n;
import p253M0.InterfaceC3590w;
import p558b0.C9609J0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: z0.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25538M<T> extends AbstractC3591x implements InterfaceC25540N<T> {

    /* JADX INFO: renamed from: b */
    public final InterfaceC21222a<T> f87802b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC25624t1<T> f87803c;

    /* JADX INFO: renamed from: d */
    public a<T> f87804d = new a<>(C3581n.m5537j().mo5487g());

    /* JADX INFO: renamed from: z0.M$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<T> extends AbstractC3592y {

        /* JADX INFO: renamed from: h */
        public static final Object f87805h = new Object();

        /* JADX INFO: renamed from: c */
        public long f87806c;

        /* JADX INFO: renamed from: d */
        public int f87807d;

        /* JADX INFO: renamed from: e */
        public C1180G f87808e;

        /* JADX INFO: renamed from: f */
        public Object f87809f;

        /* JADX INFO: renamed from: g */
        public int f87810g;

        public a(long j10) {
            super(j10);
            C1180G<Object> c1180g = C1188O.f3535a;
            C19981l.m26523e(c1180g, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
            this.f87808e = c1180g;
            this.f87809f = f87805h;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: a */
        public final void mo5571a(AbstractC3592y abstractC3592y) {
            C19981l.m26523e(abstractC3592y, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
            a aVar = (a) abstractC3592y;
            this.f87808e = aVar.f87808e;
            this.f87809f = aVar.f87809f;
            this.f87810g = aVar.f87810g;
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: b */
        public final AbstractC3592y mo5572b() {
            return new a(C3581n.m5537j().mo5487g());
        }

        @Override // p253M0.AbstractC3592y
        /* JADX INFO: renamed from: c */
        public final AbstractC3592y mo5573c(long j10) {
            return new a(j10);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m31701d(C25538M c25538m, AbstractC3574g abstractC3574g) {
            boolean z10;
            boolean z11;
            Object obj = C3581n.f12048c;
            synchronized (obj) {
                z10 = true;
                z11 = (this.f87806c == abstractC3574g.mo5487g() && this.f87807d == abstractC3574g.mo5488h()) ? false : true;
            }
            if (this.f87809f == f87805h || (z11 && this.f87810g != m31702e(c25538m, abstractC3574g))) {
                z10 = false;
            }
            if (!z10 || !z11) {
                return z10;
            }
            synchronized (obj) {
                this.f87806c = abstractC3574g.mo5487g();
                this.f87807d = abstractC3574g.mo5488h();
                Unit unit = Unit.f64582a;
            }
            return z10;
        }

        /* JADX WARN: Code duplicated, block: B:53:0x00e3 A[LOOP:4: B:52:0x00e1->B:53:0x00e3, LOOP_END] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r15v1 */
        /* JADX WARN: Type inference failed for: r15v2, types: [int] */
        /* JADX WARN: Type inference failed for: r15v4 */
        /* JADX WARN: Type inference failed for: r16v11, types: [int] */
        /* JADX INFO: renamed from: e */
        public final int m31702e(C25538M c25538m, AbstractC3574g abstractC3574g) throws Throwable {
            C1180G c1180g;
            int iIdentityHashCode;
            T[] tArr;
            int i10;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15;
            AbstractC3592y abstractC3592yM5536i;
            int i16 = 1;
            synchronized (C3581n.f12048c) {
                c1180g = this.f87808e;
            }
            boolean z10 = false;
            int i17 = 7;
            if (!(c1180g.f3534e != 0)) {
                return 7;
            }
            C0212c c0212cM1090e = C0558f.m1090e();
            T[] tArr2 = c0212cM1090e.f732a;
            int i18 = c0212cM1090e.f734c;
            for (int i19 = 0; i19 < i18; i19++) {
                ((InterfaceC25542O) tArr2[i19]).start();
            }
            try {
                Object[] objArr = c1180g.f3531b;
                int[] iArr = c1180g.f3532c;
                long[] jArr = c1180g.f3530a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i20 = 0;
                    iIdentityHashCode = 7;
                    while (true) {
                        long j10 = jArr[i20];
                        if ((((~j10) << i17) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i21 = 8;
                            int i22 = 8 - ((~(i20 - length)) >>> 31);
                            for (?? r15 = z10; r15 < i22; r15++) {
                                if ((j10 & 255) < 128) {
                                    ?? r16 = (i20 << 3) + r15;
                                    i14 = i17;
                                    i15 = i21;
                                    InterfaceC3590w interfaceC3590w = (InterfaceC3590w) objArr[r16];
                                    if (iArr[r16] != i16) {
                                        i16 = i16;
                                    } else {
                                        if (interfaceC3590w instanceof C25538M) {
                                            C25538M c25538m2 = (C25538M) interfaceC3590w;
                                            abstractC3592yM5536i = c25538m2.m31699n((a) C3581n.m5536i(c25538m2.f87804d, abstractC3574g), abstractC3574g, z10, c25538m2.f87802b);
                                        } else {
                                            abstractC3592yM5536i = C3581n.m5536i(interfaceC3590w.mo5552L(), abstractC3574g);
                                        }
                                        iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(abstractC3592yM5536i)) * 31) + Long.hashCode(abstractC3592yM5536i.f12096a);
                                    }
                                } else {
                                    i16 = i16;
                                    i14 = i17;
                                    i15 = i21;
                                }
                                try {
                                    j10 >>= i15;
                                    i17 = i14;
                                    i21 = i15;
                                    i16 = i16;
                                    z10 = false;
                                } catch (Throwable th2) {
                                    th = th2;
                                    T[] tArr3 = c0212cM1090e.f732a;
                                    int i23 = c0212cM1090e.f734c;
                                    for (int i24 = 0; i24 < i23; i24++) {
                                        ((InterfaceC25542O) tArr3[i24]).mo5569a();
                                    }
                                    throw th;
                                }
                            }
                            i12 = i16;
                            i13 = i17;
                            if (i22 != i21) {
                                break;
                            }
                        } else {
                            i12 = i16;
                            i13 = i17;
                        }
                        if (i20 != length) {
                            i20++;
                            i17 = i13;
                            i16 = i12;
                            z10 = false;
                        } else {
                            i17 = iIdentityHashCode;
                        }
                    }
                    Unit unit = Unit.f64582a;
                    tArr = c0212cM1090e.f732a;
                    i10 = c0212cM1090e.f734c;
                    for (i11 = 0; i11 < i10; i11++) {
                        ((InterfaceC25542O) tArr[i11]).mo5569a();
                    }
                    return iIdentityHashCode;
                }
                iIdentityHashCode = i17;
                Unit unit2 = Unit.f64582a;
                tArr = c0212cM1090e.f732a;
                i10 = c0212cM1090e.f734c;
                while (i11 < i10) {
                    ((InterfaceC25542O) tArr[i11]).mo5569a();
                }
                return iIdentityHashCode;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C25538M(InterfaceC21222a<? extends T> interfaceC21222a, InterfaceC25624t1<T> interfaceC25624t1) {
        this.f87802b = interfaceC21222a;
        this.f87803c = interfaceC25624t1;
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: L */
    public final AbstractC3592y mo5552L() {
        return this.f87804d;
    }

    @Override // p984z0.InterfaceC25540N
    /* JADX INFO: renamed from: b */
    public final InterfaceC25624t1<T> mo31698b() {
        return this.f87803c;
    }

    @Override // p253M0.InterfaceC3590w
    /* JADX INFO: renamed from: d */
    public final void mo5553d(AbstractC3592y abstractC3592y) {
        this.f87804d = (a) abstractC3592y;
    }

    @Override // p984z0.InterfaceC25516D1
    public final T getValue() {
        InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = C3581n.m5537j().mo5485e();
        if (interfaceC21233lMo5485e != null) {
            interfaceC21233lMo5485e.invoke(this);
        }
        AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
        return (T) m31699n((a) C3581n.m5536i(this.f87804d, abstractC3574gM5537j), abstractC3574gM5537j, true, this.f87802b).f87809f;
    }

    /* JADX INFO: renamed from: n */
    public final a<T> m31699n(a<T> aVar, AbstractC3574g abstractC3574g, boolean z10, InterfaceC21222a<? extends T> interfaceC21222a) throws Throwable {
        int i10;
        a<T> aVar2;
        InterfaceC25624t1<T> interfaceC25624t1;
        int i11;
        boolean z11 = true;
        int i12 = 0;
        if (aVar.m31701d(this, abstractC3574g)) {
            if (z10) {
                C0212c c0212cM1090e = C0558f.m1090e();
                T[] tArr = c0212cM1090e.f732a;
                int i13 = c0212cM1090e.f734c;
                for (int i14 = 0; i14 < i13; i14++) {
                    ((InterfaceC25542O) tArr[i14]).start();
                }
                try {
                    C1180G c1180g = aVar.f87808e;
                    C1860p<C1854j> c1860p = C25627u1.f88102a;
                    C1854j c1854jM3087a = c1860p.m3087a();
                    if (c1854jM3087a == null) {
                        c1854jM3087a = new C1854j(0);
                        c1860p.m3088b(c1854jM3087a);
                    }
                    int i15 = c1854jM3087a.f5992a;
                    Object[] objArr = c1180g.f3531b;
                    int[] iArr = c1180g.f3532c;
                    long[] jArr = c1180g.f3530a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i16 = 0;
                        while (true) {
                            long j10 = jArr[i16];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i17 = 8;
                                int i18 = 8 - ((~(i16 - length)) >>> 31);
                                int i19 = i12;
                                while (i19 < i18) {
                                    if ((j10 & 255) < 128) {
                                        int i20 = (i16 << 3) + i19;
                                        try {
                                            InterfaceC3590w interfaceC3590w = (InterfaceC3590w) objArr[i20];
                                            i11 = i17;
                                            c1854jM3087a.f5992a = i15 + iArr[i20];
                                            InterfaceC21233l<Object, Unit> interfaceC21233lMo5485e = abstractC3574g.mo5485e();
                                            if (interfaceC21233lMo5485e != null) {
                                                interfaceC21233lMo5485e.invoke(interfaceC3590w);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            T[] tArr2 = c0212cM1090e.f732a;
                                            int i21 = c0212cM1090e.f734c;
                                            for (int i22 = 0; i22 < i21; i22++) {
                                                ((InterfaceC25542O) tArr2[i22]).mo5569a();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        i11 = i17;
                                    }
                                    j10 >>= i11;
                                    i19++;
                                    i17 = i11;
                                }
                                if (i18 != i17) {
                                    break;
                                }
                            }
                            if (i16 == length) {
                                break;
                            }
                            i16++;
                            z11 = z11;
                            i12 = 0;
                        }
                    }
                    c1854jM3087a.f5992a = i15;
                    Unit unit = Unit.f64582a;
                    T[] tArr3 = c0212cM1090e.f732a;
                    int i23 = c0212cM1090e.f734c;
                    for (int i24 = 0; i24 < i23; i24++) {
                        ((InterfaceC25542O) tArr3[i24]).mo5569a();
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            return aVar;
        }
        C1180G c1180g2 = new C1180G((Object) null);
        C1860p<C1854j> c1860p2 = C25627u1.f88102a;
        C1854j c1854jM3087a2 = c1860p2.m3087a();
        if (c1854jM3087a2 == null) {
            i10 = 0;
            c1854jM3087a2 = new C1854j(0);
            c1860p2.m3088b(c1854jM3087a2);
        } else {
            i10 = 0;
        }
        int i25 = c1854jM3087a2.f5992a;
        C0212c c0212cM1090e2 = C0558f.m1090e();
        T[] tArr4 = c0212cM1090e2.f732a;
        int i26 = c0212cM1090e2.f734c;
        for (int i27 = i10; i27 < i26; i27++) {
            ((InterfaceC25542O) tArr4[i27]).start();
        }
        try {
            c1854jM3087a2.f5992a = i25 + 1;
            Object objM5513c = AbstractC3574g.a.m5513c(new C9609J0(this, c1854jM3087a2, c1180g2, i25, 1), interfaceC21222a);
            c1854jM3087a2.f5992a = i25;
            T[] tArr5 = c0212cM1090e2.f732a;
            int i28 = c0212cM1090e2.f734c;
            for (int i29 = i10; i29 < i28; i29++) {
                ((InterfaceC25542O) tArr5[i29]).mo5569a();
            }
            Object obj = C3581n.f12048c;
            synchronized (obj) {
                try {
                    AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
                    Object obj2 = aVar.f87809f;
                    if (obj2 == a.f87805h || (interfaceC25624t1 = this.f87803c) == null || !interfaceC25624t1.mo26594a((T) objM5513c, (T) obj2)) {
                        a<T> aVar3 = this.f87804d;
                        synchronized (obj) {
                            AbstractC3592y abstractC3592yM5540m = C3581n.m5540m(aVar3, this);
                            abstractC3592yM5540m.mo5571a(aVar3);
                            abstractC3592yM5540m.f12096a = abstractC3574gM5537j.mo5487g();
                            aVar2 = (a) abstractC3592yM5540m;
                            aVar2.f87808e = c1180g2;
                            aVar2.f87810g = aVar2.m31702e(this, abstractC3574gM5537j);
                            aVar2.f87809f = objM5513c;
                        }
                        return aVar2;
                    }
                    aVar.f87808e = c1180g2;
                    aVar.f87810g = aVar.m31702e(this, abstractC3574gM5537j);
                    aVar2 = aVar;
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            C1854j c1854jM3087a3 = C25627u1.f88102a.m3087a();
            if (c1854jM3087a3 == null || c1854jM3087a3.f5992a != 0) {
                return aVar2;
            }
            C3581n.m5537j().mo5492m();
            synchronized (obj) {
                AbstractC3574g abstractC3574gM5537j2 = C3581n.m5537j();
                aVar2.f87806c = abstractC3574gM5537j2.mo5487g();
                aVar2.f87807d = abstractC3574gM5537j2.mo5488h();
                Unit unit2 = Unit.f64582a;
                return aVar2;
            }
        } catch (Throwable th5) {
            T[] tArr6 = c0212cM1090e2.f732a;
            int i30 = c0212cM1090e2.f734c;
            for (int i31 = i10; i31 < i30; i31++) {
                ((InterfaceC25542O) tArr6[i31]).mo5569a();
            }
            throw th5;
        }
    }

    @Override // p984z0.InterfaceC25540N
    /* JADX INFO: renamed from: t */
    public final a mo31700t() {
        AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
        return m31699n((a) C3581n.m5536i(this.f87804d, abstractC3574gM5537j), abstractC3574gM5537j, false, this.f87802b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DerivedState(value=");
        a aVar = (a) C3581n.m5535h(this.f87804d);
        sb2.append(aVar.m31701d(this, C3581n.m5537j()) ? String.valueOf(aVar.f87809f) : "<Not calculated>");
        sb2.append(")@");
        sb2.append(hashCode());
        return sb2.toString();
    }
}
