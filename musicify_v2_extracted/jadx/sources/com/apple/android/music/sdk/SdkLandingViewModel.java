package com.apple.android.music.sdk;

import D1.v;
import J3.B;
import J3.C1340h;
import Nj.C1699g;
import Nj.G;
import Nj.InterfaceC1721r0;
import Nj.N;
import Nj.O;
import Nj.Y;
import Qj.j0;
import Qj.x0;
import Qj.y0;
import Qj.z0;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.apple.android.music.library3.Q0;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import com.apple.android.music.storeapi.model.responses.UserToken;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p169hi.a;
import p308oi.p;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 '2\u00020\u0001:\u0005()*+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000e\u0010\u0006J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006-"}, d2 = {"Lcom/apple/android/music/sdk/SdkLandingViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "signIn", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "buyParams", "subscribe", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "developerToken", "", "fetchMusicUserToken", "isSubscribed", "processResult", "()Z", "Lcom/apple/android/music/sdk/SdkLandingViewModel$d;", "request", "execute", "(Lcom/apple/android/music/sdk/SdkLandingViewModel$d;)V", "granted", "onConsentResult", "(Z)V", "LQj/j0;", "Lcom/apple/android/music/sdk/SdkLandingViewModel$e;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "LNj/r0;", "job", "LNj/r0;", "Lcom/apple/android/music/sdk/SdkLandingViewModel$d;", "resultProcessed", "Z", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "c", "e", "d", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SdkLandingViewModel extends b0 {
    public static final int $stable = 8;
    private static final String TAG = "SdkLandingViewModel";
    private final j0<e> _state;
    private InterfaceC1721r0 job;
    private d request;
    private boolean resultProcessed;
    private final x0<e> state;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b CONSENT_DENIED;
        public static final b NO_SUBSCRIPTION;
        public static final b SIGN_IN_CANCELLED;
        public static final b TOKEN_FETCH_FAILED;

        static {
            b bVar = new b("SIGN_IN_CANCELLED", 0);
            SIGN_IN_CANCELLED = bVar;
            b bVar2 = new b("NO_SUBSCRIPTION", 1);
            NO_SUBSCRIPTION = bVar2;
            b bVar3 = new b("CONSENT_DENIED", 2);
            CONSENT_DENIED = bVar3;
            b bVar4 = new b("TOKEN_FETCH_FAILED", 3);
            TOKEN_FETCH_FAILED = bVar4;
            b[] bVarArr = {bVar, bVar2, bVar3, bVar4};
            $VALUES = bVarArr;
            $ENTRIES = C4609h0.e(bVarArr);
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f48765b;

        public c(String token, String str) {
            l.g(token, "token");
            this.f48764a = token;
            this.f48765b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return l.c(this.f48764a, cVar.f48764a) && l.c(this.f48765b, cVar.f48765b);
        }

        public final int hashCode() {
            return this.f48765b.hashCode() + (this.f48764a.hashCode() * 31);
        }

        public final String toString() {
            return B.a(new StringBuilder("MusicUserToken(token=***, storeFront="), this.f48765b, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f48766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f48767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f48768c;

        public d(String str, String str2, boolean z10) {
            this.f48766a = str;
            this.f48767b = str2;
            this.f48768c = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return l.c(this.f48766a, dVar.f48766a) && l.c(this.f48767b, dVar.f48767b) && this.f48768c == dVar.f48768c;
        }

        public final int hashCode() {
            String str = this.f48766a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f48767b;
            return Boolean.hashCode(this.f48768c) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Request(developerToken=");
            sb2.append(this.f48766a);
            sb2.append(", buyParams=");
            sb2.append(this.f48767b);
            sb2.append(", isTrustedApp=");
            return C1340h.b(sb2, this.f48768c, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f48769a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f48770b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f48771c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f48772d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final c f48773e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final b f48774f;

        public e() {
            this(0);
        }

        public static e a(e eVar, boolean z10, c cVar, b bVar, int i10) {
            boolean z11 = (i10 & 1) != 0 ? eVar.f48769a : true;
            boolean z12 = (i10 & 2) != 0 ? eVar.f48770b : true;
            if ((i10 & 4) != 0) {
                z10 = eVar.f48771c;
            }
            boolean z13 = z10;
            boolean z14 = (i10 & 8) != 0 ? eVar.f48772d : true;
            if ((i10 & 16) != 0) {
                cVar = eVar.f48773e;
            }
            c cVar2 = cVar;
            if ((i10 & 32) != 0) {
                bVar = eVar.f48774f;
            }
            eVar.getClass();
            return new e(z11, z12, z13, z14, cVar2, bVar);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f48769a == eVar.f48769a && this.f48770b == eVar.f48770b && this.f48771c == eVar.f48771c && this.f48772d == eVar.f48772d && l.c(this.f48773e, eVar.f48773e) && this.f48774f == eVar.f48774f;
        }

        public final int hashCode() {
            int iB = F9.j.b(F9.j.b(F9.j.b(Boolean.hashCode(this.f48769a) * 31, 31, this.f48770b), 31, this.f48771c), 31, this.f48772d);
            c cVar = this.f48773e;
            int iHashCode = (iB + (cVar == null ? 0 : cVar.hashCode())) * 31;
            b bVar = this.f48774f;
            return iHashCode + (bVar != null ? bVar.hashCode() : 0);
        }

        public final String toString() {
            return "State(signedIn=" + this.f48769a + ", subscribed=" + this.f48770b + ", consentRequired=" + this.f48771c + ", consentGranted=" + this.f48772d + ", token=" + this.f48773e + ", failure=" + this.f48774f + ")";
        }

        public /* synthetic */ e(int i10) {
            this(false, false, false, false, null, null);
        }

        public e(boolean z10, boolean z11, boolean z12, boolean z13, c cVar, b bVar) {
            this.f48769a = z10;
            this.f48770b = z11;
            this.f48771c = z12;
            this.f48772d = z13;
            this.f48773e = cVar;
            this.f48774f = bVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel$execute$1", f = "SdkLandingViewModel.kt", l = {126, 127, 132}, m = "invokeSuspend")
    public static final class f extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e f48776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ d f48777c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ SdkLandingViewModel f48778d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(e eVar, d dVar, SdkLandingViewModel sdkLandingViewModel, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f48776b = eVar;
            this.f48777c = dVar;
            this.f48778d = sdkLandingViewModel;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f48776b, this.f48777c, this.f48778d, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0064 A[Catch: Exception -> 0x00b1, CancellationException -> 0x00d1, TryCatch #2 {CancellationException -> 0x00d1, Exception -> 0x00b1, blocks: (B:7:0x0014, B:11:0x0021, B:29:0x006f, B:31:0x0077, B:33:0x007a, B:35:0x007e, B:37:0x008c, B:38:0x0090, B:40:0x00a3, B:42:0x00a6, B:12:0x0025, B:20:0x004b, B:22:0x0053, B:24:0x0056, B:26:0x0064, B:15:0x0034, B:17:0x0042), top: B:53:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:28:0x006e  */
        /* JADX WARN: Code duplicated, block: B:29:0x006f A[Catch: Exception -> 0x00b1, CancellationException -> 0x00d1, PHI: r9
          0x006f: PHI (r9v26 java.lang.Object) = (r9v14 java.lang.Object), (r9v0 java.lang.Object) binds: [B:27:0x006c, B:11:0x0021] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x00d1, Exception -> 0x00b1, blocks: (B:7:0x0014, B:11:0x0021, B:29:0x006f, B:31:0x0077, B:33:0x007a, B:35:0x007e, B:37:0x008c, B:38:0x0090, B:40:0x00a3, B:42:0x00a6, B:12:0x0025, B:20:0x004b, B:22:0x0053, B:24:0x0056, B:26:0x0064, B:15:0x0034, B:17:0x0042), top: B:53:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:31:0x0077 A[Catch: Exception -> 0x00b1, CancellationException -> 0x00d1, TryCatch #2 {CancellationException -> 0x00d1, Exception -> 0x00b1, blocks: (B:7:0x0014, B:11:0x0021, B:29:0x006f, B:31:0x0077, B:33:0x007a, B:35:0x007e, B:37:0x008c, B:38:0x0090, B:40:0x00a3, B:42:0x00a6, B:12:0x0025, B:20:0x004b, B:22:0x0053, B:24:0x0056, B:26:0x0064, B:15:0x0034, B:17:0x0042), top: B:53:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:33:0x007a A[Catch: Exception -> 0x00b1, CancellationException -> 0x00d1, TryCatch #2 {CancellationException -> 0x00d1, Exception -> 0x00b1, blocks: (B:7:0x0014, B:11:0x0021, B:29:0x006f, B:31:0x0077, B:33:0x007a, B:35:0x007e, B:37:0x008c, B:38:0x0090, B:40:0x00a3, B:42:0x00a6, B:12:0x0025, B:20:0x004b, B:22:0x0053, B:24:0x0056, B:26:0x0064, B:15:0x0034, B:17:0x0042), top: B:53:0x000c }] */
        /* JADX WARN: Code duplicated, block: B:35:0x007e A[Catch: Exception -> 0x00b1, CancellationException -> 0x00d1, TryCatch #2 {CancellationException -> 0x00d1, Exception -> 0x00b1, blocks: (B:7:0x0014, B:11:0x0021, B:29:0x006f, B:31:0x0077, B:33:0x007a, B:35:0x007e, B:37:0x008c, B:38:0x0090, B:40:0x00a3, B:42:0x00a6, B:12:0x0025, B:20:0x004b, B:22:0x0053, B:24:0x0056, B:26:0x0064, B:15:0x0034, B:17:0x0042), top: B:53:0x000c }] */
        /* JADX WARN: Code restructure failed: missing block: B:43:0x00ae, code lost:
        
            if (r3.fetchMusicUserToken(r9, r8) == r0) goto L44;
         */
        @Override // p150gi.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
            /*
                Method dump skipped, instruction units count: 214
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.sdk.SdkLandingViewModel.f.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel", f = "SdkLandingViewModel.kt", l = {BR.isAvailable}, m = "fetchMusicUserToken")
    public static final class g extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SdkLandingViewModel f48779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48780b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48782d;

        public g(Continuation<? super g> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f48780b = obj;
            this.f48782d |= Integer.MIN_VALUE;
            return SdkLandingViewModel.this.fetchMusicUserToken(null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1", f = "SdkLandingViewModel.kt", l = {BR.isCloudIdUniversal, BR.isCloudIdUniversal}, m = "invokeSuspend")
    public static final class h extends p150gi.i implements p<G, Continuation<? super Pair<? extends String, ? extends String>>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f48783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f48785c;

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1$storeFront$1", f = "SdkLandingViewModel.kt", l = {BR.isButtonEnabled}, m = "invokeSuspend")
        public static final class a extends p150gi.i implements p<G, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48786a;

            public a() {
                throw null;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super String> continuation) {
                return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f48786a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                    return obj;
                }
                r.b(obj);
                InterfaceC6589a interfaceC6589aH = E.a.h();
                this.f48786a = 1;
                Object objF0 = ((Q) interfaceC6589aH).f0(this);
                return objF0 == aVar ? aVar : objF0;
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1$token$1", f = "SdkLandingViewModel.kt", l = {207}, m = "invokeSuspend")
        public static final class b extends p150gi.i implements p<G, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f48787a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f48788b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f48788b = str;
            }

            @Override // p150gi.a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f48788b, continuation);
            }

            @Override // p308oi.p
            public final Object invoke(G g10, Continuation<? super String> continuation) {
                return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            }

            @Override // p150gi.a
            public final Object invokeSuspend(Object obj) {
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i10 = this.f48787a;
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    this.f48787a = 1;
                    obj = Pb.e.b(new p516zb.r(this.f48788b, null), this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                UserToken userToken = (UserToken) obj;
                if (userToken != null) {
                    return userToken.getMusic_token();
                }
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f48785c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            h hVar = new h(this.f48785c, continuation);
            hVar.f48784b = obj;
            return hVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
            return ((h) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            N n10;
            Object obj2;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f48783a;
            if (i10 != 0) {
                if (i10 == 1) {
                    n10 = (N) this.f48784b;
                    r.b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.f48784b;
                    r.b(obj);
                }
                return new Pair(obj2, obj);
            }
            r.b(obj);
            G g10 = (G) this.f48784b;
            O oA = C1699g.a(g10, null, null, new b(this.f48785c, null), 3);
            O oA2 = C1699g.a(g10, null, null, new a(2, null), 3);
            this.f48784b = oA2;
            this.f48783a = 1;
            Object objO = oA.O(this);
            if (objO != aVar) {
                n10 = oA2;
                obj = objO;
            }
            return aVar;
            this.f48784b = obj;
            this.f48783a = 2;
            Object objL = n10.l(this);
            if (objL != aVar) {
                Object obj3 = obj;
                obj = objL;
                obj2 = obj3;
                return new Pair(obj2, obj);
            }
            return aVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel", f = "SdkLandingViewModel.kt", l = {BR.isExpanded}, m = "isSubscribed")
    public static final class i extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f48789a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f48791c;

        public i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f48789a = obj;
            this.f48791c |= Integer.MIN_VALUE;
            return SdkLandingViewModel.this.isSubscribed(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel", f = "SdkLandingViewModel.kt", l = {BR.height}, m = "signIn")
    public static final class j extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SdkLandingViewModel f48792a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f48793b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f48795d;

        public j(Continuation<? super j> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f48793b = obj;
            this.f48795d |= Integer.MIN_VALUE;
            return SdkLandingViewModel.this.signIn(this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.sdk.SdkLandingViewModel", f = "SdkLandingViewModel.kt", l = {BR.highlightScale, BR.imageHeight, 192}, m = "subscribe")
    public static final class k extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public SdkLandingViewModel f48796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f48797b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public /* synthetic */ Object f48798c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f48800e;

        public k(Continuation<? super k> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f48798c = obj;
            this.f48800e |= Integer.MIN_VALUE;
            return SdkLandingViewModel.this.subscribe(null, this);
        }
    }

    public SdkLandingViewModel() {
        y0 y0VarA = z0.a(new e(0));
        this._state = y0VarA;
        this.state = Q0.f(y0VarA);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchMusicUserToken(String str, Continuation<? super Unit> continuation) throws Throwable {
        g gVar;
        e value;
        e value2;
        e value3;
        e eVar;
        String str2;
        if (continuation instanceof g) {
            gVar = (g) continuation;
            int i10 = gVar.f48782d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f48782d = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(continuation);
            }
        } else {
            gVar = new g(continuation);
        }
        Object objF = gVar.f48780b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = gVar.f48782d;
        if (i11 == 0) {
            r.b(objF);
            if (str == null || str.length() == 0) {
                j0<e> j0Var = this._state;
                do {
                    value = j0Var.getValue();
                } while (!j0Var.compareAndSet(value, e.a(value, false, null, b.TOKEN_FETCH_FAILED, 31)));
                return Unit.f62964a;
            }
            Xj.c cVar = Y.f13596a;
            Xj.b bVar = Xj.b.f26480b;
            h hVar = new h(str, null);
            gVar.f48779a = this;
            gVar.f48782d = 1;
            objF = C1699g.f(bVar, hVar, gVar);
            if (objF == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = gVar.f48779a;
            r.b(objF);
        }
        Pair pair = (Pair) objF;
        CharSequence charSequence = (CharSequence) pair.getFirst();
        if (charSequence != null) {
            charSequence.length();
        }
        String str3 = (String) pair.getFirst();
        if (str3 == null || str3.length() == 0) {
            j0<e> j0Var2 = this._state;
            do {
                value2 = j0Var2.getValue();
            } while (!j0Var2.compareAndSet(value2, e.a(value2, false, null, b.TOKEN_FETCH_FAILED, 31)));
            return Unit.f62964a;
        }
        j0<e> j0Var3 = this._state;
        do {
            value3 = j0Var3.getValue();
            eVar = value3;
            str2 = (String) pair.getSecond();
            if (str2 == null) {
                str2 = "";
            }
        } while (!j0Var3.compareAndSet(value3, e.a(eVar, false, new c(str3, str2), null, 47)));
        return Unit.f62964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isSubscribed(Continuation<? super Boolean> continuation) {
        i iVar;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i10 = iVar.f48791c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f48791c = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        } else {
            iVar = new i(continuation);
        }
        Object objD = iVar.f48789a;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = iVar.f48791c;
        if (i11 == 0) {
            r.b(objD);
            Qb.a aVar2 = Qb.a.f15781a;
            iVar.f48791c = 1;
            aVar2.getClass();
            objD = Qb.a.d(aVar2, true, iVar, 2);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objD);
        }
        SubscriptionStatusMusic music = ((SubscriptionStatus) objD).getMusic();
        String status = music != null ? music.getStatus() : null;
        if (status == null) {
            status = "";
        }
        if (status.length() == 0) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(MusicStatus.INSTANCE.fromString(status, MusicStatus.DISABLED) == MusicStatus.ENABLED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object signIn(Continuation<? super Boolean> continuation) {
        j jVar;
        e value;
        e value2;
        if (continuation instanceof j) {
            jVar = (j) continuation;
            int i10 = jVar.f48795d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                jVar.f48795d = i10 - Integer.MIN_VALUE;
            } else {
                jVar = new j(continuation);
            }
        } else {
            jVar = new j(continuation);
        }
        Object objC = jVar.f48793b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = jVar.f48795d;
        if (i11 == 0) {
            r.b(objC);
            X6.e eVar = X6.e.f25863a;
            g7.b.a aVar2 = g7.b.a.SDK;
            jVar.f48792a = this;
            jVar.f48795d = 1;
            objC = X6.e.c(eVar, aVar2, jVar, 2);
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = jVar.f48792a;
            r.b(objC);
        }
        boolean zBooleanValue = ((Boolean) objC).booleanValue();
        if (zBooleanValue) {
            SingleLiveEventObservable<G7.a> singleLiveEventObservable = StoreListener.f51171a;
            X6.e.f25863a.getClass();
            Error error = (Error) X6.e.f25866d.getValue();
            Objects.toString(error);
            SingleLiveEventObservable<Error> singleLiveEventObservable2 = StoreListener.f51173c;
            if (singleLiveEventObservable2 != null) {
                singleLiveEventObservable2.postEvent(error);
            }
        }
        if (zBooleanValue) {
            j0<e> j0Var = this._state;
            do {
                value = j0Var.getValue();
            } while (!j0Var.compareAndSet(value, e.a(value, false, null, null, 62)));
            return Boolean.TRUE;
        }
        j0<e> j0Var2 = this._state;
        do {
            value2 = j0Var2.getValue();
        } while (!j0Var2.compareAndSet(value2, e.a(value2, false, null, b.SIGN_IN_CANCELLED, 31)));
        return Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b7, code lost:
    
        if (r12 == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object subscribe(java.lang.String r11, kotlin.coroutines.Continuation<? super java.lang.Boolean> r12) {
        /*
            Method dump skipped, instruction units count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.sdk.SdkLandingViewModel.subscribe(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void execute(d request) {
        l.g(request, "request");
        this.request = request;
        InterfaceC1721r0 interfaceC1721r0 = this.job;
        if (interfaceC1721r0 == null || !interfaceC1721r0.isActive()) {
            e value = this._state.getValue();
            if (value.f48774f == null && value.f48773e == null && !value.f48771c) {
                this.job = C1699g.c(c0.a(this), null, null, new f(value, request, this, null), 3);
            } else {
                value.toString();
            }
        }
    }

    public final x0<e> getState() {
        return this.state;
    }

    public final void onConsentResult(boolean granted) {
        e value;
        e value2;
        if (!granted) {
            j0<e> j0Var = this._state;
            do {
                value2 = j0Var.getValue();
            } while (!j0Var.compareAndSet(value2, e.a(value2, false, null, b.CONSENT_DENIED, 27)));
            return;
        }
        j0<e> j0Var2 = this._state;
        do {
            value = j0Var2.getValue();
        } while (!j0Var2.compareAndSet(value, e.a(value, false, null, null, 51)));
        d dVar = this.request;
        if (dVar != null) {
            execute(dVar);
        }
    }

    public final boolean processResult() {
        if (this.resultProcessed) {
            return false;
        }
        this.resultProcessed = true;
        return true;
    }
}
