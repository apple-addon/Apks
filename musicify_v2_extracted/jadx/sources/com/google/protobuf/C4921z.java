package com.google.protobuf;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4921z extends AbstractC4920y<C4908q.g> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f56484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f56485b = 0;

    /* JADX INFO: renamed from: com.google.protobuf.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f56486a;

        static {
            int[] iArr = new int[T0.b.values().length];
            f56486a = iArr;
            try {
                iArr[T0.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56486a[T0.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56486a[T0.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56486a[T0.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f56486a[T0.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f56486a[T0.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f56486a[T0.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f56486a[T0.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f56486a[T0.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f56486a[T0.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f56486a[T0.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f56486a[T0.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f56486a[T0.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f56486a[T0.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f56486a[T0.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f56486a[T0.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f56486a[T0.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f56486a[T0.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    static {
        try {
            f56484a = R0.f55808c.m(I.e.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
        } catch (Throwable unused) {
            throw new IllegalStateException("Unable to lookup extension field offset");
        }
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final int a(Map.Entry<?, ?> entry) {
        return ((C4908q.g) entry.getKey()).f56419b.f56119c;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final Object b(C4919x c4919x, InterfaceC4889g0 interfaceC4889g0, int i10) {
        return ((C4917v) c4919x).b(((InterfaceC4883d0) interfaceC4889g0).getDescriptorForType(), i10);
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final D<C4908q.g> c(Object obj) {
        return (D) R0.f55808c.k(f56484a, obj);
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final D<C4908q.g> d(Object obj) {
        D<C4908q.g> dC = c(obj);
        if (!dC.f55638b) {
            return dC;
        }
        D dClone = dC.clone();
        R0.p(f56484a, obj, dClone);
        return dClone;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final boolean e(InterfaceC4889g0 interfaceC4889g0) {
        return interfaceC4889g0 instanceof I.e;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final void f(Object obj) {
        c(obj).q();
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final Object g(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final void h(y0 y0Var, Object obj, C4919x c4919x, D<C4908q.g> d10) throws IOException {
        C4919x c4919x2 = C4919x.f56479b;
        d10.s(null, new N(y0Var.o(), c4919x));
        throw null;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final void i(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC4920y
    public final void j(U0 u9, Map.Entry<?, ?> entry) throws IOException {
        C4908q.g gVar = (C4908q.g) entry.getKey();
        boolean zI = gVar.i();
        C4906p.g gVar2 = gVar.f56419b;
        if (!zI) {
            switch (a.f56486a[gVar.j().ordinal()]) {
                case 1:
                    ((C4898l) u9).c(gVar2.f56119c, ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    C4898l c4898l = (C4898l) u9;
                    c4898l.i(((Float) entry.getValue()).floatValue(), gVar2.f56119c);
                    break;
                case 3:
                    ((C4898l) u9).l(gVar2.f56119c, ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    ((C4898l) u9).u(gVar2.f56119c, ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    ((C4898l) u9).k(gVar2.f56119c, ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    ((C4898l) u9).g(gVar2.f56119c, ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    ((C4898l) u9).e(gVar2.f56119c, ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    ((C4898l) u9).a(gVar2.f56119c, ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    ((C4898l) u9).t(gVar2.f56119c, ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    ((C4898l) u9).p(gVar2.f56119c, ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    ((C4898l) u9).q(gVar2.f56119c, ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    ((C4898l) u9).r(gVar2.f56119c, ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    ((C4898l) u9).s(gVar2.f56119c, ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    ((C4898l) u9).k(gVar2.f56119c, ((C4908q.f) entry.getValue()).f56414b.f56090c);
                    break;
                case 15:
                    ((C4898l) u9).b(gVar2.f56119c, (AbstractC4890h) entry.getValue());
                    break;
                case 16:
                    ((C4898l) u9).f55908a.O(gVar2.f56119c, (String) entry.getValue());
                    break;
                case 17:
                    int i10 = gVar2.f56119c;
                    Object value = entry.getValue();
                    C4898l c4898l2 = (C4898l) u9;
                    c4898l2.getClass();
                    AbstractC4896k abstractC4896k = c4898l2.f55908a;
                    abstractC4896k.Q(i10, 3);
                    ((InterfaceC4889g0) value).writeTo(abstractC4896k);
                    abstractC4896k.Q(i10, 4);
                    break;
                case 18:
                    ((C4898l) u9).f55908a.J(gVar2.f56119c, (InterfaceC4889g0) entry.getValue());
                    break;
            }
        }
        int i11 = 0;
        switch (a.f56486a[gVar.j().ordinal()]) {
            case 1:
                B0.E(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 2:
                B0.I(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 3:
                B0.L(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 4:
                B0.T(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 5:
                B0.K(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 6:
                B0.H(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 7:
                B0.G(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 8:
                B0.C(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 9:
                B0.S(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 10:
                B0.N(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 11:
                B0.O(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 12:
                B0.P(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 13:
                B0.Q(gVar2.f56119c, (List) entry.getValue(), u9, gVar.k());
                break;
            case 14:
                List list = (List) entry.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((C4908q.f) it.next()).f56414b.f56090c));
                }
                B0.K(gVar2.f56119c, arrayList, u9, gVar.k());
                break;
            case 15:
                B0.D(gVar2.f56119c, (List) entry.getValue(), u9);
                break;
            case 16:
                B0.R(gVar2.f56119c, (List) entry.getValue(), u9);
                break;
            case 17:
                int i12 = gVar2.f56119c;
                List list2 = (List) entry.getValue();
                Class<?> cls = B0.f55615a;
                if (list2 != null && !list2.isEmpty()) {
                    C4898l c4898l3 = (C4898l) u9;
                    c4898l3.getClass();
                    while (i11 < list2.size()) {
                        InterfaceC4889g0 interfaceC4889g0 = (InterfaceC4889g0) list2.get(i11);
                        AbstractC4896k abstractC4896k2 = c4898l3.f55908a;
                        abstractC4896k2.Q(i12, 3);
                        interfaceC4889g0.writeTo(abstractC4896k2);
                        abstractC4896k2.Q(i12, 4);
                        i11++;
                    }
                    break;
                }
                break;
            case 18:
                int i13 = gVar2.f56119c;
                List list3 = (List) entry.getValue();
                Class<?> cls2 = B0.f55615a;
                if (list3 != null && !list3.isEmpty()) {
                    C4898l c4898l4 = (C4898l) u9;
                    c4898l4.getClass();
                    while (i11 < list3.size()) {
                        c4898l4.f55908a.J(i13, (InterfaceC4889g0) list3.get(i11));
                        i11++;
                    }
                    break;
                }
                break;
        }
    }
}
