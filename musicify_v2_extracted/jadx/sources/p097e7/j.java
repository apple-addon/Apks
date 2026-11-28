package p097e7;

import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.fairplay.IMescalProvider;
import com.apple.mediaservices.amskit.fairplay.PrimeReason;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.c;
import p242la.C5335f0;
import p301ob.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements IMescalProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f57164a;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.MescalProvider", f = "MescalProvider.kt", l = {18}, m = "sign")
    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f57165a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57167c;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f57165a = obj;
            this.f57167c |= Integer.MIN_VALUE;
            return j.this.sign((byte[]) null, (Bag) null, (AndroidBundleInfo) null, this);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.bootstrapper.amskit.MescalProvider", f = "MescalProvider.kt", l = {24}, m = "sign")
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f57168a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57170c;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f57168a = obj;
            this.f57170c |= Integer.MIN_VALUE;
            return j.this.sign((PrimeReason) null, (Bag) null, (AndroidBundleInfo) null, this);
        }
    }

    public j(e eVar) {
        this.f57164a = eVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public final Object sign(PrimeReason primeReason, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super byte[]> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f57170c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f57170c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objE = bVar.f57168a;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = bVar.f57170c;
        if (i11 == 0) {
            r.b(objE);
            e eVar = new e(C5335f0.z().b("timeLimited"), e.b.TimeLimited);
            e.a aVar = e.a.AccountCreation;
            bVar.f57170c = 1;
            objE = eVar.e(aVar, new byte[0], bVar);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objE);
        }
        byte[] bArr = (byte[]) objE;
        if (bArr != null) {
            return bArr;
        }
        throw new RuntimeException("Mescal sign failed");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public final Object sign(byte[] bArr, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super byte[]> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f57167c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f57167c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objG = aVar.f57165a;
        Object obj = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = aVar.f57167c;
        if (i11 == 0) {
            r.b(objG);
            aVar.f57167c = 1;
            objG = this.f57164a.g(bArr, aVar);
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objG);
        }
        byte[] bArr2 = (byte[]) objG;
        if (bArr2 != null) {
            return bArr2;
        }
        throw new RuntimeException("Mescal sign failed");
    }
}
