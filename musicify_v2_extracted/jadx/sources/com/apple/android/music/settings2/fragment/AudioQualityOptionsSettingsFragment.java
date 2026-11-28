package com.apple.android.music.settings2.fragment;

import Ba.K;
import E1.M;
import K.C1565w;
import S.C2076l;
import S.O0;
import S.T0;
import Sa.Q;
import Sb.C2298v;
import Sb.C2315x2;
import Sb.S4;
import U.C2403c;
import U.InterfaceC2404d;
import U.L;
import U.O;
import androidx.fragment.app.ComponentCallbacksC2867o;
import androidx.fragment.app.a0;
import androidx.lifecycle.InterfaceC2919q;
import androidx.lifecycle.d0;
import androidx.lifecycle.e0;
import androidx.lifecycle.f0;
import androidx.lifecycle.g0;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3301m0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.a;
import com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.b;
import com.apple.android.music.settings2.model.AudioQualityOptionsViewModel;
import com.apple.android.music.ui.modal.C4116p;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C5267k;
import p252m1.InterfaceC5434a0;
import p268mh.C5525w;
import p291o1.InterfaceC5563g;
import p446w0.S5;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p507z1.C7015c;
import p507z1.C7026n;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AudioQualityOptionsSettingsFragment extends Yb.f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f49300c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f49301a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f49302b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {
        public a() {
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                Ba.C c10 = Ba.C.f988a;
                int i10 = AudioQualityOptionsSettingsFragment.f49300c;
                c10.d(O1.q.s(interfaceC6988n2, AudioQualityOptionsSettingsFragment.this.s1().getScreenTitleRes()), 0, interfaceC6988n2, BR.showDescription, 2);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f49305b;

        public b(InterfaceC7000t0 interfaceC7000t0) {
            this.f49305b = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarB = C1565w.b(O0.i.a.f14365a, ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35659q, ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35684i);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarB, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                int i10 = AudioQualityOptionsSettingsFragment.f49300c;
                InterfaceC7000t0 interfaceC7000t0 = this.f49305b;
                List<Q> list = ((AudioQualityOptionsViewModel.b) interfaceC7000t0.getValue()).f49677a;
                AudioQuality audioQuality = ((AudioQualityOptionsViewModel.b) interfaceC7000t0.getValue()).f49678b;
                interfaceC6988n2.P(1541745510);
                AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment = AudioQualityOptionsSettingsFragment.this;
                boolean zC = interfaceC6988n2.C(audioQualityOptionsSettingsFragment);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    objA = new C3301m0(audioQualityOptionsSettingsFragment, 5);
                    interfaceC6988n2.t(objA);
                }
                interfaceC6988n2.J();
                C2315x2.a(list, audioQuality, (p308oi.l) objA, interfaceC6988n2, 0);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f49306a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ InterfaceC7000t0 f49307b;

        public c(InterfaceC7000t0 interfaceC7000t0, float f10) {
            this.f49306a = f10;
            this.f49307b = interfaceC7000t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                int i10 = C7015c.f86345e;
                int i11 = AudioQualityOptionsSettingsFragment.f49300c;
                C7015c c7015cA = C7026n.a(O1.q.s(interfaceC6988n2, ((AudioQualityOptionsViewModel.b) this.f49307b.getValue()).f49679c), null, 6);
                X xD = ((p036bc.g) interfaceC6988n2.y(Rb.n.f17010e)).f35716t.d(interfaceC6988n2);
                long j10 = ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35614A;
                O0.i.a aVar = O0.i.a.f14365a;
                float f10 = M.f(interfaceC6988n2, R.dimen.padding_8);
                float f11 = this.f49306a;
                S5.c(c7015cA, O0.j(aVar, f11, f10, f11, 0.0f, 8), j10, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, xD, interfaceC6988n2, 0, 0, 262136);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ float f49308a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AudioQualityOptionsSettingsFragment f49309b;

        public d(float f10, AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment) {
            this.f49308a = f10;
            this.f49309b = audioQualityOptionsSettingsFragment;
        }

        @Override // p308oi.q
        public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC2404d item = interfaceC2404d;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            kotlin.jvm.internal.l.g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                O0.i iVarB = C1565w.b(O0.j(O0.i.a.f14365a, 0.0f, this.f49308a, 0.0f, 0.0f, 13), ((p036bc.a) interfaceC6988n2.y(Rb.n.f17009d)).f35659q, ((p036bc.f) interfaceC6988n2.y(Rb.n.f17011f)).f35684i);
                InterfaceC5434a0 interfaceC5434a0D = C2076l.d(O0.c.a.f14339a, false);
                int iHashCode = Long.hashCode(interfaceC6988n2.m());
                J0 j0Q = interfaceC6988n2.q();
                O0.i iVarC = O0.h.c(iVarB, interfaceC6988n2);
                InterfaceC5563g.f66765I.getClass();
                o1.E.a aVar = InterfaceC5563g.a.f66767b;
                if (interfaceC6988n2.k() == null) {
                    Nj.K.g();
                    throw null;
                }
                interfaceC6988n2.G();
                if (interfaceC6988n2.g()) {
                    interfaceC6988n2.H(aVar);
                } else {
                    interfaceC6988n2.r();
                }
                H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, interfaceC6988n2);
                H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
                H1.a(interfaceC6988n2, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
                H1.b(interfaceC6988n2, InterfaceC5563g.a.f66773h);
                H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
                S4.a(null, O1.q.s(interfaceC6988n2, R.string.settings_about_lossless_cta), null, true, false, true, false, this.f49309b.f49302b, null, null, interfaceC6988n2, 199680, 853);
                interfaceC6988n2.u();
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends C5267k implements p308oi.a<Unit> {
        @Override // p308oi.a
        public final Unit invoke() {
            ((AudioQualityOptionsViewModel) this.receiver).onConfirmationDismissed();
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AudioQualityOptionsViewModel.d f49310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AudioQualityOptionsSettingsFragment f49311b;

        public f(AudioQualityOptionsViewModel.d dVar, AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment) {
            this.f49310a = dVar;
            this.f49311b = audioQualityOptionsSettingsFragment;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, this.f49310a.f49685c);
                int i10 = AudioQualityOptionsSettingsFragment.f49300c;
                AudioQualityOptionsViewModel audioQualityOptionsViewModelS1 = this.f49311b.s1();
                interfaceC6988n2.P(1334321869);
                boolean zC = interfaceC6988n2.C(audioQualityOptionsViewModelS1);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    com.apple.android.music.settings2.fragment.l lVar = new com.apple.android.music.settings2.fragment.l(0, audioQualityOptionsViewModelS1, AudioQualityOptionsViewModel.class, "onConfirmationAccepted", "onConfirmationAccepted()V", 0);
                    interfaceC6988n2.t(lVar);
                    objA = lVar;
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) ((p445vi.g) objA), null, 0L, null, interfaceC6988n2, 0, 28);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g implements p308oi.p<InterfaceC6988n, Integer, Unit> {
        public g() {
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                String strS = O1.q.s(interfaceC6988n2, R.string.cancel);
                int i10 = AudioQualityOptionsSettingsFragment.f49300c;
                AudioQualityOptionsViewModel audioQualityOptionsViewModelS1 = AudioQualityOptionsSettingsFragment.this.s1();
                interfaceC6988n2.P(1334329774);
                boolean zC = interfaceC6988n2.C(audioQualityOptionsViewModelS1);
                Object objA = interfaceC6988n2.A();
                if (zC || objA == InterfaceC6988n.a.f86081a) {
                    com.apple.android.music.settings2.fragment.m mVar = new com.apple.android.music.settings2.fragment.m(0, audioQualityOptionsViewModelS1, AudioQualityOptionsViewModel.class, "onConfirmationDismissed", "onConfirmationDismissed()V", 0);
                    interfaceC6988n2.t(mVar);
                    objA = mVar;
                }
                interfaceC6988n2.J();
                p014ac.b.a(strS, (p308oi.a) ((p445vi.g) objA), null, 0L, null, interfaceC6988n2, 0, 28);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AudioQualityOptionsViewModel.d f49313a;

        public h(AudioQualityOptionsViewModel.d dVar) {
            this.f49313a = dVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p014ac.g.a(null, O1.q.s(interfaceC6988n2, this.f49313a.f49683a), null, 0L, interfaceC6988n2, 0);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i implements p308oi.p<InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ AudioQualityOptionsViewModel.d f49314a;

        public i(AudioQualityOptionsViewModel.d dVar) {
            this.f49314a = dVar;
        }

        @Override // p308oi.p
        public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                p014ac.e.a(null, O1.q.s(interfaceC6988n2, this.f49314a.f49684b), null, 0L, 0, interfaceC6988n2, 0, 29);
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<ComponentCallbacksC2867o> {
        public j() {
            super(0);
        }

        @Override // p308oi.a
        public final ComponentCallbacksC2867o invoke() {
            return AudioQualityOptionsSettingsFragment.this;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class k extends kotlin.jvm.internal.n implements p308oi.a<g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f49316a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(j jVar) {
            super(0);
            this.f49316a = jVar;
        }

        @Override // p308oi.a
        public final g0 invoke() {
            return (g0) this.f49316a.invoke();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class l extends kotlin.jvm.internal.n implements p308oi.a<f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49317a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(p020ai.k kVar) {
            super(0);
            this.f49317a = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final f0 invoke() {
            return ((g0) this.f49317a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class m extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Object f49318a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(p020ai.k kVar) {
            super(0);
            this.f49318a = kVar;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final p374s3.a invoke() {
            g0 g0Var = (g0) this.f49318a.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            return interfaceC2919q != null ? interfaceC2919q.getDefaultViewModelCreationExtras() : p374s3.a.C0822a.f75177b;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class n extends kotlin.jvm.internal.n implements p308oi.a<e0.c> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Object f49320b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(p020ai.k kVar) {
            super(0);
            this.f49320b = kVar;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p308oi.a
        public final e0.c invoke() {
            e0.c defaultViewModelProviderFactory;
            g0 g0Var = (g0) this.f49320b.getValue();
            InterfaceC2919q interfaceC2919q = g0Var instanceof InterfaceC2919q ? (InterfaceC2919q) g0Var : null;
            if (interfaceC2919q != null && (defaultViewModelProviderFactory = interfaceC2919q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            e0.c defaultViewModelProviderFactory2 = AudioQualityOptionsSettingsFragment.this.getDefaultViewModelProviderFactory();
            kotlin.jvm.internal.l.f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AudioQualityOptionsSettingsFragment() {
        p020ai.k kVarA = p020ai.l.a(p020ai.m.NONE, new k(new j()));
        this.f49301a = a0.a(this, kotlin.jvm.internal.G.f62970a.b(AudioQualityOptionsViewModel.class), new l(kVarA), new m(kVarA), new n(kVarA));
        this.f49302b = new K(this, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Yb.f
    public final void PageContent(InterfaceC6988n interfaceC6988n, int i10) {
        interfaceC6988n.P(1579516404);
        final InterfaceC7000t0 interfaceC7000t0C = p333q3.b.c(s1().getState(), interfaceC6988n);
        C5525w c5525wM = Gj.f.m(interfaceC6988n);
        final float f10 = M.f(interfaceC6988n, R.dimen.default_padding);
        O0.i iVarK = Gj.f.k(O0.i.a.f14365a, c5525wM, 0.0f, 6);
        L lA = O.a(0, interfaceC6988n, 3);
        C2298v.f20504a.getClass();
        T0 t0J = O2.j.j(C2298v.e(false, 0.0f, interfaceC6988n, BR.showMoreOptionsButton, 2), O0.a(((p036bc.l) interfaceC6988n.y(Rb.n.f17008c)).f35817b, 2), interfaceC6988n);
        interfaceC6988n.P(1759862082);
        boolean zC = interfaceC6988n.C(this) | interfaceC6988n.O(interfaceC7000t0C) | interfaceC6988n.d(f10);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (zC || objA == obj) {
            objA = new p308oi.l() { // from class: com.apple.android.music.settings2.fragment.k
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p308oi.l
                public final Object invoke(Object obj2) {
                    U.E LazyColumn = (U.E) obj2;
                    int i11 = AudioQualityOptionsSettingsFragment.f49300c;
                    kotlin.jvm.internal.l.g(LazyColumn, "$this$LazyColumn");
                    AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment = this.f49552a;
                    U.E.f(LazyColumn, null, new H0.h(124200255, audioQualityOptionsSettingsFragment.new a(), true), 3);
                    InterfaceC7000t0 interfaceC7000t0 = interfaceC7000t0C;
                    U.E.f(LazyColumn, null, new H0.h(1929849448, audioQualityOptionsSettingsFragment.new b(interfaceC7000t0), true), 3);
                    if (((AudioQualityOptionsViewModel.b) interfaceC7000t0.getValue()).f49680d) {
                        float f11 = f10;
                        U.E.f(LazyColumn, null, new H0.h(1181212356, new AudioQualityOptionsSettingsFragment.c(interfaceC7000t0, f11), true), 3);
                        U.E.f(LazyColumn, null, new H0.h(-98155347, new AudioQualityOptionsSettingsFragment.d(f11, audioQualityOptionsSettingsFragment), true), 3);
                    }
                    return Unit.f62964a;
                }
            };
            interfaceC6988n.t(objA);
        }
        interfaceC6988n.J();
        C2403c.a(iVarK, lA, t0J, null, null, null, false, null, (p308oi.l) objA, interfaceC6988n, 0, 504);
        p506z0.F.a(Rb.n.f17007b.b(c5525wM), p.f49563a, interfaceC6988n, 56);
        AudioQualityOptionsViewModel.d dVar = (AudioQualityOptionsViewModel.d) p042bi.v.d0(((AudioQualityOptionsViewModel.b) interfaceC7000t0C.getValue()).f49682f);
        if (dVar != null) {
            Object objS1 = s1();
            interfaceC6988n.P(1815513679);
            boolean zC2 = interfaceC6988n.C(objS1);
            Object objA2 = interfaceC6988n.A();
            if (zC2 || objA2 == obj) {
                Object eVar = new e(0, objS1, AudioQualityOptionsViewModel.class, "onConfirmationDismissed", "onConfirmationDismissed()V", 0);
                interfaceC6988n.t(eVar);
                objA2 = eVar;
            }
            interfaceC6988n.J();
            C4116p.a((p308oi.a) ((p445vi.g) objA2), H0.i.c(878482598, true, new f(dVar, this), interfaceC6988n), null, H0.i.c(-2120029784, true, new g(), interfaceC6988n), H0.i.c(-1471802327, true, new h(dVar), interfaceC6988n), H0.i.c(-823574870, true, new i(dVar), interfaceC6988n), interfaceC6988n, 224304, 4);
        }
        interfaceC6988n.J();
    }

    public final AudioQualityOptionsViewModel s1() {
        return (AudioQualityOptionsViewModel) this.f49301a.getValue();
    }
}
