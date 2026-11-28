package p617e7;

import ai.C8541r;
import com.apple.mediaservices.amskit.AndroidBundleInfo;
import com.apple.mediaservices.amskit.bag.Bag;
import com.apple.mediaservices.amskit.fairplay.IMescalProvider;
import com.apple.mediaservices.amskit.fairplay.PrimeReason;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import kotlin.coroutines.Continuation;
import la.C20236f0;
import p796ob.C21172e;

/* JADX INFO: renamed from: e7.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18254j implements IMescalProvider {

    /* JADX INFO: renamed from: a */
    public final C21172e f58679a;

    /* JADX INFO: renamed from: e7.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.MescalProvider", m24904f = "MescalProvider.kt", m24905l = {18}, m24906m = "sign")
    public static final class a extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f58680a;

        /* JADX INFO: renamed from: c */
        public int f58682c;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f58680a = obj;
            this.f58682c |= Integer.MIN_VALUE;
            return C18254j.this.sign((byte[]) null, (Bag) null, (AndroidBundleInfo) null, this);
        }
    }

    /* JADX INFO: renamed from: e7.j$b */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.bootstrapper.amskit.MescalProvider", m24904f = "MescalProvider.kt", m24905l = {24}, m24906m = "sign")
    public static final class b extends AbstractC18775c {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f58683a;

        /* JADX INFO: renamed from: c */
        public int f58685c;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            this.f58683a = obj;
            this.f58685c |= Integer.MIN_VALUE;
            return C18254j.this.sign((PrimeReason) null, (Bag) null, (AndroidBundleInfo) null, this);
        }
    }

    public C18254j(C21172e c21172e) {
        this.f58679a = c21172e;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.apple.mediaservices.amskit.fairplay.IMescalProvider
    public final Object sign(PrimeReason primeReason, Bag bag, AndroidBundleInfo androidBundleInfo, Continuation<? super byte[]> continuation) {
        b bVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f58685c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f58685c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objM27871e = bVar.f58683a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = bVar.f58685c;
        if (i11 == 0) {
            C8541r.m11034b(objM27871e);
            C21172e c21172e = new C21172e(C20236f0.m26744z().m6895b("timeLimited"), C21172e.b.TimeLimited);
            C21172e.a aVar = C21172e.a.AccountCreation;
            bVar.f58685c = 1;
            objM27871e = c21172e.m27871e(aVar, new byte[0], bVar);
            if (objM27871e == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM27871e);
        }
        byte[] bArr = (byte[]) objM27871e;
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
            int i10 = aVar.f58682c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f58682c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object objM27873g = aVar.f58680a;
        Object obj = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = aVar.f58682c;
        if (i11 == 0) {
            C8541r.m11034b(objM27873g);
            aVar.f58682c = 1;
            objM27873g = this.f58679a.m27873g(bArr, aVar);
            if (objM27873g == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(objM27873g);
        }
        byte[] bArr2 = (byte[]) objM27873g;
        if (bArr2 != null) {
            return bArr2;
        }
        throw new RuntimeException("Mescal sign failed");
    }
}
