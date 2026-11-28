package p097e7;

import D1.v;
import E1.M;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.fairplay.IAnisetteProvider;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.n;
import p020ai.r;
import p150gi.e;
import p457wb.C6709b;
import p457wb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d implements IAnisetteProvider {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57137a;

        static {
            int[] iArr = new int[EncodeHTTPRequestTask.AnisetteType.values().length];
            try {
                iArr[EncodeHTTPRequestTask.AnisetteType.V1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EncodeHTTPRequestTask.AnisetteType.V1_5.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EncodeHTTPRequestTask.AnisetteType.None.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f57137a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.bootstrapper.amskit.AnisetteProvider", f = "AnisetteProvider.kt", l = {66}, m = "provisioning")
    public static final class b extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f57138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f57139b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57141d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f57139b = obj;
            this.f57141d |= Integer.MIN_VALUE;
            return d.this.provisioning(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.bootstrapper.amskit.AnisetteProvider", f = "AnisetteProvider.kt", l = {48}, m = "synchronize")
    public static final class c extends p150gi.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public d f57142a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ Object f57143b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57145d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f57143b = obj;
            this.f57145d |= Integer.MIN_VALUE;
            return d.this.synchronize(null, null, null, null, null, this);
        }
    }

    public static f a(EncodeHTTPRequestTask.AnisetteType anisetteType) {
        int i10 = a.f57137a[anisetteType.ordinal()];
        if (i10 == 1) {
            return f.f82253V1;
        }
        if (i10 == 2) {
            return f.V1_5_Allways;
        }
        if (i10 == 3) {
            return f.V1_5_Allways;
        }
        throw new n();
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: eraseProvisioning-4PLdz1A */
    public final Object mo215eraseProvisioning4PLdz1A(long j10, Continuation<? super Expected<Unit>> continuation) {
        M.u(10, j10);
        ADIInterface.f43113a.getClass();
        new C6709b("RP", new byte[0], j10 == ADIInterface.f43119g ? f.f82254V3 : f.V1_5_Allways).b();
        return Expected.INSTANCE.success(Unit.f62964a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public final Object provisioning(byte[] bArr, MediaAccount mediaAccount, EncodeHTTPRequestTask.AnisetteType anisetteType, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super Expected<Unit>> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f57141d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f57141d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f57139b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f57141d;
        if (i11 == 0) {
            r.b(obj);
            int length = bArr.length;
            C6709b c6709b = new C6709b("SP", bArr, a(anisetteType));
            bVar.f57138a = this;
            bVar.f57141d = 1;
            if (c6709b.c(bVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = bVar.f57138a;
            r.b(obj);
        }
        this.getClass();
        return Expected.INSTANCE.success(Unit.f62964a);
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: request-4PLdz1A */
    public final Object mo216request4PLdz1A(long j10, Continuation<? super Expected<INativeAnisetteProvider.OTPResponse>> continuation) {
        M.u(10, j10);
        S8.a aVarA = v.e().h().f64312c.a(j10);
        return Expected.INSTANCE.success(new INativeAnisetteProvider.OTPResponse(aVarA.f19182a, aVarA.f19183b));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public final Object synchronize(byte[] bArr, AccountIdentity accountIdentity, EncodeHTTPRequestTask.AnisetteType anisetteType, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super Expected<Unit>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f57145d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f57145d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f57143b;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = cVar.f57145d;
        if (i11 == 0) {
            r.b(obj);
            int length = bArr.length;
            C6709b c6709b = new C6709b("SM", bArr, a(anisetteType));
            cVar.f57142a = this;
            cVar.f57145d = 1;
            if (c6709b.d(cVar) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = cVar.f57142a;
            r.b(obj);
        }
        this.getClass();
        return Expected.INSTANCE.success(Unit.f62964a);
    }
}
