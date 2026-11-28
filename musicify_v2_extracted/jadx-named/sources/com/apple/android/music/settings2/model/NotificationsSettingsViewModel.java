package com.apple.android.music.settings2.model;

import ai.C8541r;
import android.app.Application;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10076o;
import bi.C10085x;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.model.AccountNotificationsStateResponse;
import com.apple.android.music.model.BaseResponse;
import com.apple.android.music.model.InvoiceSettingsResponse;
import com.apple.android.music.model.PushNotificationSetting;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.pushnotifications.PushNotificationsHandler;
import com.apple.android.music.storeapi.model.BagConfig;
import com.apple.android.music.utils.C15483B0;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p010Aa.C0095a;
import p025B3.C0236h;
import p035Bd.C0354c;
import p1000zh.AbstractC25927m;
import p116F7.C1335r;
import p118F9.C1364j;
import p150H.C1787a;
import p195J3.C2501h;
import p270Mh.C3747a;
import p270Mh.C3759m;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4124r0;
import p296O2.AbstractC4310e;
import p296O2.C4313h;
import p298O4.C4347D;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p377S.C5546M0;
import p388Sa.C5773J;
import p388Sa.C5774K;
import p388Sa.C5775L;
import p487Xa.C7754c;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p660gk.C18823r;
import p710j8.C19360w;
import p712ja.C19374E0;
import p712ja.C19403T0;
import p712ja.C19463t0;
import p734kb.C19904r;
import p734kb.C19905s;
import p734kb.C19906t;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p979yh.C25431a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 >2\u00020\u0001:\u0003?@AB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\bJ\u000f\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u000f\u0010\u0018\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0012J\u000f\u0010\u0019\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0012J3\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u00102\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b!\u0010\"R\u0017\u0010$\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001f\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0,8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002010(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010+R\u001d\u00103\u001a\b\u0012\u0004\u0012\u0002010,8\u0006¢\u0006\f\n\u0004\b3\u0010.\u001a\u0004\b4\u00100R\u0016\u00105\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00107\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00106R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=¨\u0006B"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadOnStart", "()V", "Lkotlin/Function0;", "onOpenDeviceNotificationSettings", "", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Loi/a;)Ljava/util/List;", "refreshDeviceNotificationsState", "", "areDeviceNotificationsEnabled", "()Z", "loadPushSettings", "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;", "readCachedPushSettings", "()Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$b;", "loadRenewalReceiptsSetting", "isSocialAvailable", "isInvoiceSettingsEnabled", "Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;", "type", "enabled", "Lkotlin/Function1;", "applyToState", "setPushSetting", "(Lcom/apple/android/music/model/AccountNotificationsStateResponse$PushNotificationType;ZLoi/l;)V", "setRenewalReceiptsEnabled", "(Z)V", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "LO2/e;", "_preferencesStateFlow", "LQj/j0;", "LQj/x0;", "preferencesStateFlow", "LQj/x0;", "getPreferencesStateFlow", "()LQj/x0;", "Lcom/apple/android/music/settings2/model/NotificationsSettingsViewModel$d;", "_state", "state", "getState", "isInvoiceSeenByUser", "Z", "hasLoadedServerState", "", "LNj/r0;", "pushSettingJobs", "Ljava/util/Map;", "renewalReceiptsJob", "LNj/r0;", "Companion", "d", "b", "c", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class NotificationsSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final String TAG = "NotificationsSettingsViewModel";
    private final InterfaceC4871j0<AbstractC4310e> _preferencesStateFlow;
    private final InterfaceC4871j0<C15051d> _state;
    private volatile boolean hasLoadedServerState;
    private volatile boolean isInvoiceSeenByUser;
    private final InterfaceC4899x0<AbstractC4310e> preferencesStateFlow;
    private final Map<AccountNotificationsStateResponse.PushNotificationType, InterfaceC4124r0> pushSettingJobs;
    private InterfaceC4124r0 renewalReceiptsJob;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C15051d> state;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$1", m24904f = "NotificationsSettingsViewModel.kt", m24905l = {C13449BR.duration}, m24906m = "invokeSuspend")
    public static final class C15048a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51159a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$a$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ NotificationsSettingsViewModel f51161a;

            public a(NotificationsSettingsViewModel notificationsSettingsViewModel) {
                this.f51161a = notificationsSettingsViewModel;
            }

            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                Object objEmit = this.f51161a._preferencesStateFlow.emit((AbstractC4310e) obj, continuation);
                return objEmit == EnumC18475a.COROUTINE_SUSPENDED ? objEmit : Unit.f64582a;
            }
        }

        public C15048a(Continuation<? super C15048a> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationsSettingsViewModel.this.new C15048a(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15048a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51159a;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                NotificationsSettingsViewModel notificationsSettingsViewModel = NotificationsSettingsViewModel.this;
                InterfaceC4864g<AbstractC4310e> data = notificationsSettingsViewModel.getSettingsManager().f61991a.getData();
                a aVar = new a(notificationsSettingsViewModel);
                this.f51159a = 1;
                if (data.collect(aVar, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15049b {

        /* JADX INFO: renamed from: a */
        public final boolean f51162a;

        /* JADX INFO: renamed from: b */
        public final boolean f51163b;

        /* JADX INFO: renamed from: c */
        public final boolean f51164c;

        public C15049b(boolean z10, boolean z11, boolean z12) {
            this.f51162a = z10;
            this.f51163b = z11;
            this.f51164c = z12;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15049b)) {
                return false;
            }
            C15049b c15049b = (C15049b) obj;
            return this.f51162a == c15049b.f51162a && this.f51163b == c15049b.f51163b && this.f51164c == c15049b.f51164c;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f51164c) + C1364j.m2296b(Boolean.hashCode(this.f51162a) * 31, 31, this.f51163b);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("CachedPushSettings(newMusic=");
            sb2.append(this.f51162a);
            sb2.append(", concerts=");
            sb2.append(this.f51163b);
            sb2.append(", friends=");
            return C2501h.m3991b(sb2, this.f51164c, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15051d {

        /* JADX INFO: renamed from: a */
        public final boolean f51165a;

        /* JADX INFO: renamed from: b */
        public final boolean f51166b;

        /* JADX INFO: renamed from: c */
        public final boolean f51167c;

        /* JADX INFO: renamed from: d */
        public final boolean f51168d;

        /* JADX INFO: renamed from: e */
        public final boolean f51169e;

        /* JADX INFO: renamed from: f */
        public final boolean f51170f;

        /* JADX INFO: renamed from: g */
        public final boolean f51171g;

        public C15051d() {
            this(false, 127);
        }

        /* JADX INFO: renamed from: a */
        public static C15051d m19080a(C15051d c15051d, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, int i10) {
            boolean z15 = (i10 & 1) != 0 ? c15051d.f51165a : true;
            if ((i10 & 2) != 0) {
                z10 = c15051d.f51166b;
            }
            boolean z16 = z10;
            if ((i10 & 4) != 0) {
                z11 = c15051d.f51167c;
            }
            boolean z17 = z11;
            if ((i10 & 8) != 0) {
                z12 = c15051d.f51168d;
            }
            boolean z18 = z12;
            if ((i10 & 16) != 0) {
                z13 = c15051d.f51169e;
            }
            boolean z19 = z13;
            if ((i10 & 32) != 0) {
                z14 = c15051d.f51170f;
            }
            boolean z20 = z14;
            boolean z21 = (i10 & 64) != 0 ? c15051d.f51171g : true;
            c15051d.getClass();
            return new C15051d(z15, z16, z17, z18, z19, z20, z21);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15051d)) {
                return false;
            }
            C15051d c15051d = (C15051d) obj;
            return this.f51165a == c15051d.f51165a && this.f51166b == c15051d.f51166b && this.f51167c == c15051d.f51167c && this.f51168d == c15051d.f51168d && this.f51169e == c15051d.f51169e && this.f51170f == c15051d.f51170f && this.f51171g == c15051d.f51171g;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.f51171g) + C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(Boolean.hashCode(this.f51165a) * 31, 31, this.f51166b), 31, this.f51167c), 31, this.f51168d), 31, this.f51169e), 31, this.f51170f);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("NotificationsState(isServerStateLoaded=");
            sb2.append(this.f51165a);
            sb2.append(", areDeviceNotificationsEnabled=");
            sb2.append(this.f51166b);
            sb2.append(", isNewMusicEnabled=");
            sb2.append(this.f51167c);
            sb2.append(", isConcertsEnabled=");
            sb2.append(this.f51168d);
            sb2.append(", isFriendsActivityEnabled=");
            sb2.append(this.f51169e);
            sb2.append(", areRenewalReceiptsEnabled=");
            sb2.append(this.f51170f);
            sb2.append(", areRenewalReceiptsLoaded=");
            return C2501h.m3991b(sb2, this.f51171g, ")");
        }

        public /* synthetic */ C15051d(boolean z10, int i10) {
            this(false, (i10 & 2) != 0 ? true : z10, true, true, true, false, false);
        }

        public C15051d(boolean z10, boolean z11, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16) {
            this.f51165a = z10;
            this.f51166b = z11;
            this.f51167c = z12;
            this.f51168d = z13;
            this.f51169e = z14;
            this.f51170f = z15;
            this.f51171g = z16;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class C15052e extends C19980k implements InterfaceC21233l<Boolean, Unit> {
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(Boolean bool) {
            ((NotificationsSettingsViewModel) this.receiver).setRenewalReceiptsEnabled(bool.booleanValue());
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadPushSettings$1", m24904f = "NotificationsSettingsViewModel.kt", m24905l = {C13449BR.hideSeparatorItemAtPosition, C13449BR.iconDrawable}, m24906m = "invokeSuspend")
    public static final class C15053f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51172a;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$f$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadPushSettings$1$cached$1", m24904f = "NotificationsSettingsViewModel.kt", m24905l = {}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super C15049b>, Object> {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ NotificationsSettingsViewModel f51174a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(NotificationsSettingsViewModel notificationsSettingsViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f51174a = notificationsSettingsViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f51174a, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super C15049b> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                C8541r.m11034b(obj);
                return this.f51174a.readCachedPushSettings();
            }
        }

        public C15053f(Continuation<? super C15053f> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationsSettingsViewModel.this.new C15053f(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15053f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
        
            if (r14 == r0) goto L19;
         */
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            C15051d c15051d;
            PushNotificationSetting settingByType;
            Boolean isEnabled;
            PushNotificationSetting settingByType2;
            Boolean isEnabled2;
            PushNotificationSetting settingByType3;
            Boolean isEnabled3;
            Object value2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51172a;
            NotificationsSettingsViewModel notificationsSettingsViewModel = NotificationsSettingsViewModel.this;
            AccountNotificationsStateResponse accountNotificationsStateResponse = null;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C7858c c7858c = C4087Y.f13770a;
                    ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                    a aVar = new a(notificationsSettingsViewModel, null);
                    this.f51172a = 1;
                    obj = C4101g.m6224f(executorC7857b, aVar, this);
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
                    C8541r.m11034b(obj);
                }
                accountNotificationsStateResponse = (AccountNotificationsStateResponse) obj;
                InterfaceC4871j0 interfaceC4871j0 = notificationsSettingsViewModel._state;
                do {
                    value = interfaceC4871j0.getValue();
                    c15051d = (C15051d) value;
                } while (!interfaceC4871j0.compareAndSet(value, C15051d.m19080a(c15051d, false, (accountNotificationsStateResponse == null || (settingByType3 = accountNotificationsStateResponse.getSettingByType(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS)) == null || (isEnabled3 = settingByType3.getIsEnabled()) == null) ? c15051d.f51167c : isEnabled3.booleanValue(), (accountNotificationsStateResponse == null || (settingByType2 = accountNotificationsStateResponse.getSettingByType(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS)) == null || (isEnabled2 = settingByType2.getIsEnabled()) == null) ? c15051d.f51168d : isEnabled2.booleanValue(), (accountNotificationsStateResponse == null || (settingByType = accountNotificationsStateResponse.getSettingByType(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS)) == null || (isEnabled = settingByType.getIsEnabled()) == null) ? c15051d.f51169e : isEnabled.booleanValue(), false, 98)));
                return Unit.f64582a;
                C15049b c15049b = (C15049b) obj;
                InterfaceC4871j0 interfaceC4871j1 = notificationsSettingsViewModel._state;
                do {
                    value2 = interfaceC4871j1.getValue();
                } while (!interfaceC4871j1.compareAndSet(value2, C15051d.m19080a((C15051d) value2, false, c15049b.f51162a, c15049b.f51163b, c15049b.f51164c, false, 99)));
                AbstractC25927m<AccountNotificationsStateResponse> notificationSettingsFromServer = PushNotificationsHandler.getNotificationSettingsFromServer();
                C19981l.m26524f(notificationSettingsFromServer, "getNotificationSettingsFromServer(...)");
                this.f51172a = 2;
                obj = C0236h.m486g(notificationSettingsFromServer, this);
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = NotificationsSettingsViewModel.TAG;
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$loadRenewalReceiptsSetting$1", m24904f = "NotificationsSettingsViewModel.kt", m24905l = {C13449BR.isItemSelected}, m24906m = "invokeSuspend")
    public static final class C15054g extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51175a;

        public C15054g(Continuation<? super C15054g> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationsSettingsViewModel.this.new C15054g(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15054g) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51175a;
            NotificationsSettingsViewModel notificationsSettingsViewModel = NotificationsSettingsViewModel.this;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    Gson gson = C19906t.f64388a;
                    C3759m c3759mM32294i = new C3747a(new C19904r()).m32294i(C25431a.m31570a());
                    this.f51175a = 1;
                    obj = C0236h.m486g(c3759mM32294i, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C19981l.m26524f(obj, "await(...)");
                InvoiceSettingsResponse invoiceSettingsResponse = (InvoiceSettingsResponse) obj;
                notificationsSettingsViewModel.isInvoiceSeenByUser = invoiceSettingsResponse.getInvoiceDialogSeenByUser();
                InterfaceC4871j0 interfaceC4871j0 = notificationsSettingsViewModel._state;
                do {
                    value2 = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value2, C15051d.m19080a((C15051d) value2, false, false, false, false, invoiceSettingsResponse.getCurrentInvoiceSetting(), 31)));
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused) {
                String unused2 = NotificationsSettingsViewModel.TAG;
                InterfaceC4871j0 interfaceC4871j1 = notificationsSettingsViewModel._state;
                do {
                    value = interfaceC4871j1.getValue();
                } while (!interfaceC4871j1.compareAndSet(value, C15051d.m19080a((C15051d) value, false, false, false, false, false, 63)));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$setPushSetting$1", m24904f = "NotificationsSettingsViewModel.kt", m24905l = {C13449BR.seekBarChangeListener}, m24906m = "invokeSuspend")
    public static final class C15055h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51177a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ AccountNotificationsStateResponse.PushNotificationType f51178b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f51179c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<Boolean, Unit> f51180d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C15055h(AccountNotificationsStateResponse.PushNotificationType pushNotificationType, boolean z10, InterfaceC21233l<? super Boolean, Unit> interfaceC21233l, Continuation<? super C15055h> continuation) {
            super(2, continuation);
            this.f51178b = pushNotificationType;
            this.f51179c = z10;
            this.f51180d = interfaceC21233l;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15055h(this.f51178b, this.f51179c, this.f51180d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15055h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51177a;
            InterfaceC21233l<Boolean, Unit> interfaceC21233l = this.f51180d;
            boolean z10 = this.f51179c;
            AccountNotificationsStateResponse.PushNotificationType pushNotificationType = this.f51178b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    AbstractC25927m<BaseResponse> notificationSettingsToServer = PushNotificationsHandler.setNotificationSettingsToServer(pushNotificationType.getValue(), z10);
                    C19981l.m26524f(notificationSettingsToServer, "setNotificationSettingsToServer(...)");
                    this.f51177a = 1;
                    obj = C0236h.m486g(notificationSettingsToServer, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C19981l.m26524f(obj, "await(...)");
                if (((BaseResponse) obj).isSuccess()) {
                    String unused = NotificationsSettingsViewModel.TAG;
                    pushNotificationType.getValue();
                    PushNotificationsHandler.setNotificationChannel(pushNotificationType.getValue(), z10);
                } else {
                    String unused2 = NotificationsSettingsViewModel.TAG;
                    pushNotificationType.getValue();
                    interfaceC21233l.invoke(Boolean.valueOf(!z10));
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused3) {
                String unused4 = NotificationsSettingsViewModel.TAG;
                pushNotificationType.getValue();
                interfaceC21233l.invoke(Boolean.valueOf(!z10));
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.NotificationsSettingsViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.NotificationsSettingsViewModel$setRenewalReceiptsEnabled$2", m24904f = "NotificationsSettingsViewModel.kt", m24905l = {401}, m24906m = "invokeSuspend")
    public static final class C15056i extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51181a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f51182b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ NotificationsSettingsViewModel f51183c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C15056i(boolean z10, NotificationsSettingsViewModel notificationsSettingsViewModel, Continuation<? super C15056i> continuation) {
            super(2, continuation);
            this.f51182b = z10;
            this.f51183c = notificationsSettingsViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C15056i(this.f51182b, this.f51183c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15056i) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51181a;
            NotificationsSettingsViewModel notificationsSettingsViewModel = this.f51183c;
            boolean z10 = this.f51182b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    boolean z11 = notificationsSettingsViewModel.isInvoiceSeenByUser;
                    C18823r c18823r = C15483B0.f52437a;
                    InvoiceSettingsResponse invoiceSettingsResponse = new InvoiceSettingsResponse(z10, z11);
                    C18823r c18823r2 = C15483B0.f52437a;
                    c18823r2.getClass();
                    String strM25053d = c18823r2.m25053d(InvoiceSettingsResponse.INSTANCE.serializer(), invoiceSettingsResponse);
                    Gson gson = C19906t.f64388a;
                    C3759m c3759mM32294i = new C3747a(new C19905s(strM25053d)).m32294i(C25431a.m31570a());
                    this.f51181a = 1;
                    obj = C0236h.m486g(c3759mM32294i, this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                C19981l.m26524f(obj, "await(...)");
                InvoiceSettingsResponse invoiceSettingsResponse2 = (InvoiceSettingsResponse) obj;
                if (invoiceSettingsResponse2.isSuccess()) {
                    notificationsSettingsViewModel.isInvoiceSeenByUser = invoiceSettingsResponse2.getInvoiceDialogSeenByUser();
                } else {
                    String unused = NotificationsSettingsViewModel.TAG;
                    InterfaceC4871j0 interfaceC4871j0 = notificationsSettingsViewModel._state;
                    do {
                        value2 = interfaceC4871j0.getValue();
                    } while (!interfaceC4871j0.compareAndSet(value2, C15051d.m19080a((C15051d) value2, false, false, false, false, !z10, 95)));
                }
            } catch (CancellationException e10) {
                throw e10;
            } catch (Exception unused2) {
                String unused3 = NotificationsSettingsViewModel.TAG;
                InterfaceC4871j0 interfaceC4871j1 = notificationsSettingsViewModel._state;
                do {
                    value = interfaceC4871j1.getValue();
                } while (!interfaceC4871j1.compareAndSet(value, C15051d.m19080a((C15051d) value, false, false, false, false, !z10, 95)));
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(null);
        this._preferencesStateFlow = c4901y0M7132a;
        this.preferencesStateFlow = C12947Q0.m16676f(c4901y0M7132a);
        C4901y0 c4901y0M7132a2 = C4903z0.m7132a(new C15051d(areDeviceNotificationsEnabled(), 125));
        this._state = c4901y0M7132a2;
        this.state = C12947Q0.m16676f(c4901y0M7132a2);
        this.pushSettingJobs = new LinkedHashMap();
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15048a(null), 3);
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
            notificationChannels = C10085x.f36819a;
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
    public static /* synthetic */ List getPreferenceItems$default(NotificationsSettingsViewModel notificationsSettingsViewModel, InterfaceC21222a interfaceC21222a, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            interfaceC21222a = new C5774K(0);
        }
        return notificationsSettingsViewModel.getPreferenceItems(interfaceC21222a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$11(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        notificationsSettingsViewModel.setPushSetting(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_FRIENDS, z10, new C5773J(notificationsSettingsViewModel, 0));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$11$lambda$10(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        InterfaceC4871j0<C15051d> interfaceC4871j0 = notificationsSettingsViewModel._state;
        while (true) {
            C15051d value = interfaceC4871j0.getValue();
            boolean z11 = z10;
            if (interfaceC4871j0.compareAndSet(value, C15051d.m19080a(value, false, false, false, z11, false, 111))) {
                return Unit.f64582a;
            }
            z10 = z11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$5(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        notificationsSettingsViewModel.setPushSetting(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_ARTISTS_SHOWS, z10, new C4347D(notificationsSettingsViewModel, 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$5$lambda$4(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        InterfaceC4871j0<C15051d> interfaceC4871j0 = notificationsSettingsViewModel._state;
        while (true) {
            C15051d value = interfaceC4871j0.getValue();
            boolean z11 = z10;
            if (interfaceC4871j0.compareAndSet(value, C15051d.m19080a(value, false, z11, false, false, false, C13449BR.elapsedTimeFormatted))) {
                return Unit.f64582a;
            }
            z10 = z11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$8(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        notificationsSettingsViewModel.setPushSetting(AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS, z10, new C1335r(notificationsSettingsViewModel, 1));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$8$lambda$7(NotificationsSettingsViewModel notificationsSettingsViewModel, boolean z10) {
        InterfaceC4871j0<C15051d> interfaceC4871j0 = notificationsSettingsViewModel._state;
        while (true) {
            C15051d value = interfaceC4871j0.getValue();
            boolean z11 = z10;
            if (interfaceC4871j0.compareAndSet(value, C15051d.m19080a(value, false, false, z11, false, false, C13449BR.duration))) {
                return Unit.f64582a;
            }
            z10 = z11;
        }
    }

    private final boolean isInvoiceSettingsEnabled() {
        BagConfig bagConfigM3016b = C1787a.m3016b();
        return bagConfigM3016b == null || bagConfigM3016b.isInvoiceSettingsEnabled();
    }

    private final boolean isSocialAvailable() {
        if (C19403T0.m25714b() || !C19403T0.m25716d()) {
            return false;
        }
        getApplication().getApplicationContext();
        return C7754c.m10237e();
    }

    private final void loadPushSettings() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15053f(null), 3);
    }

    private final void loadRenewalReceiptsSetting() {
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15054g(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final C15049b readCachedPushSettings() {
        boolean zBooleanValue = ((Boolean) C19463t0.m25817a().m25679d(C19463t0.f62533j, Boolean.valueOf(C19463t0.f62534k))).booleanValue();
        C19374E0 c19374e0 = this.settingsManager;
        String value = AccountNotificationsStateResponse.PushNotificationType.NOTIFICATION_SETTING_CONCERTS.getValue();
        C19981l.m26524f(value, "getValue(...)");
        return new C15049b(zBooleanValue, ((Boolean) c19374e0.m25679d(C4313h.m6542a(value), Boolean.TRUE)).booleanValue(), ((Boolean) C19463t0.m25817a().m25679d(C19463t0.f62535l, Boolean.valueOf(C19463t0.f62536m))).booleanValue());
    }

    private final void refreshDeviceNotificationsState() {
        C15051d value;
        InterfaceC4871j0<C15051d> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C15051d.m19080a(value, areDeviceNotificationsEnabled(), false, false, false, false, 125)));
    }

    private final void setPushSetting(AccountNotificationsStateResponse.PushNotificationType type, boolean enabled, InterfaceC21233l<? super Boolean, Unit> applyToState) {
        applyToState.invoke(Boolean.valueOf(enabled));
        InterfaceC4124r0 interfaceC4124r0Remove = this.pushSettingJobs.remove(type);
        if (interfaceC4124r0Remove != null) {
            interfaceC4124r0Remove.mo6132a(null);
        }
        this.pushSettingJobs.put(type, C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15055h(type, enabled, applyToState, null), 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setRenewalReceiptsEnabled(boolean enabled) {
        boolean z10;
        InterfaceC4871j0<C15051d> interfaceC4871j0 = this._state;
        while (true) {
            C15051d value = interfaceC4871j0.getValue();
            z10 = enabled;
            if (interfaceC4871j0.compareAndSet(value, C15051d.m19080a(value, false, false, false, false, z10, 95))) {
                break;
            } else {
                enabled = z10;
            }
        }
        InterfaceC4124r0 interfaceC4124r0 = this.renewalReceiptsJob;
        if (interfaceC4124r0 != null) {
            interfaceC4124r0.mo6132a(null);
        }
        this.renewalReceiptsJob = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15056i(z10, this, null), 3);
    }

    public final List<AbstractC15100b> getPreferenceItems(InterfaceC21222a<Unit> onOpenDeviceNotificationSettings) {
        int i10 = 0;
        int i11 = 1;
        C19981l.m26525g(onOpenDeviceNotificationSettings, "onOpenDeviceNotificationSettings");
        Context applicationContext = getApplication().getApplicationContext();
        C15051d value = this._state.getValue();
        if (!value.f51166b) {
            String string = applicationContext.getString(R.string.allow_notifications_text);
            String string2 = applicationContext.getString(R.string.allow_notifications_button);
            C19981l.m26524f(string2, "getString(...)");
            return C0354c.m568l(new AbstractC15100b.a(null, C0354c.m568l(new AbstractC15100b.b.C26191b(string2, null, false, null, null, onOpenDeviceNotificationSettings, C13449BR.isShowOffYourPlaylistMode)), string, 51));
        }
        String string3 = applicationContext.getString(R.string.account_notifications_new_music);
        C19981l.m26524f(string3, "getString(...)");
        ArrayList arrayListM14392v = C10076o.m14392v(new AbstractC15100b.b.e(value.f51167c, string3, applicationContext.getString(R.string.account_notifications_new_music_description), value.f51165a, new C5775L(this, i10)));
        if (C19360w.m25663c()) {
            String string4 = applicationContext.getString(R.string.concert_settings_title);
            C19981l.m26524f(string4, "getString(...)");
            arrayListM14392v.add(new AbstractC15100b.b.e(value.f51168d, string4, applicationContext.getString(R.string.concert_settings_description), value.f51165a, new C0095a(this, i11)));
        }
        String string5 = applicationContext.getString(R.string.account_notifications_friends_activity);
        C19981l.m26524f(string5, "getString(...)");
        arrayListM14392v.add(new AbstractC15100b.b.e(value.f51169e, string5, applicationContext.getString(R.string.account_notifications_friends_activity_description), value.f51165a && isSocialAvailable(), new C5546M0(this, i11)));
        if (isInvoiceSettingsEnabled()) {
            String string6 = applicationContext.getString(R.string.invoice_settings_title);
            C19981l.m26524f(string6, "getString(...)");
            arrayListM14392v.add(new AbstractC15100b.b.e(value.f51170f, string6, applicationContext.getString(R.string.invoice_settings_description), value.f51171g, new C15052e(1, this, NotificationsSettingsViewModel.class, "setRenewalReceiptsEnabled", "setRenewalReceiptsEnabled(Z)V", 0)));
        }
        return C0354c.m568l(new AbstractC15100b.a(null, arrayListM14392v, null, 59));
    }

    public final InterfaceC4899x0<AbstractC4310e> getPreferencesStateFlow() {
        return this.preferencesStateFlow;
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C15051d> getState() {
        return this.state;
    }

    public final void loadOnStart() {
        refreshDeviceNotificationsState();
        if (this._state.getValue().f51166b && !this.hasLoadedServerState && C0001b.m7g()) {
            this.hasLoadedServerState = true;
            loadPushSettings();
            loadRenewalReceiptsSetting();
        }
    }
}
