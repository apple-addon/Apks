package p097e7;

import com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider;
import kotlin.coroutines.Continuation;
import p150gi.c;
import p150gi.e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h implements IFairPlayDeviceIdentityProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p301ob.b f57155a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p301ob.b f57156b;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f57157a;

        static {
            int[] iArr = new int[IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.values().length];
            try {
                iArr[IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.Full.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType.Basic.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f57157a = iArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.bootstrapper.amskit.FPDIProvider", f = "FPDIProvider.kt", l = {20, 23}, m = "sign")
    public static final class b extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f57158a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57160c;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            this.f57158a = obj;
            this.f57160c |= Integer.MIN_VALUE;
            return h.this.sign(null, null, null, null, this);
        }
    }

    public h(p301ob.b bVar, p301ob.b bVar2) {
        this.f57155a = bVar;
        this.f57156b = bVar2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r7 == r9) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x006b, code lost:
    
        if (r7 == r9) goto L31;
     */
    @Override // com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object sign(byte[] r5, com.apple.mediaservices.amskit.bag.Bag r6, com.apple.mediaservices.amskit.AndroidBundleInfo r7, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType r8, kotlin.coroutines.Continuation<? super byte[]> r9) throws java.lang.Throwable {
        /*
            r4 = this;
            boolean r6 = r9 instanceof e7.h.b
            if (r6 == 0) goto L13
            r6 = r9
            e7.h$b r6 = (e7.h.b) r6
            int r7 = r6.f57160c
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r7 & r0
            if (r1 == 0) goto L13
            int r7 = r7 - r0
            r6.f57160c = r7
            goto L18
        L13:
            e7.h$b r6 = new e7.h$b
            r6.<init>(r9)
        L18:
            java.lang.Object r7 = r6.f57158a
            fi.a r9 = p129fi.a.COROUTINE_SUSPENDED
            int r0 = r6.f57160c
            java.lang.String r1 = "Empty signature"
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L38
            if (r0 == r3) goto L34
            if (r0 != r2) goto L2c
            p020ai.r.b(r7)
            goto L52
        L2c:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L34:
            p020ai.r.b(r7)
            goto L6e
        L38:
            p020ai.r.b(r7)
            int[] r7 = e7.h.a.f57157a
            int r8 = r8.ordinal()
            r7 = r7[r8]
            if (r7 == r3) goto L63
            if (r7 != r2) goto L5d
            r6.f57160c = r2
            ob.b r4 = r4.f57155a
            java.io.Serializable r7 = r4.b(r5, r6)
            if (r7 != r9) goto L52
            goto L6d
        L52:
            byte[] r7 = (byte[]) r7
            if (r7 == 0) goto L57
            return r7
        L57:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            r4.<init>(r1)
            throw r4
        L5d:
            ai.n r4 = new ai.n
            r4.<init>()
            throw r4
        L63:
            r6.f57160c = r3
            ob.b r4 = r4.f57156b
            java.io.Serializable r7 = r4.b(r5, r6)
            if (r7 != r9) goto L6e
        L6d:
            return r9
        L6e:
            byte[] r7 = (byte[]) r7
            if (r7 == 0) goto L73
            return r7
        L73:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            r4.<init>(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p097e7.h.sign(byte[], com.apple.mediaservices.amskit.bag.Bag, com.apple.mediaservices.amskit.AndroidBundleInfo, com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider$FairPlayDeviceIdentityType, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
