package com.apple.android.music.social.fragments;

import ac.C8475b;
import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bb.C9908b;
import bi.C10056H;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import com.apple.android.music.p586ui.modal.C15375H;
import com.apple.android.music.p586ui.modal.C15406X;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.social.viewmodel.SocialProfileRoomViewModel;
import com.apple.android.music.social.viewmodel.SocialProfileViewModel;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p087E.C0911a;
import p112F3.C1255m;
import p116F7.C1319b;
import p116F7.C1323f;
import p116F7.C1324g;
import p116F7.C1329l;
import p116F7.C1330m;
import p116F7.C1331n;
import p116F7.C1332o;
import p116F7.C1336s;
import p151H0.C1853i;
import p212K.C3024k1;
import p212K.C3027l1;
import p282N8.InterfaceC3945q;
import p292Nj.C4059J0;
import p295O1.C4303q;
import p298O4.C4346C;
import p324P9.C4594f;
import p347Qb.C4777a;
import p368Rb.C5068n;
import p377S.C5546M0;
import p388Sa.C5773J;
import p388Sa.C5775L;
import p389Sb.C5894K1;
import p508Yb.AbstractC7975i;
import p529Zb.C8259f;
import p529Zb.InterfaceC8260g;
import p550ab.AbstractC8472f;
import p550ab.AbstractC8473g;
import p550ab.C8469c;
import p568bc.C9916a;
import p581cb.C10190L0;
import p581cb.C10253l1;
import p602db.C18079e;
import p731k8.C19754V;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p865s3.AbstractC23015a;
import p943x2.C24875T;
import p984z0.C25512C0;
import p984z0.C25520F;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/social/fragments/SocialProfileFragment;", "LYb/i;", "<init>", "()V", "Lab/g;", "uiState", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SocialProfileFragment extends AbstractC7975i {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f51437g = 0;

    /* JADX INFO: renamed from: a */
    public C4059J0 f51438a;

    /* JADX INFO: renamed from: b */
    public final C25512C0 f51439b;

    /* JADX INFO: renamed from: c */
    public final C25512C0 f51440c;

    /* JADX INFO: renamed from: d */
    public final C25512C0 f51441d;

    /* JADX INFO: renamed from: e */
    public final C9163d0 f51442e;

    /* JADX INFO: renamed from: f */
    public final C8259f f51443f;

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15138a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C15138a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            int i10 = 4;
            int i11 = 3;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i12 = SocialProfileFragment.f51437g;
                SocialProfileFragment socialProfileFragment = SocialProfileFragment.this;
                InterfaceC25623t0 interfaceC25623t0M16721f = C13012j.m16721f(socialProfileFragment.m19142t1().getSectionsState(), AbstractC8473g.b.f29373a, interfaceC25604n2, 48);
                InterfaceC3945q interfaceC3945q = (InterfaceC3945q) interfaceC25604n2.mo31835y(C5068n.f17230i);
                AbstractC8473g abstractC8473g = (AbstractC8473g) interfaceC25623t0M16721f.getValue();
                interfaceC25604n2.mo31810P(-2034881020);
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC25623t0M16721f) | interfaceC25604n2.mo31797C(socialProfileFragment) | interfaceC25604n2.mo31797C(interfaceC3945q);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new C15210q(socialProfileFragment, interfaceC3945q, interfaceC25623t0M16721f, null);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C25555V.m31754g(abstractC8473g, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
                AbstractC8473g abstractC8473g2 = (AbstractC8473g) interfaceC25623t0M16721f.getValue();
                interfaceC25604n2.mo31810P(-2034872856);
                boolean zMo31797C = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C1329l(socialProfileFragment, 10);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-2034870689);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C1330m(socialProfileFragment, 9);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                InterfaceC21222a interfaceC21222a2 = (InterfaceC21222a) objMo31795A3;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-2034868741);
                boolean zMo31797C3 = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C3 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C1331n(socialProfileFragment, 6);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) objMo31795A4;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-2034866654);
                boolean zMo31797C4 = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31797C4 || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C1332o(socialProfileFragment, i11);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                InterfaceC21222a interfaceC21222a4 = (InterfaceC21222a) objMo31795A5;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-2034864589);
                boolean zMo31797C5 = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A6 = interfaceC25604n2.mo31795A();
                if (zMo31797C5 || objMo31795A6 == c26305a) {
                    objMo31795A6 = new C5773J(socialProfileFragment, i10);
                    interfaceC25604n2.mo31830t(objMo31795A6);
                }
                InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A6;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-2034861834);
                boolean zMo31797C6 = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A7 = interfaceC25604n2.mo31795A();
                if (zMo31797C6 || objMo31795A7 == c26305a) {
                    objMo31795A7 = new C15209p(socialProfileFragment, 0);
                    interfaceC25604n2.mo31830t(objMo31795A7);
                }
                InterfaceC21238q interfaceC21238q = (InterfaceC21238q) objMo31795A7;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-2034852087);
                boolean zMo31797C7 = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A8 = interfaceC25604n2.mo31795A();
                if (zMo31797C7 || objMo31795A8 == c26305a) {
                    objMo31795A8 = new C1336s(socialProfileFragment, 1);
                    interfaceC25604n2.mo31830t(objMo31795A8);
                }
                InterfaceC21237p interfaceC21237p = (InterfaceC21237p) objMo31795A8;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-2034847837);
                boolean zMo31797C8 = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A9 = interfaceC25604n2.mo31795A();
                if (zMo31797C8 || objMo31795A9 == c26305a) {
                    objMo31795A9 = new C5775L(socialProfileFragment, 7);
                    interfaceC25604n2.mo31830t(objMo31795A9);
                }
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A9;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-2034845469);
                boolean zMo31797C9 = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A10 = interfaceC25604n2.mo31795A();
                if (zMo31797C9 || objMo31795A10 == c26305a) {
                    objMo31795A10 = new C4346C(socialProfileFragment, i10);
                    interfaceC25604n2.mo31830t(objMo31795A10);
                }
                InterfaceC21222a interfaceC21222a5 = (InterfaceC21222a) objMo31795A10;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(-2034843451);
                boolean zMo31797C10 = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A11 = interfaceC25604n2.mo31795A();
                if (zMo31797C10 || objMo31795A11 == c26305a) {
                    objMo31795A11 = new C5546M0(socialProfileFragment, 14);
                    interfaceC25604n2.mo31830t(objMo31795A11);
                }
                interfaceC25604n2.mo31804J();
                C10190L0.m14715e(abstractC8473g2, interfaceC21222a, interfaceC21222a2, interfaceC21222a3, interfaceC21222a4, interfaceC21233l, interfaceC21238q, interfaceC21237p, interfaceC21233l2, interfaceC21222a5, (InterfaceC21233l) objMo31795A11, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15139b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C15139b() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.block_user);
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36198h;
                interfaceC25604n2.mo31810P(-2034826135);
                SocialProfileFragment socialProfileFragment = SocialProfileFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C3024k1(socialProfileFragment, 5);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) objMo31795A, null, j10, null, interfaceC25604n2, 0, 20);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15140c implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C15140c() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.cancel);
                interfaceC25604n2.mo31810P(-2034815168);
                SocialProfileFragment socialProfileFragment = SocialProfileFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(socialProfileFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C3027l1(socialProfileFragment, 4);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) objMo31795A, null, 0L, null, interfaceC25604n2, 0, 28);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15141d extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C15141d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return SocialProfileFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15142e extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C15141d f51448a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15142e(C15141d c15141d) {
            super(0);
            this.f51448a = c15141d;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f51448a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15143f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51449a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15143f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51449a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f51449a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.social.fragments.SocialProfileFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15144g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f51450a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15144g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f51450a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f51450a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    public SocialProfileFragment() {
        Boolean bool = Boolean.FALSE;
        this.f51439b = C0558f.m1093h(bool);
        this.f51440c = C0558f.m1093h(bool);
        this.f51441d = C0558f.m1093h("");
        C1319b c1319b = new C1319b(this, 5);
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C15142e(new C15141d()));
        this.f51442e = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(SocialProfileViewModel.class), new C15143f(interfaceC8534kM11030a), new C15144g(interfaceC8534kM11030a), c1319b);
        this.f51443f = new C8259f();
    }

    /* JADX INFO: renamed from: w1 */
    public static final C15406X m19141w1(SocialProfileFragment socialProfileFragment, int i10) {
        float f10 = C15375H.f52059g;
        return new C15406X(Integer.valueOf(i10), null, null, null, C1255m.m2189c(socialProfileFragment.requireContext().getColor(R.color.label_color)), f10, 0.0f, null, null, false, null, null, null, 1048526);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ce  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        C8469c c8469c;
        ArrayList arrayList;
        interfaceC25604n.mo31810P(930776671);
        C25520F.m31681a(C5068n.f17229h.mo31680b(this.f51443f), C1853i.m3073c(999053727, true, new C15138a(), interfaceC25604n), interfaceC25604n, 56);
        interfaceC25604n.mo31810P(-581490158);
        boolean zBooleanValue = ((Boolean) this.f51439b.getValue()).booleanValue();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zBooleanValue) {
            interfaceC25604n.mo31810P(-581488191);
            boolean zMo31797C = interfaceC25604n.mo31797C(this);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C9908b(this, 3);
                interfaceC25604n.mo31830t(objMo31795A);
            }
            interfaceC25604n.mo31804J();
            C15457p.m19259a((InterfaceC21222a) objMo31795A, C1853i.m3073c(653449164, true, new C15139b(), interfaceC25604n), null, C1853i.m3073c(-1541779702, true, new C15140c(), interfaceC25604n), null, C15152b.f51467a, interfaceC25604n, 199728, 20);
        }
        interfaceC25604n.mo31804J();
        if (((Boolean) this.f51440c.getValue()).booleanValue()) {
            AbstractC8473g value = m19142t1().getSectionsState().getValue();
            AbstractC8473g.c cVar = value instanceof AbstractC8473g.c ? (AbstractC8473g.c) value : null;
            if (cVar == null || (arrayList = cVar.f29374a) == null) {
                c8469c = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (obj instanceof AbstractC8472f.c) {
                        arrayList2.add(obj);
                    }
                }
                AbstractC8472f.c cVar2 = (AbstractC8472f.c) C10083v.m14448d0(arrayList2);
                if (cVar2 != null) {
                    c8469c = cVar2.f29366a;
                } else {
                    c8469c = null;
                }
            }
            String str = c8469c != null ? c8469c.f29357d : null;
            String str2 = c8469c != null ? c8469c.f29355b : null;
            String str3 = (String) this.f51441d.getValue();
            interfaceC25604n.mo31810P(-581447316);
            boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C1323f(this, 10);
                interfaceC25604n.mo31830t(objMo31795A2);
            }
            InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A2;
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31810P(-581443141);
            boolean zMo31797C3 = interfaceC25604n.mo31797C(this);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C3 || objMo31795A3 == c26305a) {
                objMo31795A3 = new C1324g(this, 7);
                interfaceC25604n.mo31830t(objMo31795A3);
            }
            interfaceC25604n.mo31804J();
            C10253l1.m14737a(str, str2, str3, interfaceC21222a, (InterfaceC21222a) objMo31795A3, interfaceC25604n, 0);
        }
        interfaceC25604n.mo31804J();
    }

    @Override // p508Yb.AbstractC7975i
    public final InterfaceC8260g getLockupFactory() {
        return this.f51443f;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPage() {
        return "Profile_0";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageContext() {
        return "Profile";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final HashMap<String, Object> getMetricPageDetails() {
        if (!this.f51442e.isInitialized()) {
            return super.getMetricPageDetails();
        }
        C18079e profileMetrics = m19142t1().getProfileMetrics();
        return profileMetrics == null ? super.getMetricPageDetails() : C10056H.m14323r(new Pair(SocialProfileRoomViewModel.ATTRIBUTE_FOLLOW_STATE, profileMetrics.f58216a.toString()), new Pair("isVerified", Boolean.valueOf(profileMetrics.f58217b)), new Pair(PersonalSocialProfile.Attribute.IS_PRIVATE, Boolean.valueOf(profileMetrics.f58218c)));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Profile";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageUrl() {
        return null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return 0;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            m19142t1().init(bundle);
            return;
        }
        SocialProfileViewModel socialProfileViewModelM19142t1 = m19142t1();
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        socialProfileViewModelM19142t1.init(arguments);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onResume() {
        super.onResume();
        if (m19142t1().isSelfProfile()) {
            m19142t1().reload(true);
        }
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onSaveInstanceState(Bundle outState) {
        C19981l.m26525g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("key_profile_id", m19142t1().getProfileId());
        outState.putString("url", m19142t1().getUrl());
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        m19142t1().onStart();
        C4059J0 c4059j0 = this.f51438a;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        this.f51438a = null;
        if (getView() == null) {
            return;
        }
        InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
        C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        this.f51438a = C4594f.m6897b(C0911a.m1575g(viewLifecycleOwner), new C5894K1(this, 8));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStop() {
        super.onStop();
        getFloatingElementsViewModel().setTopGradientVisible(true);
        m19142t1().onStop();
        C4059J0 c4059j0 = this.f51438a;
        if (c4059j0 != null) {
            c4059j0.mo6132a(null);
        }
        this.f51438a = null;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        Window window;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        ActivityC9033t activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            C24875T.m30975a(window, false);
        }
        getFloatingElementsViewModel().setTopGradientVisible(false);
        m19142t1().reload(false);
        C19754V.m26292e(this, "social_edit_profile_result", new C15165o(this));
    }

    @Override // com.apple.android.music.common.fragment.C11883a
    public final void reload() {
        m19142t1().reload(false);
    }

    /* JADX INFO: renamed from: t1 */
    public final SocialProfileViewModel m19142t1() {
        return (SocialProfileViewModel) this.f51442e.getValue();
    }

    /* JADX INFO: renamed from: u1 */
    public final void m19143u1() {
        C4777a.f15977a.getClass();
        if (C4777a.m7056j()) {
            m19142t1().toggleFollow();
            return;
        }
        Context contextRequireContext = requireContext();
        C19981l.m26524f(contextRequireContext, "requireContext(...)");
        this.f51441d.setValue(C10253l1.m14743g(contextRequireContext));
        this.f51440c.setValue(Boolean.TRUE);
    }

    /* JADX INFO: renamed from: v1 */
    public final void m19144v1(boolean z10) {
        this.f51439b.setValue(Boolean.valueOf(z10));
    }
}
