package com.apple.android.music.settings2.model;

import ai.C8541r;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10076o;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p118F9.C1364j;
import p195J3.C2501h;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p712ja.C19374E0;
import p712ja.C19383J;
import p712ja.C19465u0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m26487d2 = {"Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "enabled", "", "setCellularDataEnabled", "(Z)V", "allowed", "setStreamingAllowed", "setDownloadAllowed", "Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;", "currentState", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class CellularDataSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final InterfaceC4871j0<C15023b> _state;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C15023b> state;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.CellularDataSettingsViewModel$1", m24904f = "CellularDataSettingsViewModel.kt", m24905l = {71}, m24906m = "invokeSuspend")
    public static final class C15022a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public InterfaceC4871j0 f51068a;

        /* JADX INFO: renamed from: b */
        public int f51069b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.CellularDataSettingsViewModel$1$1", m24904f = "CellularDataSettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C15023b>, Object> {
            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C15023b> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                C19465u0.f62547a.getClass();
                C19374E0 c19374e0M25828j = C19465u0.m25828j();
                Boolean bool = Boolean.TRUE;
                boolean zBooleanValue = ((Boolean) c19374e0M25828j.m25679d(C19465u0.f62560n, bool)).booleanValue();
                boolean zBooleanValue2 = ((Boolean) C19465u0.m25828j().m25679d(C19465u0.f62558l, bool)).booleanValue();
                C19383J.f62054a.getClass();
                return new C15023b(zBooleanValue, zBooleanValue2, ((Boolean) C19383J.m25691g().m25679d(C19383J.f62057d, bool)).booleanValue());
            }
        }

        public C15022a(Continuation<? super C15022a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CellularDataSettingsViewModel.this.new C15022a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15022a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4871j0 interfaceC4871j0;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51069b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC4871j0 interfaceC4871j1 = CellularDataSettingsViewModel.this._state;
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                a aVar = new a(2, null);
                this.f51068a = interfaceC4871j1;
                this.f51069b = 1;
                Object objM6224f = C4101g.m6224f(executorC7857b, aVar, this);
                if (objM6224f == enumC18475a) {
                    return enumC18475a;
                }
                obj = objM6224f;
                interfaceC4871j0 = interfaceC4871j1;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC4871j0 = this.f51068a;
                C8541r.m11034b(obj);
            }
            interfaceC4871j0.setValue(obj);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CellularDataSettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15023b {

        /* JADX INFO: renamed from: a */
        public final boolean f51071a;

        /* JADX INFO: renamed from: b */
        public final boolean f51072b;

        /* JADX INFO: renamed from: c */
        public final boolean f51073c;

        public C15023b(boolean z10, boolean z11, boolean z12) {
            this.f51071a = z10;
            this.f51072b = z11;
            this.f51073c = z12;
        }

        /* JADX INFO: renamed from: a */
        public static C15023b m19027a(C15023b c15023b, boolean z10, boolean z11, int i10) {
            if ((i10 & 2) != 0) {
                z10 = c15023b.f51072b;
            }
            if ((i10 & 4) != 0) {
                z11 = c15023b.f51073c;
            }
            return new C15023b(c15023b.f51071a, z10, z11);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15023b)) {
                return false;
            }
            C15023b c15023b = (C15023b) obj;
            return this.f51071a == c15023b.f51071a && this.f51072b == c15023b.f51072b && this.f51073c == c15023b.f51073c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f51073c) + C1364j.m2296b(Boolean.hashCode(this.f51071a) * 31, 31, this.f51072b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CellularDataUiState(isCellularDataEnabled=");
            sb2.append(this.f51071a);
            sb2.append(", isStreamingAllowed=");
            sb2.append(this.f51072b);
            sb2.append(", isDownloadAllowed=");
            return C2501h.m3991b(sb2, this.f51073c, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CellularDataSettingsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15024c extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((CellularDataSettingsViewModel) this.receiver).setCellularDataEnabled(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CellularDataSettingsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15025d extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((CellularDataSettingsViewModel) this.receiver).setStreamingAllowed(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CellularDataSettingsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15026e extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((CellularDataSettingsViewModel) this.receiver).setDownloadAllowed(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellularDataSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15022a(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCellularDataEnabled(boolean enabled) {
        C15023b value;
        C19465u0 c19465u0 = C19465u0.f62547a;
        c19465u0.getClass();
        C19465u0.m25828j().m25683h(C19465u0.f62560n, Boolean.valueOf(enabled));
        C19465u0.f62570x = Boolean.valueOf(enabled);
        c19465u0.getClass();
        C19465u0.m25828j().m25683h(C19465u0.f62558l, Boolean.valueOf(enabled));
        C19383J.f62054a.getClass();
        C19383J.m25691g().m25683h(C19383J.f62057d, Boolean.valueOf(enabled));
        MediaPlaybackPreferences.getInstance().setCellularDataEnabled(enabled);
        InterfaceC4871j0<C15023b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, value != null ? new C15023b(enabled, enabled, enabled) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDownloadAllowed(boolean allowed) {
        C15023b value;
        C15023b c15023b;
        C19383J.f62054a.getClass();
        C19383J.m25691g().m25683h(C19383J.f62057d, Boolean.valueOf(allowed));
        InterfaceC4871j0<C15023b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c15023b = value;
        } while (!interfaceC4871j0.compareAndSet(value, c15023b != null ? C15023b.m19027a(c15023b, false, allowed, 3) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStreamingAllowed(boolean allowed) {
        C15023b value;
        C15023b c15023b;
        C19465u0.f62570x = Boolean.valueOf(allowed);
        C19465u0.f62547a.getClass();
        C19465u0.m25828j().m25683h(C19465u0.f62558l, Boolean.valueOf(allowed));
        MediaPlaybackPreferences.getInstance().setCellularDataEnabled(allowed);
        InterfaceC4871j0<C15023b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c15023b = value;
        } while (!interfaceC4871j0.compareAndSet(value, c15023b != null ? C15023b.m19027a(c15023b, allowed, false, 5) : null));
    }

    public final List<AbstractC15100b> getPreferenceItems(C15023b currentState) {
        C19981l.m26525g(currentState, "currentState");
        Context applicationContext = getApplication().getApplicationContext();
        String string = applicationContext.getString(R.string.playback_use_cellular);
        C19981l.m26524f(string, "getString(...)");
        C15024c c15024c = new C15024c(1, this, CellularDataSettingsViewModel.class, "setCellularDataEnabled", "setCellularDataEnabled(Z)V", 0);
        boolean z10 = currentState.f51071a;
        AbstractC15100b.b.e eVar = new AbstractC15100b.b.e(z10, string, null, false, c15024c, 12);
        String string2 = applicationContext.getString(R.string.setting_cellular_streaming);
        C19981l.m26524f(string2, "getString(...)");
        AbstractC15100b.b.e eVar2 = new AbstractC15100b.b.e(currentState.f51072b, string2, null, z10, new C15025d(1, this, CellularDataSettingsViewModel.class, "setStreamingAllowed", "setStreamingAllowed(Z)V", 0), 4);
        String string3 = applicationContext.getString(R.string.downloads);
        C19981l.m26524f(string3, "getString(...)");
        return C0354c.m568l(new AbstractC15100b.a(null, C10076o.m14390t(eVar, eVar2, new AbstractC15100b.b.e(currentState.f51073c, string3, null, z10, new C15026e(1, this, CellularDataSettingsViewModel.class, "setDownloadAllowed", "setDownloadAllowed(Z)V", 0), 4)), null, 59));
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C15023b> getState() {
        return this.state;
    }
}
