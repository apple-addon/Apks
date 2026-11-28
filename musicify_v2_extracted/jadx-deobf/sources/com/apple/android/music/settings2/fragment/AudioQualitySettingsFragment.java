package com.apple.android.music.settings2.fragment;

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
import com.apple.android.music.R;
import com.apple.android.music.settings2.model.AudioQualitySettingsViewModel;
import com.apple.android.music.settings2.model.EnumC15099a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0291N;
import p032Ba.C0292O;
import p032Ba.C0293P;
import p089E1.C0953M;
import p262M9.C3671p;
import p295O1.C4303q;
import p296O2.AbstractC4310e;
import p298O4.C4355L;
import p389Sb.C6111o2;
import p508Yb.AbstractC7972f;
import p803oi.InterfaceC21222a;
import p824q3.C21844b;
import p843r2.C22902c;
import p865s3.AbstractC23015a;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\u000e\u0010\u0005\u001a\u0004\u0018\u00010\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/AudioQualitySettingsFragment;", "LYb/f;", "<init>", "()V", "LO2/e;", "preferencesData", "", "refreshSignal", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AudioQualitySettingsFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: f */
    public static final /* synthetic */ int f50690f = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50691a;

    /* JADX INFO: renamed from: b */
    public final C4355L f50692b;

    /* JADX INFO: renamed from: c */
    public final C0291N f50693c;

    /* JADX INFO: renamed from: d */
    public final C0292O f50694d;

    /* JADX INFO: renamed from: e */
    public final C0293P f50695e;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14853a extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14853a() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return AudioQualitySettingsFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14854b extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14853a f50697a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14854b(C14853a c14853a) {
            super(0);
            this.f50697a = c14853a;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50697a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14855c extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50698a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14855c(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50698a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50698a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14856d extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50699a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14856d(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50699a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50699a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.AudioQualitySettingsFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14857e extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50701b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14857e(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50701b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50701b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = AudioQualitySettingsFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public AudioQualitySettingsFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14854b(new C14853a()));
        this.f50691a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(AudioQualitySettingsViewModel.class), new C14855c(interfaceC8534kM11030a), new C14856d(interfaceC8534kM11030a), new C14857e(interfaceC8534kM11030a));
        this.f50692b = new C4355L(true, false, -1, false, false, -1, -1, -1, -1);
        this.f50693c = new C0291N(this, 5);
        this.f50694d = new C0292O(this, 4);
        this.f50695e = new C0293P(this, 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        interfaceC25604n.mo31810P(-656990928);
        C9163d0 c9163d0 = this.f50691a;
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(((AudioQualitySettingsViewModel) c9163d0.getValue()).getPreferencesStateFlow(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(((AudioQualitySettingsViewModel) c9163d0.getValue()).getRefreshSignal(), interfaceC25604n);
        AbstractC4310e abstractC4310e = (AbstractC4310e) interfaceC25623t0M28510c.getValue();
        int iIntValue = ((Number) interfaceC25623t0M28510c2.getValue()).intValue();
        interfaceC25604n.mo31810P(-433427261);
        boolean zMo31815e = interfaceC25604n.mo31815e(iIntValue) | interfaceC25604n.mo31809O(abstractC4310e);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31815e || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = ((AudioQualitySettingsViewModel) c9163d0.getValue()).getPreferenceItems(this.f50693c, this.f50694d, this.f50695e);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        interfaceC25604n.mo31804J();
        C6111o2.m8434a((List) objMo31795A, ((AudioQualitySettingsViewModel) c9163d0.getValue()).getSettingsManager(), null, (AbstractC4310e) interfaceC25623t0M28510c.getValue(), C4303q.m6520s(interfaceC25604n, R.string.settings_audio_quality_preference_title), 0.0f, null, null, null, interfaceC25604n, 0, 484);
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        ((AudioQualitySettingsViewModel) this.f50691a.getValue()).onScreenStarted();
    }

    /* JADX INFO: renamed from: s1 */
    public final void m18997s1(EnumC15099a enumC15099a) {
        C3671p.m5699p(C0953M.m1666g(this), R.id.settings_cellular_audio_quality, C22902c.m29230a(new Pair(EnumC15099a.KEY_AUDIO_TYPE, enumC15099a.name())), this.f50692b, null, 8);
    }
}
