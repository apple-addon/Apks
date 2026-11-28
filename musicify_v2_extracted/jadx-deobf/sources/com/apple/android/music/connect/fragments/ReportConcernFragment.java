package com.apple.android.music.connect.fragments;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9131C;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.collection.DialogFlowViewModel;
import com.apple.android.music.collection.DialogHostViewModel;
import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.fragment.DialogHostFragmentKt;
import com.apple.android.music.common.C11590T0;
import com.apple.android.music.common.EnumC11592U0;
import com.apple.android.music.connect.activity.ReportConcernViewModel;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.model.QueryContext;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.viewmodel.PlayerLyricsViewModel;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p087E.C0911a;
import p089E1.C0953M;
import p118F9.C1364j;
import p118F9.C1365k;
import p151H0.C1853i;
import p170I.C2150t0;
import p170I.C2167z0;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3020j0;
import p212K.C3058w;
import p214K1.C3076h;
import p292Nj.C4060K;
import p292Nj.C4101g;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C5831B1;
import p389Sb.C5852E1;
import p389Sb.C5863F5;
import p397T.C6218a;
import p418U.C6517c;
import p418U.InterfaceC6518d;
import p438V0.C6966L;
import p438V0.C6981a0;
import p438V0.C7017y;
import p438V0.InterfaceC6991f0;
import p508Yb.AbstractC7972f;
import p529Zb.C8257d;
import p539a0.C8363f;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p748l8.C20134b;
import p748l8.C20135c;
import p748l8.EnumC20133a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p865s3.AbstractC23015a;
import p888u1.C23396a;
import p920w0.C23880C1;
import p920w0.C23995S5;
import p920w0.C24019W1;
import p920w0.C24034Y2;
import p920w0.C24121j3;
import p920w0.C24206u5;
import p984z0.C25519E1;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\r²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\u0014\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\nX\u008a\u0084\u0002²\u0006\u000e\u0010\n\u001a\u0004\u0018\u00010\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/connect/fragments/ReportConcernFragment;", "LYb/f;", "<init>", "()V", "Ll8/b;", "concernsResponse", "Lcom/apple/android/music/common/T0;", "Lcom/apple/android/music/mediaapi/repository/MediaApiResponse;", "postConcernResult", "", "selectedConcernId", "Lcom/apple/android/music/player/viewmodel/PlayerLyricsViewModel;", "lyricsViewModel", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ReportConcernFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f44140c = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f44141a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f44142b;

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12291a implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List<Map.Entry<String, String>> f44143a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ ReportConcernFragment f44144b;

        /* JADX WARN: Multi-variable type inference failed */
        public C12291a(List<? extends Map.Entry<String, String>> list, ReportConcernFragment reportConcernFragment) {
            this.f44143a = list;
            this.f44144b = reportConcernFragment;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            InterfaceC6991f0 c8364g;
            InterfaceC21000g.a.e eVar;
            InterfaceC21000g.a.c cVar;
            InterfaceC21000g.a.C26255a c26255a;
            InterfaceC21000g.a.b bVar;
            InterfaceC6518d items = interfaceC6518d;
            int iIntValue = num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue2 = num2.intValue();
            C19981l.m26525g(items, "$this$items");
            if ((iIntValue2 & 48) == 0) {
                iIntValue2 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
            }
            int i10 = iIntValue2;
            if ((i10 & C13449BR.footerAction) == 144 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                long jM29690a = C23396a.m29690a(interfaceC25604n2, R.color.credits_section_background_color);
                List<Map.Entry<String, String>> list = this.f44143a;
                if (iIntValue == 0) {
                    interfaceC25604n2.mo31810P(-1736118639);
                    C25519E1 c25519e1 = C5068n.f17227f;
                    c8364g = new C8364g(((C9921f) interfaceC25604n2.mo31835y(c25519e1)).f36234j.f29036a, ((C9921f) interfaceC25604n2.mo31835y(c25519e1)).f36234j.f29037b, new C8363f(), new C8363f());
                    interfaceC25604n2.mo31804J();
                } else if (iIntValue == C10076o.m14389s(list)) {
                    interfaceC25604n2.mo31810P(-1735522261);
                    C25519E1 c25519e2 = C5068n.f17227f;
                    c8364g = new C8364g(new C8363f(), new C8363f(), ((C9921f) interfaceC25604n2.mo31835y(c25519e2)).f36234j.f29038c, ((C9921f) interfaceC25604n2.mo31835y(c25519e2)).f36234j.f29039d);
                    interfaceC25604n2.mo31804J();
                } else {
                    interfaceC25604n2.mo31810P(-1734946715);
                    interfaceC25604n2.mo31804J();
                    c8364g = C6981a0.f23513a;
                }
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(aVar, jM29690a, c8364g);
                C25519E1 c25519e3 = C5068n.f17224c;
                float f10 = ((C9927l) interfaceC25604n2.mo31835y(c25519e3)).f36375g;
                float f11 = ((C9927l) interfaceC25604n2.mo31835y(c25519e3)).f36375g;
                interfaceC25604n2.mo31810P(82595103);
                float fM1665f = iIntValue == 0 ? C0953M.m1665f(interfaceC25604n2, R.dimen.line_divider_stroke) : 0;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(82604047);
                float fM1665f2 = iIntValue == C10076o.m14389s(list) ? C0953M.m1665f(interfaceC25604n2, R.dimen.line_divider_stroke) : 0;
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM8151i = C5550O0.m8151i(interfaceC4280iM4886b, f10, fM1665f, f11, fM1665f2);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8151i, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5647zM8244a, cVar2, interfaceC25604n2);
                InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar2, interfaceC25604n2);
                Integer numValueOf = Integer.valueOf(iHashCode);
                InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar2);
                InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(interfaceC25604n2, c26255a2);
                InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
                interfaceC25604n2.mo31810P(-1407651255);
                if (iIntValue > 0) {
                    c26255a = c26255a2;
                    bVar = bVar2;
                    cVar = cVar2;
                    eVar = eVar2;
                    C23880C1.m30274a(C5589f1.m8194e(aVar, 1.0f), C0953M.m1665f(interfaceC25604n2, R.dimen.line_divider_stroke), 0L, interfaceC25604n2, 6, 4);
                } else {
                    eVar = eVar2;
                    cVar = cVar2;
                    c26255a = c26255a2;
                    bVar = bVar2;
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(aVar, C0953M.m1665f(interfaceC25604n2, R.dimen.report_concern_item_height), 0.0f, 2);
                interfaceC25604n2.mo31810P(-1407629940);
                ReportConcernFragment reportConcernFragment = this.f44144b;
                boolean zMo31797C = interfaceC25604n2.mo31797C(reportConcernFragment) | interfaceC25604n2.mo31797C(list) | ((i10 & 112) == 32);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C8257d(reportConcernFragment, list, iIntValue);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM8197h, false, null, null, (InterfaceC21222a) objMo31795A, 15);
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, interfaceC25604n2, 48);
                int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM4801c, interfaceC25604n2);
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar2);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a, cVar, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
                C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar, 0.0f, 0.0f, ((C9927l) interfaceC25604n2.mo31835y(c25519e3)).f36375g, 0.0f, 11);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C23995S5.m30325b(list.get(iIntValue).getValue(), interfaceC4280iM8152j.mo6436d1(new C5642x0(1.0f, true)), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2), interfaceC25604n2, 0, 0, 130040);
                C25520F.m31681a(C24019W1.f80496c.mo31680b(new C4292f(Float.NaN)), C1853i.m3073c(999995823, true, new C12306c(reportConcernFragment, list, iIntValue), interfaceC25604n2), interfaceC25604n2, 56);
                interfaceC25604n2.mo31831u();
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12292b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {
        public C12292b() {
        }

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
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.larger_margin), 0.0f, C0953M.m1665f(interfaceC25604n2, R.dimen.default_padding), 5);
                long jM29690a = C23396a.m29690a(interfaceC25604n2, R.color.credits_section_background_color);
                C25519E1 c25519e1 = C5068n.f17227f;
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM8152j, jM29690a, ((C9921f) interfaceC25604n2.mo31835y(c25519e1)).f36234j);
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2);
                C24034Y2 c24034y2 = C24034Y2.f80582a;
                C25519E1 c25519e2 = C5068n.f17225d;
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36216z;
                long j11 = ((C9916a) interfaceC25604n2.mo31835y(c25519e2)).f36216z;
                long jM29690a2 = C23396a.m29690a(interfaceC25604n2, R.color.credits_section_background_color);
                long jM29690a3 = C23396a.m29690a(interfaceC25604n2, R.color.credits_section_background_color);
                long j12 = C7017y.f23611h;
                C24206u5 c24206u5M30354c = C24034Y2.m30354c(j10, j11, jM29690a2, jM29690a3, j12, j12, 0L, 0L, interfaceC25604n2, 2147477452);
                C8364g c8364g = ((C9921f) interfaceC25604n2.mo31835y(c25519e1)).f36234j;
                int i10 = ReportConcernFragment.f44140c;
                ReportConcernFragment reportConcernFragment = ReportConcernFragment.this;
                String concernComments = reportConcernFragment.m16234t1().getConcernComments();
                if (concernComments == null) {
                    concernComments = "";
                }
                interfaceC25604n2.mo31810P(82793605);
                boolean zMo31797C = interfaceC25604n2.mo31797C(reportConcernFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C5863F5(reportConcernFragment, 7);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C24121j3.m30385b(concernComments, (InterfaceC21233l) objMo31795A, interfaceC4280iM4886b, false, c25665xM24823d, C12304a.f44158a, null, null, null, 0, 5, c8364g, c24206u5M30354c, interfaceC25604n2, 12582912, C16311C.ENCODING_PCM_32BIT, 1572696);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12293c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12293c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ReportConcernFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12294d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12294d() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return ReportConcernFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12295e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12295e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = ReportConcernFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12296f extends AbstractC19983n implements InterfaceC21222a<C9167f0> {
        public C12296f() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ReportConcernFragment.this.requireActivity().getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12297g extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {
        public C12297g() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            return ReportConcernFragment.this.requireActivity().getDefaultViewModelCreationExtras();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12298h extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {
        public C12298h() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory = ReportConcernFragment.this.requireActivity().getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12299i extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C12299i() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return ReportConcernFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12300j extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C12299i f44153a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12300j(C12299i c12299i) {
            super(0);
            this.f44153a = c12299i;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f44153a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12301k extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44154a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12301k(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44154a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f44154a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12302l extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f44155a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12302l(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44155a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44155a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.connect.fragments.ReportConcernFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C12303m extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f44157b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C12303m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f44157b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f44157b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = ReportConcernFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public ReportConcernFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C12300j(new C12299i()));
        C19966H c19966h = C19965G.f64588a;
        this.f44141a = C9009a0.m12306a(this, c19966h.mo26494b(ReportConcernViewModel.class), new C12301k(interfaceC8534kM11030a), new C12302l(interfaceC8534kM11030a), new C12303m(interfaceC8534kM11030a));
        this.f44142b = C9009a0.m12306a(this, c19966h.mo26494b(DialogFlowViewModel.class), new C12296f(), new C12297g(), new C12298h());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1413335356);
        C20134b c20134b = (C20134b) C13012j.m16722g(m16234t1().getConcernBagResponseLiveResult(), interfaceC25604n).getValue();
        interfaceC25604n.mo31810P(1820593890);
        if (c20134b == null) {
            c20134b = null;
        } else {
            m16233s1(c20134b, interfaceC25604n, (i10 << 3) & 112);
        }
        interfaceC25604n.mo31804J();
        if (c20134b == null) {
            C5852E1.m8325a(null, interfaceC25604n, 0, 1);
        }
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        ReportConcernViewModel reportConcernViewModelM16234t1 = m16234t1();
        Bundle arguments = getArguments();
        reportConcernViewModelM16234t1.requestConcernsFromBag((arguments == null || (string = arguments.getString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE)) == null) ? null : EnumC20133a.valueOf(string));
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onDestroyView() {
        super.onDestroyView();
        Bundle arguments = getArguments();
        if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
            return;
        }
        ((DialogFlowViewModel) this.f44142b.getValue()).notifyPromptMessage(null);
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        String string;
        EnumC20133a enumC20133aValueOf;
        DialogHostViewModel dialogHostViewModelM15256d1;
        C19981l.m26525g(item, "item");
        Object systemService = requireActivity().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(requireView().getWindowToken(), 0);
        }
        if (item.getItemId() != R.id.menu_item_positive_option) {
            return super.onOptionsItemSelected(item);
        }
        ComponentCallbacksC9028o parentFragment = getParentFragment();
        DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
        if (dialogHostFragment != null && (dialogHostViewModelM15256d1 = dialogHostFragment.m15256d1()) != null) {
            dialogHostViewModelM15256d1.notifyPositiveOptionEnabled(false);
        }
        C9163d0 c9163d0M12306a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(PlayerLyricsViewModel.class), new C12293c(), new C12294d(), new C12295e());
        ReportConcernViewModel reportConcernViewModelM16234t1 = m16234t1();
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString(ReportConcernViewModel.BUNDLE_KEY_CONCERN_TYPE)) == null || (enumC20133aValueOf = EnumC20133a.valueOf(string)) == null) {
            throw new IllegalStateException(C1364j.m2297c("Mandatory BUNDLE_KEY_CONCERN_TYPE argument missing for ", "ReportConcernFragment", "!"));
        }
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString(ReportConcernViewModel.BUNDLE_KEY_ID) : null;
        Bundle arguments3 = getArguments();
        String string3 = arguments3 != null ? arguments3.getString(ReportConcernViewModel.BUNDLE_KEY_POST_COMMENT_ID) : null;
        Bundle arguments4 = getArguments();
        String string4 = arguments4 != null ? arguments4.getString(ReportConcernViewModel.BUNDLE_KEY_POST_TARGET_ID) : null;
        Bundle arguments5 = getArguments();
        int i10 = arguments5 != null ? arguments5.getInt(ReportConcernViewModel.BUNDLE_KEY_POST_TARGET_TYPE) : 0;
        Bundle arguments6 = getArguments();
        String string5 = arguments6 != null ? arguments6.getString(ReportConcernViewModel.BUNDLE_KEY_POST_TARGET_AUC_TYPE) : null;
        Bundle arguments7 = getArguments();
        String string6 = arguments7 != null ? arguments7.getString(ReportConcernViewModel.REQUEST_PARAM_LYRICS_VER) : null;
        Bundle arguments8 = getArguments();
        String string7 = arguments8 != null ? arguments8.getString(ReportConcernViewModel.REQUEST_PARAM_LINE_ID) : null;
        String currentSystemLyricsLanguage = ((PlayerLyricsViewModel) c9163d0M12306a.getValue()).getCurrentSystemLyricsLanguage();
        Bundle arguments9 = getArguments();
        String string8 = arguments9 != null ? arguments9.getString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_SONG_ID) : null;
        Bundle arguments10 = getArguments();
        String string9 = arguments10 != null ? arguments10.getString(ReportConcernViewModel.REQUEST_PARAM_CREDITS_ARTIST_ID) : null;
        Bundle arguments11 = getArguments();
        QueryContext queryContext = arguments11 != null ? (QueryContext) ExtensionsKt.m19306l(arguments11, "intent_key_report_a_concern_item", QueryContext.class) : null;
        Bundle arguments12 = getArguments();
        String string10 = arguments12 != null ? arguments12.getString(ReportConcernViewModel.RAC_REQUEST_PARAM_SESSION_ID) : null;
        Bundle arguments13 = getArguments();
        reportConcernViewModelM16234t1.postConcern(new C20135c(enumC20133aValueOf, string2, string3, string4, i10, string6, string7, currentSystemLyricsLanguage, string5, string8, string9, queryContext, string10, arguments13 != null ? arguments13.getString(ReportConcernViewModel.RAC_REQUEST_PARAM_REVISION_ID) : null));
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        DialogHostViewModel dialogHostViewModelM15256d1;
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && DialogHostFragmentKt.m15260c(arguments)) {
            ((DialogFlowViewModel) this.f44142b.getValue()).notifyPromptMessage(getString(R.string.report_concern_activity_action_bar_title));
            ComponentCallbacksC9028o parentFragment = getParentFragment();
            DialogHostFragment dialogHostFragment = parentFragment instanceof DialogHostFragment ? (DialogHostFragment) parentFragment : null;
            if (dialogHostFragment != null && (dialogHostViewModelM15256d1 = dialogHostFragment.m15256d1()) != null) {
                dialogHostViewModelM15256d1.notifyPositiveOptionEnabled(false);
            }
        }
        Bundle arguments2 = getArguments();
        if (arguments2 != null && DialogHostFragmentKt.m15260c(arguments2)) {
            ComponentCallbacksC9028o parentFragment2 = getParentFragment();
            DialogHostFragment dialogHostFragment2 = parentFragment2 instanceof DialogHostFragment ? (DialogHostFragment) parentFragment2 : null;
            if (dialogHostFragment2 != null) {
                InterfaceC9131C viewLifecycleOwner = getViewLifecycleOwner();
                C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C12307d(this, dialogHostFragment2, null), 3);
            }
        }
        m16234t1().getResponseLiveData().observe(getViewLifecycleOwner(), new ReportConcernFragment$sam$androidx_lifecycle_Observer$0(new C2150t0(this, 5)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s1 */
    public final void m16233s1(C20134b c20134b, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        boolean z10;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-396453765);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31797C(c20134b) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(this) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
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
            InterfaceC25623t0 interfaceC25623t0M16722g = C13012j.m16722g(m16234t1().getResponseLiveData(), c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1673573015);
            C11590T0 c11590t0 = (C11590T0) interfaceC25623t0M16722g.getValue();
            EnumC11592U0 enumC11592U0 = c11590t0 != null ? c11590t0.f41890a : null;
            EnumC11592U0 enumC11592U1 = EnumC11592U0.LOADING;
            InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(C6966L.m9338c(aVar, 0.0f, 0.0f, enumC11592U0 == enumC11592U1 ? 0.5f : 1.0f, 0.0f, null, false, 524283), 1.0f);
            c25613qMo31819i.mo31810P(-1673571890);
            Bundle arguments = getArguments();
            if (arguments == null || !DialogHostFragmentKt.m15260c(arguments)) {
                interfaceC4280iM8193d2 = C5550O0.m8152j(C3058w.m4886b(interfaceC4280iM8193d2, C23396a.m29690a(c25613qMo31819i, R.color.credits_page_background_color), C6981a0.f23513a), 0.0f, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36375g, 0.0f, 0.0f, 13);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(false);
            C25519E1 c25519e1 = C5068n.f17224c;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(interfaceC4280iM8193d2, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, 2);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, c20134b.f65061b), C5550O0.m8150h(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36375g, 0.0f, 2), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, new C3076h(5), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36270x.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 130040);
            c25613qMo31819i = c25613qMo31819i;
            List listM14426M0 = C10083v.m14426M0(c20134b.f65063d.entrySet());
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(C5550O0.m8152j(aVar, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36375g, 0.0f, 0.0f, 13), 1.0f);
            c25613qMo31819i.mo31810P(-936435109);
            boolean zMo31797C = c25613qMo31819i.mo31797C(listM14426M0) | c25613qMo31819i.mo31797C(this);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31797C || objMo31795A == c26305a) {
                objMo31795A = new C3020j0(listM14426M0, 1, this);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C6517c.m8768a(interfaceC4280iM8194e, null, null, null, null, null, false, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, 0, 510);
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.mo31810P(-1673244523);
            C11590T0 c11590t1 = (C11590T0) interfaceC25623t0M16722g.getValue();
            if ((c11590t1 != null ? c11590t1.f41890a : null) == enumC11592U1) {
                c25613qMo31819i.mo31810P(-1673235224);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C5831B1(2);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                z10 = false;
                c25613qMo31819i.m31917Y(false);
                C5852E1.m8325a(C2980U.m4800b(aVar, null, null, false, null, (InterfaceC21222a) objMo31795A2, 28), c25613qMo31819i, 0, 0);
            } else {
                z10 = false;
            }
            c25613qMo31819i.m31917Y(z10);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C2167z0(i10, 1, this, c20134b);
        }
    }

    /* JADX INFO: renamed from: t1 */
    public final ReportConcernViewModel m16234t1() {
        return (ReportConcernViewModel) this.f44141a.getValue();
    }
}
