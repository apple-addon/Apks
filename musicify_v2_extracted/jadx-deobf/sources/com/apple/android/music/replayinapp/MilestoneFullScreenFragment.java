package com.apple.android.music.replayinapp;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MilestoneType;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.metrics.EnumC13331b;
import com.apple.android.music.p586ui.modal.C15364B0;
import com.apple.android.music.p586ui.modal.C15412a;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p025B3.C0236h;
import p032Ba.C0280C;
import p032Ba.C0319i;
import p035Bd.C0354c;
import p047C3.C0532k;
import p116F7.C1329l;
import p116F7.C1331n;
import p118F9.C1365k;
import p149Gj.C1715f;
import p151H0.C1853i;
import p170I.C2056H0;
import p195J3.C2446B;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p298O4.C4388u;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5647z;
import p389Sb.C5866G1;
import p389Sb.C6157v;
import p424U5.C6624H;
import p438V0.C7017y;
import p508Yb.AbstractC7972f;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p865s3.AbstractC23015a;
import p920w0.C23995S5;
import p921w1.C24249H;
import p921w1.C24281v;
import p921w1.InterfaceC24253L;
import p930wa.C24617l;
import p930wa.EnumC24597b;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;", "LYb/f;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MilestoneFullScreenFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f49743c = 0;

    /* JADX INFO: renamed from: a */
    public C14455a f49744a;

    /* JADX INFO: renamed from: b */
    public final C9163d0 f49745b;

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.MilestoneFullScreenFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14455a implements Serializable {

        /* JADX INFO: renamed from: a */
        public final String f49746a;

        /* JADX INFO: renamed from: b */
        public final String f49747b;

        /* JADX INFO: renamed from: c */
        public final String f49748c;

        /* JADX INFO: renamed from: d */
        public final String f49749d;

        /* JADX INFO: renamed from: e */
        public final String f49750e;

        /* JADX INFO: renamed from: f */
        public final String f49751f;

        /* JADX INFO: renamed from: g */
        public final Integer f49752g;

        /* JADX INFO: renamed from: h */
        public final Integer f49753h;

        /* JADX INFO: renamed from: j */
        public final String f49754j;

        public C14455a(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, String str7) {
            this.f49746a = str;
            this.f49747b = str2;
            this.f49748c = str3;
            this.f49749d = str4;
            this.f49750e = str5;
            this.f49751f = str6;
            this.f49752g = num;
            this.f49753h = num2;
            this.f49754j = str7;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14455a)) {
                return false;
            }
            C14455a c14455a = (C14455a) obj;
            return C19981l.m26521c(this.f49746a, c14455a.f49746a) && C19981l.m26521c(this.f49747b, c14455a.f49747b) && C19981l.m26521c(this.f49748c, c14455a.f49748c) && C19981l.m26521c(this.f49749d, c14455a.f49749d) && C19981l.m26521c(this.f49750e, c14455a.f49750e) && C19981l.m26521c(this.f49751f, c14455a.f49751f) && C19981l.m26521c(this.f49752g, c14455a.f49752g) && C19981l.m26521c(this.f49753h, c14455a.f49753h) && C19981l.m26521c(this.f49754j, c14455a.f49754j);
        }

        public final int hashCode() {
            String str = this.f49746a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f49747b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f49748c;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f49749d;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f49750e;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f49751f;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Integer num = this.f49752g;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.f49753h;
            int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str7 = this.f49754j;
            return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MilestoneFullScreenData(kind=");
            sb2.append(this.f49746a);
            sb2.append(", dateReached=");
            sb2.append(this.f49747b);
            sb2.append(", darkArtworkUrl=");
            sb2.append(this.f49748c);
            sb2.append(", lightArtworkUrl=");
            sb2.append(this.f49749d);
            sb2.append(", tabId=");
            sb2.append(this.f49750e);
            sb2.append(", milestoneId=");
            sb2.append(this.f49751f);
            sb2.append(", selectedYear=");
            sb2.append(this.f49752g);
            sb2.append(", selectedMonth=");
            sb2.append(this.f49753h);
            sb2.append(", milestoneValue=");
            return C2446B.m3847a(sb2, this.f49754j, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.MilestoneFullScreenFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14456b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C14456b() {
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
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C c0280c = C0280C.f970a;
                int i10 = MilestoneFullScreenFragment.f49743c;
                MilestoneFullScreenFragment milestoneFullScreenFragment = MilestoneFullScreenFragment.this;
                interfaceC25604n2.mo31810P(-685392961);
                Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
                interfaceC25604n2.mo31810P(1541929202);
                boolean zMo31809O = interfaceC25604n2.mo31809O(resources);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    String string = resources.getString(R.string.share);
                    C19981l.m26524f(string, "getString(...)");
                    C7017y c7017y = null;
                    InterfaceC21233l interfaceC21233l = null;
                    objMo31795A = C0354c.m568l(new C0280C.d(string, R.drawable.ic_actionsheet_share, c7017y, interfaceC21233l, new C1331n(milestoneFullScreenFragment, 10), 12));
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31804J();
                c0280c.m527a((List) objMo31795A, null, null, null, interfaceC25604n2, 24576, 14);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.MilestoneFullScreenFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14457c extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14457c() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return MilestoneFullScreenFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.MilestoneFullScreenFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14458d extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14457c f49757a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14458d(C14457c c14457c) {
            super(0);
            this.f49757a = c14457c;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f49757a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.MilestoneFullScreenFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14459e extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49758a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14459e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49758a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f49758a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.MilestoneFullScreenFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14460f extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f49759a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14460f(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49759a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49759a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.replayinapp.MilestoneFullScreenFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14461g extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f49761b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14461g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f49761b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f49761b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = MilestoneFullScreenFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public MilestoneFullScreenFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14458d(new C14457c()));
        this.f49745b = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(ReplayShareViewModel.class), new C14459e(interfaceC8534kM11030a), new C14460f(interfaceC8534kM11030a), new C14461g(interfaceC8534kM11030a));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0111  */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        String strM1026b;
        String str;
        C20704w c20704w;
        String str2;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        interfaceC25604n2.mo31810P(-1185648622);
        InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
        InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
        C6157v.f20766a.getClass();
        InterfaceC4280i interfaceC4280iM8147e = C5550O0.m8147e(interfaceC4280iM8193d, C6157v.m8444d(0.0f, interfaceC25604n2, 48, 1));
        InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
        int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8147e, interfaceC25604n2);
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
        InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
        C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
        InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
        C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
        C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
        InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
        C25528H1.m31691b(interfaceC25604n2, c26255a);
        InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
        C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
        C5620q c5620q = C5620q.f19077a;
        interfaceC25604n2.mo31810P(907717310);
        C14455a c14455a = this.f49744a;
        String str3 = c14455a != null ? c14455a.f49746a : null;
        if (C19981l.m26521c(str3, MilestoneType.SONG.getKey())) {
            strM1026b = C0532k.m1026b(interfaceC25604n2, 1806206797, R.string.replay_milestone_title_songs, interfaceC25604n2);
        } else if (C19981l.m26521c(str3, MilestoneType.ARTIST.getKey())) {
            strM1026b = C0532k.m1026b(interfaceC25604n2, 1806210223, R.string.replay_milestone_title_artists, interfaceC25604n2);
        } else if (C19981l.m26521c(str3, MilestoneType.LISTEN_TIME.getKey())) {
            strM1026b = C0532k.m1026b(interfaceC25604n2, 1806213871, R.string.replay_milestone_title_minutes, interfaceC25604n2);
        } else {
            interfaceC25604n2.mo31810P(158141706);
            interfaceC25604n2.mo31804J();
            strM1026b = null;
        }
        interfaceC25604n2.mo31804J();
        C14455a c14455a2 = this.f49744a;
        String str4 = c14455a2 != null ? c14455a2.f49747b : null;
        interfaceC25604n2.mo31810P(907732261);
        String strM6519r = str4 == null ? null : C4303q.m6519r(R.string.replay_milestone_subtitle, new Object[]{C15564i.m19430m(C15564i.m19425h(str4))}, interfaceC25604n2);
        interfaceC25604n2.mo31804J();
        if (C0236h.m492m(interfaceC25604n2)) {
            C14455a c14455a3 = this.f49744a;
            if (c14455a3 != null) {
                str = c14455a3.f49748c;
            } else {
                str = null;
            }
        } else {
            C14455a c14455a4 = this.f49744a;
            if (c14455a4 != null) {
                str = c14455a4.f49749d;
            } else {
                str = null;
            }
        }
        C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n2);
        final String str5 = strM1026b;
        final String str6 = strM6519r;
        C5866G1.m8330a(c5620q.mo8226a(C1715f.m2925k(C5589f1.m8203n(aVar, C24617l.f83943a), c20704wM2927m, 0.0f, 6), InterfaceC4274c.a.f14524e), str, null, 1.0f, C8365h.f29043a, false, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), null, null, null, 0, null, interfaceC25604n2, 199680, 0, 3972);
        InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(c5620q.mo8226a(C1715f.m2925k(aVar, c20704wM2927m, 0.0f, 6), InterfaceC4274c.a.f14527h), 0.0f, 0.0f, 0.0f, C24617l.f83944b, 7);
        interfaceC25604n2.mo31810P(907771606);
        Object objMo31795A = interfaceC25604n2.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            objMo31795A = new C2056H0(8);
            interfaceC25604n2.mo31830t(objMo31795A);
        }
        interfaceC25604n2.mo31804J();
        InterfaceC4280i interfaceC4280iM30493b = C24281v.m30493b(interfaceC4280iM8152j, true, (InterfaceC21233l) objMo31795A);
        interfaceC25604n2.mo31810P(907773157);
        boolean zMo31797C = interfaceC25604n2.mo31797C(this) | interfaceC25604n2.mo31809O(str5) | interfaceC25604n2.mo31809O(str6);
        Object objMo31795A2 = interfaceC25604n2.mo31795A();
        if (zMo31797C || objMo31795A2 == c26305a) {
            objMo31795A2 = new InterfaceC21233l() { // from class: wa.k
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj) {
                    InterfaceC24253L clearAndSetSemantics = (InterfaceC24253L) obj;
                    int i11 = MilestoneFullScreenFragment.f49743c;
                    C19981l.m26525g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                    MilestoneFullScreenFragment.C14455a c14455a5 = this.f83938a.f49744a;
                    C24249H.m30468h((c14455a5 != null ? c14455a5.f49754j : null) + " " + str5 + " " + str6, clearAndSetSemantics);
                    return Unit.f64582a;
                }
            };
            interfaceC25604n2.mo31830t(objMo31795A2);
        }
        interfaceC25604n2.mo31804J();
        InterfaceC4280i interfaceC4280iM30492a = C24281v.m30492a(interfaceC4280iM30493b, (InterfaceC21233l) objMo31795A2);
        C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, interfaceC25604n2, 48);
        int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
        InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM30492a, interfaceC25604n2);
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
        C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
        C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
        C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
        C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
        interfaceC25604n2.mo31810P(1806267468);
        if (str5 != null) {
            str2 = str6;
            c20704w = c20704wM2927m;
            C23995S5.m30325b(str5, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36251e.m24823d(interfaceC25604n2), interfaceC25604n, 0, 0, 131066);
            interfaceC25604n2 = interfaceC25604n;
        } else {
            c20704w = c20704wM2927m;
            str2 = str6;
        }
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(1806277017);
        if (str2 != null) {
            C23995S5.m30325b(str2, null, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36260n.m24823d(interfaceC25604n2), interfaceC25604n, 0, 0, 131066);
            interfaceC25604n2 = interfaceC25604n;
        }
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31831u();
        C25520F.m31681a(C5068n.f17223b.mo31680b(c20704w), C1853i.m3073c(496695896, true, new C14456b(), interfaceC25604n2), interfaceC25604n2, 56);
        interfaceC25604n2.mo31831u();
        interfaceC25604n2.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageId() {
        Object obj;
        Context context;
        C14455a c14455a = this.f49744a;
        String string = null;
        if ((c14455a != null ? c14455a.f49753h : null) != null) {
            Locale locale = Locale.getDefault();
            C14455a c14455a2 = this.f49744a;
            String str = String.format(locale, "%02d", Arrays.copyOf(new Object[]{c14455a2 != null ? c14455a2.f49753h : null}, 1));
            C14455a c14455a3 = this.f49744a;
            obj = (c14455a3 != null ? c14455a3.f49752g : null) + str;
        } else {
            obj = c14455a != null ? c14455a.f49752g : null;
        }
        Context context2 = getContext();
        if (context2 == null) {
            return null;
        }
        C14455a c14455a4 = this.f49744a;
        String str2 = c14455a4 != null ? c14455a4.f49746a : null;
        if (C19981l.m26521c(str2, MilestoneType.SONG.getKey())) {
            Context context3 = getContext();
            if (context3 != null) {
                string = context3.getString(R.string.category_songs_milestones);
            }
        } else if (C19981l.m26521c(str2, MilestoneType.ARTIST.getKey())) {
            Context context4 = getContext();
            if (context4 != null) {
                string = context4.getString(R.string.category_artists_milestones);
            }
        } else if (C19981l.m26521c(str2, MilestoneType.LISTEN_TIME.getKey()) && (context = getContext()) != null) {
            string = context.getString(R.string.category_minutes_milestones);
        }
        return context2.getString(R.string.replay_drill_in_page_id, obj, string);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, p282N8.InterfaceC3945q
    public final String getMetricPageType() {
        return "Replay";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.replay_menu;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f49744a = arguments != null ? (C14455a) ExtensionsKt.m19306l(arguments, "intent_key_milestones_data", C14455a.class) : null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC9028o
    public final boolean onOptionsItemSelected(MenuItem item) {
        C19981l.m26525g(item, "item");
        if (item.getItemId() != R.id.share) {
            return super.onOptionsItemSelected(item);
        }
        C14455a c14455a = this.f49744a;
        String str = c14455a != null ? c14455a.f49750e : null;
        Integer num = c14455a != null ? c14455a.f49752g : null;
        String str2 = c14455a != null ? c14455a.f49751f : null;
        if (str == null || num == null || str2 == null) {
            Context context = getContext();
            showAlertDialog(new C15412a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new C0319i(this, 10)));
        } else {
            int iIntValue = num.intValue();
            String string = requireContext().getString(R.string.replay_share_loading_title);
            C19981l.m26524f(string, "getString(...)");
            showAlertDialog(new C15364B0(string, null, new C4388u(this, 11)));
            Context contextRequireContext = requireContext();
            C19981l.m26524f(contextRequireContext, "requireContext(...)");
            ((ReplayShareViewModel) this.f49745b.getValue()).downloadShareAsset(str, EnumC14507a.Milestone, iIntValue, C15564i.m19441x(contextRequireContext) ? EnumC24597b.DARK : EnumC24597b.LIGHT, str2, new C1329l(this, 14), new C6624H(this, 4));
        }
        EnumC13331b.m16905L(requireContext(), getMetricPageId());
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onViewCreated(View view, Bundle bundle) {
        C19981l.m26525g(view, "view");
        super.onViewCreated(view, bundle);
        EnumC13331b enumC13331b = EnumC13331b.INSTANCE;
        C13332c.m16938i(this, null);
    }
}
