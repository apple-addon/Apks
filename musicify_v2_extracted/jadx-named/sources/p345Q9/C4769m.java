package p345Q9;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.AbstractC10052D;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.applemediaservices.onboardingkit.PrivacyBundle;
import com.apple.applemediaservices.onboardingkit.PrivacyLinkWithModalKt;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0693h0;
import p067D1.C0767v;
import p151H0.C1853i;
import p195J3.C2448C;
import p212K.C3058w;
import p214K1.C3076h;
import p234L0.C3411d;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p303O9.C4418j;
import p347Qb.C4777a;
import p368Rb.C5054I;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5632u;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5643x1;
import p377S.C5647z;
import p389Sb.C6152u1;
import p389Sb.C6157v;
import p397T.C6218a;
import p438V0.C6981a0;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p628f.C18348g;
import p757m1.C20535o;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p902ui.C23534e;
import p902ui.C23535f;
import p902ui.C23539j;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Q9.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C4769m {
    /* JADX INFO: renamed from: a */
    public static final void m7042a(final int i10, final int i11, InterfaceC25604n interfaceC25604n, final int i12) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1835318688);
        int i13 = (c25613qMo31819i.mo31815e(i11) ? 32 : 16) | i12;
        if ((i13 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            float f10 = C4759c.f15932b;
            C25519E1 c25519e1 = C5068n.f17224c;
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, i10), C5550O0.m8152j(interfaceC4280iM8194e, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, f10, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, 8), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(i11), 0L, 0, false, 2, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36252f.m24823d(c25613qMo31819i), c25613q, 0, ((i13 >> 3) & 14) | 24576, 113656);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(i10, i11, i12) { // from class: Q9.i

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ int f15958a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ int f15959b;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(7);
                    C4769m.m7042a(this.f15958a, this.f15959b, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final void m7043b(final boolean z10, final boolean z11, final boolean z12, final InterfaceC21222a onClickContinue, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        Integer num;
        boolean z13;
        List list;
        C4770n c4770n;
        C19981l.m26525g(onClickContinue, "onClickContinue");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-191548946);
        int i12 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | (c25613qMo31819i.mo31813c(z11) ? 32 : 16) | (c25613qMo31819i.mo31813c(z12) ? 256 : 128) | (c25613qMo31819i.mo31797C(onClickContinue) ? 2048 : 1024);
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Object[] objArr = new Object[0];
            c25613qMo31819i.mo31810P(-497271244);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (objMo31795A == c26305a) {
                objMo31795A = new C4760d(0);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) C3411d.m5323d(objArr, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 48);
            Object objMo31835y = c25613qMo31819i.mo31835y(C18348g.f58979a);
            BaseActivity baseActivity = objMo31835y instanceof BaseActivity ? (BaseActivity) objMo31835y : null;
            c25613qMo31819i.mo31810P(-497261738);
            boolean zMo31809O = c25613qMo31819i.mo31809O(baseActivity);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31809O || objMo31795A2 == c26305a) {
                objMo31795A2 = new C4758b(baseActivity);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            final C4758b c4758b = (C4758b) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            Unit unit = Unit.f64582a;
            c25613qMo31819i.mo31810P(-497258897);
            int i13 = i12 & 896;
            boolean zMo31797C = (i13 == 256) | c25613qMo31819i.mo31797C(c4758b);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C4766j(z12, c4758b, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-497252773);
            boolean zMo31797C2 = (i13 == 256) | c25613qMo31819i.mo31797C(c4758b) | ((i12 & 7168) == 2048);
            Object objMo31795A4 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A4 == c26305a) {
                objMo31795A4 = new InterfaceC21222a() { // from class: Q9.e
                    @Override // p803oi.InterfaceC21222a
                    public final Object invoke() {
                        if (!z12) {
                            C13332c.m16937h(c4758b, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.NAVIGATE, "Continue", null, null, null, null, null, null, 1008);
                        }
                        onClickContinue.invoke();
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A4);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A4;
            Object objM3855d = C2448C.m3855d(-497239121, c25613qMo31819i, false);
            if (objM3855d == c26305a) {
                objM3855d = Boolean.valueOf(C0767v.m1394e().m26791a().isLoggedIn());
                c25613qMo31819i.mo31830t(objM3855d);
            }
            boolean zBooleanValue = ((Boolean) objM3855d).booleanValue();
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-497236769);
            Object objMo31795A5 = c25613qMo31819i.mo31795A();
            if (objMo31795A5 == c26305a) {
                C4777a.f15977a.getClass();
                objMo31795A5 = Boolean.valueOf(C4777a.m7056j());
                c25613qMo31819i.mo31830t(objMo31795A5);
            }
            boolean zBooleanValue2 = ((Boolean) objMo31795A5).booleanValue();
            c25613qMo31819i.m31917Y(false);
            if (zBooleanValue2) {
                i11 = R.string.privacy_subtitle_subscribed;
            } else {
                i11 = zBooleanValue ? R.string.privacy_subtitle_signed_in : R.string.gdpr_button_title;
            }
            Integer numValueOf = Integer.valueOf(i11);
            c25613qMo31819i.mo31810P(-497221416);
            if (z10) {
                c25613qMo31819i.mo31810P(603870843);
                Resources resources = (Resources) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
                c25613qMo31819i.mo31810P(-2106452169);
                boolean zMo31809O2 = c25613qMo31819i.mo31809O(resources) | c25613qMo31819i.mo31815e(R.array.whats_new_features);
                Object objMo31795A6 = c25613qMo31819i.mo31795A();
                if (zMo31809O2 || objMo31795A6 == c26305a) {
                    TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.whats_new_features);
                    String str = "obtainTypedArray(...)";
                    C19981l.m26524f(typedArrayObtainTypedArray, "obtainTypedArray(...)");
                    C23535f c23535fM29866n = C23539j.m29866n(0, typedArrayObtainTypedArray.length());
                    ArrayList arrayList = new ArrayList();
                    Iterator<Integer> it = c23535fM29866n.iterator();
                    while (((C23534e) it).f78737c) {
                        Integer num2 = numValueOf;
                        int resourceId = typedArrayObtainTypedArray.getResourceId(((AbstractC10052D) it).mo2110a(), 0);
                        if (resourceId == 0) {
                            c4770n = null;
                        } else {
                            TypedArray typedArrayObtainTypedArray2 = resources.obtainTypedArray(resourceId);
                            C19981l.m26524f(typedArrayObtainTypedArray2, str);
                            int resourceId2 = typedArrayObtainTypedArray2.getResourceId(0, 0);
                            int resourceId3 = typedArrayObtainTypedArray2.getResourceId(1, 0);
                            int resourceId4 = typedArrayObtainTypedArray2.getResourceId(2, 0);
                            c4770n = (resourceId2 == 0 || resourceId3 == 0 || resourceId4 == 0) ? null : new C4770n(resourceId2, resourceId3, resourceId4);
                            typedArrayObtainTypedArray2.recycle();
                        }
                        if (c4770n != null) {
                            arrayList.add(c4770n);
                        }
                        str = str;
                        numValueOf = num2;
                        typedArrayObtainTypedArray = typedArrayObtainTypedArray;
                    }
                    num = numValueOf;
                    typedArrayObtainTypedArray.recycle();
                    c25613qMo31819i.mo31830t(arrayList);
                    objMo31795A6 = arrayList;
                } else {
                    num = numValueOf;
                }
                list = (List) objMo31795A6;
                z13 = false;
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i.m31917Y(false);
            } else {
                i12 = i12;
                num = numValueOf;
                z13 = false;
                list = C10085x.f36819a;
            }
            List list2 = list;
            c25613qMo31819i.m31917Y(z13);
            boolean zBooleanValue3 = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
            c25613qMo31819i.mo31810P(-497215048);
            boolean zMo31797C3 = c25613qMo31819i.mo31797C(c4758b) | (i13 == 256) | c25613qMo31819i.mo31809O(interfaceC25623t0);
            Object objMo31795A7 = c25613qMo31819i.mo31795A();
            if (zMo31797C3 || objMo31795A7 == c26305a) {
                objMo31795A7 = new C4418j(z12, c4758b, interfaceC25623t0);
                c25613qMo31819i.mo31830t(objMo31795A7);
            }
            InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A7;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-497199225);
            boolean zMo31809O3 = c25613qMo31819i.mo31809O(interfaceC25623t0);
            Object objMo31795A8 = c25613qMo31819i.mo31795A();
            if (zMo31809O3 || objMo31795A8 == c26305a) {
                objMo31795A8 = new C0693h0(interfaceC25623t0, 1);
                c25613qMo31819i.mo31830t(objMo31795A8);
            }
            InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A8;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(-497194938);
            boolean zMo31809O4 = c25613qMo31819i.mo31809O(interfaceC21222a);
            Object objMo31795A9 = c25613qMo31819i.mo31795A();
            if (zMo31809O4 || objMo31795A9 == c26305a) {
                objMo31795A9 = new C4762f(interfaceC21222a, 0);
                c25613qMo31819i.mo31830t(objMo31795A9);
            }
            c25613qMo31819i.m31917Y(false);
            m7044c(num, list2, zBooleanValue3, z11, interfaceC21222a2, interfaceC21222a3, (InterfaceC21222a) objMo31795A9, c25613qMo31819i, (i12 << 6) & 7168);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, z11, z12, onClickContinue, i10) { // from class: Q9.g

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f15946a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f15947b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f15948c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f15949d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z14 = this.f15948c;
                    InterfaceC21222a interfaceC21222a4 = this.f15949d;
                    C4769m.m7043b(this.f15946a, this.f15947b, z14, interfaceC21222a4, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m7044c(final Integer num, final List list, final boolean z10, final boolean z11, final InterfaceC21222a interfaceC21222a, final InterfaceC21222a interfaceC21222a2, final InterfaceC21222a interfaceC21222a3, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        boolean z12;
        InterfaceC21222a interfaceC21222a4;
        InterfaceC4280i interfaceC4280iM8203n;
        InterfaceC4280i.a aVar;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-850218992);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(num) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(list) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            z12 = z10;
            i11 |= c25613qMo31819i.mo31813c(z12) ? 256 : 128;
        } else {
            z12 = z10;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            interfaceC21222a4 = interfaceC21222a;
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a4) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        } else {
            interfaceC21222a4 = interfaceC21222a;
        }
        if ((196608 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i10) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a3) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            C20535o c20535o = ExtensionsKt.f52459a;
            c25613qMo31819i.mo31810P(-1124736315);
            if (C5054I.m7345a(c25613qMo31819i)) {
                float f10 = ((Resources) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30410c)).getConfiguration().smallestScreenWidthDp;
                C25519E1 c25519e1 = C5068n.f17224c;
                interfaceC4280iM8203n = C5589f1.m8203n(aVar2, Math.min(((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36385q, f10 - (((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36371c * 2)));
                c25613qMo31819i.m31917Y(false);
            } else {
                interfaceC4280iM8203n = C5589f1.m8193d(aVar2, 1.0f);
                c25613qMo31819i.m31917Y(false);
            }
            C25519E1 c25519e2 = C5068n.f17225d;
            long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36206p;
            c25613qMo31819i.mo31810P(1461926447);
            InterfaceC6991f0 interfaceC6991f0 = C5054I.m7345a(c25613qMo31819i) ? ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36225a : C6981a0.f23513a;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM8203n, j10, interfaceC6991f0);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM4886b, 0.0f, 0.0f, 0.0f, C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19119l, c25613qMo31819i).mo8153a(), 7);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C6157v.f20766a.m8449b(c25613qMo31819i, 54);
            c25613qMo31819i.mo31810P(38111525);
            if (!list.isEmpty()) {
                m7042a(R.string.whats_new_title, 5, c25613qMo31819i, 6);
            }
            c25613qMo31819i.m31917Y(false);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5632u.m8234a(new C5642x0(1.0f, true), null, C1853i.m3073c(1099000796, true, new C4768l(list, num), c25613qMo31819i), c25613qMo31819i, 3072, 6);
            c25613qMo31819i.mo31810P(38283188);
            if (z11) {
                float f11 = C4759c.f15935e;
                C25519E1 c25519e3 = C5068n.f17224c;
                int i12 = i11 >> 3;
                boolean z13 = z12;
                aVar = aVar2;
                PrivacyLinkWithModalKt.PrivacyLinkWithDialog(C5550O0.m8152j(aVar2, ((C9927l) c25613qMo31819i.mo31835y(c25519e3)).f36370b, f11, ((C9927l) c25613qMo31819i.mo31835y(c25519e3)).f36370b, 0.0f, 8), PrivacyBundle.INSTANCE.getMusic(), z13, interfaceC21222a4, interfaceC21222a2, c25613qMo31819i, (i11 & 896) | (i12 & 7168) | (i12 & 57344), 0);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                aVar = aVar2;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            float f12 = C4759c.f15936f;
            float f13 = C5054I.m7345a(c25613qMo31819i) ? C4759c.f15939i : C4759c.f15937g;
            C25519E1 c25519e4 = C5068n.f17224c;
            C25613q c25613q = c25613qMo31819i;
            C6152u1.m8442a(C4303q.m6520s(c25613qMo31819i, R.string.continue_button), interfaceC21222a3, C5550O0.m8151i(interfaceC4280iM8194e, ((C9927l) c25613qMo31819i.mo31835y(c25519e4)).f36370b, f12, ((C9927l) c25613qMo31819i.mo31835y(c25519e4)).f36370b, f13), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36202l, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36170J, 0.8f), ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36261o, false, c25613q, (i11 >> 15) & 112, C13449BR.explanation);
            c25613qMo31819i = c25613q;
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Q9.h
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    Integer num2 = num;
                    InterfaceC21222a interfaceC21222a5 = interfaceC21222a2;
                    InterfaceC21222a interfaceC21222a6 = interfaceC21222a3;
                    C4769m.m7044c(num2, list, z10, z11, interfaceC21222a, interfaceC21222a5, interfaceC21222a6, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
