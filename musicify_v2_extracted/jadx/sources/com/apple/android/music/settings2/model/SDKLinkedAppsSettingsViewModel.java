package com.apple.android.music.settings2.model;

import F9.j;
import G5.h;
import Nj.C1699g;
import Nj.D;
import Nj.G;
import Nj.Y;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import Sa.C2136j;
import Sa.P;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.c0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.model.BaseResponse;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.k;
import p020ai.r;
import p042bi.L;
import p042bi.o;
import p042bi.v;
import p042bi.x;
import p042bi.z;
import p150gi.i;
import p202ja.E0;
import p308oi.p;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002ABB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\n\u001a\u00020\tH\u0082@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u000e*\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u000e¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u000e¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u00062\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u001b\u0010\u001cJQ\u0010%\u001a\b\u0012\u0004\u0012\u00020$0\u001d2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0011\u001a\u00020\u000e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\t0 2\u0018\u0010#\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\"¢\u0006\u0004\b%\u0010&R\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u001d\u00101\u001a\b\u0012\u0004\u0012\u00020-008\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001b\u0010?\u001a\u00020;8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b<\u00107\u001a\u0004\b=\u0010>¨\u0006C"}, d2 = {"Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", MimeTypes.BASE_TYPE_APPLICATION, "<init>", "(Landroid/app/Application;)V", "", "loadLinkedApps", "()V", "", "musicId", "Lcom/apple/android/music/model/BaseResponse;", "revokeAppPermissions", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "isSuccess", "(Lcom/apple/android/music/model/BaseResponse;)Z", "isEditMode", "setEditMode", "(Z)V", "appId", "isSelected", "setSelection", "(Ljava/lang/String;Z)V", "Lkotlin/Function1;", "", "onFinished", "revokeSelectedApps", "(Loi/l;)V", "", "LS9/e;", "apps", "", "selectedAppIds", "Lkotlin/Function2;", "onAppSelectionChanged", "Lcom/apple/android/music/settings2/model/b;", "getPreferenceItems", "(Ljava/util/List;ZLjava/util/Set;Loi/p;)Ljava/util/List;", "Lja/E0;", "settingsManager", "Lja/E0;", "getSettingsManager", "()Lja/E0;", "LQj/j0;", "Lcom/apple/android/music/settings2/model/SDKLinkedAppsSettingsViewModel$b;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "Lw9/a;", "mediaApi$delegate", "Lai/k;", "getMediaApi", "()Lw9/a;", "mediaApi", "Lcom/google/gson/Gson;", "gson$delegate", "getGson", "()Lcom/google/gson/Gson;", "gson", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDKLinkedAppsSettingsViewModel extends AndroidViewModel {
    public static final int $stable = 8;
    private static final int REVOKE_STATUS_SUCCESS = 0;
    private static final String TAG = "SDKLinkedAppsSettingsViewModel";
    private final j0<b> _state;

    /* JADX INFO: renamed from: gson$delegate, reason: from kotlin metadata */
    private final k gson;

    /* JADX INFO: renamed from: mediaApi$delegate, reason: from kotlin metadata */
    private final k mediaApi;
    private final E0 settingsManager;
    private final x0<b> state;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final List<S9.e> f49853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f49854b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Set<String> f49855c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f49856d;

        public b() {
            this(0);
        }

        public static b a(b bVar, List list, boolean z10, Set selectedAppIds, int i10) {
            if ((i10 & 1) != 0) {
                list = bVar.f49853a;
            }
            if ((i10 & 2) != 0) {
                z10 = bVar.f49854b;
            }
            if ((i10 & 4) != 0) {
                selectedAppIds = bVar.f49855c;
            }
            boolean z11 = (i10 & 8) != 0 ? bVar.f49856d : true;
            bVar.getClass();
            l.g(selectedAppIds, "selectedAppIds");
            return new b(list, z10, selectedAppIds, z11);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return l.c(this.f49853a, bVar.f49853a) && this.f49854b == bVar.f49854b && l.c(this.f49855c, bVar.f49855c) && this.f49856d == bVar.f49856d;
        }

        public final int hashCode() {
            List<S9.e> list = this.f49853a;
            return Boolean.hashCode(this.f49856d) + ((this.f49855c.hashCode() + j.b((list == null ? 0 : list.hashCode()) * 31, 31, this.f49854b)) * 31);
        }

        public final String toString() {
            return "SDKLinkedAppsState(apps=" + this.f49853a + ", isEditMode=" + this.f49854b + ", selectedAppIds=" + this.f49855c + ", isRevoking=" + this.f49856d + ")";
        }

        public b(List<S9.e> list, boolean z10, Set<String> selectedAppIds, boolean z11) {
            l.g(selectedAppIds, "selectedAppIds");
            this.f49853a = list;
            this.f49854b = z10;
            this.f49855c = selectedAppIds;
            this.f49856d = z11;
        }

        public /* synthetic */ b(int i10) {
            this(null, false, z.f36260a, false);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends p108ei.a implements D {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ SDKLinkedAppsSettingsViewModel f49857a;

        /* JADX WARN: Illegal instructions before constructor call */
        public c(SDKLinkedAppsSettingsViewModel sDKLinkedAppsSettingsViewModel) {
            D.a aVar = D.a.f13561a;
            this.f49857a = sDKLinkedAppsSettingsViewModel;
            super(aVar);
        }

        @Override // Nj.D
        public final void handleException(p108ei.e eVar, Throwable th2) {
            Object value;
            String unused = SDKLinkedAppsSettingsViewModel.TAG;
            j0 j0Var = this.f49857a._state;
            do {
                value = j0Var.getValue();
            } while (!j0Var.compareAndSet(value, b.a((b) value, x.f36258a, false, null, 14)));
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$loadLinkedApps$1", f = "SDKLinkedAppsSettingsViewModel.kt", l = {81}, m = "invokeSuspend")
    public static final class d extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49858a;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SDKLinkedAppsSettingsViewModel.this.new d(continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            Object value;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49858a;
            SDKLinkedAppsSettingsViewModel sDKLinkedAppsSettingsViewModel = SDKLinkedAppsSettingsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                InterfaceC6589a mediaApi = sDKLinkedAppsSettingsViewModel.getMediaApi();
                this.f49858a = 1;
                obj = mediaApi.E(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            S9.d dVar = (S9.d) obj;
            List<S9.e> list = dVar != null ? dVar.f19198c : null;
            if (list == null) {
                list = x.f36258a;
            }
            j0 j0Var = sDKLinkedAppsSettingsViewModel._state;
            do {
                value = j0Var.getValue();
            } while (!j0Var.compareAndSet(value, b.a((b) value, list, false, null, 14)));
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel", f = "SDKLinkedAppsSettingsViewModel.kt", l = {144}, m = "revokeAppPermissions")
    public static final class e extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SDKLinkedAppsSettingsViewModel f49860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f49861b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f49863d;

        public e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f49861b = obj;
            this.f49863d |= Integer.MIN_VALUE;
            return SDKLinkedAppsSettingsViewModel.this.revokeAppPermissions(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$revokeSelectedApps$2", f = "SDKLinkedAppsSettingsViewModel.kt", l = {120}, m = "invokeSuspend")
    public static final class f extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f49864a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ p308oi.l<Integer, Unit> f49866c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Set<String> f49867d;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel$revokeSelectedApps$2$revoked$1", f = "SDKLinkedAppsSettingsViewModel.kt", l = {124}, m = "invokeSuspend")
        public static final class a extends i implements p<G, Continuation<? super List<? extends String>>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public SDKLinkedAppsSettingsViewModel f49868a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public Collection f49869b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public Iterator f49870c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public Object f49871d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            public SDKLinkedAppsSettingsViewModel f49872e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public int f49873f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            public final /* synthetic */ Set<String> f49874g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            public final /* synthetic */ SDKLinkedAppsSettingsViewModel f49875h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Set<String> set, SDKLinkedAppsSettingsViewModel sDKLinkedAppsSettingsViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f49874g = set;
                this.f49875h = sDKLinkedAppsSettingsViewModel;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f49874g, this.f49875h, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super List<? extends String>> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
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
            @Override // p150gi.a
            public final java.lang.Object invokeSuspend(java.lang.Object r8) {
                /*
                    r7 = this;
                    fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                    int r1 = r7.f49873f
                    r2 = 1
                    if (r1 == 0) goto L21
                    if (r1 != r2) goto L19
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r1 = r7.f49872e
                    java.lang.Object r3 = r7.f49871d
                    java.util.Iterator r4 = r7.f49870c
                    java.util.Collection r5 = r7.f49869b
                    java.util.Collection r5 = (java.util.Collection) r5
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r6 = r7.f49868a
                    p020ai.r.b(r8)
                    goto L5a
                L19:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r8)
                    throw r7
                L21:
                    p020ai.r.b(r8)
                    java.util.Set<java.lang.String> r8 = r7.f49874g
                    java.lang.Iterable r8 = (java.lang.Iterable) r8
                    java.util.ArrayList r1 = new java.util.ArrayList
                    r1.<init>()
                    java.util.Iterator r8 = r8.iterator()
                    com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel r3 = r7.f49875h
                    r4 = r8
                    r5 = r1
                    r1 = r3
                L36:
                    boolean r8 = r4.hasNext()
                    if (r8 == 0) goto L67
                    java.lang.Object r3 = r4.next()
                    r8 = r3
                    java.lang.String r8 = (java.lang.String) r8
                    r7.f49868a = r1
                    r6 = r5
                    java.util.Collection r6 = (java.util.Collection) r6
                    r7.f49869b = r6
                    r7.f49870c = r4
                    r7.f49871d = r3
                    r7.f49872e = r1
                    r7.f49873f = r2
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
                throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.settings2.model.SDKLinkedAppsSettingsViewModel.f.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(p308oi.l<? super Integer, Unit> lVar, Set<String> set, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f49866c = lVar;
            this.f49867d = set;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SDKLinkedAppsSettingsViewModel.this.new f(this.f49866c, this.f49867d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object value;
            b bVar;
            ArrayList arrayList;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f49864a;
            SDKLinkedAppsSettingsViewModel sDKLinkedAppsSettingsViewModel = SDKLinkedAppsSettingsViewModel.this;
            if (i10 == 0) {
                r.b(obj);
                Xj.c cVar = Y.f13596a;
                Xj.b bVar2 = Xj.b.f26480b;
                a aVar2 = new a(this.f49867d, sDKLinkedAppsSettingsViewModel, null);
                this.f49864a = 1;
                obj = C1699g.f(bVar2, aVar2, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            List list = (List) obj;
            j0 j0Var = sDKLinkedAppsSettingsViewModel._state;
            do {
                value = j0Var.getValue();
                bVar = (b) value;
                List<S9.e> list2 = bVar.f49853a;
                if (list2 != null) {
                    arrayList = new ArrayList();
                    for (Object obj2 : list2) {
                        if (!v.T(list, ((S9.e) obj2).f19200a)) {
                            arrayList.add(obj2);
                        }
                    }
                } else {
                    arrayList = null;
                }
            } while (!j0Var.compareAndSet(value, new b(arrayList, false, L.s(bVar.f49855c, v.R0(list)), false)));
            this.f49866c.invoke(new Integer(list.size()));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDKLinkedAppsSettingsViewModel(Application application) {
        super(application);
        l.g(application, "application");
        this.settingsManager = ((AppleMusicApplication) application).e();
        y0 y0VarA = z0.a(new b(0));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
        this.mediaApi = p020ai.l.b(new C2136j(1));
        this.gson = p020ai.l.b(new h(2));
        loadLinkedApps();
    }

    private final Gson getGson() {
        return (Gson) this.gson.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC6589a getMediaApi() {
        return (InterfaceC6589a) this.mediaApi.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit getPreferenceItems$lambda$9$lambda$8(S9.e eVar, p pVar, boolean z10) {
        String str = eVar.f19200a;
        if (str != null) {
            pVar.invoke(str, Boolean.valueOf(z10));
        }
        return Unit.f62964a;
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
        c cVar = new c(this);
        p413u3.a aVarA = c0.a(this);
        Xj.c cVar2 = Y.f13596a;
        C1699g.c(aVarA, Xj.b.f26480b.plus(cVar), null, new d(null), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC6589a mediaApi_delegate$lambda$0() {
        return MediaApiRepositoryHolder.INSTANCE.getMediaApiWithHTTPCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object revokeAppPermissions(String str, Continuation<? super BaseResponse> continuation) {
        e eVar;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f49863d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f49863d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        } else {
            eVar = new e(continuation);
        }
        Object objA = eVar.f49861b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = eVar.f49863d;
        try {
            if (i11 == 0) {
                r.b(objA);
                D1.v.e();
                eVar.f49860a = this;
                eVar.f49863d = 1;
                objA = Lb.b.a(str, eVar);
                if (objA == aVar) {
                    return aVar;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = eVar.f49860a;
                r.b(objA);
            }
            return (BaseResponse) this.getGson().fromJson((String) objA, BaseResponse.class);
        } catch (Exception unused) {
            return null;
        }
    }

    public final List<com.apple.android.music.settings2.model.b> getPreferenceItems(List<S9.e> apps, boolean isEditMode, Set<String> selectedAppIds, p<? super String, ? super Boolean, Unit> onAppSelectionChanged) {
        int i10 = 0;
        l.g(apps, "apps");
        l.g(selectedAppIds, "selectedAppIds");
        l.g(onAppSelectionChanged, "onAppSelectionChanged");
        Context applicationContext = getApplication().getApplicationContext();
        List<S9.e> list = apps;
        ArrayList arrayList = new ArrayList(p042bi.p.A(list, 10));
        for (S9.e eVar : list) {
            String str = eVar.f19201b;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            String str3 = eVar.f19200a;
            arrayList.add(new com.apple.android.music.settings2.model.b.AbstractC0601b.c(str2, null, null, null, isEditMode, str3 != null && v.T(selectedAppIds, str3), new P(eVar, i10, onAppSelectionChanged), 54));
        }
        String string = applicationContext.getString(R.string.app_permission_desc);
        l.f(string, "getString(...)");
        return o.t(new com.apple.android.music.settings2.model.b.AbstractC0601b.j(string, null, 12), new com.apple.android.music.settings2.model.b.a(null, arrayList, null, 59));
    }

    public final E0 getSettingsManager() {
        return this.settingsManager;
    }

    public final x0<b> getState() {
        return this.state;
    }

    public final void revokeSelectedApps(p308oi.l<? super Integer, Unit> onFinished) {
        b value;
        l.g(onFinished, "onFinished");
        Set<String> set = this._state.getValue().f49855c;
        if (set.isEmpty() || this._state.getValue().f49856d) {
            return;
        }
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
        } while (!j0Var.compareAndSet(value, b.a(value, null, false, null, 7)));
        C1699g.c(c0.a(this), null, null, new f(onFinished, set, null), 3);
    }

    public final void setEditMode(boolean isEditMode) {
        b value;
        b bVar;
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
            bVar = value;
        } while (!j0Var.compareAndSet(value, b.a(bVar, null, isEditMode, isEditMode ? bVar.f49855c : z.f36260a, 9)));
    }

    public final void setSelection(String appId, boolean isSelected) {
        b value;
        b bVar;
        l.g(appId, "appId");
        j0<b> j0Var = this._state;
        do {
            value = j0Var.getValue();
            bVar = value;
        } while (!j0Var.compareAndSet(value, b.a(bVar, null, false, isSelected ? L.v(bVar.f49855c, appId) : L.r(bVar.f49855c, appId), 11)));
    }
}
