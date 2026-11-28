package androidx.compose.ui.platform;

import Ck.q0;
import F.B;
import F.C1104l;
import F.H;
import androidx.lifecycle.b0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import p506z0.InterfaceC6968f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u0003R \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "viewId", "Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;", "getOrCreateRetainedValuesStoreEntry", "(I)Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;", "", "onCleared", "LF/B;", "LF/H;", "scopes", "LF/B;", "b", CarrierLinkQueryParameters.ADAM_ID, "ui"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class LifecycleRetainedValuesStoreOwner extends b0 {
    public static final int $stable = 8;
    private final B<H<b>> scopes;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        InterfaceC6968f a(c cVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final q0 f29992a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q0 f29993b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f29994c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public InterfaceC6968f f29995d;

        public b() {
            q0 q0Var = new q0();
            this.f29992a = q0Var;
            this.f29993b = q0Var;
        }
    }

    public LifecycleRetainedValuesStoreOwner() {
        B b10 = C1104l.f3644a;
        this.scopes = new B<>();
    }

    public final b getOrCreateRetainedValuesStoreEntry(int viewId) {
        Object obj;
        B<H<b>> b10 = this.scopes;
        H<b> hB = b10.b(viewId);
        if (hB == null) {
            hB = new H<>(1);
            b10.i(viewId, hB);
        }
        H<b> h3 = hB;
        Object[] objArr = h3.f3526a;
        int i10 = h3.f3527b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                obj = null;
                break;
            }
            obj = objArr[i11];
            if (!((b) obj).f29994c) {
                break;
            }
            i11++;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            bVar = new b();
            h3.g(bVar);
        }
        bVar.f29994c = true;
        return bVar;
    }

    @Override // androidx.lifecycle.b0
    public void onCleared() {
        B<H<b>> b10 = this.scopes;
        int[] iArr = b10.f3640b;
        Object[] objArr = b10.f3641c;
        long[] jArr = b10.f3639a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        int i14 = iArr[i13];
                        H h3 = (H) objArr[i13];
                        Object[] objArr2 = h3.f3526a;
                        int i15 = h3.f3527b;
                        for (int i16 = 0; i16 < i15; i16++) {
                            b bVar = (b) objArr2[i16];
                            InterfaceC6968f interfaceC6968f = bVar.f29995d;
                            if (interfaceC6968f != null) {
                                interfaceC6968f.cancel();
                            }
                            bVar.f29995d = null;
                            J0.d dVar = (J0.d) bVar.f29992a.f2390a;
                            dVar.f7839b = true;
                            dVar.f7838a = false;
                            dVar.a();
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return;
                }
            }
            if (i10 == length) {
                return;
            } else {
                i10++;
            }
        }
    }
}
