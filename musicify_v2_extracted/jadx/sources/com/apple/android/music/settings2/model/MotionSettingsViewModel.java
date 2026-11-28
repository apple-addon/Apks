package com.apple.android.music.settings2.model;

import Nj.C1699g;
import Nj.G;
import O2.e;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.N;
import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p042bi.o;
import p150gi.i;
import p202ja.C5143u0;
import p202ja.E0;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/settings2/model/MotionSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "()Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MotionSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final j0<e> _preferencesStateFlow;
    private final x0<e> preferencesStateFlow;
    private final E0 settingsManager;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.MotionSettingsViewModel$1", f = "MotionSettingsViewModel.kt", l = {25}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49785a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.MotionSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0591a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ MotionSettingsViewModel f49787a;

            public C0591a(MotionSettingsViewModel motionSettingsViewModel) {
                this.f49787a = motionSettingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f49787a._preferencesStateFlow.emit((e) obj, continuation);
                return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MotionSettingsViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49785a;
            if (i10 == 0) {
                r.b(obj);
                MotionSettingsViewModel motionSettingsViewModel = MotionSettingsViewModel.this;
                InterfaceC1832g<e> data = motionSettingsViewModel.getSettingsManager().f60418a.getData();
                C0591a c0591a = new C0591a(motionSettingsViewModel);
                this.f49785a = 1;
                if (data.collect(c0591a, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotionSettingsViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(null);
        this._preferencesStateFlow = y0VarA;
        this.preferencesStateFlow = Q0.f(y0VarA);
        C1699g.c(c0.a(this), null, null, new a(null), 3);
    }

    public final List<b> getPreferenceItems() {
        String string = getApplication().getApplicationContext().getString(R.string.disable_motion_setting);
        l.f(string, "getString(...)");
        String string2 = getApplication().getApplicationContext().getString(R.string.disable_motion_setting_message);
        C5143u0.f60961a.getClass();
        b.AbstractC0601b.i iVar = new b.AbstractC0601b.i(new N(C5143u0.f60966f, Boolean.TRUE), string, string2, null, 24);
        String string3 = getApplication().getApplicationContext().getString(R.string.reduce_player_motion_setting);
        l.f(string3, "getString(...)");
        return Bd.c.l(new b.a(null, o.t(iVar, new b.AbstractC0601b.i(new N(C5143u0.f60967g, Boolean.FALSE), string3, getApplication().getApplicationContext().getString(R.string.reduce_player_motion_setting_message), null, 24)), null, 59));
    }

    public final x0<e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }
}
