package com.apple.android.music.settings2.model;

import F9.j;
import H.C1151a;
import J3.C1340h;
import Mh.m;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import O4.D;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import S.M0;
import Sa.J;
import Sa.K;
import Sa.L;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.InvoiceSettingsResponse;
import com.apple.android.music.playback.BR;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.B0;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5267k;
import p020ai.r;
import p042bi.o;
import p042bi.x;
import p200j8.w;
import p202ja.C5141t0;
import p202ja.E0;
import p202ja.T0;
import p224kb.s;
import p224kb.t;
import p308oi.l;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 >2\u00020\u0001:\u0003?@AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0012J3\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00102\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010+R\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002010,8\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00100R\u0016\u00105\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006B"}, d2 = {"Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadOnStart", "()V", "Lkotlin/Function0;", "onOpenDeviceNotificationSettings", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;)Ljava/util/List;", "refreshDeviceNotificationsState", "", "areDeviceNotificationsEnabled", "()Z", "loadPushSettings", "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;", "readCachedPushSettings", "()Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;", "loadRenewalReceiptsSetting", "isSocialAvailable", "isInvoiceSettingsEnabled", "Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;", "type", "enabled", "Lkotlin/Function1;", "applyToState", "setPushSetting", "(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;)V", "setRenewalReceiptsEnabled", "(Z)V", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;", "_state", "state", "getState", "isInvoiceSeenByUser", "Z", "hasLoadedServerState", "", "LNj/r0;", "pushSettingJobs", "Ljava/util/Map;", "renewalReceiptsJob", "LNj/r0;", "Companion", "d", "b", "c", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotificationsSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "NotificationsSettingsViewModel";
    private final j0<O2.e> _preferencesStateFlow;
    private final j0<d> _state;
    private volatile boolean hasLoadedServerState;
    private volatile boolean isInvoiceSeenByUser;
    private final x0<O2.e> preferencesStateFlow;
    private final Map<AccountNotificationsStateResponse.PushNotificationType, InterfaceC1721r0> pushSettingJobs;
    private InterfaceC1721r0 renewalReceiptsJob;
    private final E0 settingsManager;
    private final x0<d> state;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$1", f = "NotificationsSettingsViewModel.kt", l = {BR.duration}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49788a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0592a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ NotificationsSettingsViewModel f49790a;

            public C0592a(NotificationsSettingsViewModel notificationsSettingsViewModel) {
                this.f49790a = notificationsSettingsViewModel;
            }

            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f49790a._preferencesStateFlow.emit((O2.e) obj, continuation);
                return objEmit == p129fi.a.COROUTINE_SUSPENDED ? objEmit : Unit.f62964a;
            }
        }

        public a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationsSettingsViewModel.this.new a(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49788a;
            if (i10 == 0) {
                r.b(obj);
                NotificationsSettingsViewModel notificationsSettingsViewModel = NotificationsSettingsViewModel.this;
                InterfaceC1832g<O2.e> data = notificationsSettingsViewModel.getSettingsManager().f60418a.getData();
                C0592a c0592a = new C0592a(notificationsSettingsViewModel);
                this.f49788a = 1;
                if (data.collect(c0592a, this) == aVar) {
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49793c;

        public b(boolean z10, boolean z11, boolean z12) {
            this.f49791a = z10;
            this.f49792b = z11;
            this.f49793c = z12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f49791a == bVar.f49791a && this.f49792b == bVar.f49792b && this.f49793c == bVar.f49793c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f49793c) + j.b(Boolean.hashCode(this.f49791a) * 31, 31, this.f49792b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CachedPushSettings(newMusic=");
            sb2.append(this.f49791a);
            sb2.append(", concerts=");
            sb2.append(this.f49792b);
            sb2.append(", friends=");
            return C1340h.b(sb2, this.f49793c, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f49794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f49796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f49798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f49799f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f49800g;

        public d() {
            this(false, 127);
        }

        public static d a(d dVar, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10) {
            boolean z15 = (i10 & 1) != 0 ? dVar.f49794a : true;
            if ((i10 & 2) != 0) {
                z10 = dVar.f49795b;
            }
            boolean z16 = z10;
            if ((i10 & 4) != 0) {
                z11 = dVar.f49796c;
            }
            boolean z17 = z11;
            if ((i10 & 8) != 0) {
                z12 = dVar.f49797d;
            }
            boolean z18 = z12;
            if ((i10 & 16) != 0) {
                z13 = dVar.f49798e;
            }
            boolean z19 = z13;
            if ((i10 & 32) != 0) {
                z14 = dVar.f49799f;
            }
            boolean z20 = z14;
            boolean z21 = (i10 & 64) != 0 ? dVar.f49800g : true;
            dVar.getClass();
            return new d(z15, z16, z17, z18, z19, z20, z21);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f49794a == dVar.f49794a && this.f49795b == dVar.f49795b && this.f49796c == dVar.f49796c && this.f49797d == dVar.f49797d && this.f49798e == dVar.f49798e && this.f49799f == dVar.f49799f && this.f49800g == dVar.f49800g;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f49800g) + j.b(j.b(j.b(j.b(j.b(Boolean.hashCode(this.f49794a) * 31, 31, this.f49795b), 31, this.f49796c), 31, this.f49797d), 31, this.f49798e), 31, this.f49799f);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("NotificationsState(isServerStateLoaded=");
            sb2.append(this.f49794a);
            sb2.append(", areDeviceNotificationsEnabled=");
            sb2.append(this.f49795b);
            sb2.append(", isNewMusicEnabled=");
            sb2.append(this.f49796c);
            sb2.append(", isConcertsEnabled=");
            sb2.append(this.f49797d);
            sb2.append(", isFriendsActivityEnabled=");
            sb2.append(this.f49798e);
            sb2.append(", areRenewalReceiptsEnabled=");
            sb2.append(this.f49799f);
            sb2.append(", areRenewalReceiptsLoaded=");
            return C1340h.b(sb2, this.f49800g, ")");
        }

        public /* synthetic */ d(boolean z10, int i10) {
            this(false, (i10 & 2) != 0 ? true : z10, true, true, true, false, false);
        }

        public d(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
            this.f49794a = z10;
            this.f49795b = z11;
            this.f49796c = z12;
            this.f49797d = z13;
            this.f49798e = z14;
            this.f49799f = z15;
            this.f49800g = z16;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e extends C5267k implements l<Boolean, Unit> {
        @Override // p308oi.l
        public final Unit invoke(Boolean bool) {
            ((NotificationsSettingsViewModel) this.receiver).setRenewalReceiptsEnabled(bool.booleanValue());
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadPushSettings$1", f = "NotificationsSettingsViewModel.kt", l = {BR.hideSeparatorItemAtPosition, BR.iconDrawable}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49801a;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadPushSettings$1$cached$1", f = "NotificationsSettingsViewModel.kt", l = {}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<G, Continuation<? super b>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ NotificationsSettingsViewModel f49803a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(NotificationsSettingsViewModel notificationsSettingsViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f49803a = notificationsSettingsViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f49803a, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super b> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                r.b(obj);
                return this.f49803a.readCachedPushSettings();
            }
        }

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationsSettingsViewModel.this.new f(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
        
            if (r14 == r0) goto L19;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
            /*
                Method dump skipped, instruction units count: 216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.NotificationsSettingsViewModel.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadRenewalReceiptsSetting$1", f = "NotificationsSettingsViewModel.kt", l = {BR.isItemSelected}, m = "invokeSuspend")
    public static final class g extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49804a;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationsSettingsViewModel.this.new g(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49804a;
            NotificationsSettingsViewModel notificationsSettingsViewModel = NotificationsSettingsViewModel.this;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    Gson gson = t.f62773a;
                    m mVarI = new Mh.a(new p224kb.r()).i(p502yh.a.a());
                    this.f49804a = 1;
                    obj = B3.h.g(mVarI, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                kotlin.jvm.internal.l.f(obj, "await(...)");
                InvoiceSettingsResponse invoiceSettingsResponse = (InvoiceSettingsResponse) obj;
                notificationsSettingsViewModel.isInvoiceSeenByUser = invoiceSettingsResponse.getInvoiceDialogSeenByUser();
                j0 j0Var = notificationsSettingsViewModel._state;
                do {
                    value2 = j0Var.getValue();
                } while (!j0Var.compareAndSet(value2, d.a((d) value2, false, false, false, false, invoiceSettingsResponse.getCurrentInvoiceSetting(), 31)));
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = NotificationsSettingsViewModel.TAG;
                j0 j0Var2 = notificationsSettingsViewModel._state;
                do {
                    value = j0Var2.getValue();
                } while (!j0Var2.compareAndSet(value, d.a((d) value, false, false, false, false, false, 63)));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$setPushSetting$1", f = "NotificationsSettingsViewModel.kt", l = {BR.seekBarChangeListener}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49806a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ AccountNotificationsStateResponse.PushNotificationType f49807b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f49808c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ l<Boolean, Unit> f49809d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(AccountNotificationsStateResponse.PushNotificationType pushNotificationType, boolean z10, l<? super Boolean, Unit> lVar, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f49807b = pushNotificationType;
            this.f49808c = z10;
            this.f49809d = lVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f49807b, this.f49808c, this.f49809d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49806a;
            l<Boolean, Unit> lVar = this.f49809d;
            boolean z10 = this.f49808c;
            AccountNotificationsStateResponse.PushNotificationType pushNotificationType = this.f49807b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    p522zh.m<BaseResponse> notificationSettingsToServer = PushNotificationsHandler.setNotificationSettingsToServer(pushNotificationType.getValue(), z10);
                    kotlin.jvm.internal.l.f(notificationSettingsToServer, "setNotificationSettingsToServer(...)");
                    this.f49806a = 1;
                    obj = B3.h.g(notificationSettingsToServer, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                kotlin.jvm.internal.l.f(obj, "await(...)");
                if (((BaseResponse) obj).isSuccess()) {
                    String unused = NotificationsSettingsViewModel.TAG;
                    pushNotificationType.getValue();
                    PushNotificationsHandler.setNotificationChannel(pushNotificationType.getValue(), z10);
                } else {
                    String unused2 = NotificationsSettingsViewModel.TAG;
                    pushNotificationType.getValue();
                    lVar.invoke(Boolean.valueOf(!z10));
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused3) {
                String unused4 = NotificationsSettingsViewModel.TAG;
                pushNotificationType.getValue();
                lVar.invoke(Boolean.valueOf(!z10));
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$setRenewalReceiptsEnabled$2", f = "NotificationsSettingsViewModel.kt", l = {401}, m = "invokeSuspend")
    public static final class i extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49810a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f49811b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ NotificationsSettingsViewModel f49812c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(boolean z10, NotificationsSettingsViewModel notificationsSettingsViewModel, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f49811b = z10;
            this.f49812c = notificationsSettingsViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f49811b, this.f49812c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((i) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49810a;
            NotificationsSettingsViewModel notificationsSettingsViewModel = this.f49812c;
            boolean z10 = this.f49811b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    boolean z11 = notificationsSettingsViewModel.isInvoiceSeenByUser;
                    gk.r rVar = B0.f51059a;
                    InvoiceSettingsResponse invoiceSettingsResponse = new InvoiceSettingsResponse(z10, z11);
                    gk.r rVar2 = B0.f51059a;
                    rVar2.getClass();
                    String strD = rVar2.d(InvoiceSettingsResponse.INSTANCE.serializer(), invoiceSettingsResponse);
                    Gson gson = t.f62773a;
                    m mVarI = new Mh.a(new s(strD)).i(p502yh.a.a());
                    this.f49810a = 1;
                    obj = B3.h.g(mVarI, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                kotlin.jvm.internal.l.f(obj, "await(...)");
                InvoiceSettingsResponse invoiceSettingsResponse2 = (InvoiceSettingsResponse) obj;
                if (invoiceSettingsResponse2.isSuccess()) {
                    notificationsSettingsViewModel.isInvoiceSeenByUser = invoiceSettingsResponse2.getInvoiceDialogSeenByUser();
                } else {
                    String unused = NotificationsSettingsViewModel.TAG;
                    j0 j0Var = notificationsSettingsViewModel._state;
                    do {
                        value2 = j0Var.getValue();
                    } while (!j0Var.compareAndSet(value2, d.a((d) value2, false, false, false, false, !z10, 95)));
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused2) {
                String unused3 = NotificationsSettingsViewModel.TAG;
                j0 j0Var2 = notificationsSettingsViewModel._state;
                do {
                    value = j0Var2.getValue();
                } while (!j0Var2.compareAndSet(value, d.a((d) value, false, false, false, false, !z10, 95)));
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsSettingsViewModel(Application application) {
        super(application);
        kotlin.jvm.internal.l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(null);
        this._preferencesStateFlow = y0VarA;
        this.preferencesStateFlow = Q0.f(y0VarA);
        y0 y0VarA2 = z0.a(new d(areDeviceNotificationsEnabled(), 125));
        this._state = y0VarA2;
        this.state = Q0.f(y0VarA2);
        this.pushSettingJobs = new LinkedHashMap();
        C1699g.c(c0.a(this), null, null, new a(null), 3);
    }

    private final boolean areDeviceNotificationsEnabled() {
        NotificationManager notificationManager = (NotificationManager) getApplication().getApplicationContext().getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return true;
        }
        if (!notificationManager.areNotificationsEnabled()) {
            return false;
        }
        List<NotificationChannel> notificationChannels = notificationManager.getNotificationChannels();
        if (notificationChannels == null) {
            notificationChannels = x.f36258a;
        }
        List<NotificationChannel> list = notificationChannels;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (NotificationChannel notificationChannel : list) {
                if (notificationChannel != null && notificationChannel.getImportance() == 0) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ List getPreferenceItems$default(NotificationsSettingsViewModel notificationsSettingsViewModel, p308oi.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = new K(0);
        }
        return notificationsSettingsViewModel.getPreferenceItems(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$11(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        notificationsSettingsViewModel.setPushSetting(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS, z10, new J(notificationsSettingsViewModel, 0));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$11$lambda$10(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        j0<d> j0Var = notificationsSettingsViewModel._state;
        while (true) {
            d value = j0Var.getValue();
            boolean z11 = z10;
            if (j0Var.compareAndSet(value, d.a(value, false, false, false, z11, false, 111))) {
                return Unit.f62964a;
            }
            z10 = z11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$5(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        notificationsSettingsViewModel.setPushSetting(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS, z10, new D(notificationsSettingsViewModel, 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$5$lambda$4(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        j0<d> j0Var = notificationsSettingsViewModel._state;
        while (true) {
            d value = j0Var.getValue();
            boolean z11 = z10;
            if (j0Var.compareAndSet(value, d.a(value, false, z11, false, false, false, BR.elapsedTimeFormatted))) {
                return Unit.f62964a;
            }
            z10 = z11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$8(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        notificationsSettingsViewModel.setPushSetting(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS, z10, new F7.r(notificationsSettingsViewModel, 1));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$8$lambda$7(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        j0<d> j0Var = notificationsSettingsViewModel._state;
        while (true) {
            d value = j0Var.getValue();
            boolean z11 = z10;
            if (j0Var.compareAndSet(value, d.a(value, false, false, z11, false, false, BR.duration))) {
                return Unit.f62964a;
            }
            z10 = z11;
        }
    }

    private final boolean isInvoiceSettingsEnabled() {
        BagConfig bagConfigB = C1151a.b();
        return bagConfigB == null || bagConfigB.isInvoiceSettingsEnabled();
    }

    private final boolean isSocialAvailable() {
        if (T0.b() || !T0.d()) {
            return false;
        }
        getApplication().getApplicationContext();
        return Xa.c.e();
    }

    private final void loadPushSettings() {
        C1699g.c(c0.a(this), null, null, new f(null), 3);
    }

    private final void loadRenewalReceiptsSetting() {
        C1699g.c(c0.a(this), null, null, new g(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b readCachedPushSettings() {
        boolean zBooleanValue = ((Boolean) C5141t0.a().d(C5141t0.f60948j, Boolean.valueOf(C5141t0.f60949k))).booleanValue();
        E0 e10 = this.settingsManager;
        String value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS.getValue();
        kotlin.jvm.internal.l.f(value, "getValue(...)");
        return new b(zBooleanValue, ((Boolean) e10.d(O2.h.a(value), Boolean.TRUE)).booleanValue(), ((Boolean) C5141t0.a().d(C5141t0.l, Boolean.valueOf(C5141t0.f60950m))).booleanValue());
    }

    private final void refreshDeviceNotificationsState() {
        d value;
        j0<d> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, d.a(value, areDeviceNotificationsEnabled(), false, false, false, false, 125)));
    }

    private final void setPushSetting(AccountNotificationsStateResponse.PushNotificationType type, boolean enabled, l<? super Boolean, Unit> applyToState) {
        applyToState.invoke(Boolean.valueOf(enabled));
        InterfaceC1721r0 interfaceC1721r0Remove = this.pushSettingJobs.remove(type);
        if (interfaceC1721r0Remove != null) {
            interfaceC1721r0Remove.a(null);
        }
        this.pushSettingJobs.put(type, C1699g.c(c0.a(this), null, null, new h(type, enabled, applyToState, null), 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRenewalReceiptsEnabled(boolean enabled) {
        boolean z10;
        j0<d> j0Var = this._state;
        while (true) {
            d value = j0Var.getValue();
            z10 = enabled;
            if (j0Var.compareAndSet(value, d.a(value, false, false, false, false, z10, 95))) {
                break;
            } else {
                enabled = z10;
            }
        }
        InterfaceC1721r0 interfaceC1721r0 = this.renewalReceiptsJob;
        if (interfaceC1721r0 != null) {
            interfaceC1721r0.a(null);
        }
        this.renewalReceiptsJob = C1699g.c(c0.a(this), null, null, new i(z10, this, null), 3);
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(p308oi.a<Unit> onOpenDeviceNotificationSettings) {
        int i10 = 0;
        int i11 = 1;
        kotlin.jvm.internal.l.g(onOpenDeviceNotificationSettings, "onOpenDeviceNotificationSettings");
        Context applicationContext = getApplication().getApplicationContext();
        d value = this._state.getValue();
        if (!value.f49795b) {
            String string = applicationContext.getString(R.string.allow_notifications_text);
            String string2 = applicationContext.getString(R.string.allow_notifications_button);
            kotlin.jvm.internal.l.f(string2, "getString(...)");
            return Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, Bd.c.l(new com.apple.android.music.settings2.model.b.AbstractC0601b.C0602b(string2, null, false, null, null, onOpenDeviceNotificationSettings, BR.isShowOffYourPlaylistMode)), string, 51));
        }
        String string3 = applicationContext.getString(R.string.account_notifications_new_music);
        kotlin.jvm.internal.l.f(string3, "getString(...)");
        ArrayList arrayListV = o.v(new com.apple.android.music.settings2.model.b.AbstractC0601b.e(value.f49796c, string3, applicationContext.getString(R.string.account_notifications_new_music_description), value.f49794a, new L(this, i10)));
        if (w.c()) {
            String string4 = applicationContext.getString(R.string.concert_settings_title);
            kotlin.jvm.internal.l.f(string4, "getString(...)");
            arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.e(value.f49797d, string4, applicationContext.getString(R.string.concert_settings_description), value.f49794a, new Aa.a(this, i11)));
        }
        String string5 = applicationContext.getString(R.string.account_notifications_friends_activity);
        kotlin.jvm.internal.l.f(string5, "getString(...)");
        arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.e(value.f49798e, string5, applicationContext.getString(R.string.account_notifications_friends_activity_description), value.f49794a && isSocialAvailable(), new M0(this, i11)));
        if (isInvoiceSettingsEnabled()) {
            String string6 = applicationContext.getString(R.string.invoice_settings_title);
            kotlin.jvm.internal.l.f(string6, "getString(...)");
            arrayListV.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.e(value.f49799f, string6, applicationContext.getString(R.string.invoice_settings_description), value.f49800g, new e(1, this, NotificationsSettingsViewModel.class, "setRenewalReceiptsEnabled", "setRenewalReceiptsEnabled(Z)V", 0)));
        }
        return Bd.c.l(new com.apple.android.music.settings2.model.b.a(null, arrayListV, null, 59));
    }

    public final x0<O2.e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<d> getState() {
        return this.state;
    }

    public final void loadOnStart() {
        refreshDeviceNotificationsState();
        if (this._state.getValue().f49795b && !this.hasLoadedServerState && A.b.g()) {
            this.hasLoadedServerState = true;
            loadPushSettings();
            loadRenewalReceiptsSetting();
        }
    }
}
