package androidx.compose.p555ui.platform;

import androidx.lifecycle.AbstractC9159b0;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import kotlin.Metadata;
import p064Ck.C0711q0;
import p108F.C1175B;
import p108F.C1181H;
import p108F.C1217l;
import p192J0.C2436d;
import p984z0.InterfaceC25580f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u0003R \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m26487d2 = {"Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "viewId", "Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;", "getOrCreateRetainedValuesStoreEntry", "(I)Landroidx/compose/ui/platform/LifecycleRetainedValuesStoreOwner$b;", "", "onCleared", "LF/B;", "LF/H;", "scopes", "LF/B;", "b", CarrierLinkQueryParameters.ADAM_ID, "ui"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class LifecycleRetainedValuesStoreOwner extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final C1175B<C1181H<C8823b>> scopes;

    /* JADX INFO: renamed from: androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC8822a {
        /* JADX INFO: renamed from: a */
        InterfaceC25580f mo11447a(C8826c c8826c);
    }

    /* JADX INFO: renamed from: androidx.compose.ui.platform.LifecycleRetainedValuesStoreOwner$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C8823b {

        /* JADX INFO: renamed from: a */
        public final C0711q0 f30430a;

        /* JADX INFO: renamed from: b */
        public final C0711q0 f30431b;

        /* JADX INFO: renamed from: c */
        public boolean f30432c;

        /* JADX INFO: renamed from: d */
        public InterfaceC25580f f30433d;

        public C8823b() {
            C0711q0 c0711q0 = new C0711q0();
            this.f30430a = c0711q0;
            this.f30431b = c0711q0;
        }
    }

    public LifecycleRetainedValuesStoreOwner() {
        C1175B c1175b = C1217l.f3654a;
        this.scopes = new C1175B<>();
    }

    public final C8823b getOrCreateRetainedValuesStoreEntry(int viewId) {
        Object obj;
        C1175B<C1181H<C8823b>> c1175b = this.scopes;
        C1181H<C8823b> c1181hM2118b = c1175b.m2118b(viewId);
        if (c1181hM2118b == null) {
            c1181hM2118b = new C1181H<>(1);
            c1175b.m2002i(viewId, c1181hM2118b);
        }
        C1181H<C8823b> c1181h = c1181hM2118b;
        Object[] objArr = c1181h.f3536a;
        int i10 = c1181h.f3537b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                obj = null;
                break;
            }
            obj = objArr[i11];
            if (!((C8823b) obj).f30432c) {
                break;
            }
            i11++;
        }
        C8823b c8823b = (C8823b) obj;
        if (c8823b == null) {
            c8823b = new C8823b();
            c1181h.m2024g(c8823b);
        }
        c8823b.f30432c = true;
        return c8823b;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        C1175B<C1181H<C8823b>> c1175b = this.scopes;
        int[] iArr = c1175b.f3650b;
        Object[] objArr = c1175b.f3651c;
        long[] jArr = c1175b.f3649a;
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
                        C1181H c1181h = (C1181H) objArr[i13];
                        Object[] objArr2 = c1181h.f3536a;
                        int i15 = c1181h.f3537b;
                        for (int i16 = 0; i16 < i15; i16++) {
                            C8823b c8823b = (C8823b) objArr2[i16];
                            InterfaceC25580f interfaceC25580f = c8823b.f30433d;
                            if (interfaceC25580f != null) {
                                interfaceC25580f.cancel();
                            }
                            c8823b.f30433d = null;
                            C2436d c2436d = (C2436d) c8823b.f30430a.f2389a;
                            c2436d.f7928b = true;
                            c2436d.f7927a = false;
                            c2436d.m3837a();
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
