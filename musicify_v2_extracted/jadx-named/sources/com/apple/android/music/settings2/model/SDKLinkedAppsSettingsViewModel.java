package com.apple.android.music.settings2.model;

import ai.C8535l;
import ai.C8541r;
import ai.InterfaceC8534k;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.C9161c0;
import bi.C10060L;
import bi.C10076o;
import bi.C10077p;
import bi.C10083v;
import bi.C10085x;
import bi.C10087z;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.model.BaseResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p118F9.C1364j;
import p135G5.C1552h;
import p244Lb.C3486b;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4046D;
import p292Nj.InterfaceC4052G;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p387S9.C5761d;
import p387S9.C5762e;
import p388Sa.C5779P;
import p388Sa.C5805j;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.AbstractC18306a;
import p625ei.InterfaceC18310e;
import p712ja.C19374E0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p890u3.C23408a;
import p929w9.InterfaceC24474a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002ABB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u001b\u0010\u001cJQ\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0011\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\"¢\u0006\u0004\b%\u0010&R\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020-008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>¨\u0006C"}, m26487d2 = {"Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadLinkedApps", "()V", "", "musicId", "Lcom/apple/android/music/model/BaseResponse;", "revokeAppPermissions", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isSuccess", "(Lcom/apple/android/music/model/BaseResponse;)Z", "isEditMode", "setEditMode", "(Z)V", "appId", "isSelected", "setSelection", "(Ljava/lang/String;Z)V", "Lkotlin/Function1;", "", "onFinished", "revokeSelectedApps", "(Loi/l;)V", "", "LS9/e;", "apps", "", "selectedAppIds", "Lkotlin/Function2;", "onAppSelectionChanged", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Ljava/util/List;ZLjava/util/Set;Loi/p;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Lcom/google/gson/Gson;", "gson$delegate", "getGson", "()Lcom/google/gson/Gson;", "gson", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SDKLinkedAppsSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final int REVOKE_STATUS_SUCCESS = 0;
    private static final String TAG = "SDKLinkedAppsSettingsViewModel";
    private final InterfaceC4871j0<C15071b> _state;

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k gson;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final InterfaceC8534k mediaApi;
    private final C19374E0 settingsManager;
    private final InterfaceC4899x0<C15071b> state;

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15071b {

        /* JADX INFO: renamed from: a */
        public final List<C5762e> f51224a;

        /* JADX INFO: renamed from: b */
        public final boolean f51225b;

        /* JADX INFO: renamed from: c */
        public final Set<String> f51226c;

        /* JADX INFO: renamed from: d */
        public final boolean f51227d;

        public C15071b() {
            this(0);
        }

        /* JADX INFO: renamed from: a */
        public static C15071b m19091a(C15071b c15071b, List list, boolean z10, Set selectedAppIds, int i10) {
            if ((i10 & 1) != 0) {
                list = c15071b.f51224a;
            }
            if ((i10 & 2) != 0) {
                z10 = c15071b.f51225b;
            }
            if ((i10 & 4) != 0) {
                selectedAppIds = c15071b.f51226c;
            }
            boolean z11 = (i10 & 8) != 0 ? c15071b.f51227d : true;
            c15071b.getClass();
            C19981l.m26525g(selectedAppIds, "selectedAppIds");
            return new C15071b(list, z10, selectedAppIds, z11);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C15071b)) {
                return false;
            }
            C15071b c15071b = (C15071b) obj;
            return C19981l.m26521c(this.f51224a, c15071b.f51224a) && this.f51225b == c15071b.f51225b && C19981l.m26521c(this.f51226c, c15071b.f51226c) && this.f51227d == c15071b.f51227d;
        }

        public final int hashCode() {
            List<C5762e> list = this.f51224a;
            return Boolean.hashCode(this.f51227d) + ((this.f51226c.hashCode() + C1364j.m2296b((list == null ? 0 : list.hashCode()) * 31, 31, this.f51225b)) * 31);
        }

        public final String toString() {
            return "SDKLinkedAppsState(apps=" + this.f51224a + ", isEditMode=" + this.f51225b + ", selectedAppIds=" + this.f51226c + ", isRevoking=" + this.f51227d + ")";
        }

        public C15071b(List<C5762e> list, boolean z10, Set<String> selectedAppIds, boolean z11) {
            C19981l.m26525g(selectedAppIds, "selectedAppIds");
            this.f51224a = list;
            this.f51225b = z10;
            this.f51226c = selectedAppIds;
            this.f51227d = z11;
        }

        public /* synthetic */ C15071b(int i10) {
            this(null, false, C10087z.f36821a, false);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C15072c extends AbstractC18306a implements InterfaceC4046D {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ SDKLinkedAppsSettingsViewModel f51228a;

        /* JADX WARN: Illegal instructions before constructor call */
        public C15072c(SDKLinkedAppsSettingsViewModel sDKLinkedAppsSettingsViewModel) {
            InterfaceC4046D.a aVar = InterfaceC4046D.a.f13735a;
            this.f51228a = sDKLinkedAppsSettingsViewModel;
            super(aVar);
        }

        @Override // p292Nj.InterfaceC4046D
        public final void handleException(InterfaceC18310e interfaceC18310e, Throwable th2) {
            Object value;
            String unused = SDKLinkedAppsSettingsViewModel.TAG;
            InterfaceC4871j0 interfaceC4871j0 = this.f51228a._state;
            do {
                value = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value, C15071b.m19091a((C15071b) value, C10085x.f36819a, false, null, 14)));
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$loadLinkedApps$1", m24904f = "SDKLinkedAppsSettingsViewModel.kt", m24905l = {81}, m24906m = "invokeSuspend")
    public static final class C15073d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51229a;

        public C15073d(Continuation<? super C15073d> continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SDKLinkedAppsSettingsViewModel.this.new C15073d(continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15073d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            Object value;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51229a;
            SDKLinkedAppsSettingsViewModel sDKLinkedAppsSettingsViewModel = SDKLinkedAppsSettingsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                InterfaceC24474a mediaApi = sDKLinkedAppsSettingsViewModel.getMediaApi();
                this.f51229a = 1;
                obj = mediaApi.mo30567E(this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            C5761d c5761d = (C5761d) obj;
            List<C5762e> list = c5761d != null ? c5761d.f19445c : null;
            if (list == null) {
                list = C10085x.f36819a;
            }
            InterfaceC4871j0 interfaceC4871j0 = sDKLinkedAppsSettingsViewModel._state;
            do {
                value = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value, C15071b.m19091a((C15071b) value, list, false, null, 14)));
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel", m24904f = "SDKLinkedAppsSettingsViewModel.kt", m24905l = {144}, m24906m = "revokeAppPermissions")
    public static final class C15074e extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public SDKLinkedAppsSettingsViewModel f51231a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f51232b;

        /* JADX INFO: renamed from: d */
        public int f51234d;

        public C15074e(Continuation<? super C15074e> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f51232b = obj;
            this.f51234d |= Integer.MIN_VALUE;
            return SDKLinkedAppsSettingsViewModel.this.revokeAppPermissions(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$revokeSelectedApps$2", m24904f = "SDKLinkedAppsSettingsViewModel.kt", m24905l = {120}, m24906m = "invokeSuspend")
    public static final class C15075f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f51235a;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<Integer, Unit> f51237c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ Set<String> f51238d;

        /* JADX INFO: renamed from: com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$f$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$revokeSelectedApps$2$revoked$1", m24904f = "SDKLinkedAppsSettingsViewModel.kt", m24905l = {124}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super List<? extends String>>, Object> {

            /* JADX INFO: renamed from: a */
            public SDKLinkedAppsSettingsViewModel f51239a;

            /* JADX INFO: renamed from: b */
            public Collection f51240b;

            /* JADX INFO: renamed from: c */
            public Iterator f51241c;

            /* JADX INFO: renamed from: d */
            public Object f51242d;

            /* JADX INFO: renamed from: e */
            public SDKLinkedAppsSettingsViewModel f51243e;

            /* JADX INFO: renamed from: f */
            public int f51244f;

            /* JADX INFO: renamed from: g */
            public final /* synthetic */ Set<String> f51245g;

            /* JADX INFO: renamed from: h */
            public final /* synthetic */ SDKLinkedAppsSettingsViewModel f51246h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Set<String> set, SDKLinkedAppsSettingsViewModel sDKLinkedAppsSettingsViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f51245g = set;
                this.f51246h = sDKLinkedAppsSettingsViewModel;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f51245g, this.f51246h, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super List<? extends String>> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            /* JADX WARN: Code duplicated, block: B:11:0x003c  */
            /* JADX WARN: Code duplicated, block: B:13:0x0058 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:14:0x0059  */
            /* JADX WARN: Code duplicated, block: B:17:0x0062  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0059 -> B:15:0x005a). Please report as a decompilation issue!!! */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // gi.AbstractC18773a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    fi.a r0 = fi.EnumC18475a.COROUTINE_SUSPENDED
                    int r1 = r7.f51244f
                    r2 = 1
                    if (r1 == 0) goto L21
                    if (r1 != r2) goto L19
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r1 = r7.f51243e
                    java.lang.Object r3 = r7.f51242d
                    java.util.Iterator r4 = r7.f51241c
                    java.util.Collection r5 = r7.f51240b
                    java.util.Collection r5 = (java.util.Collection) r5
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r6 = r7.f51239a
                    ai.C8541r.m11034b(r8)
                    goto L5a
                L19:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L21:
                    ai.C8541r.m11034b(r8)
                    java.util.Set<java.lang.String> r8 = r7.f51245g
                    java.lang.Iterable r8 = (java.lang.Iterable) r8
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.util.Iterator r8 = r8.iterator()
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r3 = r7.f51246h
                    r4 = r8
                    r5 = r1
                    r1 = r3
                L36:
                    boolean r8 = r4.hasNext()
                    if (r8 == 0) goto L67
                    java.lang.Object r3 = r4.next()
                    r8 = r3
                    java.lang.String r8 = (java.lang.String) r8
                    r7.f51239a = r1
                    r6 = r5
                    java.util.Collection r6 = (java.util.Collection) r6
                    r7.f51240b = r6
                    r7.f51241c = r4
                    r7.f51242d = r3
                    r7.f51243e = r1
                    r7.f51244f = r2
                    java.lang.Object r8 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$revokeAppPermissions(r1, r8, r7)
                    if (r8 != r0) goto L59
                    return r0
                L59:
                    r6 = r1
                L5a:
                    com.apple.android.music.model.BaseResponse r8 = (com.apple.android.music.model.BaseResponse) r8
                    boolean r8 = com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.access$isSuccess(r1, r8)
                    if (r8 == 0) goto L65
                    r5.add(r3)
                L65:
                    r1 = r6
                    goto L36
                L67:
                    java.util.List r5 = (java.util.List) r5
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.C15075f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C15075f(InterfaceC21233l<? super Integer, Unit> interfaceC21233l, Set<String> set, Continuation<? super C15075f> continuation) {
            super(2, continuation);
            this.f51237c = interfaceC21233l;
            this.f51238d = set;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SDKLinkedAppsSettingsViewModel.this.new C15075f(this.f51237c, this.f51238d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C15075f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            C15071b c15071b;
            ArrayList arrayList;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f51235a;
            SDKLinkedAppsSettingsViewModel sDKLinkedAppsSettingsViewModel = SDKLinkedAppsSettingsViewModel.this;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                C7858c c7858c = C4087Y.f13770a;
                ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
                a aVar = new a(this.f51238d, sDKLinkedAppsSettingsViewModel, null);
                this.f51235a = 1;
                obj = C4101g.m6224f(executorC7857b, aVar, this);
                if (obj == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            List list = (List) obj;
            InterfaceC4871j0 interfaceC4871j0 = sDKLinkedAppsSettingsViewModel._state;
            do {
                value = interfaceC4871j0.getValue();
                c15071b = (C15071b) value;
                List<C5762e> list2 = c15071b.f51224a;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        if (!C10083v.m14436T(list, ((C5762e) obj2).f19447a)) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
            } while (!interfaceC4871j0.compareAndSet(value, new C15071b(arrayList, false, C10060L.m14336s(c15071b.f51226c, C10083v.m14433R0(list)), false)));
            this.f51237c.invoke(new Integer(list.size()));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDKLinkedAppsSettingsViewModel(Application application) {
        super(application);
        C19981l.m26525g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).m15187e();
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C15071b(0));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
        this.mediaApi = C8535l.m11031b(new C5805j(1));
        this.gson = C8535l.m11031b(new C1552h(2));
        loadLinkedApps();
    }

    private final Gson getGson() {
        return (Gson) this.gson.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC24474a getMediaApi() {
        return (InterfaceC24474a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$9$lambda$8(C5762e c5762e, InterfaceC21237p interfaceC21237p, boolean z10) {
        String str = c5762e.f19447a;
        if (str != null) {
            interfaceC21237p.invoke(str, Boolean.valueOf(z10));
        }
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Gson gson_delegate$lambda$1() {
        return new Gson();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isSuccess(BaseResponse baseResponse) {
        Object status = baseResponse != null ? baseResponse.getStatus() : null;
        Integer num = status instanceof Integer ? (Integer) status : null;
        return num != null && num.intValue() == 0;
    }

    private final void loadLinkedApps() {
        C15072c c15072c = new C15072c(this);
        C23408a c23408aM12808a = C9161c0.m12808a(this);
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(c23408aM12808a, ExecutorC7857b.f26834b.plus(c15072c), null, new C15073d(null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC24474a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object revokeAppPermissions(String str, Continuation<? super BaseResponse> continuation) {
        C15074e c15074e;
        if (continuation instanceof C15074e) {
            c15074e = (C15074e) continuation;
            int i10 = c15074e.f51234d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c15074e.f51234d = i10 - Integer.MIN_VALUE;
            } else {
                c15074e = new C15074e(continuation);
            }
        } else {
            c15074e = new C15074e(continuation);
        }
        Object objM5408a = c15074e.f51232b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c15074e.f51234d;
        try {
            if (i11 == 0) {
                C8541r.m11034b(objM5408a);
                C0767v.m1394e();
                c15074e.f51231a = this;
                c15074e.f51234d = 1;
                objM5408a = C3486b.m5408a(str, c15074e);
                if (objM5408a == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = c15074e.f51231a;
                C8541r.m11034b(objM5408a);
            }
            return (BaseResponse) this.getGson().fromJson((String) objM5408a, BaseResponse.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final List<AbstractC15100b> getPreferenceItems(List<C5762e> apps, boolean isEditMode, Set<String> selectedAppIds, InterfaceC21237p<? super String, ? super Boolean, Unit> onAppSelectionChanged) {
        int i10 = 0;
        C19981l.m26525g(apps, "apps");
        C19981l.m26525g(selectedAppIds, "selectedAppIds");
        C19981l.m26525g(onAppSelectionChanged, "onAppSelectionChanged");
        Context applicationContext = getApplication().getApplicationContext();
        List<C5762e> list = apps;
        ArrayList arrayList = new ArrayList(C10077p.m14397A(list, 10));
        for (C5762e c5762e : list) {
            String str = c5762e.f19448b;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = c5762e.f19447a;
            arrayList.add(new AbstractC15100b.b.c(str2, null, null, null, isEditMode, str3 != null && C10083v.m14436T(selectedAppIds, str3), new C5779P(c5762e, i10, onAppSelectionChanged), 54));
        }
        String string = applicationContext.getString(R.string.app_permission_desc);
        C19981l.m26524f(string, "getString(...)");
        return C10076o.m14390t(new AbstractC15100b.b.j(string, null, 12), new AbstractC15100b.a(null, arrayList, null, 59));
    }

    public final C19374E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final InterfaceC4899x0<C15071b> getState() {
        return this.state;
    }

    public final void revokeSelectedApps(InterfaceC21233l<? super Integer, Unit> onFinished) {
        C15071b value;
        C19981l.m26525g(onFinished, "onFinished");
        Set<String> set = this._state.getValue().f51226c;
        if (set.isEmpty() || this._state.getValue().f51227d) {
            return;
        }
        InterfaceC4871j0<C15071b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value, C15071b.m19091a(value, null, false, null, 7)));
        C4101g.m6221c(C9161c0.m12808a(this), null, null, new C15075f(onFinished, set, null), 3);
    }

    public final void setEditMode(boolean isEditMode) {
        C15071b value;
        C15071b c15071b;
        InterfaceC4871j0<C15071b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c15071b = value;
        } while (!interfaceC4871j0.compareAndSet(value, C15071b.m19091a(c15071b, null, isEditMode, isEditMode ? c15071b.f51226c : C10087z.f36821a, 9)));
    }

    public final void setSelection(String appId, boolean isSelected) {
        C15071b value;
        C15071b c15071b;
        C19981l.m26525g(appId, "appId");
        InterfaceC4871j0<C15071b> interfaceC4871j0 = this._state;
        do {
            value = interfaceC4871j0.getValue();
            c15071b = value;
        } while (!interfaceC4871j0.compareAndSet(value, C15071b.m19091a(c15071b, null, false, isSelected ? C10060L.m14339v(c15071b.f51226c, appId) : C10060L.m14335r(c15071b.f51226c, appId), 11)));
    }
}
