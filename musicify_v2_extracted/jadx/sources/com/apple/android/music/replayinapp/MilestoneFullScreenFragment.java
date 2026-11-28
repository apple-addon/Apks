package com.apple.android.music.replayinapp;

import Ba.C;
import Ba.C0966i;
import C3.C0993k;
import I.H0;
import J3.B;
import Nj.K;
import O4.C1810u;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2086q;
import S.C2099x;
import S.C2103z;
import S.O0;
import Sb.C2298v;
import Sb.G1;
import V0.C2558y;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MilestoneType;
import com.apple.android.music.replayinapp.MilestoneFullScreenFragment;
import com.apple.android.music.ui.modal.B0;
import com.apple.android.music.ui.modal.C4086a;
import com.apple.android.music.utils.C4153i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.l;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p447w1.H;
import p447w1.L;
import p447w1.v;
import p456wa.C6688l;
import p456wa.EnumC6668b;
import p506z0.F;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/replayinapp/MilestoneFullScreenFragment;", "LYb/f;", "<init>", "()V", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MilestoneFullScreenFragment extends Yb.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f48385c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f48386a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f48387b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48388a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f48389b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f48390c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final String f48391d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f48392e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final String f48393f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Integer f48394g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Integer f48395h;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final String f48396j;

        public a(String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, String str7) {
            this.f48388a = str;
            this.f48389b = str2;
            this.f48390c = str3;
            this.f48391d = str4;
            this.f48392e = str5;
            this.f48393f = str6;
            this.f48394g = num;
            this.f48395h = num2;
            this.f48396j = str7;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.jvm.internal.l.c(this.f48388a, aVar.f48388a) && kotlin.jvm.internal.l.c(this.f48389b, aVar.f48389b) && kotlin.jvm.internal.l.c(this.f48390c, aVar.f48390c) && kotlin.jvm.internal.l.c(this.f48391d, aVar.f48391d) && kotlin.jvm.internal.l.c(this.f48392e, aVar.f48392e) && kotlin.jvm.internal.l.c(this.f48393f, aVar.f48393f) && kotlin.jvm.internal.l.c(this.f48394g, aVar.f48394g) && kotlin.jvm.internal.l.c(this.f48395h, aVar.f48395h) && kotlin.jvm.internal.l.c(this.f48396j, aVar.f48396j);
        }

        public final int hashCode() {
            String str = this.f48388a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f48389b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f48390c;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f48391d;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.f48392e;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.f48393f;
            int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
            Integer num = this.f48394g;
            int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.f48395h;
            int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
            String str7 = this.f48396j;
            return iHashCode8 + (str7 != null ? str7.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("MilestoneFullScreenData(kind=");
            sb2.append(this.f48388a);
            sb2.append(", dateReached=");
            sb2.append(this.f48389b);
            sb2.append(", darkArtworkUrl=");
            sb2.append(this.f48390c);
            sb2.append(", lightArtworkUrl=");
            sb2.append(this.f48391d);
            sb2.append(", tabId=");
            sb2.append(this.f48392e);
            sb2.append(", milestoneId=");
            sb2.append(this.f48393f);
            sb2.append(", selectedYear=");
            sb2.append(this.f48394g);
            sb2.append(", selectedMonth=");
            sb2.append(this.f48395h);
            sb2.append(", milestoneValue=");
            return B.a(sb2, this.f48396j, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public b() {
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
        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                C c10 = C.f988a;
                int i10 = MilestoneFullScreenFragment.f48385c;
                MilestoneFullScreenFragment milestoneFullScreenFragment = MilestoneFullScreenFragment.this;
                interfaceC6988n2.P(-685392961);
                Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
                interfaceC6988n2.P(1541929202);
                boolean zO = interfaceC6988n2.O(resources);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    String string = resources.getString(R.string.share);
                    kotlin.jvm.internal.l.f(string, "getString(...)");
                    C2558y c2558y = null;
                    p308oi.l lVar = null;
                    objA = Bd.c.l(new C.d(string, R.drawable.ic_actionsheet_share, c2558y, lVar, new F7.n(milestoneFullScreenFragment, 10), 12));
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                interfaceC6988n2.J();
                c10.a((List) objA, null, null, null, interfaceC6988n2, 24576, 14);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public c() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return MilestoneFullScreenFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ c f48399a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(c cVar) {
            super(0);
            this.f48399a = cVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f48399a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48400a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(p020ai.k kVar) {
            super(0);
            this.f48400a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f48400a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f48401a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(p020ai.k kVar) {
            super(0);
            this.f48401a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f48401a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f48403b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(p020ai.k kVar) {
            super(0);
            this.f48403b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f48403b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = MilestoneFullScreenFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public MilestoneFullScreenFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new d(new c()));
        this.f48387b = a0.a(this, G.f62970a.b(ReplayShareViewModel.class), new e(kVarA), new f(kVarA), new g(kVarA));
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0111  */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        String strB;
        String str;
        C5525w c5525w;
        String str2;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        interfaceC6988n2.P(-1185648622);
        O0.i.a aVar = O0.i.a.f14365a;
        O0.i iVarD = C2062f1.d(aVar, 1.0f);
        C2298v.f20504a.getClass();
        O0.i iVarE = O0.e(iVarD, C2298v.d(0.0f, interfaceC6988n2, 48, 1));
        InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
        int iHashCode = Long.hashCode(interfaceC6988n2.m());
        J0 j0Q = interfaceC6988n2.q();
        O0.i iVarC = O0.h.c(iVarE, interfaceC6988n2);
        InterfaceC5563g.f66765I.getClass();
        E.a aVar2 = InterfaceC5563g.a.f66767b;
        if (interfaceC6988n2.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n2.G();
        if (interfaceC6988n2.g()) {
            interfaceC6988n2.H(aVar2);
        } else {
            interfaceC6988n2.r();
        }
        InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
        H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
        InterfaceC5563g.a.e eVar = InterfaceC5563g.a.f66770e;
        H1.c(j0Q, eVar, interfaceC6988n2);
        Integer numValueOf = Integer.valueOf(iHashCode);
        InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
        H1.a(interfaceC6988n2, numValueOf, bVar);
        InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
        H1.b(interfaceC6988n2, c0784a);
        InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
        H1.c(iVarC, dVar, interfaceC6988n2);
        C2086q c2086q = C2086q.f18836a;
        interfaceC6988n2.P(907717310);
        a aVar3 = this.f48386a;
        String str3 = aVar3 != null ? aVar3.f48388a : null;
        if (kotlin.jvm.internal.l.c(str3, MilestoneType.SONG.getKey())) {
            strB = C0993k.b(interfaceC6988n2, 1806206797, R.string.replay_milestone_title_songs, interfaceC6988n2);
        } else if (kotlin.jvm.internal.l.c(str3, MilestoneType.ARTIST.getKey())) {
            strB = C0993k.b(interfaceC6988n2, 1806210223, R.string.replay_milestone_title_artists, interfaceC6988n2);
        } else if (kotlin.jvm.internal.l.c(str3, MilestoneType.LISTEN_TIME.getKey())) {
            strB = C0993k.b(interfaceC6988n2, 1806213871, R.string.replay_milestone_title_minutes, interfaceC6988n2);
        } else {
            interfaceC6988n2.P(158141706);
            interfaceC6988n2.J();
            strB = null;
        }
        interfaceC6988n2.J();
        a aVar4 = this.f48386a;
        String str4 = aVar4 != null ? aVar4.f48389b : null;
        interfaceC6988n2.P(907732261);
        String strR = str4 == null ? null : O1.q.r(R.string.replay_milestone_subtitle, new Object[]{C4153i.m(C4153i.h(str4))}, interfaceC6988n2);
        interfaceC6988n2.J();
        if (B3.h.m(interfaceC6988n2)) {
            a aVar5 = this.f48386a;
            if (aVar5 != null) {
                str = aVar5.f48390c;
            } else {
                str = null;
            }
        } else {
            a aVar6 = this.f48386a;
            if (aVar6 != null) {
                str = aVar6.f48391d;
            } else {
                str = null;
            }
        }
        C5525w c5525wM = Gj.f.m(interfaceC6988n2);
        final String str5 = strB;
        final String str6 = strR;
        G1.a(c2086q.a(Gj.f.k(C2062f1.n(aVar, C6688l.f82099a), c5525wM, 0.0f, 6), O0.c.a.f14343e), str, null, 1.0f, p003a0.h.f28635a, false, p199j7.a.SPECIFIC_RECTANGLE.a(), null, null, null, 0, null, interfaceC6988n2, 199680, 0, 3972);
        O0.i iVarJ = O0.j(c2086q.a(Gj.f.k(aVar, c5525wM, 0.0f, 6), O0.c.a.f14346h), 0.0f, 0.0f, 0.0f, C6688l.f82100b, 7);
        interfaceC6988n2.P(907771606);
        Object objA = interfaceC6988n2.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            objA = new H0(8);
            interfaceC6988n2.t(objA);
        }
        interfaceC6988n2.J();
        O0.i iVarB = v.b(iVarJ, true, (p308oi.l) objA);
        interfaceC6988n2.P(907773157);
        boolean zC = interfaceC6988n2.C(this) | interfaceC6988n2.O(str5) | interfaceC6988n2.O(str6);
        Object objA2 = interfaceC6988n2.A();
        if (zC || objA2 == c0912a) {
            objA2 = new p308oi.l() { // from class: wa.k
                @Override // p308oi.l
                public final Object invoke(Object obj) {
                    L clearAndSetSemantics = (L) obj;
                    int i11 = MilestoneFullScreenFragment.f48385c;
                    l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                    MilestoneFullScreenFragment.a aVar7 = this.f82094a.f48386a;
                    H.h((aVar7 != null ? aVar7.f48396j : null) + " " + str5 + " " + str6, clearAndSetSemantics);
                    return Unit.f62964a;
                }
            };
            interfaceC6988n2.t(objA2);
        }
        interfaceC6988n2.J();
        O0.i iVarA = v.a(iVarB, (p308oi.l) objA2);
        C2103z c2103zA = C2099x.a(C2057e.f18733c, O0.c.a.f14351n, interfaceC6988n2, 48);
        int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
        J0 j0Q2 = interfaceC6988n2.q();
        O0.i iVarC2 = O0.h.c(iVarA, interfaceC6988n2);
        if (interfaceC6988n2.k() == null) {
            K.g();
            throw null;
        }
        interfaceC6988n2.G();
        if (interfaceC6988n2.g()) {
            interfaceC6988n2.H(aVar2);
        } else {
            interfaceC6988n2.r();
        }
        H1.c(c2103zA, cVar, interfaceC6988n2);
        H1.c(j0Q2, eVar, interfaceC6988n2);
        F9.k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
        H1.c(iVarC2, dVar, interfaceC6988n2);
        interfaceC6988n2.P(1806267468);
        if (str5 != null) {
            str2 = str6;
            c5525w = c5525wM;
            S5.b(str5, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35667z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35702e.d(interfaceC6988n2), interfaceC6988n, 0, 0, 131066);
            interfaceC6988n2 = interfaceC6988n;
        } else {
            c5525w = c5525wM;
            str2 = str6;
        }
        interfaceC6988n2.J();
        interfaceC6988n2.P(1806277017);
        if (str2 != null) {
            S5.b(str2, null, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35710n.d(interfaceC6988n2), interfaceC6988n, 0, 0, 131066);
            interfaceC6988n2 = interfaceC6988n;
        }
        interfaceC6988n2.J();
        interfaceC6988n2.u();
        F.a(Rb.n.f17007b.b(c5525w), H0.i.c(496695896, true, new b(), interfaceC6988n2), interfaceC6988n2, 56);
        interfaceC6988n2.u();
        interfaceC6988n2.J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageId() {
        Object obj;
        Context context;
        a aVar = this.f48386a;
        String string = null;
        if ((aVar != null ? aVar.f48395h : null) != null) {
            Locale locale = Locale.getDefault();
            a aVar2 = this.f48386a;
            String str = String.format(locale, "%02d", Arrays.copyOf(new Object[]{aVar2 != null ? aVar2.f48395h : null}, 1));
            a aVar3 = this.f48386a;
            obj = (aVar3 != null ? aVar3.f48394g : null) + str;
        } else {
            obj = aVar != null ? aVar.f48394g : null;
        }
        Context context2 = getContext();
        if (context2 == null) {
            return null;
        }
        a aVar4 = this.f48386a;
        String str2 = aVar4 != null ? aVar4.f48388a : null;
        if (kotlin.jvm.internal.l.c(str2, MilestoneType.SONG.getKey())) {
            Context context3 = getContext();
            if (context3 != null) {
                string = context3.getString(R.string.category_songs_milestones);
            }
        } else if (kotlin.jvm.internal.l.c(str2, MilestoneType.ARTIST.getKey())) {
            Context context4 = getContext();
            if (context4 != null) {
                string = context4.getString(R.string.category_artists_milestones);
            }
        } else if (kotlin.jvm.internal.l.c(str2, MilestoneType.LISTEN_TIME.getKey()) && (context = getContext()) != null) {
            string = context.getString(R.string.category_minutes_milestones);
        }
        return context2.getString(R.string.replay_drill_in_page_id, obj, string);
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final String getMetricPageType() {
        return "Replay";
    }

    @Override // com.apple.android.music.common.BaseActivityFragment
    public final int getOptionsMenuLayout() {
        return R.menu.replay_menu;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        this.f48386a = arguments != null ? (a) ExtensionsKt.l(arguments, "intent_key_milestones_data", a.class) : null;
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final boolean onOptionsItemSelected(MenuItem item) {
        kotlin.jvm.internal.l.g(item, "item");
        if (item.getItemId() != R.id.share) {
            return super.onOptionsItemSelected(item);
        }
        a aVar = this.f48386a;
        String str = aVar != null ? aVar.f48392e : null;
        Integer num = aVar != null ? aVar.f48394g : null;
        String str2 = aVar != null ? aVar.f48393f : null;
        if (str == null || num == null || str2 == null) {
            Context context = getContext();
            showAlertDialog(new C4086a(context != null ? context.getString(R.string.replay_asset_sharing_error_message) : null, null, new C0966i(this, 10)));
        } else {
            int iIntValue = num.intValue();
            String string = requireContext().getString(R.string.replay_share_loading_title);
            kotlin.jvm.internal.l.f(string, "getString(...)");
            showAlertDialog(new B0(string, null, new C1810u(this, 11)));
            Context contextRequireContext = requireContext();
            kotlin.jvm.internal.l.f(contextRequireContext, "requireContext(...)");
            ((ReplayShareViewModel) this.f48387b.getValue()).downloadShareAsset(str, com.apple.android.music.replayinapp.a.Milestone, iIntValue, C4153i.x(contextRequireContext) ? EnumC6668b.DARK : EnumC6668b.LIGHT, str2, new F7.l(this, 14), new U5.H(this, 4));
        }
        com.apple.android.music.metrics.b.L(requireContext(), getMetricPageId());
        return true;
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(View view, Bundle bundle) {
        kotlin.jvm.internal.l.g(view, "view");
        super.onViewCreated(view, bundle);
        com.apple.android.music.metrics.b bVar = com.apple.android.music.metrics.b.INSTANCE;
        com.apple.android.music.metrics.c.i(this, null);
    }
}
