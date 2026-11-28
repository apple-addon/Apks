package p970y7;

import ai.C8541r;
import androidx.paging.C9346y;
import bi.C10075n;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p073D7.C0811q;
import p073D7.C0812r;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2167z0;
import p228Kf.C3300f;
import p292Nj.InterfaceC4052G;
import p294O0.InterfaceC4280i;
import p355Qj.InterfaceC4864g;
import p368Rb.C5057c;
import p368Rb.C5058d;
import p377S.C5559T0;
import p377S.C5589f1;
import p377S.C5632u;
import p418U.C6509L;
import p423U4.C6611e;
import p423U4.C6612f;
import p423U4.C6613g;
import p423U4.C6614h;
import p469Wb.C7456s;
import p625ei.C18311f;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p880t7.C23299i;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: y7.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25321o {

    /* JADX INFO: renamed from: y7.o$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.collection2.composables.tracklist.CollectionTrackListKt$CloseSwipeActionsOnScroll$1$1", m24904f = "CollectionTrackList.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6509L f86917a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C7456s f86918b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6509L c6509l, C7456s c7456s, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f86917a = c6509l;
            this.f86918b = c7456s;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f86917a, this.f86918b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            if (this.f86917a.f21881i.mo4864b()) {
                this.f86918b.m9893b(null);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m31377a(C6509L c6509l, C7456s c7456s, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1579539320);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(c6509l) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(c7456s) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            Boolean boolValueOf = Boolean.valueOf(c6509l.f21881i.mo4864b());
            c25613qMo31819i.mo31810P(2100148031);
            boolean z10 = ((i11 & 14) == 4) | ((i11 & 112) == 32);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new a(c6509l, c7456s, null);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A, c25613qMo31819i);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C2167z0(i10, 2, c6509l, c7456s);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m31378b(InterfaceC4280i.a aVar, final C5559T0 c5559t0, final C6509L c6509l, final InterfaceC4864g trackListFlow, final InterfaceC25623t0 trackStates, final C0811q c0811q, final C0812r c0812r, final boolean z10, final C23299i c23299i, final InterfaceC21233l onEvent, final InterfaceC21237p onLibraryAction, final InterfaceC21237p onQueueAction, final C1852h c1852h, final C1852h c1852h2, final InterfaceC21237p interfaceC21237p, final InterfaceC21233l relatedContent, final C1852h c1852h3, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        List list;
        C6611e c6611e;
        C25613q c25613q;
        C6509L c6509l2;
        C25613q c25613q2;
        final InterfaceC4280i.a aVar2;
        C19981l.m26525g(trackListFlow, "trackListFlow");
        C19981l.m26525g(trackStates, "trackStates");
        C19981l.m26525g(onEvent, "onEvent");
        C19981l.m26525g(onLibraryAction, "onLibraryAction");
        C19981l.m26525g(onQueueAction, "onQueueAction");
        C19981l.m26525g(relatedContent, "relatedContent");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(507780906);
        int i13 = i10 | 6;
        if ((i10 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c5559t0) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c6509l) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31797C(trackListFlow) ? 2048 : 1024;
        }
        int i14 = i10 & 24576;
        int i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
        if (i14 == 0) {
            i13 |= c25613qMo31819i.mo31809O(trackStates) ? 16384 : 8192;
        }
        if ((i10 & 196608) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c0811q) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c0812r) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z10) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= c25613qMo31819i.mo31809O(c23299i) ? 67108864 : 33554432;
        }
        if ((i10 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i13 |= c25613qMo31819i.mo31797C(onEvent) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i12 = i11 | (c25613qMo31819i.mo31797C(onLibraryAction) ? 4 : 2);
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31797C(onQueueAction) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h2) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            if (c25613qMo31819i.mo31797C(interfaceC21237p)) {
                i15 = 16384;
            }
            i12 |= i15;
        }
        if ((i11 & 196608) == 0) {
            i12 |= c25613qMo31819i.mo31797C(relatedContent) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i12 |= c25613qMo31819i.mo31797C(c1852h3) ? 1048576 : 524288;
        }
        if ((i13 & 306783379) == 306783378 && (i12 & 599187) == 599186 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            c25613q2 = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            C9346y c9346y = C6614h.f22363a;
            c25613qMo31819i.mo31836z(388053246);
            C18311f c18311f = C18311f.f58862a;
            c25613qMo31819i.mo31836z(1046463091);
            boolean zMo31809O = c25613qMo31819i.mo31809O(trackListFlow);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                objMo31795A = new C6611e(trackListFlow);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            C6611e c6611e2 = (C6611e) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31836z(1046463169);
            boolean zMo31797C = c25613qMo31819i.mo31797C(c18311f) | c25613qMo31819i.mo31797C(c6611e2);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A2 == c26305a) {
                objMo31795A2 = new C6612f(c18311f, c6611e2, null);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(c6611e2, (InterfaceC21237p) objMo31795A2, c25613qMo31819i);
            c25613qMo31819i.mo31836z(1046463438);
            boolean zMo31797C2 = c25613qMo31819i.mo31797C(c18311f) | c25613qMo31819i.mo31797C(c6611e2);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C2 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C6613g(c18311f, c6611e2, null);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C25555V.m31754g(c6611e2, (InterfaceC21237p) objMo31795A3, c25613qMo31819i);
            c25613qMo31819i.m31917Y(false);
            List listM14356P = C10075n.m14356P(new Pair[]{c1852h != null ? new Pair("banner", c1852h) : null, c1852h2 != null ? new Pair("header", c1852h2) : null});
            c25613qMo31819i.mo31810P(-1116802495);
            if (c23299i != null) {
                list = listM14356P;
                C3300f.m5178d(c23299i, c6611e2, c6509l, ((ArrayList) listM14356P).size(), c25613qMo31819i, (i13 & 896) | ((i13 >> 24) & 14) | 64);
                c25613q = c25613qMo31819i;
                c6611e = c6611e2;
                c6509l2 = c6509l;
            } else {
                list = listM14356P;
                c6611e = c6611e2;
                c25613q = c25613qMo31819i;
                c6509l2 = c6509l;
            }
            c25613q.m31917Y(false);
            C5058d c5058dM7359b = C5057c.m7359b(c25613q);
            c25613q.mo31810P(755185371);
            c25613q.mo31810P(-1767603107);
            Object objMo31795A4 = c25613q.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C7456s();
                c25613q.mo31830t(objMo31795A4);
            }
            C7456s c7456s = (C7456s) objMo31795A4;
            c25613q.m31917Y(false);
            c25613q.m31917Y(false);
            m31377a(c6509l2, c7456s, c25613q, (i13 >> 6) & 14);
            c25613q2 = c25613q;
            C5632u.m8234a(C5589f1.m8194e(r32, 1.0f), null, C1853i.m3073c(-1556978028, true, new C25326t(c6509l2, c5559t0, list, c6611e, trackStates, c7456s, c5058dM7359b.f17212f, z10, c0811q, c0812r, onEvent, onLibraryAction, onQueueAction, interfaceC21237p, c1852h3, relatedContent), c25613q2), c25613q2, 3072, 6);
            aVar2 = aVar3;
        }
        C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: y7.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    int iM16738m2 = C13017o.m16738m(i11);
                    C5559T0 c5559t1 = c5559t0;
                    C6509L c6509l3 = c6509l;
                    C0811q c0811q2 = c0811q;
                    C0812r c0812r2 = c0812r;
                    InterfaceC21233l interfaceC21233l = relatedContent;
                    C1852h c1852h4 = c1852h3;
                    C25321o.m31378b(aVar2, c5559t1, c6509l3, trackListFlow, trackStates, c0811q2, c0812r2, z10, c23299i, onEvent, onLibraryAction, onQueueAction, c1852h, c1852h2, interfaceC21237p, interfaceC21233l, c1852h4, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }
}
