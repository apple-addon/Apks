package p617e7;

import ai.C8537n;
import ai.C8541r;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.fairplay.IFairPlayDeviceIdentityProvider;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import p796ob.C21169b;

/* JADX INFO: renamed from: e7.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18252h implements IFairPlayDeviceIdentityProvider {

    /* JADX INFO: renamed from: a */
    public final C21169b f58670a;

    /* JADX INFO: renamed from: b */
    public final C21169b f58671b;

    /* JADX INFO: renamed from: e7.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f58672a;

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
            f58672a = iArr;
        }
    }

    /* JADX INFO: renamed from: e7.h$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.FPDIProvider", m24904f = "FPDIProvider.kt", m24905l = {20, 23}, m24906m = "sign")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f58673a;

        /* JADX INFO: renamed from: c */
        public int f58675c;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f58673a = obj;
            this.f58675c |= Integer.MIN_VALUE;
            return C18252h.this.sign(null, null, null, null, this);
        }
    }

    public C18252h(C21169b c21169b, C21169b c21169b2) {
        this.f58670a = c21169b;
        this.f58671b = c21169b2;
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
    */
    public final Object sign(byte[] bArr, Bag bag, AndroidBundleInfo androidBundleInfo, IFairPlayDeviceIdentityProvider.FairPlayDeviceIdentityType fairPlayDeviceIdentityType, Continuation<? super byte[]> continuation) throws Throwable {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f58675c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f58675c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM27864b = bVar.f58673a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = bVar.f58675c;
        if (i11 == 0) {
            C8541r.m11034b(objM27864b);
            int i12 = a.f58672a[fairPlayDeviceIdentityType.ordinal()];
            if (i12 == 1) {
                bVar.f58675c = 1;
                objM27864b = this.f58671b.m27864b(bArr, bVar);
            } else {
                if (i12 != 2) {
                    throw new C8537n();
                }
                bVar.f58675c = 2;
                objM27864b = this.f58670a.m27864b(bArr, bVar);
            }
            return obj;
        }
        if (i11 == 1) {
            C8541r.m11034b(objM27864b);
            byte[] bArr2 = (byte[]) objM27864b;
            if (bArr2 != null) {
                return bArr2;
            }
            throw new RuntimeException("Empty signature");
        }
        if (i11 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objM27864b);
        byte[] bArr3 = (byte[]) objM27864b;
        if (bArr3 != null) {
            return bArr3;
        }
        throw new RuntimeException("Empty signature");
    }
}
