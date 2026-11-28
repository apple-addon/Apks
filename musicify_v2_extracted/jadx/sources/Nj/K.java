package Nj;

import I.C1231c;
import Uj.C2508g;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.C4153i;
import com.google.android.gms.internal.measurement.C4697t5;
import com.google.android.gms.internal.measurement.InterfaceC4718w5;
import com.google.android.gms.internal.play_billing.AbstractC4757e0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import p242la.C5389x1;
import p312p1.C5675o0;
import p425ui.j;
import p506z0.C6967e1;
import p506z0.D1;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K implements Re.Q {
    public static final float b(float f10, float f11) {
        if (f10 < f11) {
            return 1.0f;
        }
        float f12 = 1.0f - ((f10 - f11) * 0.005f);
        if (f12 < 0.0f) {
            return 0.0f;
        }
        return f12;
    }

    public static final void c(int i10) {
        new Integer(i10);
    }

    public static ArrayList d(byte[] bArr) {
        long j10 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * com.google.android.exoplayer2.C.NANOS_PER_SECOND) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    public static final String e(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static long f(byte b10, byte b11) {
        int i10;
        int i11;
        int i12 = b10 & 255;
        int i13 = b10 & 3;
        if (i13 != 0) {
            i10 = 2;
            if (i13 != 1 && i13 != 2) {
                i10 = b11 & 63;
            }
        } else {
            i10 = 1;
        }
        int i14 = i12 >> 3;
        int i15 = i14 & 3;
        if (i14 >= 16) {
            i11 = 2500 << i15;
        } else if (i14 >= 12) {
            i11 = 10000 << (i14 & 1);
        } else {
            i11 = i15 == 3 ? 60000 : 10000 << i15;
        }
        return ((long) i10) * ((long) i11);
    }

    public static final void g() {
        throw new IllegalStateException("Invalid applier");
    }

    public static final D1 h(U.L listState, InterfaceC6988n interfaceC6988n) {
        kotlin.jvm.internal.l.g(listState, "listState");
        interfaceC6988n.P(-1869755743);
        interfaceC6988n.P(-941569878);
        boolean zO = interfaceC6988n.O(listState);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            objA = C4.f.f(new F7.o(listState, 6));
            interfaceC6988n.t(objA);
        }
        D1 d10 = (D1) objA;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return d10;
    }

    public static final C5389x1 i(U.L l, C1231c overscrollOffset, InterfaceC6988n interfaceC6988n) {
        kotlin.jvm.internal.l.g(overscrollOffset, "overscrollOffset");
        interfaceC6988n.P(-342470352);
        Object objA = interfaceC6988n.A();
        Object obj = InterfaceC6988n.a.f86081a;
        if (objA == obj) {
            p506z0.S s10 = p506z0.V.f85954a;
            Object c6967e1 = new C6967e1(interfaceC6988n.p());
            interfaceC6988n.t(c6967e1);
            objA = c6967e1;
        }
        G g10 = (G) objA;
        float fA1 = ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).A1(200.0f);
        interfaceC6988n.P(-2005892162);
        boolean zO = interfaceC6988n.O(l) | interfaceC6988n.O(overscrollOffset) | interfaceC6988n.O(g10) | interfaceC6988n.d(fA1);
        Object objA2 = interfaceC6988n.A();
        if (zO || objA2 == obj) {
            objA2 = new C5389x1(overscrollOffset, g10, l, fA1);
            interfaceC6988n.t(objA2);
        }
        C5389x1 c5389x1 = (C5389x1) objA2;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return c5389x1;
    }

    public static final D1 j(final D1 scrollOffset, long j10, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        kotlin.jvm.internal.l.g(scrollOffset, "scrollOffset");
        interfaceC6988n.P(615316671);
        final float f10 = (i11 & 4) != 0 ? 180.0f : 100.0f;
        final float density = ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).getDensity();
        interfaceC6988n.P(-1234838639);
        boolean zD = ((((i10 & 896) ^ BR.showDescription) > 256 && interfaceC6988n.d(f10)) || (i10 & BR.showDescription) == 256) | interfaceC6988n.d(density) | interfaceC6988n.f(j10) | interfaceC6988n.O(scrollOffset);
        Object objA = interfaceC6988n.A();
        if (zD || objA == InterfaceC6988n.a.f86081a) {
            final boolean z10 = F3.m.D(j10) < 0.04f;
            objA = C4.f.f(new p308oi.a() { // from class: la.w1
                @Override // p308oi.a
                public final Object invoke() {
                    float fG = 0.0f;
                    if (!z10) {
                        float fFloatValue = ((Number) scrollOffset.getValue()).floatValue() / density;
                        float f11 = f10;
                        if (fFloatValue >= f11) {
                            fG = j.g((fFloatValue - f11) * 4.1666668E-4f, 0.0f, 0.5f);
                        }
                    }
                    return Float.valueOf(fG);
                }
            });
            interfaceC6988n.t(objA);
        }
        D1 d10 = (D1) objA;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return d10;
    }

    public static void k(BaseActivity baseActivity, String str) {
        if (C4153i.v(baseActivity) || baseActivity.M().Q()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("intent_fragment_redeem_code", str);
        M9.p.b(baseActivity, R.id.gift_card_redeem_fragment, bundle);
    }

    public static final String l(Continuation continuation) {
        Object objA;
        if (continuation instanceof C2508g) {
            return ((C2508g) continuation).toString();
        }
        try {
            objA = continuation + '@' + e(continuation);
        } catch (Throwable th2) {
            objA = p020ai.r.a(th2);
        }
        if (p020ai.q.a(objA) != null) {
            objA = continuation.getClass().getName() + '@' + e(continuation);
        }
        return (String) objA;
    }

    public static /* synthetic */ boolean m(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC4757e0 abstractC4757e0, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC4757e0, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(abstractC4757e0) != obj && atomicReferenceFieldUpdater.get(abstractC4757e0) != obj) {
                return false;
            }
        }
        return true;
    }

    @Override // Re.Q
    public Object a() {
        return Boolean.valueOf(((InterfaceC4718w5) C4697t5.f53887b.get()).b());
    }
}
