package Q9;

import Ck.h0;
import D1.v;
import J3.C;
import K.C1565w;
import Rb.I;
import S.C2057e;
import S.C2062f1;
import S.C2093u;
import S.C2099x;
import S.C2100x0;
import S.C2103z;
import S.O0;
import S.w1;
import S.x1;
import Sb.C2293u1;
import Sb.C2298v;
import V0.C2558y;
import V0.a0;
import V0.f0;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.applemediaservices.onboardingkit.PrivacyBundle;
import com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import p042bi.D;
import p042bi.x;
import p252m1.C5461o;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.C6994q;
import p506z0.E1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class m {
    public static final void a(final int i10, final int i11, InterfaceC6988n interfaceC6988n, final int i12) {
        C6994q c6994q;
        C6994q c6994qI = interfaceC6988n.i(-1835318688);
        int i13 = (c6994qI.e(i11) ? 32 : 16) | i12;
        if ((i13 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
            c6994q = c6994qI;
        } else {
            O0.i iVarE = C2062f1.e(O0.i.a.f14365a, 1.0f);
            float f10 = c.f15736b;
            E1 e10 = Rb.n.f17008c;
            c6994q = c6994qI;
            S5.b(O1.q.s(c6994qI, i10), O0.j(iVarE, ((p036bc.l) c6994qI.y(e10)).f35817b, f10, ((p036bc.l) c6994qI.y(e10)).f35817b, 0.0f, 8), ((p036bc.a) c6994qI.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, new K1.h(i11), 0L, 0, false, 2, 0, null, ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35703f.d(c6994qI), c6994q, 0, ((i13 >> 3) & 14) | 24576, 113656);
        }
        S0 s0A0 = c6994q.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(i10, i11, i12) { // from class: Q9.i

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ int f15762a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ int f15763b;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(7);
                    m.a(this.f15762a, this.f15763b, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final boolean z10, final boolean z11, final boolean z12, final p308oi.a onClickContinue, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        Integer num;
        boolean z13;
        List list;
        n nVar;
        kotlin.jvm.internal.l.g(onClickContinue, "onClickContinue");
        C6994q c6994qI = interfaceC6988n.i(-191548946);
        int i12 = i10 | (c6994qI.c(z10) ? 4 : 2) | (c6994qI.c(z11) ? 32 : 16) | (c6994qI.c(z12) ? 256 : 128) | (c6994qI.C(onClickContinue) ? 2048 : 1024);
        if ((i12 & 1171) == 1170 && c6994qI.j()) {
            c6994qI.I();
        } else {
            Object[] objArr = new Object[0];
            c6994qI.P(-497271244);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (objA == c0912a) {
                objA = new d(0);
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) L0.d.d(objArr, (p308oi.a) objA, c6994qI, 48);
            Object objY = c6994qI.y(p110f.g.f57458a);
            BaseActivity baseActivity = objY instanceof BaseActivity ? (BaseActivity) objY : null;
            c6994qI.P(-497261738);
            boolean zO = c6994qI.O(baseActivity);
            Object objA2 = c6994qI.A();
            if (zO || objA2 == c0912a) {
                objA2 = new b(baseActivity);
                c6994qI.t(objA2);
            }
            final b bVar = (b) objA2;
            c6994qI.Y(false);
            Unit unit = Unit.f62964a;
            c6994qI.P(-497258897);
            int i13 = i12 & 896;
            boolean zC = (i13 == 256) | c6994qI.C(bVar);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new j(z12, bVar, null);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            V.g(unit, (p308oi.p) objA3, c6994qI);
            c6994qI.P(-497252773);
            boolean zC2 = (i13 == 256) | c6994qI.C(bVar) | ((i12 & 7168) == 2048);
            Object objA4 = c6994qI.A();
            if (zC2 || objA4 == c0912a) {
                objA4 = new p308oi.a() { // from class: Q9.e
                    @Override // p308oi.a
                    public final Object invoke() {
                        if (!z12) {
                            com.apple.android.music.metrics.c.h(bVar, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "Continue", null, null, null, null, null, null, 1008);
                        }
                        onClickContinue.invoke();
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA4);
            }
            p308oi.a aVar = (p308oi.a) objA4;
            Object objD = C.d(-497239121, c6994qI, false);
            if (objD == c0912a) {
                objD = Boolean.valueOf(v.e().a().isLoggedIn());
                c6994qI.t(objD);
            }
            boolean zBooleanValue = ((Boolean) objD).booleanValue();
            c6994qI.Y(false);
            c6994qI.P(-497236769);
            Object objA5 = c6994qI.A();
            if (objA5 == c0912a) {
                Qb.a.f15781a.getClass();
                objA5 = Boolean.valueOf(Qb.a.j());
                c6994qI.t(objA5);
            }
            boolean zBooleanValue2 = ((Boolean) objA5).booleanValue();
            c6994qI.Y(false);
            if (zBooleanValue2) {
                i11 = R.string.privacy_subtitle_subscribed;
            } else {
                i11 = zBooleanValue ? R.string.privacy_subtitle_signed_in : R.string.gdpr_button_title;
            }
            Integer numValueOf = Integer.valueOf(i11);
            c6994qI.P(-497221416);
            if (z10) {
                c6994qI.P(603870843);
                Resources resources = (Resources) c6994qI.y(AndroidCompositionLocals_androidKt.f29973c);
                c6994qI.P(-2106452169);
                boolean zO2 = c6994qI.O(resources) | c6994qI.e(R.array.whats_new_features);
                Object objA6 = c6994qI.A();
                if (zO2 || objA6 == c0912a) {
                    TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.whats_new_features);
                    String str = "obtainTypedArray(...)";
                    kotlin.jvm.internal.l.f(typedArrayObtainTypedArray, "obtainTypedArray(...)");
                    p425ui.f fVarN = p425ui.j.n(0, typedArrayObtainTypedArray.length());
                    ArrayList arrayList = new ArrayList();
                    Iterator<Integer> it = fVarN.iterator();
                    while (((p425ui.e) it).f76981c) {
                        Integer num2 = numValueOf;
                        int resourceId = typedArrayObtainTypedArray.getResourceId(((D) it).a(), 0);
                        if (resourceId == 0) {
                            nVar = null;
                        } else {
                            TypedArray typedArrayObtainTypedArray2 = resources.obtainTypedArray(resourceId);
                            kotlin.jvm.internal.l.f(typedArrayObtainTypedArray2, str);
                            int resourceId2 = typedArrayObtainTypedArray2.getResourceId(0, 0);
                            int resourceId3 = typedArrayObtainTypedArray2.getResourceId(1, 0);
                            int resourceId4 = typedArrayObtainTypedArray2.getResourceId(2, 0);
                            nVar = (resourceId2 == 0 || resourceId3 == 0 || resourceId4 == 0) ? null : new n(resourceId2, resourceId3, resourceId4);
                            typedArrayObtainTypedArray2.recycle();
                        }
                        if (nVar != null) {
                            arrayList.add(nVar);
                        }
                        str = str;
                        numValueOf = num2;
                        typedArrayObtainTypedArray = typedArrayObtainTypedArray;
                    }
                    num = numValueOf;
                    typedArrayObtainTypedArray.recycle();
                    c6994qI.t(arrayList);
                    objA6 = arrayList;
                } else {
                    num = numValueOf;
                }
                list = (List) objA6;
                z13 = false;
                c6994qI.Y(false);
                c6994qI.Y(false);
            } else {
                i12 = i12;
                num = numValueOf;
                z13 = false;
                list = x.f36258a;
            }
            List list2 = list;
            c6994qI.Y(z13);
            boolean zBooleanValue3 = ((Boolean) interfaceC7000t0.getValue()).booleanValue();
            c6994qI.P(-497215048);
            boolean zC3 = c6994qI.C(bVar) | (i13 == 256) | c6994qI.O(interfaceC7000t0);
            Object objA7 = c6994qI.A();
            if (zC3 || objA7 == c0912a) {
                objA7 = new O9.j(z12, bVar, interfaceC7000t0);
                c6994qI.t(objA7);
            }
            p308oi.a aVar2 = (p308oi.a) objA7;
            c6994qI.Y(false);
            c6994qI.P(-497199225);
            boolean zO3 = c6994qI.O(interfaceC7000t0);
            Object objA8 = c6994qI.A();
            if (zO3 || objA8 == c0912a) {
                objA8 = new h0(interfaceC7000t0, 1);
                c6994qI.t(objA8);
            }
            p308oi.a aVar3 = (p308oi.a) objA8;
            c6994qI.Y(false);
            c6994qI.P(-497194938);
            boolean zO4 = c6994qI.O(aVar);
            Object objA9 = c6994qI.A();
            if (zO4 || objA9 == c0912a) {
                objA9 = new f(aVar, 0);
                c6994qI.t(objA9);
            }
            c6994qI.Y(false);
            c(num, list2, zBooleanValue3, z11, aVar2, aVar3, (p308oi.a) objA9, c6994qI, (i12 << 6) & 7168);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p(z10, z11, z12, onClickContinue, i10) { // from class: Q9.g

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public final /* synthetic */ boolean f15750a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ boolean f15751b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ boolean f15752c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ p308oi.a f15753d;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(1);
                    boolean z14 = this.f15752c;
                    p308oi.a aVar4 = this.f15753d;
                    m.b(this.f15750a, this.f15751b, z14, aVar4, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void c(final Integer num, final List list, final boolean z10, final boolean z11, final p308oi.a aVar, final p308oi.a aVar2, final p308oi.a aVar3, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        boolean z12;
        p308oi.a aVar4;
        O0.i iVarN;
        O0.i.a aVar5;
        C6994q c6994qI = interfaceC6988n.i(-850218992);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(num) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.C(list) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            z12 = z10;
            i11 |= c6994qI.c(z12) ? 256 : 128;
        } else {
            z12 = z10;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.c(z11) ? com.google.android.exoplayer2.C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            aVar4 = aVar;
            i11 |= c6994qI.C(aVar4) ? com.google.android.exoplayer2.C.ROLE_FLAG_HAS_CHAPTER_TRACK : com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ;
        } else {
            aVar4 = aVar;
        }
        if ((196608 & i10) == 0) {
            i11 |= c6994qI.C(aVar2) ? 131072 : com.google.android.exoplayer2.C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c6994qI.C(aVar3) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c6994qI.j()) {
            c6994qI.I();
        } else {
            O0.i.a aVar6 = O0.i.a.f14365a;
            C5461o c5461o = ExtensionsKt.f51081a;
            c6994qI.P(-1124736315);
            if (I.a(c6994qI)) {
                float f10 = ((Resources) c6994qI.y(AndroidCompositionLocals_androidKt.f29973c)).getConfiguration().smallestScreenWidthDp;
                E1 e10 = Rb.n.f17008c;
                iVarN = C2062f1.n(aVar6, Math.min(((p036bc.l) c6994qI.y(e10)).f35831q, f10 - (((p036bc.l) c6994qI.y(e10)).f35818c * 2)));
                c6994qI.Y(false);
            } else {
                iVarN = C2062f1.d(aVar6, 1.0f);
                c6994qI.Y(false);
            }
            E1 e11 = Rb.n.f17009d;
            long j10 = ((p036bc.a) c6994qI.y(e11)).f35658p;
            c6994qI.P(1461926447);
            f0 f0Var = I.a(c6994qI) ? ((p036bc.f) c6994qI.y(Rb.n.f17011f)).f35676a : a0.f23213a;
            c6994qI.Y(false);
            O0.i iVarB = C1565w.b(iVarN, j10, f0Var);
            WeakHashMap<View, w1> weakHashMap = w1.f18866x;
            O0.i iVarJ = O0.j(iVarB, 0.0f, 0.0f, 0.0f, x1.b(w1.a.c(c6994qI).l, c6994qI).a(), 7);
            C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14350m, c6994qI, 0);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            O0.i iVarC = O0.h.c(iVarJ, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar7 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar7);
            } else {
                c6994qI.r();
            }
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            C2298v.f20504a.b(c6994qI, 54);
            c6994qI.P(38111525);
            if (!list.isEmpty()) {
                a(R.string.whats_new_title, 5, c6994qI, 6);
            }
            c6994qI.Y(false);
            if (1.0f <= 0.0d) {
                T.a.a("invalid weight; must be greater than zero");
            }
            C2093u.a(new C2100x0(1.0f, true), null, H0.i.c(1099000796, true, new l(list, num), c6994qI), c6994qI, 3072, 6);
            c6994qI.P(38283188);
            if (z11) {
                float f11 = c.f15739e;
                E1 e12 = Rb.n.f17008c;
                int i12 = i11 >> 3;
                boolean z13 = z12;
                aVar5 = aVar6;
                PrivacyLinkWithModalKt.PrivacyLinkWithDialog(O0.j(aVar6, ((p036bc.l) c6994qI.y(e12)).f35817b, f11, ((p036bc.l) c6994qI.y(e12)).f35817b, 0.0f, 8), PrivacyBundle.INSTANCE.getMusic(), z13, aVar4, aVar2, c6994qI, (i11 & 896) | (i12 & 7168) | (i12 & 57344), 0);
                c6994qI = c6994qI;
            } else {
                aVar5 = aVar6;
            }
            c6994qI.Y(false);
            O0.i iVarE = C2062f1.e(aVar5, 1.0f);
            float f12 = c.f15740f;
            float f13 = I.a(c6994qI) ? c.f15743i : c.f15741g;
            E1 e13 = Rb.n.f17008c;
            C6994q c6994q = c6994qI;
            C2293u1.a(O1.q.s(c6994qI, R.string.continue_button), aVar3, O0.i(iVarE, ((p036bc.l) c6994qI.y(e13)).f35817b, f12, ((p036bc.l) c6994qI.y(e13)).f35817b, f13), null, ((p036bc.a) c6994qI.y(e11)).l, C2558y.b(((p036bc.a) c6994qI.y(e11)).f35623J, 0.8f), ((p036bc.g) c6994qI.y(Rb.n.f17010e)).f35711o, false, c6994q, (i11 >> 15) & 112, BR.explanation);
            c6994qI = c6994q;
            c6994qI.Y(true);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p308oi.p() { // from class: Q9.h
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = com.apple.android.music.library3.librarypin.o.m(i10 | 1);
                    Integer num2 = num;
                    p308oi.a aVar8 = aVar2;
                    p308oi.a aVar9 = aVar3;
                    m.c(num2, list, z10, z11, aVar, aVar8, aVar9, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }
}
