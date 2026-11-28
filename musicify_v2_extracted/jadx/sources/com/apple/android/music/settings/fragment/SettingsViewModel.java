package com.apple.android.music.settings.fragment;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Qj.j0;
import Qj.z0;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.library3.Q0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC2824d
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00112\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000f¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/settings/fragment/SettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "signIn", "()V", "", "isStarted", "notifyLifecycleStarted", "(Z)V", "LQj/j0;", "isLifecycleStarted", "LQj/j0;", "isLoggedIn", "Companion", CarrierLinkQueryParameters.ADAM_ID, "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "SettingsViewModel";
    private final j0<Boolean> isLifecycleStarted;
    private final j0<Boolean> isLoggedIn;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings.fragment.SettingsViewModel$signIn$1", f = "SettingsViewModel.kt", l = {27, 29}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f49165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f49166b;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings.fragment.SettingsViewModel$signIn$1$1", f = "SettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p308oi.p<Boolean, Continuation<? super Boolean>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public /* synthetic */ boolean f49168a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(2, continuation);
                aVar.f49168a = ((Boolean) obj).booleanValue();
                return aVar;
            }

            @Override // p308oi.p
            public final Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                Boolean bool2 = bool;
                bool2.booleanValue();
                return ((a) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                p020ai.r.b(obj);
                return Boolean.valueOf(this.f49168a);
            }
        }

        public b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SettingsViewModel.this.new b(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49166b;
            SettingsViewModel settingsViewModel = SettingsViewModel.this;
            if (i10 == 0) {
                p020ai.r.b(obj);
                String unused = SettingsViewModel.TAG;
                X6.e eVar = X6.e.f25863a;
                this.f49166b = 1;
                obj = X6.e.c(eVar, null, this, 3);
                if (obj != aVar) {
                }
                return aVar;
            }
            if (i10 == 1) {
                p020ai.r.b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = this.f49165a;
                p020ai.r.b(obj);
            }
            settingsViewModel.isLoggedIn.setValue(Boolean.valueOf(z10));
            return Unit.f62964a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            j0 j0Var = settingsViewModel.isLifecycleStarted;
            a aVar2 = new a(2, null);
            this.f49165a = zBooleanValue;
            this.f49166b = 2;
            if (Q0.y(j0Var, aVar2, this) != aVar) {
                z10 = zBooleanValue;
                settingsViewModel.isLoggedIn.setValue(Boolean.valueOf(z10));
                return Unit.f62964a;
            }
            return aVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.isLifecycleStarted = z0.a(Boolean.TRUE);
        this.isLoggedIn = z0.a(Boolean.valueOf(v.e().a().isLoggedIn()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit signIn$lambda$0(Throwable th2) {
        boolean z10 = th2 instanceof CancellationException;
        return Unit.f62964a;
    }

    public final void notifyLifecycleStarted(boolean isStarted) {
        this.isLifecycleStarted.setValue(Boolean.valueOf(isStarted));
    }

    public final void signIn() {
        C1699g.c(c0.a(this), null, null, new b(null), 3).G(new Bc.b(4));
    }
}
