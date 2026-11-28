package com.apple.android.music.settings2.model;

import F9.j;
import J3.C1340h;
import Nj.C1699g;
import Nj.G;
import Nj.Y;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p020ai.r;
import p042bi.o;
import p150gi.i;
import p202ja.C5143u0;
import p202ja.E0;
import p202ja.J;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\nJ\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001f\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "enabled", "", "setCellularDataEnabled", "(Z)V", "allowed", "setStreamingAllowed", "setDownloadAllowed", "Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;", "currentState", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Lcom/apple/android/music/settings2/model/CellularDataSettingsViewModel$b;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CellularDataSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private final j0<b> _state;
    private final E0 settingsManager;
    private final x0<b> state;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.CellularDataSettingsViewModel$1", f = "CellularDataSettingsViewModel.kt", l = {71}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public j0 f49697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f49698b;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.CellularDataSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.CellularDataSettingsViewModel$1$1", f = "CellularDataSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class C0588a extends i implements p<G, Continuation<? super b>, Object> {
            public C0588a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0588a(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super b> continuation) {
                return ((C0588a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                C5143u0.f60961a.getClass();
                E0 e0J = C5143u0.j();
                Boolean bool = Boolean.TRUE;
                boolean zBooleanValue = ((Boolean) e0J.d(C5143u0.f60973n, bool)).booleanValue();
                boolean zBooleanValue2 = ((Boolean) C5143u0.j().d(C5143u0.l, bool)).booleanValue();
                J.f60481a.getClass();
                return new b(zBooleanValue, zBooleanValue2, ((Boolean) J.g().d(J.f60484d, bool)).booleanValue());
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CellularDataSettingsViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            j0 j0Var;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49698b;
            if (i10 == 0) {
                r.b(obj);
                j0 j0Var2 = CellularDataSettingsViewModel.this._state;
                Xj.c cVar = Y.f13596a;
                Xj.b bVar = Xj.b.f26480b;
                C0588a c0588a = new C0588a(2, null);
                this.f49697a = j0Var2;
                this.f49698b = 1;
                Object objF = C1699g.f(bVar, c0588a, this);
                if (objF == aVar) {
                    return aVar;
                }
                obj = objF;
                j0Var = j0Var2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j0Var = this.f49697a;
                r.b(obj);
            }
            j0Var.setValue(obj);
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49700a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49701b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49702c;

        public b(boolean z10, boolean z11, boolean z12) {
            this.f49700a = z10;
            this.f49701b = z11;
            this.f49702c = z12;
        }

        public static b a(b bVar, boolean z10, boolean z11, int i10) {
            if ((i10 & 2) != 0) {
                z10 = bVar.f49701b;
            }
            if ((i10 & 4) != 0) {
                z11 = bVar.f49702c;
            }
            return new b(bVar.f49700a, z10, z11);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f49700a == bVar.f49700a && this.f49701b == bVar.f49701b && this.f49702c == bVar.f49702c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f49702c) + j.b(Boolean.hashCode(this.f49700a) * 31, 31, this.f49701b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CellularDataUiState(isCellularDataEnabled=");
            sb2.append(this.f49700a);
            sb2.append(", isStreamingAllowed=");
            sb2.append(this.f49701b);
            sb2.append(", isDownloadAllowed=");
            return C1340h.b(sb2, this.f49702c, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends C5267k implements l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((CellularDataSettingsViewModel) this.receiver).setCellularDataEnabled(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends C5267k implements l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((CellularDataSettingsViewModel) this.receiver).setStreamingAllowed(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends C5267k implements l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((CellularDataSettingsViewModel) this.receiver).setDownloadAllowed(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellularDataSettingsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(null);
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        C1699g.c(c0.a(this), null, null, new a(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setCellularDataEnabled(boolean enabled) {
        b value;
        C5143u0 c5143u0 = C5143u0.f60961a;
        c5143u0.getClass();
        C5143u0.j().h(C5143u0.f60973n, Boolean.valueOf(enabled));
        C5143u0.f60982x = Boolean.valueOf(enabled);
        c5143u0.getClass();
        C5143u0.j().h(C5143u0.l, Boolean.valueOf(enabled));
        J.f60481a.getClass();
        J.g().h(J.f60484d, Boolean.valueOf(enabled));
        MediaPlaybackPreferences.getInstance().setCellularDataEnabled(enabled);
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, value != null ? new b(enabled, enabled, enabled) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setDownloadAllowed(boolean allowed) {
        b value;
        b bVar;
        J.f60481a.getClass();
        J.g().h(J.f60484d, Boolean.valueOf(allowed));
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
            bVar = value;
        } while (!j0Var.compareAndSet(value, bVar != null ? b.a(bVar, false, allowed, 3) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setStreamingAllowed(boolean allowed) {
        b value;
        b bVar;
        C5143u0.f60982x = Boolean.valueOf(allowed);
        C5143u0.f60961a.getClass();
        C5143u0.j().h(C5143u0.l, Boolean.valueOf(allowed));
        MediaPlaybackPreferences.getInstance().setCellularDataEnabled(allowed);
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
            bVar = value;
        } while (!j0Var.compareAndSet(value, bVar != null ? b.a(bVar, allowed, false, 5) : null));
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(b currentState) {
        kotlin.jvm.internal.l.g(currentState, "currentState");
        Context applicationContext = getApplication().getApplicationContext();
        String string = applicationContext.getString(R.string.playback_use_cellular);
        kotlin.jvm.internal.l.f(string, "getString(...)");
        c cVar = new c(1, this, CellularDataSettingsViewModel.class, "setCellularDataEnabled", "setCellularDataEnabled(Z)V", 0);
        boolean z10 = currentState.f49700a;
        com.apple.android.music.settings2.model.b.AbstractC0601b.e eVar = new com.apple.android.music.settings2.model.b.AbstractC0601b.e(z10, string, null, false, cVar, 12);
        String string2 = applicationContext.getString(R.string.setting_cellular_streaming);
        kotlin.jvm.internal.l.f(string2, "getString(...)");
        com.apple.android.music.settings2.model.b.AbstractC0601b.e eVar2 = new com.apple.android.music.settings2.model.b.AbstractC0601b.e(currentState.f49701b, string2, null, z10, new d(1, this, CellularDataSettingsViewModel.class, "setStreamingAllowed", "setStreamingAllowed(Z)V", 0), 4);
        String string3 = applicationContext.getString(R.string.downloads);
        kotlin.jvm.internal.l.f(string3, "getString(...)");
        return Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, o.t(eVar, eVar2, new com.apple.android.music.settings2.model.b.AbstractC0601b.e(currentState.f49702c, string3, null, z10, new e(1, this, CellularDataSettingsViewModel.class, "setDownloadAllowed", "setDownloadAllowed(Z)V", 0), 4)), null, 59));
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<b> getState() {
        return this.state;
    }
}
