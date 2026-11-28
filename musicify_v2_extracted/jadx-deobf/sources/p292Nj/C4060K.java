package p292Nj;

import ai.C8540q;
import ai.C8541r;
import android.os.Bundle;
import com.apple.android.music.R;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import com.google.android.exoplayer2.C16311C;
import com.google.android.gms.internal.measurement.C17256t5;
import com.google.android.gms.internal.measurement.InterfaceC17277w5;
import com.google.android.gms.internal.play_billing.AbstractC17423e0;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20299x1;
import p048C4.C0558f;
import p112F3.C1255m;
import p116F7.C1332o;
import p170I.C2098c;
import p262M9.C3671p;
import p295O1.InterfaceC4289c;
import p371Re.InterfaceC5193Q;
import p418U.C6509L;
import p436Uj.C6880g;
import p803oi.InterfaceC21222a;
import p808p1.C21471o0;
import p902ui.C23539j;
import p984z0.C25549S;
import p984z0.C25555V;
import p984z0.C25579e1;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Nj.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4060K implements InterfaceC5193Q {
    /* JADX INFO: renamed from: b */
    public static final float m6150b(float f10, float f11) {
        if (f10 < f11) {
            return 1.0f;
        }
        float f12 = 1.0f - ((f10 - f11) * 0.005f);
        if (f12 < 0.0f) {
            return 0.0f;
        }
        return f12;
    }

    /* JADX INFO: renamed from: c */
    public static final void m6151c(int i10) {
        new Integer(i10);
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m6152d(byte[] bArr) {
        long j10 = (((long) (((bArr[11] & 255) << 8) | (bArr[10] & 255))) * C16311C.NANOS_PER_SECOND) / 48000;
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j10).array());
        arrayList.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(80000000L).array());
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final String m6153e(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: f */
    public static long m6154f(byte b10, byte b11) {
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

    /* JADX INFO: renamed from: g */
    public static final void m6155g() {
        throw new IllegalStateException("Invalid applier");
    }

    /* JADX INFO: renamed from: h */
    public static final InterfaceC25516D1 m6156h(C6509L listState, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(listState, "listState");
        interfaceC25604n.mo31810P(-1869755743);
        interfaceC25604n.mo31810P(-941569878);
        boolean zMo31809O = interfaceC25604n.mo31809O(listState);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            objMo31795A = C0558f.m1091f(new C1332o(listState, 6));
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return interfaceC25516D1;
    }

    /* JADX INFO: renamed from: i */
    public static final C20299x1 m6157i(C6509L c6509l, C2098c overscrollOffset, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(overscrollOffset, "overscrollOffset");
        interfaceC25604n.mo31810P(-342470352);
        Object objMo31795A = interfaceC25604n.mo31795A();
        Object obj = InterfaceC25604n.a.f87992a;
        if (objMo31795A == obj) {
            C25549S c25549s = C25555V.f87862a;
            Object c25579e1 = new C25579e1(interfaceC25604n.mo31826p());
            interfaceC25604n.mo31830t(c25579e1);
            objMo31795A = c25579e1;
        }
        InterfaceC4052G interfaceC4052G = (InterfaceC4052G) objMo31795A;
        float fMo6312A1 = ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6312A1(200.0f);
        interfaceC25604n.mo31810P(-2005892162);
        boolean zMo31809O = interfaceC25604n.mo31809O(c6509l) | interfaceC25604n.mo31809O(overscrollOffset) | interfaceC25604n.mo31809O(interfaceC4052G) | interfaceC25604n.mo31814d(fMo6312A1);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A2 == obj) {
            objMo31795A2 = new C20299x1(overscrollOffset, interfaceC4052G, c6509l, fMo6312A1);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C20299x1 c20299x1 = (C20299x1) objMo31795A2;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return c20299x1;
    }

    /* JADX INFO: renamed from: j */
    public static final InterfaceC25516D1 m6158j(final InterfaceC25516D1 scrollOffset, long j10, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        C19981l.m26525g(scrollOffset, "scrollOffset");
        interfaceC25604n.mo31810P(615316671);
        final float f10 = (i11 & 4) != 0 ? 180.0f : 100.0f;
        final float density = ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).getDensity();
        interfaceC25604n.mo31810P(-1234838639);
        boolean zMo31814d = ((((i10 & 896) ^ C13449BR.showDescription) > 256 && interfaceC25604n.mo31814d(f10)) || (i10 & C13449BR.showDescription) == 256) | interfaceC25604n.mo31814d(density) | interfaceC25604n.mo31816f(j10) | interfaceC25604n.mo31809O(scrollOffset);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31814d || objMo31795A == InterfaceC25604n.a.f87992a) {
            final boolean z10 = C1255m.m2179D(j10) < 0.04f;
            objMo31795A = C0558f.m1091f(new InterfaceC21222a() { // from class: la.w1
                @Override // p803oi.InterfaceC21222a
                public final Object invoke() {
                    float fM29859g = 0.0f;
                    if (!z10) {
                        float fFloatValue = ((Number) scrollOffset.getValue()).floatValue() / density;
                        float f11 = f10;
                        if (fFloatValue >= f11) {
                            fM29859g = C23539j.m29859g((fFloatValue - f11) * 4.1666668E-4f, 0.0f, 0.5f);
                        }
                    }
                    return Float.valueOf(fM29859g);
                }
            });
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return interfaceC25516D1;
    }

    /* JADX INFO: renamed from: k */
    public static void m6159k(BaseActivity baseActivity, String str) {
        if (C15564i.m19439v(baseActivity) || baseActivity.m12337M().m12166Q()) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("intent_fragment_redeem_code", str);
        C3671p.m5685b(baseActivity, R.id.gift_card_redeem_fragment, bundle);
    }

    /* JADX INFO: renamed from: l */
    public static final String m6160l(Continuation continuation) {
        Object objM11033a;
        if (continuation instanceof C6880g) {
            return ((C6880g) continuation).toString();
        }
        try {
            objM11033a = continuation + '@' + m6153e(continuation);
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        if (C8540q.m11032a(objM11033a) != null) {
            objM11033a = continuation.getClass().getName() + '@' + m6153e(continuation);
        }
        return (String) objM11033a;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ boolean m6161m(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AbstractC17423e0 abstractC17423e0, Object obj, Object obj2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(abstractC17423e0, obj, obj2)) {
            if (atomicReferenceFieldUpdater.get(abstractC17423e0) != obj && atomicReferenceFieldUpdater.get(abstractC17423e0) != obj) {
                return false;
            }
        }
        return true;
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        return Boolean.valueOf(((InterfaceC17277w5) C17256t5.f55332b.get()).mo21733b());
    }
}
