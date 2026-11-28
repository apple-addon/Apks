package com.apple.android.music.widget.charts;

import ai.C8541r;
import android.os.Bundle;
import androidx.fragment.app.C9009a0;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.mediaservices.amsuikit.pageview.controls.C16020j;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20647v;
import mc.C20615L;
import p032Ba.C0280C;
import p039Bh.C0404b;
import p089E1.C0953M;
import p118F9.C1365k;
import p195J3.C2533x;
import p212K.C3058w;
import p228Kf.C3300f;
import p234L0.C3414g;
import p292Nj.C4060K;
import p292Nj.InterfaceC4052G;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p296O2.C4315j;
import p361R4.C5012i;
import p361R4.C5013j;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p388Sa.C5780Q;
import p389Sb.C6157v;
import p397T.C6218a;
import p398T0.InterfaceC6251o;
import p408Ta.C6400b0;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6518d;
import p438V0.C6981a0;
import p438V0.C6997i0;
import p539a0.C8365h;
import p558b0.C9608J;
import p558b0.C9635S0;
import p558b0.C9638T0;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p808p1.InterfaceC21430a1;
import p865s3.AbstractC23015a;
import p888u1.C23398c;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: com.apple.android.music.widget.charts.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/widget/charts/a;", "Lmc/v;", "<init>", "()V", "g", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class C15643a extends AbstractC20647v {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f53012b = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f53013a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ChartsWidgetConfigViewModel.class), new h(), new i(), new j());

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.widget.charts.ChartsWidgetDataSourceFragment$PageContent$1$1", m24904f = "ChartsWidgetDataSourceFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C6509L f53014a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC6251o f53015b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21430a1 f53016c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C6509L c6509l, InterfaceC6251o interfaceC6251o, InterfaceC21430a1 interfaceC21430a1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f53014a = c6509l;
            this.f53015b = interfaceC6251o;
            this.f53016c = interfaceC21430a1;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f53014a, this.f53015b, this.f53016c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            if (this.f53014a.f21881i.mo4864b()) {
                this.f53015b.mo8556x(false);
                InterfaceC21430a1 interfaceC21430a1 = this.f53016c;
                if (interfaceC21430a1 != null) {
                    interfaceC21430a1.mo28178b();
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ChartsWidgetConfigViewModel.C15629a f53017a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C15643a f53018b;

        public b(ChartsWidgetConfigViewModel.C15629a c15629a, C15643a c15643a) {
            this.f53017a = c15629a;
            this.f53018b = c15643a;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            InterfaceC6518d stickyHeader = interfaceC6518d;
            num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num2.intValue();
            C19981l.m26525g(stickyHeader, "$this$stickyHeader");
            if ((iIntValue & 129) == 128 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                ChartsWidgetConfigViewModel.C15629a c15629a = this.f53017a;
                Integer num3 = c15629a.f52978b;
                interfaceC25604n2.mo31810P(429345143);
                String strM6520s = num3 == null ? null : C4303q.m6520s(interfaceC25604n2, num3.intValue());
                interfaceC25604n2.mo31804J();
                if (strM6520s == null && (strM6520s = c15629a.f52977a) == null) {
                    strM6520s = "";
                }
                this.f53018b.m19507f1(strM6520s, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5780Q f53019a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C15643a f53020b;

        public c(C5780Q c5780q, C15643a c15643a) {
            this.f53019a = c5780q;
            this.f53020b = c15643a;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            Serializable serializable = this.f53019a.f19479a;
            String str = serializable instanceof String ? (String) serializable : null;
            if (str != null) {
                C15643a c15643a = this.f53020b;
                c15643a.m19508g1().selectDataSource(str);
                c15643a.m27213d1();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C16020j f53021a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ArrayList f53022b;

        public d(C16020j c16020j, ArrayList arrayList) {
            this.f53021a = c16020j;
            this.f53022b = arrayList;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            int iIntValue = num.intValue();
            return this.f53021a.invoke(Integer.valueOf(iIntValue), this.f53022b.get(iIntValue));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f53023a;

        public e(ArrayList arrayList) {
            this.f53023a = arrayList;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            this.f53023a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ ArrayList f53024a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ChartsWidgetConfigViewModel.C15629a f53025b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C15643a f53026c;

        public f(ArrayList arrayList, ChartsWidgetConfigViewModel.C15629a c15629a, C15643a c15643a) {
            this.f53024a = arrayList;
            this.f53025b = c15629a;
            this.f53026c = c15643a;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            int i10;
            InterfaceC6518d interfaceC6518d2 = interfaceC6518d;
            int iIntValue = num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC25604n2.mo31809O(interfaceC6518d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
            }
            if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
                C5780Q c5780q = (C5780Q) this.f53024a.get(iIntValue);
                interfaceC25604n2.mo31810P(425211894);
                boolean z10 = iIntValue == C10076o.m14389s(this.f53025b.f52979c);
                String str = c5780q.f19480b;
                C15643a c15643a = this.f53026c;
                boolean zM26521c = C19981l.m26521c(c5780q.f19479a, c15643a.m19508g1().getDataSourcePlaylistId());
                interfaceC25604n2.mo31810P(429366736);
                boolean zMo31797C = interfaceC25604n2.mo31797C(c5780q) | interfaceC25604n2.mo31797C(c15643a);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new c(c5780q, c15643a);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                C20615L.m27170c(0, C3058w.m4886b(C3300f.m5179f(InterfaceC4280i.a.f14547a, C20615L.m27171d(iIntValue == 0, z10, interfaceC25604n2)), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q, C6981a0.f23513a), str, interfaceC21222a, interfaceC25604n2, zM26521c);
                interfaceC25604n2.mo31810P(429384828);
                if (!z10) {
                    C20615L.m27168a(interfaceC25604n2, 0);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class g {

        /* JADX INFO: renamed from: a */
        public static final float f53027a = 12;

        /* JADX INFO: renamed from: b */
        public static final float f53028b = 8;
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return C15643a.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return C15643a.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.widget.charts.a$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = C15643a.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    @Override // mc.AbstractC20647v
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-889724048);
        C6509L c6509lM8762a = C6512O.m8762a(0, interfaceC25604n, 3);
        float f10 = ((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b;
        C6157v.f20766a.getClass();
        C5559T0 c5559t0M8445e = C6157v.m8445e(false, 0.0f, interfaceC25604n, C13449BR.showMoreOptionsButton, 2);
        InterfaceC6251o interfaceC6251o = (InterfaceC6251o) interfaceC25604n.mo31835y(C21471o0.f69652i);
        InterfaceC21430a1 interfaceC21430a1 = (InterfaceC21430a1) interfaceC25604n.mo31835y(C21471o0.f69659p);
        Boolean boolValueOf = Boolean.valueOf(c6509lM8762a.f21881i.mo4864b());
        interfaceC25604n.mo31810P(-637546778);
        boolean zMo31809O = interfaceC25604n.mo31809O(c6509lM8762a) | interfaceC25604n.mo31797C(interfaceC6251o) | interfaceC25604n.mo31809O(interfaceC21430a1);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == obj) {
            objMo31795A = new a(c6509lM8762a, interfaceC6251o, interfaceC21430a1, null);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C25555V.m31754g(boolValueOf, (InterfaceC21237p) objMo31795A, interfaceC25604n);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
        C5584e.l lVar = C5584e.f18974c;
        C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
        C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, interfaceC25604n, 0);
        int iHashCode = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, interfaceC25604n);
        InterfaceC21000g.f68439I.getClass();
        C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar3);
        } else {
            interfaceC25604n.mo31828r();
        }
        InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
        C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n);
        InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
        C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
        C25528H1.m31690a(interfaceC25604n, numValueOf, bVar);
        InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
        C25528H1.m31691b(interfaceC25604n, c26255a);
        InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
        C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n);
        InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, f10, c5559t0M8445e.f18912c, f10, 0.0f, 8);
        C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, interfaceC25604n, 0);
        int iHashCode2 = Long.hashCode(interfaceC25604n.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, interfaceC25604n);
        if (interfaceC25604n.mo31821k() == null) {
            C4060K.m6155g();
            throw null;
        }
        interfaceC25604n.mo31801G();
        if (interfaceC25604n.mo31817g()) {
            interfaceC25604n.mo31802H(aVar3);
        } else {
            interfaceC25604n.mo31828r();
        }
        C25528H1.m31692c(c5647zM8244a2, cVar, interfaceC25604n);
        C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n);
        C1365k.m2301e(iHashCode2, interfaceC25604n, bVar, interfaceC25604n, c26255a);
        C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n);
        C0280C.f970a.m530d(C4303q.m6520s(interfaceC25604n, R.string.appwidget_config_charts_title), 0, interfaceC25604n, C13449BR.showDescription, 2);
        String searchQuery = m19508g1().getSearchQuery();
        interfaceC25604n.mo31810P(319516357);
        boolean zMo31797C = interfaceC25604n.mo31797C(this);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == obj) {
            objMo31795A2 = new C5012i(this, 13);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        m19506e1(searchQuery, (InterfaceC21233l) objMo31795A2, interfaceC25604n, 0);
        interfaceC25604n.mo31831u();
        if (1.0f <= 0.0d) {
            C6218a.m8500a("invalid weight; must be greater than zero");
        }
        InterfaceC4280i interfaceC4280iM726g = C0404b.m726g(new C5642x0(1.0f, true));
        C5559T0 c5559t0M6555j = C4315j.m6555j(C6157v.m8444d(C0953M.m1665f(interfaceC25604n, R.dimen.default_padding), interfaceC25604n, 48, 0), C5550O0.m8143a(f10, 2), interfaceC25604n);
        interfaceC25604n.mo31810P(59971222);
        boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
        Object objMo31795A3 = interfaceC25604n.mo31795A();
        if (zMo31797C2 || objMo31795A3 == obj) {
            objMo31795A3 = new C3414g(this, 9);
            interfaceC25604n.mo31830t(objMo31795A3);
        }
        interfaceC25604n.mo31804J();
        C6517c.m8768a(interfaceC4280iM726g, c6509lM8762a, c5559t0M6555j, null, null, null, false, null, (InterfaceC21233l) objMo31795A3, interfaceC25604n, 0, 504);
        interfaceC25604n.mo31831u();
        interfaceC25604n.mo31804J();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: e1 */
    public final void m19506e1(String str, InterfaceC21233l<? super String, Unit> interfaceC21233l, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC21430a1 interfaceC21430a1;
        InterfaceC4280i.a aVar;
        ?? r10;
        C25613q c25613q;
        C25613q c25613q2;
        final String str2 = str;
        final InterfaceC21233l<? super String, Unit> interfaceC21233l2 = interfaceC21233l;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(297399930);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31809O(str2) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q2 = c25613qMo31819i;
        } else {
            InterfaceC21430a1 interfaceC21430a2 = (InterfaceC21430a1) c25613qMo31819i.mo31835y(C21471o0.f69659p);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.search);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5550O0.m8150h(C5589f1.m8194e(aVar2, 1.0f), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.padding_8), 1), C8365h.m10884a(C0953M.m1665f(c25613qMo31819i, R.dimen.corner_radius_xl)));
            C25519E1 c25519e1 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C3058w.m4886b(interfaceC4280iM5179f, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36207q, C6981a0.f23513a), C0953M.m1665f(c25613qMo31819i, R.dimen.settings_list_item_horizontal_padding), g.f53027a);
            C4276e c4276e = InterfaceC4274c.a.f14520a;
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            C4276e.b bVar2 = InterfaceC4274c.a.f14530k;
            C5584e.k kVar = C5584e.f18972a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.m8186g(g.f53028b), bVar2, c25613qMo31819i, 54);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(aVar2, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C25613q c25613q3 = c25613qMo31819i;
            C23984R1.m30321b(C23398c.m29691a(R.drawable.ic_search_magnifyingglass, c25613qMo31819i, 6), null, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A, c25613q3, 56, 4);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
            int iHashCode3 = Long.hashCode(c25613q3.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q3.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(c5642x0, c25613q3);
            c25613q3.mo31801G();
            if (c25613q3.f88052S) {
                c25613q3.mo31802H(aVar3);
            } else {
                c25613q3.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613q3);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q3);
            C2533x.m4044f(iHashCode3, c25613q3, bVar, c25613q3, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q3);
            c25613q3.mo31810P(-1128069277);
            if (str.length() == 0) {
                interfaceC21430a1 = interfaceC21430a2;
                r10 = 0;
                aVar = aVar2;
                C23995S5.m30325b(strM6520s, null, ((C9916a) c25613q3.mo31835y(c25519e1)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613q3.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613q3), c25613q3, 0, 0, 131066);
                c25613q = c25613q3;
            } else {
                interfaceC21430a1 = interfaceC21430a2;
                aVar = aVar2;
                r10 = 0;
                c25613q = c25613q3;
            }
            c25613q.m31917Y(r10);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            C25665X c25665xM31994a = C25665X.m31994a(((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36258l.m24823d(c25613q), ((C9916a) c25613q.mo31835y(c25519e1)).f36216z, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            C6997i0 c6997i0 = new C6997i0(((C9916a) c25613q.mo31835y(c25519e1)).f36170J);
            C9638T0 c9638t0 = new C9638T0(r10, r10, 3, C13449BR.duration);
            c25613q.mo31810P(-1128038779);
            InterfaceC21430a1 interfaceC21430a3 = interfaceC21430a1;
            boolean zMo31809O = c25613q.mo31809O(interfaceC21430a3);
            Object objMo31795A = c25613q.mo31795A();
            if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5013j(interfaceC21430a3, 9);
                c25613q.mo31830t(objMo31795A);
            }
            c25613q.m31917Y(r10);
            C25613q c25613q4 = c25613q;
            interfaceC21233l2 = interfaceC21233l;
            str2 = str;
            C9608J.m13972b(str2, interfaceC21233l2, interfaceC4280iM8194e, false, c25665xM31994a, c9638t0, new C9635S0(null, null, null, (InterfaceC21233l) objMo31795A, null, 47), true, 0, 0, null, null, null, c6997i0, null, c25613q4, (i12 & 14) | 102236544 | (i12 & 112), 0, 48664);
            C25613q c25613q5 = c25613q4;
            C1365k.m2303g(c25613q5, true, true, true);
            c25613q2 = c25613q5;
        }
        C25550S0 c25550s0M31919a0 = c25613q2.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: nc.f
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).intValue();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    this.f67481a.m19506e1(str2, interfaceC21233l2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: f1 */
    public final void m19507f1(String str, InterfaceC25604n interfaceC25604n, int i10) {
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(876526087);
        if ((((c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10) & 3) == 2 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            C25519E1 c25519e1 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C3058w.m4886b(interfaceC4280iM8194e, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36206p, C6981a0.f23513a), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), C0953M.m1665f(c25613qMo31819i, R.dimen.padding_8));
            Locale locale = Locale.getDefault();
            C19981l.m26524f(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
            c25613q = c25613qMo31819i;
            C23995S5.m30325b(upperCase, interfaceC4280iM8149g, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613qMo31819i), c25613q, 0, 0, 131064);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C6400b0(i10, 3, this, str);
        }
    }

    /* JADX INFO: renamed from: g1 */
    public final ChartsWidgetConfigViewModel m19508g1() {
        return (ChartsWidgetConfigViewModel) this.f53013a.getValue();
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m19508g1().loadChartSections();
        m19508g1().resetSearch();
    }
}
