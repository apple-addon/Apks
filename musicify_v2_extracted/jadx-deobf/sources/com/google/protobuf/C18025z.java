package com.google.protobuf;

import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18025z extends AbstractC18023y<C18007q.g> {

    /* JADX INFO: renamed from: a */
    public static final long f57981a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f57982b = 0;

    /* JADX INFO: renamed from: com.google.protobuf.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f57983a;

        static {
            int[] iArr = new int[C17967T0.b.values().length];
            f57983a = iArr;
            try {
                iArr[C17967T0.b.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57983a[C17967T0.b.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57983a[C17967T0.b.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57983a[C17967T0.b.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f57983a[C17967T0.b.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f57983a[C17967T0.b.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f57983a[C17967T0.b.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f57983a[C17967T0.b.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f57983a[C17967T0.b.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f57983a[C17967T0.b.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f57983a[C17967T0.b.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f57983a[C17967T0.b.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f57983a[C17967T0.b.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f57983a[C17967T0.b.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f57983a[C17967T0.b.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f57983a[C17967T0.b.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f57983a[C17967T0.b.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f57983a[C17967T0.b.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    static {
        try {
            f57981a = C17963R0.f57286c.m23375m(AbstractC17945I.e.class.getDeclaredField(CarrierLinkQueryParameters.ADAM_ID));
        } catch (Throwable unused) {
            throw new IllegalStateException("Unable to lookup extension field offset");
        }
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: a */
    public final int mo23075a(Map.Entry<?, ?> entry) {
        return ((C18007q.g) entry.getKey()).f57915b.f57604c;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: b */
    public final Object mo23076b(C18021x c18021x, InterfaceC17988g0 interfaceC17988g0, int i10) {
        return ((C18017v) c18021x).m23990b(((InterfaceC17982d0) interfaceC17988g0).getDescriptorForType(), i10);
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: c */
    public final C17935D<C18007q.g> mo23077c(Object obj) {
        return (C17935D) C17963R0.f57286c.m23374k(f57981a, obj);
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: d */
    public final C17935D<C18007q.g> mo23078d(Object obj) {
        C17935D<C18007q.g> c17935dMo23077c = mo23077c(obj);
        if (!c17935dMo23077c.f57115b) {
            return c17935dMo23077c;
        }
        C17935D c17935dClone = c17935dMo23077c.clone();
        C17963R0.m23355p(f57981a, obj, c17935dClone);
        return c17935dClone;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: e */
    public final boolean mo23079e(InterfaceC17988g0 interfaceC17988g0) {
        return interfaceC17988g0 instanceof AbstractC17945I.e;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: f */
    public final void mo23080f(Object obj) {
        mo23077c(obj).m23175q();
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: g */
    public final Object mo23081g(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: h */
    public final void mo23082h(InterfaceC18024y0 interfaceC18024y0, Object obj, C18021x c18021x, C17935D<C18007q.g> c17935d) throws IOException {
        C18021x c18021x2 = C18021x.f57976b;
        c17935d.m23177s(null, new C17955N(interfaceC18024y0.mo23547o(), c18021x));
        throw null;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: i */
    public final void mo23083i(Object obj) throws IOException {
        throw null;
    }

    @Override // com.google.protobuf.AbstractC18023y
    /* JADX INFO: renamed from: j */
    public final void mo23084j(InterfaceC17969U0 interfaceC17969U0, Map.Entry<?, ?> entry) throws IOException {
        C18007q.g gVar = (C18007q.g) entry.getKey();
        boolean zMo23196i = gVar.mo23196i();
        C18005p.g gVar2 = gVar.f57915b;
        if (!zMo23196i) {
            switch (a.f57983a[gVar.mo23197j().ordinal()]) {
                case 1:
                    ((C17997l) interfaceC17969U0).m23630c(gVar2.f57604c, ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    C17997l c17997l = (C17997l) interfaceC17969U0;
                    c17997l.m23636i(((Float) entry.getValue()).floatValue(), gVar2.f57604c);
                    break;
                case 3:
                    ((C17997l) interfaceC17969U0).m23639l(gVar2.f57604c, ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    ((C17997l) interfaceC17969U0).m23648u(gVar2.f57604c, ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    ((C17997l) interfaceC17969U0).m23638k(gVar2.f57604c, ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    ((C17997l) interfaceC17969U0).m23634g(gVar2.f57604c, ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    ((C17997l) interfaceC17969U0).m23632e(gVar2.f57604c, ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    ((C17997l) interfaceC17969U0).m23628a(gVar2.f57604c, ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    ((C17997l) interfaceC17969U0).m23647t(gVar2.f57604c, ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    ((C17997l) interfaceC17969U0).m23643p(gVar2.f57604c, ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    ((C17997l) interfaceC17969U0).m23644q(gVar2.f57604c, ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    ((C17997l) interfaceC17969U0).m23645r(gVar2.f57604c, ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    ((C17997l) interfaceC17969U0).m23646s(gVar2.f57604c, ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    ((C17997l) interfaceC17969U0).m23638k(gVar2.f57604c, ((C18007q.f) entry.getValue()).f57910b.f57575c);
                    break;
                case 15:
                    ((C17997l) interfaceC17969U0).m23629b(gVar2.f57604c, (AbstractC17989h) entry.getValue());
                    break;
                case 16:
                    ((C17997l) interfaceC17969U0).f57388a.mo23593O(gVar2.f57604c, (String) entry.getValue());
                    break;
                case 17:
                    int i10 = gVar2.f57604c;
                    Object value = entry.getValue();
                    C17997l c17997l2 = (C17997l) interfaceC17969U0;
                    c17997l2.getClass();
                    AbstractC17995k abstractC17995k = c17997l2.f57388a;
                    abstractC17995k.mo23595Q(i10, 3);
                    ((InterfaceC17988g0) value).writeTo(abstractC17995k);
                    abstractC17995k.mo23595Q(i10, 4);
                    break;
                case 18:
                    ((C17997l) interfaceC17969U0).f57388a.mo23588J(gVar2.f57604c, (InterfaceC17988g0) entry.getValue());
                    break;
            }
        }
        int i11 = 0;
        switch (a.f57983a[gVar.mo23197j().ordinal()]) {
            case 1:
                C17932B0.m23098E(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 2:
                C17932B0.m23102I(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 3:
                C17932B0.m23105L(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 4:
                C17932B0.m23113T(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 5:
                C17932B0.m23104K(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 6:
                C17932B0.m23101H(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 7:
                C17932B0.m23100G(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 8:
                C17932B0.m23096C(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 9:
                C17932B0.m23112S(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 10:
                C17932B0.m23107N(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 11:
                C17932B0.m23108O(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 12:
                C17932B0.m23109P(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 13:
                C17932B0.m23110Q(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0, gVar.mo23198k());
                break;
            case 14:
                List list = (List) entry.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((C18007q.f) it.next()).f57910b.f57575c));
                }
                C17932B0.m23104K(gVar2.f57604c, arrayList, interfaceC17969U0, gVar.mo23198k());
                break;
            case 15:
                C17932B0.m23097D(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0);
                break;
            case 16:
                C17932B0.m23111R(gVar2.f57604c, (List) entry.getValue(), interfaceC17969U0);
                break;
            case 17:
                int i12 = gVar2.f57604c;
                List list2 = (List) entry.getValue();
                Class<?> cls = C17932B0.f57091a;
                if (list2 != null && !list2.isEmpty()) {
                    C17997l c17997l3 = (C17997l) interfaceC17969U0;
                    c17997l3.getClass();
                    while (i11 < list2.size()) {
                        InterfaceC17988g0 interfaceC17988g0 = (InterfaceC17988g0) list2.get(i11);
                        AbstractC17995k abstractC17995k2 = c17997l3.f57388a;
                        abstractC17995k2.mo23595Q(i12, 3);
                        interfaceC17988g0.writeTo(abstractC17995k2);
                        abstractC17995k2.mo23595Q(i12, 4);
                        i11++;
                    }
                    break;
                }
                break;
            case 18:
                int i13 = gVar2.f57604c;
                List list3 = (List) entry.getValue();
                Class<?> cls2 = C17932B0.f57091a;
                if (list3 != null && !list3.isEmpty()) {
                    C17997l c17997l4 = (C17997l) interfaceC17969U0;
                    c17997l4.getClass();
                    while (i11 < list3.size()) {
                        c17997l4.f57388a.mo23588J(i13, (InterfaceC17988g0) list3.get(i11));
                        i11++;
                    }
                    break;
                }
                break;
        }
    }
}
