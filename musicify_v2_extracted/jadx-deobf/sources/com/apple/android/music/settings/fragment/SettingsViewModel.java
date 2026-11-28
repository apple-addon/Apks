package com.apple.android.music.settings.fragment;

import ai.C8541r;
import ai.InterfaceC8527d;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import com.apple.android.music.library3.C12947Q0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p034Bc.C0349b;
import p067D1.C0767v;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p484X6.C7680e;
import p803oi.InterfaceC21237p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC8527d
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/settings/fragment/SettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "signIn", "()V", "", "isStarted", "notifyLifecycleStarted", "(Z)V", "LQj/j0;", "isLifecycleStarted", "LQj/j0;", "isLoggedIn", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "SettingsViewModel";
    private final InterfaceC4871j0<Boolean> isLifecycleStarted;
    private final InterfaceC4871j0<Boolean> isLoggedIn;

    /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.SettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings.fragment.SettingsViewModel$signIn$1", m24904f = "SettingsViewModel.kt", m24905l = {27, 29}, m24906m = "invokeSuspend")
    public static final class C14793b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public boolean f50532a;

        /* JADX INFO: renamed from: b */
        public int f50533b;

        /* JADX INFO: renamed from: com.apple.android.music.settings.fragment.SettingsViewModel$b$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings.fragment.SettingsViewModel$signIn$1$1", m24904f = "SettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a */
            public /* synthetic */ boolean f50535a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f50535a = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return Boolean.valueOf(this.f50535a);
            }
        }

        public C14793b(Continuation<? super C14793b> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new C14793b(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14793b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50533b;
            SettingsViewModel settingsViewModel = SettingsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                String unused = SettingsViewModel.TAG;
                C7680e c7680e = C7680e.f26212a;
                this.f50533b = 1;
                obj = C7680e.m10212c(c7680e, null, this, 3);
                if (obj != enumC18475a) {
                }
                return enumC18475a;
            }
            if (i10 == 1) {
                C8541r.m11034b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.f50532a;
                C8541r.m11034b(obj);
            }
            settingsViewModel.isLoggedIn.setValue(Boolean.valueOf(z10));
            return Unit.f64582a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            InterfaceC4871j0 interfaceC4871j0 = settingsViewModel.isLifecycleStarted;
            a aVar = new a(2, null);
            this.f50532a = zBooleanValue;
            this.f50533b = 2;
            if (C12947Q0.m16695y(interfaceC4871j0, aVar, this) != enumC18475a) {
                z10 = zBooleanValue;
                settingsViewModel.isLoggedIn.setValue(Boolean.valueOf(z10));
                return Unit.f64582a;
            }
            return enumC18475a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.isLifecycleStarted = C4903z0.m7132a(Boolean.TRUE);
        this.isLoggedIn = C4903z0.m7132a(Boolean.valueOf(C0767v.m1394e().m26791a().isLoggedIn()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit signIn$lambda$0(Throwable th2) {
        boolean z10 = th2 instanceof CancellationException;
        return Unit.f64582a;
    }

    public final void notifyLifecycleStarted(boolean isStarted) {
        this.isLifecycleStarted.setValue(Boolean.valueOf(isStarted));
    }

    public final void signIn() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14793b(null), 3).mo6129G(new C0349b(4));
    }
}
