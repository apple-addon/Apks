package p617e7;

import ai.C8537n;
import ai.C8541r;
import com.apple.android.music.foothill.javanative.ADIInterface;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.accounts.MediaAccount;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.fairplay.IAnisetteProvider;
import com.apple.mediaservices.amskit.fairplay.INativeAnisetteProvider;
import com.apple.mediaservices.amskit.network.EncodeHTTPRequestTask;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p067D1.C0767v;
import p089E1.C0953M;
import p386S8.C5752a;
import p931wb.C24651b;
import p931wb.EnumC24655f;

/* JADX INFO: renamed from: e7.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18248d implements IAnisetteProvider {

    /* JADX INFO: renamed from: e7.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58652a;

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
            f58652a = iArr;
        }
    }

    /* JADX INFO: renamed from: e7.d$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.AnisetteProvider", m24904f = "AnisetteProvider.kt", m24905l = {66}, m24906m = "provisioning")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C18248d f58653a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f58654b;

        /* JADX INFO: renamed from: d */
        public int f58656d;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f58654b = obj;
            this.f58656d |= Integer.MIN_VALUE;
            return C18248d.this.provisioning(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: e7.d$c */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.AnisetteProvider", m24904f = "AnisetteProvider.kt", m24905l = {48}, m24906m = "synchronize")
    public static final class c extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public C18248d f58657a;

        /* JADX INFO: renamed from: b */
        public /* synthetic */ Object f58658b;

        /* JADX INFO: renamed from: d */
        public int f58660d;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f58658b = obj;
            this.f58660d |= Integer.MIN_VALUE;
            return C18248d.this.synchronize(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static EnumC24655f m24256a(EncodeHTTPRequestTask.AnisetteType anisetteType) {
        int i10 = a.f58652a[anisetteType.ordinal()];
        if (i10 == 1) {
            return EnumC24655f.f84097V1;
        }
        if (i10 == 2) {
            return EnumC24655f.V1_5_Allways;
        }
        if (i10 == 3) {
            return EnumC24655f.V1_5_Allways;
        }
        throw new C8537n();
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: eraseProvisioning-4PLdz1A */
    public final Object mo32520eraseProvisioning4PLdz1A(long j10, Continuation<? super Expected<Unit>> continuation) {
        C0953M.m1680u(10, j10);
        ADIInterface.f44327a.getClass();
        new C24651b("RP", new byte[0], j10 == ADIInterface.f44333g ? EnumC24655f.f84098V3 : EnumC24655f.V1_5_Allways).m30682b();
        return Expected.INSTANCE.success(Unit.f64582a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public final Object provisioning(byte[] bArr, MediaAccount mediaAccount, EncodeHTTPRequestTask.AnisetteType anisetteType, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super Expected<Unit>> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f58656d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f58656d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object obj = bVar.f58654b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = bVar.f58656d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            int length = bArr.length;
            C24651b c24651b = new C24651b("SP", bArr, m24256a(anisetteType));
            bVar.f58653a = this;
            bVar.f58656d = 1;
            if (c24651b.m30683c(bVar) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = bVar.f58653a;
            C8541r.m11034b(obj);
        }
        this.getClass();
        return Expected.INSTANCE.success(Unit.f64582a);
    }

    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    /* JADX INFO: renamed from: request-4PLdz1A */
    public final Object mo32521request4PLdz1A(long j10, Continuation<? super Expected<INativeAnisetteProvider.OTPResponse>> continuation) {
        C0953M.m1680u(10, j10);
        C5752a c5752aM16337a = C0767v.m1394e().m26796h().f65954c.m16337a(j10);
        return Expected.INSTANCE.success(new INativeAnisetteProvider.OTPResponse(c5752aM16337a.f19429a, c5752aM16337a.f19430b));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IAnisetteProvider
    public final Object synchronize(byte[] bArr, AccountIdentity accountIdentity, EncodeHTTPRequestTask.AnisetteType anisetteType, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super Expected<Unit>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f58660d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f58660d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.f58658b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = cVar.f58660d;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            int length = bArr.length;
            C24651b c24651b = new C24651b("SM", bArr, m24256a(anisetteType));
            cVar.f58657a = this;
            cVar.f58660d = 1;
            if (c24651b.m30684d(cVar) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            this = cVar.f58657a;
            C8541r.m11034b(obj);
        }
        this.getClass();
        return Expected.INSTANCE.success(Unit.f64582a);
    }
}
