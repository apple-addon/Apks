package com.apple.android.music.sdk;

import ai.C8541r;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9161c0;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.model.subscription.MusicStatus;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.Error;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatusMusic;
import com.apple.android.music.storeapi.model.responses.UserToken;
import com.apple.android.music.utils.StoreListener;
import com.apple.android.music.viewmodel.SingleLiveEventObservable;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p087E.C0911a;
import p118F9.C1364j;
import p137G7.C1573a;
import p195J3.C2446B;
import p195J3.C2501h;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p292Nj.InterfaceC4066N;
import p292Nj.InterfaceC4124r0;
import p326Pb.C4603e;
import p347Qb.C4777a;
import p347Qb.EnumC4783g;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4871j0;
import p355Qj.InterfaceC4899x0;
import p484X6.C7680e;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p655g7.C18684b;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;
import p929w9.C24445Q;
import p929w9.InterfaceC24474a;
import p994zb.C25790r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 '2\u00020\u0001:\u0005()*+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u0005\u0010\u0006J\u001a\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u0082@¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\u0004H\u0082@¢\u0006\u0004\b\u000e\u0010\u0006J\r\u0010\u000f\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00190\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0018\u0010\"\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010$R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006-"}, m26487d2 = {"Lcom/apple/android/music/sdk/SdkLandingViewModel;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "signIn", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "buyParams", "subscribe", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "developerToken", "", "fetchMusicUserToken", "isSubscribed", "processResult", "()Z", "Lcom/apple/android/music/sdk/SdkLandingViewModel$d;", "request", "execute", "(Lcom/apple/android/music/sdk/SdkLandingViewModel$d;)V", "granted", "onConsentResult", "(Z)V", "LQj/j0;", "Lcom/apple/android/music/sdk/SdkLandingViewModel$e;", "_state", "LQj/j0;", "LQj/x0;", "state", "LQj/x0;", "getState", "()LQj/x0;", "LNj/r0;", "job", "LNj/r0;", "Lcom/apple/android/music/sdk/SdkLandingViewModel$d;", "resultProcessed", "Z", "Companion", CarrierLinkQueryParameters.ADAM_ID, "b", "c", "e", "d", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class SdkLandingViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private static final String TAG = "SdkLandingViewModel";
    private final InterfaceC4871j0<C14634e> _state;
    private InterfaceC4124r0 job;
    private C14633d request;
    private boolean resultProcessed;
    private final InterfaceC4899x0<C14634e> state;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class EnumC14631b {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ EnumC14631b[] $VALUES;
        public static final EnumC14631b CONSENT_DENIED;
        public static final EnumC14631b NO_SUBSCRIPTION;
        public static final EnumC14631b SIGN_IN_CANCELLED;
        public static final EnumC14631b TOKEN_FETCH_FAILED;

        static {
            EnumC14631b enumC14631b = new EnumC14631b("SIGN_IN_CANCELLED", 0);
            SIGN_IN_CANCELLED = enumC14631b;
            EnumC14631b enumC14631b2 = new EnumC14631b("NO_SUBSCRIPTION", 1);
            NO_SUBSCRIPTION = enumC14631b2;
            EnumC14631b enumC14631b3 = new EnumC14631b("CONSENT_DENIED", 2);
            CONSENT_DENIED = enumC14631b3;
            EnumC14631b enumC14631b4 = new EnumC14631b("TOKEN_FETCH_FAILED", 3);
            TOKEN_FETCH_FAILED = enumC14631b4;
            EnumC14631b[] enumC14631bArr = {enumC14631b, enumC14631b2, enumC14631b3, enumC14631b4};
            $VALUES = enumC14631bArr;
            $ENTRIES = C17167h0.m21477e(enumC14631bArr);
        }

        public EnumC14631b() {
            throw null;
        }

        public static EnumC14631b valueOf(String str) {
            return (EnumC14631b) Enum.valueOf(EnumC14631b.class, str);
        }

        public static EnumC14631b[] values() {
            return (EnumC14631b[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14632c {

        /* JADX INFO: renamed from: a */
        public final String f50127a;

        /* JADX INFO: renamed from: b */
        public final String f50128b;

        public C14632c(String token, String str) {
            C19981l.m26525g(token, "token");
            this.f50127a = token;
            this.f50128b = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14632c)) {
                return false;
            }
            C14632c c14632c = (C14632c) obj;
            return C19981l.m26521c(this.f50127a, c14632c.f50127a) && C19981l.m26521c(this.f50128b, c14632c.f50128b);
        }

        public final int hashCode() {
            return this.f50128b.hashCode() + (this.f50127a.hashCode() * 31);
        }

        public final String toString() {
            return C2446B.m3847a(new StringBuilder("MusicUserToken(token=***, storeFront="), this.f50128b, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14633d {

        /* JADX INFO: renamed from: a */
        public final String f50129a;

        /* JADX INFO: renamed from: b */
        public final String f50130b;

        /* JADX INFO: renamed from: c */
        public final boolean f50131c;

        public C14633d(String str, String str2, boolean z10) {
            this.f50129a = str;
            this.f50130b = str2;
            this.f50131c = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14633d)) {
                return false;
            }
            C14633d c14633d = (C14633d) obj;
            return C19981l.m26521c(this.f50129a, c14633d.f50129a) && C19981l.m26521c(this.f50130b, c14633d.f50130b) && this.f50131c == c14633d.f50131c;
        }

        public final int hashCode() {
            String str = this.f50129a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f50130b;
            return Boolean.hashCode(this.f50131c) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Request(developerToken=");
            sb2.append(this.f50129a);
            sb2.append(", buyParams=");
            sb2.append(this.f50130b);
            sb2.append(", isTrustedApp=");
            return C2501h.m3991b(sb2, this.f50131c, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C14634e {

        /* JADX INFO: renamed from: a */
        public final boolean f50132a;

        /* JADX INFO: renamed from: b */
        public final boolean f50133b;

        /* JADX INFO: renamed from: c */
        public final boolean f50134c;

        /* JADX INFO: renamed from: d */
        public final boolean f50135d;

        /* JADX INFO: renamed from: e */
        public final C14632c f50136e;

        /* JADX INFO: renamed from: f */
        public final EnumC14631b f50137f;

        public C14634e() {
            this(0);
        }

        /* JADX INFO: renamed from: a */
        public static C14634e m18870a(C14634e c14634e, boolean z10, C14632c c14632c, EnumC14631b enumC14631b, int i10) {
            boolean z11 = (i10 & 1) != 0 ? c14634e.f50132a : true;
            boolean z12 = (i10 & 2) != 0 ? c14634e.f50133b : true;
            if ((i10 & 4) != 0) {
                z10 = c14634e.f50134c;
            }
            boolean z13 = z10;
            boolean z14 = (i10 & 8) != 0 ? c14634e.f50135d : true;
            if ((i10 & 16) != 0) {
                c14632c = c14634e.f50136e;
            }
            C14632c c14632c2 = c14632c;
            if ((i10 & 32) != 0) {
                enumC14631b = c14634e.f50137f;
            }
            c14634e.getClass();
            return new C14634e(z11, z12, z13, z14, c14632c2, enumC14631b);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C14634e)) {
                return false;
            }
            C14634e c14634e = (C14634e) obj;
            return this.f50132a == c14634e.f50132a && this.f50133b == c14634e.f50133b && this.f50134c == c14634e.f50134c && this.f50135d == c14634e.f50135d && C19981l.m26521c(this.f50136e, c14634e.f50136e) && this.f50137f == c14634e.f50137f;
        }

        public final int hashCode() {
            int iM2296b = C1364j.m2296b(C1364j.m2296b(C1364j.m2296b(Boolean.hashCode(this.f50132a) * 31, 31, this.f50133b), 31, this.f50134c), 31, this.f50135d);
            C14632c c14632c = this.f50136e;
            int iHashCode = (iM2296b + (c14632c == null ? 0 : c14632c.hashCode())) * 31;
            EnumC14631b enumC14631b = this.f50137f;
            return iHashCode + (enumC14631b != null ? enumC14631b.hashCode() : 0);
        }

        public final String toString() {
            return "State(signedIn=" + this.f50132a + ", subscribed=" + this.f50133b + ", consentRequired=" + this.f50134c + ", consentGranted=" + this.f50135d + ", token=" + this.f50136e + ", failure=" + this.f50137f + ")";
        }

        public /* synthetic */ C14634e(int i10) {
            this(false, false, false, false, null, null);
        }

        public C14634e(boolean z10, boolean z11, boolean z12, boolean z13, C14632c c14632c, EnumC14631b enumC14631b) {
            this.f50132a = z10;
            this.f50133b = z11;
            this.f50134c = z12;
            this.f50135d = z13;
            this.f50136e = c14632c;
            this.f50137f = enumC14631b;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$f */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SdkLandingViewModel$execute$1", m24904f = "SdkLandingViewModel.kt", m24905l = {126, 127, 132}, m24906m = "invokeSuspend")
    public static final class C14635f extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50138a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C14634e f50139b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ C14633d f50140c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SdkLandingViewModel f50141d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14635f(C14634e c14634e, C14633d c14633d, SdkLandingViewModel sdkLandingViewModel, Continuation<? super C14635f> continuation) {
            super(2, continuation);
            this.f50139b = c14634e;
            this.f50140c = c14633d;
            this.f50141d = sdkLandingViewModel;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C14635f(this.f50139b, this.f50140c, this.f50141d, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((C14635f) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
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
        @Override // gi.AbstractC18773a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50138a;
            C14633d c14633d = this.f50140c;
            SdkLandingViewModel sdkLandingViewModel = this.f50141d;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        C8541r.m11034b(obj);
                    } else if (i10 == 2) {
                        C8541r.m11034b(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            return Unit.f64582a;
                        }
                        if (c14633d.f50131c && !((C14634e) sdkLandingViewModel._state.getValue()).f50135d) {
                            InterfaceC4871j0 interfaceC4871j0 = sdkLandingViewModel._state;
                            do {
                                value2 = interfaceC4871j0.getValue();
                            } while (!interfaceC4871j0.compareAndSet(value2, C14634e.m18870a((C14634e) value2, true, null, null, 59)));
                            return Unit.f64582a;
                        }
                        String str = c14633d.f50129a;
                        this.f50138a = 3;
                    } else {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        C8541r.m11034b(obj);
                    }
                    return Unit.f64582a;
                }
                C8541r.m11034b(obj);
                String unused = SdkLandingViewModel.TAG;
                Objects.toString(this.f50139b);
                if (!((C14634e) sdkLandingViewModel._state.getValue()).f50132a) {
                    this.f50138a = 1;
                    obj = sdkLandingViewModel.signIn(this);
                    if (obj == enumC18475a) {
                    }
                } else if (((C14634e) sdkLandingViewModel._state.getValue()).f50133b) {
                    if (c14633d.f50131c) {
                    }
                    String str2 = c14633d.f50129a;
                    this.f50138a = 3;
                } else {
                    String str3 = c14633d.f50130b;
                    this.f50138a = 2;
                    obj = sdkLandingViewModel.subscribe(str3, this);
                    if (obj == enumC18475a) {
                        if (!((Boolean) obj).booleanValue()) {
                            return Unit.f64582a;
                        }
                        if (c14633d.f50131c) {
                        }
                        String str4 = c14633d.f50129a;
                        this.f50138a = 3;
                    }
                }
                return enumC18475a;
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.f64582a;
                }
                if (((C14634e) sdkLandingViewModel._state.getValue()).f50133b) {
                    String str5 = c14633d.f50130b;
                    this.f50138a = 2;
                    obj = sdkLandingViewModel.subscribe(str5, this);
                    if (obj == enumC18475a) {
                        if (!((Boolean) obj).booleanValue()) {
                            return Unit.f64582a;
                        }
                        if (c14633d.f50131c) {
                        }
                        String str6 = c14633d.f50129a;
                        this.f50138a = 3;
                    }
                } else {
                    if (c14633d.f50131c) {
                    }
                    String str7 = c14633d.f50129a;
                    this.f50138a = 3;
                }
                return enumC18475a;
            } catch (CancellationException e10) {
                String unused2 = SdkLandingViewModel.TAG;
                throw e10;
            } catch (Exception unused3) {
                String unused4 = SdkLandingViewModel.TAG;
                InterfaceC4871j0 interfaceC4871j1 = sdkLandingViewModel._state;
                do {
                    value = interfaceC4871j1.getValue();
                } while (!interfaceC4871j1.compareAndSet(value, C14634e.m18870a((C14634e) value, false, null, EnumC14631b.TOKEN_FETCH_FAILED, 31)));
            }
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$g */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SdkLandingViewModel", m24904f = "SdkLandingViewModel.kt", m24905l = {C13449BR.isAvailable}, m24906m = "fetchMusicUserToken")
    public static final class C14636g extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public SdkLandingViewModel f50142a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f50143b;

        /* JADX INFO: renamed from: d */
        public int f50145d;

        public C14636g(Continuation<? super C14636g> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f50143b = obj;
            this.f50145d |= Integer.MIN_VALUE;
            return SdkLandingViewModel.this.fetchMusicUserToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$h */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1", m24904f = "SdkLandingViewModel.kt", m24905l = {C13449BR.isCloudIdUniversal, C13449BR.isCloudIdUniversal}, m24906m = "invokeSuspend")
    public static final class C14637h extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Pair<? extends String, ? extends String>>, Object> {

        /* JADX INFO: renamed from: a */
        public int f50146a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f50147b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ String f50148c;

        /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$h$a */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1$storeFront$1", m24904f = "SdkLandingViewModel.kt", m24905l = {C13449BR.isButtonEnabled}, m24906m = "invokeSuspend")
        public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: a */
            public int f50149a;

            public a() {
                throw null;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(2, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
                return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f50149a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                    return obj;
                }
                C8541r.m11034b(obj);
                InterfaceC24474a interfaceC24474aM1576h = C0911a.m1576h();
                this.f50149a = 1;
                Object objMo30609f0 = ((C24445Q) interfaceC24474aM1576h).mo30609f0(this);
                return objMo30609f0 == enumC18475a ? enumC18475a : objMo30609f0;
            }
        }

        /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$h$b */
        /* JADX INFO: compiled from: MusicApp */
        @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SdkLandingViewModel$fetchMusicUserToken$tokenFetched$1$token$1", m24904f = "SdkLandingViewModel.kt", m24905l = {207}, m24906m = "invokeSuspend")
        public static final class b extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {

            /* JADX INFO: renamed from: a */
            public int f50150a;

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ String f50151b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f50151b = str;
            }

            @Override // gi.AbstractC18773a
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f50151b, continuation);
            }

            @Override // p803oi.InterfaceC21237p
            public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
                return ((b) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            }

            @Override // gi.AbstractC18773a
            public final Object invokeSuspend(Object obj) {
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i10 = this.f50150a;
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C0767v.m1394e();
                    this.f50150a = 1;
                    obj = C4603e.m6901b(new C25790r(this.f50151b, null), this);
                    if (obj == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
                UserToken userToken = (UserToken) obj;
                if (userToken != null) {
                    return userToken.getMusic_token();
                }
                return null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C14637h(String str, Continuation<? super C14637h> continuation) {
            super(2, continuation);
            this.f50148c = str;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C14637h c14637h = new C14637h(this.f50148c, continuation);
            c14637h.f50147b = obj;
            return c14637h;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Pair<? extends String, ? extends String>> continuation) {
            return ((C14637h) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC4066N interfaceC4066N;
            Object obj2;
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f50146a;
            if (i10 != 0) {
                if (i10 == 1) {
                    interfaceC4066N = (InterfaceC4066N) this.f50147b;
                    C8541r.m11034b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj2 = this.f50147b;
                    C8541r.m11034b(obj);
                }
                return new Pair(obj2, obj);
            }
            C8541r.m11034b(obj);
            InterfaceC4052G interfaceC4052G = (InterfaceC4052G) this.f50147b;
            C4068O c4068oM6219a = C4101g.m6219a(interfaceC4052G, null, null, new b(this.f50148c, null), 3);
            C4068O c4068oM6219a2 = C4101g.m6219a(interfaceC4052G, null, null, new a(2, null), 3);
            this.f50147b = c4068oM6219a2;
            this.f50146a = 1;
            Object objM6278O = c4068oM6219a.m6278O(this);
            if (objM6278O != enumC18475a) {
                interfaceC4066N = c4068oM6219a2;
                obj = objM6278O;
            }
            return enumC18475a;
            this.f50147b = obj;
            this.f50146a = 2;
            Object objMo6171l = interfaceC4066N.mo6171l(this);
            if (objMo6171l != enumC18475a) {
                Object obj3 = obj;
                obj = objMo6171l;
                obj2 = obj3;
                return new Pair(obj2, obj);
            }
            return enumC18475a;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$i */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SdkLandingViewModel", m24904f = "SdkLandingViewModel.kt", m24905l = {C13449BR.isExpanded}, m24906m = "isSubscribed")
    public static final class C14638i extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f50152a;

        /* JADX INFO: renamed from: c */
        public int f50154c;

        public C14638i(Continuation<? super C14638i> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f50152a = obj;
            this.f50154c |= Integer.MIN_VALUE;
            return SdkLandingViewModel.this.isSubscribed(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$j */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SdkLandingViewModel", m24904f = "SdkLandingViewModel.kt", m24905l = {C13449BR.height}, m24906m = "signIn")
    public static final class C14639j extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public SdkLandingViewModel f50155a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f50156b;

        /* JADX INFO: renamed from: d */
        public int f50158d;

        public C14639j(Continuation<? super C14639j> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f50156b = obj;
            this.f50158d |= Integer.MIN_VALUE;
            return SdkLandingViewModel.this.signIn(this);
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.sdk.SdkLandingViewModel$k */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.sdk.SdkLandingViewModel", m24904f = "SdkLandingViewModel.kt", m24905l = {C13449BR.highlightScale, C13449BR.imageHeight, 192}, m24906m = "subscribe")
    public static final class C14640k extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public SdkLandingViewModel f50159a;

        /* JADX INFO: renamed from: b */
        public String f50160b;

        /* JADX INFO: renamed from: c */
        public /* synthetic */ Object f50161c;

        /* JADX INFO: renamed from: e */
        public int f50163e;

        public C14640k(Continuation<? super C14640k> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f50161c = obj;
            this.f50163e |= Integer.MIN_VALUE;
            return SdkLandingViewModel.this.subscribe(null, this);
        }
    }

    public SdkLandingViewModel() {
        C4901y0 c4901y0M7132a = C4903z0.m7132a(new C14634e(0));
        this._state = c4901y0M7132a;
        this.state = C12947Q0.m16676f(c4901y0M7132a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object fetchMusicUserToken(String str, Continuation<? super Unit> continuation) throws Throwable {
        C14636g c14636g;
        C14634e value;
        C14634e value2;
        C14634e value3;
        C14634e c14634e;
        String str2;
        if (continuation instanceof C14636g) {
            c14636g = (C14636g) continuation;
            int i10 = c14636g.f50145d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14636g.f50145d = i10 - Integer.MIN_VALUE;
            } else {
                c14636g = new C14636g(continuation);
            }
        } else {
            c14636g = new C14636g(continuation);
        }
        Object objM6224f = c14636g.f50143b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14636g.f50145d;
        if (i11 == 0) {
            C8541r.m11034b(objM6224f);
            if (str == null || str.length() == 0) {
                InterfaceC4871j0<C14634e> interfaceC4871j0 = this._state;
                do {
                    value = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value, C14634e.m18870a(value, false, null, EnumC14631b.TOKEN_FETCH_FAILED, 31)));
                return Unit.f64582a;
            }
            C7858c c7858c = C4087Y.f13770a;
            ExecutorC7857b executorC7857b = ExecutorC7857b.f26834b;
            C14637h c14637h = new C14637h(str, null);
            c14636g.f50142a = this;
            c14636g.f50145d = 1;
            objM6224f = C4101g.m6224f(executorC7857b, c14637h, c14636g);
            if (objM6224f == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c14636g.f50142a;
            C8541r.m11034b(objM6224f);
        }
        Pair pair = (Pair) objM6224f;
        CharSequence charSequence = (CharSequence) pair.getFirst();
        if (charSequence != null) {
            charSequence.length();
        }
        String str3 = (String) pair.getFirst();
        if (str3 == null || str3.length() == 0) {
            InterfaceC4871j0<C14634e> interfaceC4871j1 = this._state;
            do {
                value2 = interfaceC4871j1.getValue();
            } while (!interfaceC4871j1.compareAndSet(value2, C14634e.m18870a(value2, false, null, EnumC14631b.TOKEN_FETCH_FAILED, 31)));
            return Unit.f64582a;
        }
        InterfaceC4871j0<C14634e> interfaceC4871j2 = this._state;
        do {
            value3 = interfaceC4871j2.getValue();
            c14634e = value3;
            str2 = (String) pair.getSecond();
            if (str2 == null) {
                str2 = "";
            }
        } while (!interfaceC4871j2.compareAndSet(value3, C14634e.m18870a(c14634e, false, new C14632c(str3, str2), null, 47)));
        return Unit.f64582a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object isSubscribed(Continuation<? super Boolean> continuation) {
        C14638i c14638i;
        if (continuation instanceof C14638i) {
            c14638i = (C14638i) continuation;
            int i10 = c14638i.f50154c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14638i.f50154c = i10 - Integer.MIN_VALUE;
            } else {
                c14638i = new C14638i(continuation);
            }
        } else {
            c14638i = new C14638i(continuation);
        }
        Object objM7050d = c14638i.f50152a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14638i.f50154c;
        if (i11 == 0) {
            C8541r.m11034b(objM7050d);
            C4777a c4777a = C4777a.f15977a;
            c14638i.f50154c = 1;
            c4777a.getClass();
            objM7050d = C4777a.m7050d(c4777a, true, c14638i, 2);
            if (objM7050d == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM7050d);
        }
        SubscriptionStatusMusic music = ((SubscriptionStatus) objM7050d).getMusic();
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
        C14639j c14639j;
        C14634e value;
        C14634e value2;
        if (continuation instanceof C14639j) {
            c14639j = (C14639j) continuation;
            int i10 = c14639j.f50158d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14639j.f50158d = i10 - Integer.MIN_VALUE;
            } else {
                c14639j = new C14639j(continuation);
            }
        } else {
            c14639j = new C14639j(continuation);
        }
        Object objM10212c = c14639j.f50156b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14639j.f50158d;
        if (i11 == 0) {
            C8541r.m11034b(objM10212c);
            C7680e c7680e = C7680e.f26212a;
            C18684b.a aVar = C18684b.a.SDK;
            c14639j.f50155a = this;
            c14639j.f50158d = 1;
            objM10212c = C7680e.m10212c(c7680e, aVar, c14639j, 2);
            if (objM10212c == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c14639j.f50155a;
            C8541r.m11034b(objM10212c);
        }
        boolean zBooleanValue = ((Boolean) objM10212c).booleanValue();
        if (zBooleanValue) {
            SingleLiveEventObservable<C1573a> singleLiveEventObservable = StoreListener.f52551a;
            C7680e.f26212a.getClass();
            Error error = (Error) C7680e.f26215d.getValue();
            Objects.toString(error);
            SingleLiveEventObservable<Error> singleLiveEventObservable2 = StoreListener.f52553c;
            if (singleLiveEventObservable2 != null) {
                singleLiveEventObservable2.postEvent(error);
            }
        }
        if (zBooleanValue) {
            InterfaceC4871j0<C14634e> interfaceC4871j0 = this._state;
            do {
                value = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value, C14634e.m18870a(value, false, null, null, 62)));
            return Boolean.TRUE;
        }
        InterfaceC4871j0<C14634e> interfaceC4871j1 = this._state;
        do {
            value2 = interfaceC4871j1.getValue();
        } while (!interfaceC4871j1.compareAndSet(value2, C14634e.m18870a(value2, false, null, EnumC14631b.SIGN_IN_CANCELLED, 31)));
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
    */
    public final Object subscribe(String str, Continuation<? super Boolean> continuation) {
        C14640k c14640k;
        C14634e value;
        C14634e value2;
        EnumC4783g enumC4783g;
        InterfaceC4871j0<C14634e> interfaceC4871j0;
        C14634e value3;
        C14634e value4;
        if (continuation instanceof C14640k) {
            c14640k = (C14640k) continuation;
            int i10 = c14640k.f50163e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c14640k.f50163e = i10 - Integer.MIN_VALUE;
            } else {
                c14640k = new C14640k(continuation);
            }
        } else {
            c14640k = new C14640k(continuation);
        }
        Object objIsSubscribed = c14640k.f50161c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c14640k.f50163e;
        if (i11 == 0) {
            C8541r.m11034b(objIsSubscribed);
            c14640k.f50159a = this;
            c14640k.f50160b = str;
            c14640k.f50163e = 1;
            objIsSubscribed = isSubscribed(c14640k);
            if (objIsSubscribed != enumC18475a) {
            }
            return enumC18475a;
        }
        if (i11 == 1) {
            str = c14640k.f50160b;
            this = c14640k.f50159a;
            C8541r.m11034b(objIsSubscribed);
        } else {
            if (i11 == 2) {
                this = c14640k.f50159a;
                C8541r.m11034b(objIsSubscribed);
                enumC4783g = (EnumC4783g) objIsSubscribed;
                Objects.toString(enumC4783g);
                if (enumC4783g != EnumC4783g.SUCCESS) {
                    c14640k.f50159a = this;
                    c14640k.f50163e = 3;
                    objIsSubscribed = this.isSubscribed(c14640k);
                }
                interfaceC4871j0 = this._state;
                do {
                    value3 = interfaceC4871j0.getValue();
                } while (!interfaceC4871j0.compareAndSet(value3, C14634e.m18870a(value3, false, null, null, 61)));
                return Boolean.TRUE;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = c14640k.f50159a;
            C8541r.m11034b(objIsSubscribed);
        }
        if (!((Boolean) objIsSubscribed).booleanValue()) {
            InterfaceC4871j0<C14634e> interfaceC4871j1 = this._state;
            do {
                value4 = interfaceC4871j1.getValue();
            } while (!interfaceC4871j1.compareAndSet(value4, C14634e.m18870a(value4, false, null, EnumC14631b.NO_SUBSCRIPTION, 31)));
            return Boolean.FALSE;
        }
        interfaceC4871j0 = this._state;
        do {
            value3 = interfaceC4871j0.getValue();
        } while (!interfaceC4871j0.compareAndSet(value3, C14634e.m18870a(value3, false, null, null, 61)));
        return Boolean.TRUE;
        if (((Boolean) objIsSubscribed).booleanValue()) {
            InterfaceC4871j0<C14634e> interfaceC4871j2 = this._state;
            do {
                value2 = interfaceC4871j2.getValue();
            } while (!interfaceC4871j2.compareAndSet(value2, C14634e.m18870a(value2, false, null, null, 61)));
            return Boolean.TRUE;
        }
        if (str == null) {
            InterfaceC4871j0<C14634e> interfaceC4871j3 = this._state;
            do {
                value = interfaceC4871j3.getValue();
            } while (!interfaceC4871j3.compareAndSet(value, C14634e.m18870a(value, false, null, EnumC14631b.NO_SUBSCRIPTION, 31)));
            return Boolean.FALSE;
        }
        C4777a c4777a = C4777a.f15977a;
        c14640k.f50159a = this;
        c14640k.f50160b = null;
        c14640k.f50163e = 2;
        c4777a.getClass();
        objIsSubscribed = C4777a.m7058l(str, c14640k);
        if (objIsSubscribed != enumC18475a) {
            enumC4783g = (EnumC4783g) objIsSubscribed;
            Objects.toString(enumC4783g);
            if (enumC4783g != EnumC4783g.SUCCESS) {
                c14640k.f50159a = this;
                c14640k.f50163e = 3;
                objIsSubscribed = this.isSubscribed(c14640k);
            }
            interfaceC4871j0 = this._state;
            do {
                value3 = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value3, C14634e.m18870a(value3, false, null, null, 61)));
            return Boolean.TRUE;
        }
        return enumC18475a;
    }

    public final void execute(C14633d request) {
        C19981l.m26525g(request, "request");
        this.request = request;
        InterfaceC4124r0 interfaceC4124r0 = this.job;
        if (interfaceC4124r0 == null || !interfaceC4124r0.isActive()) {
            C14634e value = this._state.getValue();
            if (value.f50137f == null && value.f50136e == null && !value.f50134c) {
                this.job = C4101g.m6221c(C9161c0.m12808a(this), null, null, new C14635f(value, request, this, null), 3);
            } else {
                value.toString();
            }
        }
    }

    public final InterfaceC4899x0<C14634e> getState() {
        return this.state;
    }

    public final void onConsentResult(boolean granted) {
        C14634e value;
        C14634e value2;
        if (!granted) {
            InterfaceC4871j0<C14634e> interfaceC4871j0 = this._state;
            do {
                value2 = interfaceC4871j0.getValue();
            } while (!interfaceC4871j0.compareAndSet(value2, C14634e.m18870a(value2, false, null, EnumC14631b.CONSENT_DENIED, 27)));
            return;
        }
        InterfaceC4871j0<C14634e> interfaceC4871j1 = this._state;
        do {
            value = interfaceC4871j1.getValue();
        } while (!interfaceC4871j1.compareAndSet(value, C14634e.m18870a(value, false, null, null, 51)));
        C14633d c14633d = this.request;
        if (c14633d != null) {
            execute(c14633d);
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
