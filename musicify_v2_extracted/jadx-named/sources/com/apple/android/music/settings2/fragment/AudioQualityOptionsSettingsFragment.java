package com.apple.android.music.settings2.fragment;

import ac.C8475b;
import ac.C8478e;
import ac.C8480g;
import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C11003m0;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.playback.model.AudioQuality;
import com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.C14839a;
import com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment.C14840b;
import com.apple.android.music.settings2.model.AudioQualityOptionsViewModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import mh.C20704w;
import p032Ba.C0280C;
import p032Ba.C0288K;
import p089E1.C0953M;
import p149Gj.C1715f;
import p151H0.C1852h;
import p151H0.C1853i;
import p212K.C3058w;
import p292Nj.C4060K;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p296O2.C4315j;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5605l;
import p388Sa.C5780Q;
import p389Sb.C5952S4;
import p389Sb.C6157v;
import p389Sb.C6174x2;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p508Yb.AbstractC7972f;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p824q3.C21844b;
import p865s3.AbstractC23015a;
import p920w0.C23995S5;
import p984z0.C25520F;
import p984z0.C25528H1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25665X;
import p985z1.C25672c;
import p985z1.C25683n;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/AudioQualityOptionsSettingsFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/AudioQualityOptionsViewModel$b;", "state", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioQualityOptionsSettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f50669c = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50670a;

    /* JADX INFO: renamed from: b */
    public final C0288K f50671b;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14839a implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {
        public C14839a() {
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C0280C c0280c = C0280C.f970a;
                int i10 = AudioQualityOptionsSettingsFragment.f50669c;
                c0280c.m530d(C4303q.m6520s(interfaceC25604n2, AudioQualityOptionsSettingsFragment.this.m18996s1().getScreenTitleRes()), 0, interfaceC25604n2, C13449BR.showDescription, 2);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14840b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f50674b;

        public C14840b(InterfaceC25623t0 interfaceC25623t0) {
            this.f50674b = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(InterfaceC4280i.a.f14547a, ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36233i);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                int i10 = AudioQualityOptionsSettingsFragment.f50669c;
                InterfaceC25623t0 interfaceC25623t0 = this.f50674b;
                List<C5780Q> list = ((AudioQualityOptionsViewModel.C15013b) interfaceC25623t0.getValue()).f51048a;
                AudioQuality audioQuality = ((AudioQualityOptionsViewModel.C15013b) interfaceC25623t0.getValue()).f51049b;
                interfaceC25604n2.mo31810P(1541745510);
                AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment = AudioQualityOptionsSettingsFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(audioQualityOptionsSettingsFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C11003m0(audioQualityOptionsSettingsFragment, 5);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C6174x2.m8451a(list, audioQuality, (InterfaceC21233l) objMo31795A, interfaceC25604n2, 0);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14841c implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f50675a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25623t0 f50676b;

        public C14841c(InterfaceC25623t0 interfaceC25623t0, float f10) {
            this.f50675a = f10;
            this.f50676b = interfaceC25623t0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                int i10 = C25672c.f88263e;
                int i11 = AudioQualityOptionsSettingsFragment.f50669c;
                C25672c c25672cM32031a = C25683n.m32031a(C4303q.m6520s(interfaceC25604n2, ((AudioQualityOptionsViewModel.C15013b) this.f50676b.getValue()).f51050c), null, 6);
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36266t.m24823d(interfaceC25604n2);
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36161A;
                InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
                float fM1665f = C0953M.m1665f(interfaceC25604n2, R.dimen.padding_8);
                float f10 = this.f50675a;
                C23995S5.m30326c(c25672cM32031a, C5550O0.m8152j(aVar, f10, fM1665f, f10, 0.0f, 8), j10, 0L, 0L, null, 0L, 0, false, 0, 0, null, null, c25665xM24823d, interfaceC25604n2, 0, 0, 262136);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14842d implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ float f50677a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AudioQualityOptionsSettingsFragment f50678b;

        public C14842d(float f10, AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment) {
            this.f50677a = f10;
            this.f50678b = audioQualityOptionsSettingsFragment;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5550O0.m8152j(InterfaceC4280i.a.f14547a, 0.0f, this.f50677a, 0.0f, 0.0f, 13), ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36207q, ((C9921f) interfaceC25604n2.mo31835y(C5068n.f17227f)).f36233i);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
                int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, interfaceC25604n2);
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar = InterfaceC21000g.a.f68441b;
                if (interfaceC25604n2.mo31821k() == null) {
                    C4060K.m6155g();
                    throw null;
                }
                interfaceC25604n2.mo31801G();
                if (interfaceC25604n2.mo31817g()) {
                    interfaceC25604n2.mo31802H(aVar);
                } else {
                    interfaceC25604n2.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, interfaceC25604n2);
                C25528H1.m31692c(interfaceC25533J0Mo31827q, InterfaceC21000g.a.f68444e, interfaceC25604n2);
                C25528H1.m31690a(interfaceC25604n2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(interfaceC25604n2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, interfaceC25604n2);
                C5952S4.m8363a(null, C4303q.m6520s(interfaceC25604n2, R.string.settings_about_lossless_cta), null, true, false, true, false, this.f50678b.f50671b, null, null, interfaceC25604n2, 199680, 853);
                interfaceC25604n2.mo31831u();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14843e extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            ((AudioQualityOptionsViewModel) this.receiver).onConfirmationDismissed();
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14844f implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AudioQualityOptionsViewModel.C15015d f50679a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AudioQualityOptionsSettingsFragment f50680b;

        public C14844f(AudioQualityOptionsViewModel.C15015d c15015d, AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment) {
            this.f50679a = c15015d;
            this.f50680b = audioQualityOptionsSettingsFragment;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, this.f50679a.f51056c);
                int i10 = AudioQualityOptionsSettingsFragment.f50669c;
                AudioQualityOptionsViewModel audioQualityOptionsViewModelM18996s1 = this.f50680b.m18996s1();
                interfaceC25604n2.mo31810P(1334321869);
                boolean zMo31797C = interfaceC25604n2.mo31797C(audioQualityOptionsViewModelM18996s1);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    C14964l c14964l = new C14964l(0, audioQualityOptionsViewModelM18996s1, AudioQualityOptionsViewModel.class, "onConfirmationAccepted", "onConfirmationAccepted()V", 0);
                    interfaceC25604n2.mo31830t(c14964l);
                    objMo31795A = c14964l;
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A), null, 0L, null, interfaceC25604n2, 0, 28);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14845g implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C14845g() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.cancel);
                int i10 = AudioQualityOptionsSettingsFragment.f50669c;
                AudioQualityOptionsViewModel audioQualityOptionsViewModelM18996s1 = AudioQualityOptionsSettingsFragment.this.m18996s1();
                interfaceC25604n2.mo31810P(1334329774);
                boolean zMo31797C = interfaceC25604n2.mo31797C(audioQualityOptionsViewModelM18996s1);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    C14965m c14965m = new C14965m(0, audioQualityOptionsViewModelM18996s1, AudioQualityOptionsViewModel.class, "onConfirmationDismissed", "onConfirmationDismissed()V", 0);
                    interfaceC25604n2.mo31830t(c14965m);
                    objMo31795A = c14965m;
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A), null, 0L, null, interfaceC25604n2, 0, 28);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14846h implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AudioQualityOptionsViewModel.C15015d f50682a;

        public C14846h(AudioQualityOptionsViewModel.C15015d c15015d) {
            this.f50682a = c15015d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8480g.m10975a(null, C4303q.m6520s(interfaceC25604n2, this.f50682a.f51054a), null, 0L, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14847i implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AudioQualityOptionsViewModel.C15015d f50683a;

        public C14847i(AudioQualityOptionsViewModel.C15015d c15015d) {
            this.f50683a = c15015d;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C8478e.m10974a(null, C4303q.m6520s(interfaceC25604n2, this.f50683a.f51055b), null, 0L, 0, interfaceC25604n2, 0, 29);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$j */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14848j extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14848j() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AudioQualityOptionsSettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$k */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14849k extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14848j f50685a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14849k(C14848j c14848j) {
            super(0);
            this.f50685a = c14848j;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50685a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$l */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14850l extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50686a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14850l(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50686a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50686a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$m */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14851m extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50687a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14851m(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50687a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50687a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualityOptionsSettingsFragment$n */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14852n extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50689b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14852n(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50689b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50689b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = AudioQualityOptionsSettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AudioQualityOptionsSettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14849k(new C14848j()));
        this.f50670a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(AudioQualityOptionsViewModel.class), new C14850l(interfaceC8534kM11030a), new C14851m(interfaceC8534kM11030a), new C14852n(interfaceC8534kM11030a));
        this.f50671b = new C0288K(this, 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(1579516404);
        final InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m18996s1().getState(), interfaceC25604n);
        C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n);
        final float fM1665f = C0953M.m1665f(interfaceC25604n, R.dimen.default_padding);
        InterfaceC4280i interfaceC4280iM2925k = C1715f.m2925k(InterfaceC4280i.a.f14547a, c20704wM2927m, 0.0f, 6);
        C6509L c6509lM8762a = C6512O.m8762a(0, interfaceC25604n, 3);
        C6157v.f20766a.getClass();
        C5559T0 c5559t0M6555j = C4315j.m6555j(C6157v.m8445e(false, 0.0f, interfaceC25604n, C13449BR.showMoreOptionsButton, 2), C5550O0.m8143a(((C9927l) interfaceC25604n.mo31835y(C5068n.f17224c)).f36370b, 2), interfaceC25604n);
        interfaceC25604n.mo31810P(1759862082);
        boolean zMo31797C = interfaceC25604n.mo31797C(this) | interfaceC25604n.mo31809O(interfaceC25623t0M28510c) | interfaceC25604n.mo31814d(fM1665f);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (zMo31797C || objMo31795A == obj) {
            objMo31795A = new InterfaceC21233l() { // from class: com.apple.android.music.settings2.fragment.k
                /* JADX WARN: Multi-variable type inference failed */
                @Override // p803oi.InterfaceC21233l
                public final Object invoke(Object obj2) {
                    InterfaceC6502E LazyColumn = (InterfaceC6502E) obj2;
                    int i11 = AudioQualityOptionsSettingsFragment.f50669c;
                    C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                    AudioQualityOptionsSettingsFragment audioQualityOptionsSettingsFragment = this.f50923a;
                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(124200255, audioQualityOptionsSettingsFragment.new C14839a(), true), 3);
                    InterfaceC25623t0 interfaceC25623t0 = interfaceC25623t0M28510c;
                    InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1929849448, audioQualityOptionsSettingsFragment.new C14840b(interfaceC25623t0), true), 3);
                    if (((AudioQualityOptionsViewModel.C15013b) interfaceC25623t0.getValue()).f51051d) {
                        float f10 = fM1665f;
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(1181212356, new AudioQualityOptionsSettingsFragment.C14841c(interfaceC25623t0, f10), true), 3);
                        InterfaceC6502E.m8744f(LazyColumn, null, new C1852h(-98155347, new AudioQualityOptionsSettingsFragment.C14842d(f10, audioQualityOptionsSettingsFragment), true), 3);
                    }
                    return Unit.f64582a;
                }
            };
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6517c.m8768a(interfaceC4280iM2925k, c6509lM8762a, c5559t0M6555j, null, null, null, false, null, (InterfaceC21233l) objMo31795A, interfaceC25604n, 0, 504);
        C25520F.m31681a(C5068n.f17223b.mo31680b(c20704wM2927m), C14968p.f50934a, interfaceC25604n, 56);
        AudioQualityOptionsViewModel.C15015d c15015d = (AudioQualityOptionsViewModel.C15015d) C10083v.m14448d0(((AudioQualityOptionsViewModel.C15013b) interfaceC25623t0M28510c.getValue()).f51053f);
        if (c15015d != null) {
            Object objM18996s1 = m18996s1();
            interfaceC25604n.mo31810P(1815513679);
            boolean zMo31797C2 = interfaceC25604n.mo31797C(objM18996s1);
            Object objMo31795A2 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A2 == obj) {
                Object c14843e = new C14843e(0, objM18996s1, AudioQualityOptionsViewModel.class, "onConfirmationDismissed", "onConfirmationDismissed()V", 0);
                interfaceC25604n.mo31830t(c14843e);
                objMo31795A2 = c14843e;
            }
            interfaceC25604n.mo31804J();
            C15457p.m19259a((InterfaceC21222a) ((InterfaceC23818g) objMo31795A2), C1853i.m3073c(878482598, true, new C14844f(c15015d, this), interfaceC25604n), null, C1853i.m3073c(-2120029784, true, new C14845g(), interfaceC25604n), C1853i.m3073c(-1471802327, true, new C14846h(c15015d), interfaceC25604n), C1853i.m3073c(-823574870, true, new C14847i(c15015d), interfaceC25604n), interfaceC25604n, 224304, 4);
        }
        interfaceC25604n.mo31804J();
    }

    /* JADX INFO: renamed from: s1 */
    public final AudioQualityOptionsViewModel m18996s1() {
        return (AudioQualityOptionsViewModel) this.f50670a.getValue();
    }
}
