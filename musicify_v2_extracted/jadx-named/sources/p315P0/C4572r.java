package p315P0;

import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import bi.C10075n;
import bi.C10083v;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p108F.C1181H;
import p108F.C1184K;
import p133G3.C1491f;
import p150H.C1787a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21239r;
import p808p1.C21425Y0;
import p921w1.C24245D;
import p921w1.C24252K;
import p921w1.C24260a;
import p921w1.C24271l;
import p921w1.C24275p;
import p921w1.C24276q;
import p921w1.InterfaceC24278s;
import p942x1.C24854d;
import p964y1.EnumC25271a;
import p985z1.C25659Q;
import p985z1.C25672c;

/* JADX INFO: renamed from: P0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4572r {

    /* JADX INFO: renamed from: P0.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21239r<Integer, Integer, Integer, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ViewStructure f15466a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewStructure viewStructure) {
            super(4);
            this.f15466a = viewStructure;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            int iIntValue3 = num3.intValue();
            int iIntValue4 = num4.intValue() - iIntValue2;
            this.f15466a.setDimens(iIntValue, iIntValue2, 0, 0, iIntValue3 - iIntValue, iIntValue4);
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02c1  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m6881a(ViewStructure viewStructure, InterfaceC24278s interfaceC24278s, AutofillId autofillId, String str, C24854d c24854d) {
        int i10;
        long j10;
        long j11;
        long j12;
        char c10;
        boolean zBooleanValue;
        EnumC25271a enumC25271a;
        C25672c c25672c;
        C4561g c4561g;
        C24271l c24271l;
        InterfaceC4567m interfaceC4567m;
        boolean z10;
        InterfaceC4568n interfaceC4568n;
        Boolean bool;
        boolean z11;
        Integer num;
        int i11;
        List list;
        Integer numValueOf;
        String strM28167d;
        String[] strArrM6868i;
        String[] strArrM6868i2;
        C1184K<C24252K<?>, Object> c1184k;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        int i12;
        C1184K<C24252K<?>, Object> c1184k2;
        EnumC25271a enumC25271a2;
        C25672c c25672c2;
        C4561g c4561g2;
        C24271l c24271l2;
        long j13;
        C24252K<List<String>> c24252k = C24245D.f81889a;
        C24252K<C24260a<InterfaceC21233l<List<C25659Q>, Boolean>>> c24252k2 = C24275p.f81978a;
        C24276q c24276qMo27604u = interfaceC24278s.mo27604u();
        int i13 = 2;
        long j14 = -9187201950435737472L;
        int i14 = 8;
        int i15 = 1;
        if (c24276qMo27604u == null || (c1184k2 = c24276qMo27604u.f82005a) == null) {
            i10 = 2;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
            c10 = 7;
            zBooleanValue = true;
            enumC25271a = null;
            c25672c = null;
            c4561g = null;
            c24271l = null;
            interfaceC4567m = null;
            z10 = false;
            interfaceC4568n = null;
            bool = null;
            z11 = false;
            num = null;
        } else {
            Object[] objArr3 = c1184k2.f3558b;
            Object[] objArr4 = c1184k2.f3559c;
            long[] jArr3 = c1184k2.f3557a;
            j11 = 128;
            int length = jArr3.length - 2;
            if (length >= 0) {
                zBooleanValue = true;
                int i16 = 0;
                interfaceC4567m = null;
                z10 = false;
                enumC25271a2 = null;
                c25672c2 = null;
                c4561g2 = null;
                interfaceC4568n = null;
                bool = null;
                c24271l2 = null;
                z11 = false;
                num = null;
                j12 = 255;
                while (true) {
                    long j15 = jArr3[i16];
                    i10 = i13;
                    c10 = 7;
                    if ((((~j15) << 7) & j15 & j14) != j14) {
                        int i17 = 8 - ((~(i16 - length)) >>> 31);
                        int i18 = 0;
                        while (i18 < i17) {
                            if ((j15 & 255) < 128) {
                                int i19 = (i16 << 3) + i18;
                                Object obj = objArr3[i19];
                                j13 = j14;
                                Object obj2 = objArr4[i19];
                                C24252K c24252k3 = (C24252K) obj;
                                if (C19981l.m26521c(c24252k3, C24245D.f81906r)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType");
                                    interfaceC4567m = (InterfaceC4567m) obj2;
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81889a)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                    CharSequence charSequence = (String) C10083v.m14448d0((List) obj2);
                                    if (charSequence != null) {
                                        viewStructure.setContentDescription(charSequence);
                                    }
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81905q)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType");
                                    interfaceC4568n = (InterfaceC4568n) obj2;
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81907s)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidFillableData");
                                    c4561g2 = (C4561g) obj2;
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81878F)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString");
                                    c25672c2 = (C25672c) obj2;
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81899k)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    viewStructure.setFocused(((Boolean) obj2).booleanValue());
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81887O)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Int");
                                    num = (Integer) obj2;
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81883K)) {
                                    z11 = true;
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81902n)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    zBooleanValue = ((Boolean) obj2).booleanValue();
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81913y)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role");
                                    c24271l2 = (C24271l) obj2;
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81881I)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    bool = (Boolean) obj2;
                                } else if (C19981l.m26521c(c24252k3, C24245D.f81882J)) {
                                    C19981l.m26523e(obj2, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState");
                                    enumC25271a2 = (EnumC25271a) obj2;
                                } else if (C19981l.m26521c(c24252k3, C24275p.f81979b)) {
                                    viewStructure.setClickable(true);
                                } else if (C19981l.m26521c(c24252k3, C24275p.f81980c)) {
                                    viewStructure.setLongClickable(true);
                                } else if (C19981l.m26521c(c24252k3, C24275p.f82000w)) {
                                    viewStructure.setFocusable(true);
                                } else if (C19981l.m26521c(c24252k3, C24275p.f81988k)) {
                                    z10 = true;
                                }
                            } else {
                                j13 = j14;
                            }
                            j15 >>= 8;
                            i18++;
                            j14 = j13;
                        }
                        j10 = j14;
                        if (i17 != 8) {
                            break;
                        }
                    } else {
                        j10 = j14;
                    }
                    if (i16 == length) {
                        break;
                    }
                    i16++;
                    i13 = i10;
                    j14 = j10;
                }
            } else {
                i10 = 2;
                j10 = -9187201950435737472L;
                j12 = 255;
                c10 = 7;
                zBooleanValue = true;
                interfaceC4567m = null;
                z10 = false;
                enumC25271a2 = null;
                c25672c2 = null;
                c4561g2 = null;
                interfaceC4568n = null;
                bool = null;
                c24271l2 = null;
                z11 = false;
                num = null;
            }
            enumC25271a = enumC25271a2;
            c25672c = c25672c2;
            c4561g = c4561g2;
            c24271l = c24271l2;
        }
        C24276q c24276qMo27604u2 = interfaceC24278s.mo27604u();
        if (c24276qMo27604u2 != null && c24276qMo27604u2.f82007c && !c24276qMo27604u2.f82008d) {
            c24276qMo27604u2 = c24276qMo27604u2.m30487f();
            C1181H c1181h = new C1181H(interfaceC24278s.mo27606w().size());
            c1181h.m2026i(interfaceC24278s.mo27606w());
            while (c1181h.m2064e()) {
                InterfaceC24278s interfaceC24278s2 = (InterfaceC24278s) c1181h.m2029l(c1181h.f3537b - 1);
                C24276q c24276qMo27604u3 = interfaceC24278s2.mo27604u();
                if (c24276qMo27604u3 != null && !c24276qMo27604u3.f82007c) {
                    c24276qMo27604u2.m30490s(c24276qMo27604u3);
                    if (!c24276qMo27604u3.f82008d) {
                        c1181h.m2026i(interfaceC24278s2.mo27606w());
                    }
                }
            }
        }
        if (c24276qMo27604u2 == null || (c1184k = c24276qMo27604u2.f82005a) == null) {
            i11 = 1;
            list = null;
        } else {
            Object[] objArr5 = c1184k.f3558b;
            Object[] objArr6 = c1184k.f3559c;
            long[] jArr4 = c1184k.f3557a;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                int i20 = 0;
                list = null;
                while (true) {
                    long j16 = jArr4[i20];
                    int i21 = i14;
                    List list2 = list;
                    if ((((~j16) << c10) & j16 & j10) != j10) {
                        int i22 = 8 - ((~(i20 - length2)) >>> 31);
                        list = list2;
                        int i23 = 0;
                        while (i23 < i22) {
                            if ((j16 & j12) < j11) {
                                int i24 = (i20 << 3) + i23;
                                Object obj3 = objArr5[i24];
                                i12 = i15;
                                Object obj4 = objArr6[i24];
                                jArr2 = jArr4;
                                C24252K c24252k4 = (C24252K) obj3;
                                objArr2 = objArr5;
                                if (C19981l.m26521c(c24252k4, C24245D.f81897i)) {
                                    viewStructure.setEnabled(false);
                                } else if (C19981l.m26521c(c24252k4, C24245D.f81874B)) {
                                    C19981l.m26523e(obj4, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>");
                                    list = (List) obj4;
                                }
                            } else {
                                jArr2 = jArr4;
                                objArr2 = objArr5;
                                i12 = i15;
                            }
                            j16 >>= i21;
                            i23++;
                            objArr5 = objArr2;
                            i15 = i12;
                            jArr4 = jArr2;
                        }
                        jArr = jArr4;
                        objArr = objArr5;
                        i11 = i15;
                        i21 = i21;
                        if (i22 != i21) {
                            break;
                        }
                    } else {
                        jArr = jArr4;
                        objArr = objArr5;
                        i11 = i15;
                        list = list2;
                    }
                    if (i20 == length2) {
                        break;
                    }
                    i20++;
                    i14 = i21;
                    objArr5 = objArr;
                    i15 = i11;
                    jArr4 = jArr;
                }
            } else {
                i11 = 1;
                list = null;
            }
        }
        Integer numValueOf2 = Integer.valueOf(interfaceC24278s.mo27014c());
        if (interfaceC24278s.mo27605v() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        viewStructure.setAutofillId(autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        if (interfaceC4567m != null) {
            numValueOf = Integer.valueOf(((C4559e) interfaceC4567m).f15452a);
        } else if (z10) {
            numValueOf = Integer.valueOf(i11);
        } else {
            numValueOf = enumC25271a != null ? Integer.valueOf(i10) : null;
        }
        if (numValueOf != null) {
            viewStructure.setAutofillType(numValueOf.intValue());
        }
        if (c25672c != null) {
            viewStructure.setAutofillValue(AutofillValue.forText(c25672c.f88265b));
        }
        if (c4561g != null) {
            viewStructure.setAutofillValue(c4561g.f15454a);
        }
        if (interfaceC4568n != null && (strArrM6868i2 = C4569o.m6868i(interfaceC4568n)) != null) {
            viewStructure.setAutofillHints(strArrM6868i2);
        }
        c24854d.f84598a.m30900e(interfaceC24278s.mo27014c(), new a(viewStructure));
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (enumC25271a != null) {
            viewStructure.setCheckable(i11);
            viewStructure.setChecked(enumC25271a == EnumC25271a.f86678On);
        } else if (bool != null && (c24271l == null || c24271l.f81970a != 4)) {
            viewStructure.setCheckable(true);
            viewStructure.setChecked(bool.booleanValue());
        }
        InterfaceC4568n.f15459a.getClass();
        boolean z12 = z11 || (interfaceC4568n != null && (strArrM6868i = C4569o.m6868i(interfaceC4568n)) != null && C10075n.m14354N(strArrM6868i, (String) C10075n.m14357Q(C4569o.m6868i(InterfaceC4568n.a.f15461b))));
        viewStructure.setDataIsSensitive(z12 || zBooleanValue);
        viewStructure.setVisibility(interfaceC24278s.mo27607x() ? 4 : 0);
        if (list != null) {
            int size = list.size();
            String strM3020f = "";
            for (int i25 = 0; i25 < size; i25++) {
                strM3020f = C1787a.m3020f(C1491f.m2562c(strM3020f), ((C25672c) list.get(i25)).f88265b, '\n');
            }
            viewStructure.setText(strM3020f);
            viewStructure.setClassName("android.widget.TextView");
        }
        if (interfaceC24278s.mo27606w().isEmpty() && c24271l != null && (strM28167d = C21425Y0.m28167d(c24271l.f81970a)) != null) {
            viewStructure.setClassName(strM28167d);
        }
        if (z10) {
            viewStructure.setClassName("android.widget.EditText");
            if (num != null) {
                viewStructure.setMaxTextLength(num.intValue());
            }
            if (z12) {
                viewStructure.setInputType(129);
            }
        }
    }
}
