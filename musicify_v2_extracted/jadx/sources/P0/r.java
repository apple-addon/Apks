package P0;

import F.H;
import F.K;
import H.C1151a;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import java.util.List;
import kotlin.Unit;
import p042bi.v;
import p312p1.Y0;
import p447w1.C6546a;
import p447w1.C6557l;
import p447w1.C6561p;
import p447w1.C6562q;
import p447w1.D;
import p447w1.InterfaceC6563s;
import p507z1.C7015c;
import p507z1.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.r<Integer, Integer, Integer, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ViewStructure f15277a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewStructure viewStructure) {
            super(4);
            this.f15277a = viewStructure;
        }

        @Override // p308oi.r
        public final Unit invoke(Integer num, Integer num2, Integer num3, Integer num4) {
            int iIntValue = num.intValue();
            int iIntValue2 = num2.intValue();
            int iIntValue3 = num3.intValue();
            int iIntValue4 = num4.intValue() - iIntValue2;
            this.f15277a.setDimens(iIntValue, iIntValue2, 0, 0, iIntValue3 - iIntValue, iIntValue4);
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:120:0x02c1  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(ViewStructure viewStructure, InterfaceC6563s interfaceC6563s, AutofillId autofillId, String str, p467x1.d dVar) {
        int i10;
        long j10;
        long j11;
        long j12;
        char c10;
        boolean zBooleanValue;
        p487y1.a aVar;
        C7015c c7015c;
        g gVar;
        C6557l c6557l;
        m mVar;
        boolean z10;
        n nVar;
        Boolean bool;
        boolean z11;
        Integer num;
        int i11;
        List list;
        Integer numValueOf;
        String strD;
        String[] strArrI;
        String[] strArrI2;
        K<p447w1.K<?>, Object> k10;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        Object[] objArr2;
        int i12;
        K<p447w1.K<?>, Object> k11;
        p487y1.a aVar2;
        C7015c c7015c2;
        g gVar2;
        C6557l c6557l2;
        long j13;
        p447w1.K<List<String>> k12 = D.f80066a;
        p447w1.K<C6546a<p308oi.l<List<Q>, Boolean>>> k13 = C6561p.f80153a;
        C6562q c6562qU = interfaceC6563s.u();
        int i13 = 2;
        long j14 = -9187201950435737472L;
        int i14 = 8;
        int i15 = 1;
        if (c6562qU == null || (k11 = c6562qU.f80178a) == null) {
            i10 = 2;
            j10 = -9187201950435737472L;
            j11 = 128;
            j12 = 255;
            c10 = 7;
            zBooleanValue = true;
            aVar = null;
            c7015c = null;
            gVar = null;
            c6557l = null;
            mVar = null;
            z10 = false;
            nVar = null;
            bool = null;
            z11 = false;
            num = null;
        } else {
            Object[] objArr3 = k11.f3548b;
            Object[] objArr4 = k11.f3549c;
            long[] jArr3 = k11.f3547a;
            j11 = 128;
            int length = jArr3.length - 2;
            if (length >= 0) {
                zBooleanValue = true;
                int i16 = 0;
                mVar = null;
                z10 = false;
                aVar2 = null;
                c7015c2 = null;
                gVar2 = null;
                nVar = null;
                bool = null;
                c6557l2 = null;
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
                                p447w1.K k14 = (p447w1.K) obj;
                                if (kotlin.jvm.internal.l.c(k14, D.f80082r)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType");
                                    mVar = (m) obj2;
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80066a)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
                                    CharSequence charSequence = (String) v.d0((List) obj2);
                                    if (charSequence != null) {
                                        viewStructure.setContentDescription(charSequence);
                                    }
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80081q)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType");
                                    nVar = (n) obj2;
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80083s)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidFillableData");
                                    gVar2 = (g) obj2;
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80055F)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString");
                                    c7015c2 = (C7015c) obj2;
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80076k)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    viewStructure.setFocused(((Boolean) obj2).booleanValue());
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80064O)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                                    num = (Integer) obj2;
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80060K)) {
                                    z11 = true;
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80078n)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    zBooleanValue = ((Boolean) obj2).booleanValue();
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80088y)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role");
                                    c6557l2 = (C6557l) obj2;
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80058I)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
                                    bool = (Boolean) obj2;
                                } else if (kotlin.jvm.internal.l.c(k14, D.f80059J)) {
                                    kotlin.jvm.internal.l.e(obj2, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState");
                                    aVar2 = (p487y1.a) obj2;
                                } else if (kotlin.jvm.internal.l.c(k14, C6561p.f80154b)) {
                                    viewStructure.setClickable(true);
                                } else if (kotlin.jvm.internal.l.c(k14, C6561p.f80155c)) {
                                    viewStructure.setLongClickable(true);
                                } else if (kotlin.jvm.internal.l.c(k14, C6561p.w)) {
                                    viewStructure.setFocusable(true);
                                } else if (kotlin.jvm.internal.l.c(k14, C6561p.f80163k)) {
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
                mVar = null;
                z10 = false;
                aVar2 = null;
                c7015c2 = null;
                gVar2 = null;
                nVar = null;
                bool = null;
                c6557l2 = null;
                z11 = false;
                num = null;
            }
            aVar = aVar2;
            c7015c = c7015c2;
            gVar = gVar2;
            c6557l = c6557l2;
        }
        C6562q c6562qU2 = interfaceC6563s.u();
        if (c6562qU2 != null && c6562qU2.f80180c && !c6562qU2.f80181d) {
            c6562qU2 = c6562qU2.f();
            H h3 = new H(interfaceC6563s.w().size());
            h3.i(interfaceC6563s.w());
            while (h3.e()) {
                InterfaceC6563s interfaceC6563s2 = (InterfaceC6563s) h3.l(h3.f3527b - 1);
                C6562q c6562qU3 = interfaceC6563s2.u();
                if (c6562qU3 != null && !c6562qU3.f80180c) {
                    c6562qU2.s(c6562qU3);
                    if (!c6562qU3.f80181d) {
                        h3.i(interfaceC6563s2.w());
                    }
                }
            }
        }
        if (c6562qU2 == null || (k10 = c6562qU2.f80178a) == null) {
            i11 = 1;
            list = null;
        } else {
            Object[] objArr5 = k10.f3548b;
            Object[] objArr6 = k10.f3549c;
            long[] jArr4 = k10.f3547a;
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
                                p447w1.K k15 = (p447w1.K) obj3;
                                objArr2 = objArr5;
                                if (kotlin.jvm.internal.l.c(k15, D.f80074i)) {
                                    viewStructure.setEnabled(false);
                                } else if (kotlin.jvm.internal.l.c(k15, D.f80051B)) {
                                    kotlin.jvm.internal.l.e(obj4, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>");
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
        Integer numValueOf2 = Integer.valueOf(interfaceC6563s.c());
        if (interfaceC6563s.v() == null) {
            numValueOf2 = null;
        }
        int iIntValue = numValueOf2 != null ? numValueOf2.intValue() : -1;
        viewStructure.setAutofillId(autofillId, iIntValue);
        viewStructure.setId(iIntValue, str, null, null);
        if (mVar != null) {
            numValueOf = Integer.valueOf(((e) mVar).f15263a);
        } else if (z10) {
            numValueOf = Integer.valueOf(i11);
        } else {
            numValueOf = aVar != null ? Integer.valueOf(i10) : null;
        }
        if (numValueOf != null) {
            viewStructure.setAutofillType(numValueOf.intValue());
        }
        if (c7015c != null) {
            viewStructure.setAutofillValue(AutofillValue.forText(c7015c.f86347b));
        }
        if (gVar != null) {
            viewStructure.setAutofillValue(gVar.f15265a);
        }
        if (nVar != null && (strArrI2 = o.i(nVar)) != null) {
            viewStructure.setAutofillHints(strArrI2);
        }
        dVar.f82750a.e(interfaceC6563s.c(), new a(viewStructure));
        if (bool != null) {
            viewStructure.setSelected(bool.booleanValue());
        }
        if (aVar != null) {
            viewStructure.setCheckable(i11);
            viewStructure.setChecked(aVar == p487y1.a.On);
        } else if (bool != null && (c6557l == null || c6557l.f80145a != 4)) {
            viewStructure.setCheckable(true);
            viewStructure.setChecked(bool.booleanValue());
        }
        n.f15270a.getClass();
        boolean z12 = z11 || (nVar != null && (strArrI = o.i(nVar)) != null && p042bi.n.N(strArrI, (String) p042bi.n.Q(o.i(n.a.f15272b))));
        viewStructure.setDataIsSensitive(z12 || zBooleanValue);
        viewStructure.setVisibility(interfaceC6563s.x() ? 4 : 0);
        if (list != null) {
            int size = list.size();
            String strF = "";
            for (int i25 = 0; i25 < size; i25++) {
                strF = C1151a.f(G3.f.c(strF), ((C7015c) list.get(i25)).f86347b, '\n');
            }
            viewStructure.setText(strF);
            viewStructure.setClassName("android.widget.TextView");
        }
        if (interfaceC6563s.w().isEmpty() && c6557l != null && (strD = Y0.d(c6557l.f80145a)) != null) {
            viewStructure.setClassName(strD);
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
