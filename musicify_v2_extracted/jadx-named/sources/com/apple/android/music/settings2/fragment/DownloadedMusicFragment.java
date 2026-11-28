package com.apple.android.music.settings2.fragment;

import ac.C8475b;
import ai.C8535l;
import ai.C8541r;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.content.res.Resources;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.C9009a0;
import androidx.fragment.app.ComponentCallbacksC9028o;
import androidx.lifecycle.C9163d0;
import androidx.lifecycle.C9165e0;
import androidx.lifecycle.C9167f0;
import androidx.lifecycle.InterfaceC9169g0;
import androidx.lifecycle.InterfaceC9183q;
import bi.C10076o;
import bi.C10085x;
import com.apple.android.music.R;
import com.apple.android.music.p586ui.modal.C15457p;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.settings2.model.DownloadedMusicViewModel;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p035Bd.C0354c;
import p064Ck.C0655C;
import p064Ck.C0656D;
import p089E1.C0953M;
import p151H0.C1853i;
import p262M9.C3671p;
import p292Nj.InterfaceC4052G;
import p295O1.C4303q;
import p389Sb.C5852E1;
import p389Sb.C6111o2;
import p438V0.C7017y;
import p508Yb.AbstractC7972f;
import p712ja.C19374E0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p824q3.C21844b;
import p843r2.C22902c;
import p865s3.AbstractC23015a;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import vi.InterfaceC23818g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u0018\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00068\nX\u008a\u0084\u0002"}, m26487d2 = {"Lcom/apple/android/music/settings2/fragment/DownloadedMusicFragment;", "LYb/f;", "<init>", "()V", "Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$c;", "state", "", "", "artworkUrls", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class DownloadedMusicFragment extends AbstractC7972f {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f50731b = 0;

    /* JADX INFO: renamed from: a */
    public final C9163d0 f50732a;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadedMusicFragment$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14878a extends C19980k implements InterfaceC21222a<Unit> {
        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            DownloadedMusicFragment downloadedMusicFragment = (DownloadedMusicFragment) this.receiver;
            int i10 = DownloadedMusicFragment.f50731b;
            if (downloadedMusicFragment.isAdded()) {
                C0953M.m1666g(downloadedMusicFragment).m6721f();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadedMusicFragment$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14879b implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {
        public C14879b() {
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                String strM6520s = C4303q.m6520s(interfaceC25604n2, R.string.ok);
                interfaceC25604n2.mo31810P(1538923999);
                DownloadedMusicFragment downloadedMusicFragment = DownloadedMusicFragment.this;
                boolean zMo31797C = interfaceC25604n2.mo31797C(downloadedMusicFragment);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    C14976x c14976x = new C14976x(0, downloadedMusicFragment, DownloadedMusicFragment.class, "navigateUp", "navigateUp()V", 0);
                    interfaceC25604n2.mo31830t(c14976x);
                    objMo31795A = c14976x;
                }
                interfaceC25604n2.mo31804J();
                C8475b.m10973a(strM6520s, (InterfaceC21222a) ((InterfaceC23818g) objMo31795A), null, 0L, null, interfaceC25604n2, 0, 28);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadedMusicFragment$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.fragment.DownloadedMusicFragment$PageContent$3$1", m24904f = "DownloadedMusicFragment.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class C14880c extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {
        public C14880c(Continuation<? super C14880c> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DownloadedMusicFragment.this.new C14880c(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14880c) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            DownloadedMusicFragment downloadedMusicFragment = DownloadedMusicFragment.this;
            int i10 = DownloadedMusicFragment.f50731b;
            if (downloadedMusicFragment.isAdded()) {
                C0953M.m1666g(downloadedMusicFragment).m6721f();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadedMusicFragment$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C14881d extends C19980k implements InterfaceC21233l<DownloadedMusicViewModel.C15034b, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(DownloadedMusicViewModel.C15034b c15034b) {
            DownloadedMusicViewModel.C15034b p8 = c15034b;
            C19981l.m26525g(p8, "p0");
            DownloadedMusicFragment downloadedMusicFragment = (DownloadedMusicFragment) this.receiver;
            int i10 = DownloadedMusicFragment.f50731b;
            if (downloadedMusicFragment.isAdded()) {
                C3671p.m5699p(C0953M.m1666g(downloadedMusicFragment), R.id.settings_manage_downloaded_content, C22902c.m29230a(new Pair("medialibrary_pid", Long.valueOf(p8.f51095j)), new Pair("intent_key_content_type", Integer.valueOf(p8.f51094i)), new Pair("titleOfPage", p8.f51087b)), null, null, 12);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadedMusicFragment$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14882e extends AbstractC19983n implements InterfaceC21222a<ComponentCallbacksC9028o> {
        public C14882e() {
            super(0);
        }

        @Override // p803oi.InterfaceC21222a
        public final ComponentCallbacksC9028o invoke() {
            return DownloadedMusicFragment.this;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadedMusicFragment$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14883f extends AbstractC19983n implements InterfaceC21222a<InterfaceC9169g0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C14882e f50736a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14883f(C14882e c14882e) {
            super(0);
            this.f50736a = c14882e;
        }

        @Override // p803oi.InterfaceC21222a
        public final InterfaceC9169g0 invoke() {
            return (InterfaceC9169g0) this.f50736a.invoke();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadedMusicFragment$g */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14884g extends AbstractC19983n implements InterfaceC21222a<C9167f0> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50737a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14884g(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50737a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9167f0 invoke() {
            return ((InterfaceC9169g0) this.f50737a.getValue()).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadedMusicFragment$h */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14885h extends AbstractC19983n implements InterfaceC21222a<AbstractC23015a> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Object f50738a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14885h(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50738a = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final AbstractC23015a invoke() {
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50738a.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            return interfaceC9183q != null ? interfaceC9183q.getDefaultViewModelCreationExtras() : AbstractC23015a.a.f76903b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.fragment.DownloadedMusicFragment$i */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14886i extends AbstractC19983n implements InterfaceC21222a<C9165e0.c> {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object f50740b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14886i(InterfaceC8534k interfaceC8534k) {
            super(0);
            this.f50740b = interfaceC8534k;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [ai.k, java.lang.Object] */
        @Override // p803oi.InterfaceC21222a
        public final C9165e0.c invoke() {
            C9165e0.c defaultViewModelProviderFactory;
            InterfaceC9169g0 interfaceC9169g0 = (InterfaceC9169g0) this.f50740b.getValue();
            InterfaceC9183q interfaceC9183q = interfaceC9169g0 instanceof InterfaceC9183q ? (InterfaceC9183q) interfaceC9169g0 : null;
            if (interfaceC9183q != null && (defaultViewModelProviderFactory = interfaceC9183q.getDefaultViewModelProviderFactory()) != null) {
                return defaultViewModelProviderFactory;
            }
            C9165e0.c defaultViewModelProviderFactory2 = DownloadedMusicFragment.this.getDefaultViewModelProviderFactory();
            C19981l.m26524f(defaultViewModelProviderFactory2, "defaultViewModelProviderFactory");
            return defaultViewModelProviderFactory2;
        }
    }

    public DownloadedMusicFragment() {
        InterfaceC8534k interfaceC8534kM11030a = C8535l.m11030a(EnumC8536m.NONE, new C14883f(new C14882e()));
        this.f50732a = C9009a0.m12306a(this, C19965G.f64588a.mo26494b(DownloadedMusicViewModel.class), new C14884g(interfaceC8534kM11030a), new C14885h(interfaceC8534kM11030a), new C14886i(interfaceC8534kM11030a));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p508Yb.AbstractC7972f
    public final void PageContent(InterfaceC25604n interfaceC25604n, int i10) {
        DownloadedMusicFragment downloadedMusicFragment;
        Object objM14390t;
        DownloadedMusicFragment downloadedMusicFragment2;
        interfaceC25604n.mo31810P(-1436388440);
        InterfaceC25623t0 interfaceC25623t0M28510c = C21844b.m28510c(m18998s1().getState(), interfaceC25604n);
        InterfaceC25623t0 interfaceC25623t0M28510c2 = C21844b.m28510c(m18998s1().getArtworkUrls(), interfaceC25604n);
        String strM6520s = C4303q.m6520s(interfaceC25604n, R.string.downloaded_music);
        interfaceC25604n.mo31810P(-1557991198);
        if (((DownloadedMusicViewModel.C15035c) interfaceC25623t0M28510c.getValue()).f51096a == null) {
            C5852E1.m8326b(null, interfaceC25604n, 0, 1);
            interfaceC25604n.mo31804J();
            interfaceC25604n.mo31804J();
            return;
        }
        interfaceC25604n.mo31804J();
        Object obj = (DownloadedMusicViewModel.C15035c) interfaceC25623t0M28510c.getValue();
        Object obj2 = (Map) interfaceC25623t0M28510c2.getValue();
        interfaceC25604n.mo31810P(-1557981953);
        boolean zMo31809O = interfaceC25604n.mo31809O(obj) | interfaceC25604n.mo31809O(obj2);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj3 = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == obj3) {
            downloadedMusicFragment = this;
            objMo31795A = m18998s1().getPreferenceItems((DownloadedMusicViewModel.C15035c) interfaceC25623t0M28510c.getValue(), (Map) interfaceC25623t0M28510c2.getValue(), new C14881d(1, this, DownloadedMusicFragment.class, "navigateToChildPage", "navigateToChildPage(Lcom/apple/android/music/settings2/model/DownloadedMusicViewModel$DownloadedItem;)V", 0));
            interfaceC25604n.mo31830t(objMo31795A);
        } else {
            downloadedMusicFragment = this;
        }
        List list = (List) objMo31795A;
        interfaceC25604n.mo31804J();
        C19374E0 settingsManager = downloadedMusicFragment.m18998s1().getSettingsManager();
        String pageTitle = downloadedMusicFragment.m18998s1().getPageTitle();
        String str = pageTitle == null ? strM6520s : pageTitle;
        DownloadedMusicViewModel.C15035c c15035c = (DownloadedMusicViewModel.C15035c) interfaceC25623t0M28510c.getValue();
        interfaceC25604n.mo31810P(480542809);
        Resources resources = (Resources) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
        List<DownloadedMusicViewModel.C15037e> list2 = c15035c.f51096a;
        boolean z10 = list2 == null || list2.isEmpty();
        boolean z11 = !z10;
        boolean z12 = (c15035c.f51098c.isEmpty() || c15035c.f51100e) ? false : true;
        interfaceC25604n.mo31810P(525492544);
        boolean zMo31813c = interfaceC25604n.mo31813c(z11) | interfaceC25604n.mo31809O(resources);
        boolean z13 = c15035c.f51097b;
        boolean zMo31813c2 = zMo31813c | interfaceC25604n.mo31813c(z13) | interfaceC25604n.mo31813c(z12);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31813c2 || objMo31795A2 == obj3) {
            if (z10) {
                objM14390t = C10085x.f36819a;
            } else if (z13) {
                String string = resources.getString(R.string.done);
                C19981l.m26524f(string, "getString(...)");
                C0280C.d dVar = new C0280C.d(string, R.drawable.ic_checkmark_circle_fill, new C7017y(C7017y.f23612i), null, new C0656D(downloadedMusicFragment, 3), 8);
                if (z12) {
                    String string2 = resources.getString(R.string.playlist_menu_delete);
                    C19981l.m26524f(string2, "getString(...)");
                    objM14390t = C10076o.m14390t(new C0280C.d(string2, R.drawable.ic_swipe_delete, null, null, new C14977y(0, downloadedMusicFragment.m18998s1(), DownloadedMusicViewModel.class, "deleteSelected", "deleteSelected()V", 0), 12), dVar);
                } else {
                    objM14390t = C0354c.m568l(dVar);
                }
            } else {
                String string3 = resources.getString(R.string.playlist_menu_edit);
                C19981l.m26524f(string3, "getString(...)");
                objM14390t = C0354c.m568l(new C0280C.d(string3, R.drawable.playlist_button_pencil, null, null, new C0655C(downloadedMusicFragment, 5), 12));
            }
            objMo31795A2 = objM14390t;
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        C6111o2.m8434a(list, settingsManager, null, null, str, 0.0f, (List) objMo31795A2, null, null, interfaceC25604n, 0, C13449BR.symbolImageRes);
        if (((DownloadedMusicViewModel.C15035c) interfaceC25623t0M28510c.getValue()).f51101f) {
            interfaceC25604n.mo31810P(-1052272262);
            interfaceC25604n.mo31810P(-1557960480);
            boolean zMo31797C = interfaceC25604n.mo31797C(this);
            Object objMo31795A3 = interfaceC25604n.mo31795A();
            if (zMo31797C || objMo31795A3 == obj3) {
                downloadedMusicFragment2 = this;
                Object c14878a = new C14878a(0, downloadedMusicFragment2, DownloadedMusicFragment.class, "navigateUp", "navigateUp()V", 0);
                interfaceC25604n.mo31830t(c14878a);
                objMo31795A3 = c14878a;
            } else {
                downloadedMusicFragment2 = this;
            }
            interfaceC25604n.mo31804J();
            C15457p.m19259a((InterfaceC21222a) ((InterfaceC23818g) objMo31795A3), C1853i.m3073c(-1949077186, true, downloadedMusicFragment2.new C14879b(), interfaceC25604n), null, null, C14971s.f50942a, C14971s.f50943b, interfaceC25604n, 221232, 12);
            interfaceC25604n.mo31804J();
        } else if (((DownloadedMusicViewModel.C15035c) interfaceC25623t0M28510c.getValue()).f51102g) {
            interfaceC25604n.mo31810P(-1051630190);
            Unit unit = Unit.f64582a;
            interfaceC25604n.mo31810P(-1557934236);
            boolean zMo31797C2 = interfaceC25604n.mo31797C(this);
            Object objMo31795A4 = interfaceC25604n.mo31795A();
            if (zMo31797C2 || objMo31795A4 == obj3) {
                objMo31795A4 = new C14880c(null);
                interfaceC25604n.mo31830t(objMo31795A4);
            }
            interfaceC25604n.mo31804J();
            C25555V.m31754g(unit, (InterfaceC21237p) objMo31795A4, interfaceC25604n);
            interfaceC25604n.mo31804J();
        } else {
            interfaceC25604n.mo31810P(-1051295762);
            interfaceC25604n.mo31804J();
        }
        interfaceC25604n.mo31804J();
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C11883a
    public final boolean onBackPressed() {
        if (!m18998s1().getState().getValue().f51097b) {
            return super.onBackPressed();
        }
        m18998s1().setEditMode(false);
        return true;
    }

    @Override // com.apple.android.music.common.fragment.C11883a, androidx.fragment.app.ComponentCallbacksC9028o
    public final void onStart() {
        super.onStart();
        m18998s1().refresh();
    }

    /* JADX INFO: renamed from: s1 */
    public final DownloadedMusicViewModel m18998s1() {
        return (DownloadedMusicViewModel) this.f50732a.getValue();
    }
}
