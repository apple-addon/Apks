package com.apple.android.music.library3.librarypin;

import Re.Q;
import android.util.Base64;
import androidx.lifecycle.C;
import androidx.lifecycle.H;
import com.google.android.gms.internal.measurement.C4642l5;
import com.google.android.gms.internal.measurement.InterfaceC4635k5;
import com.google.android.gms.internal.measurement.S4;
import com.google.android.gms.internal.measurement.T4;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.nio.ByteBuffer;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p042bi.L;
import p042bi.v;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements Q, Wc.c, p326pg.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44710a;

    public /* synthetic */ j(int i10) {
        this.f44710a = i10;
    }

    public static byte[] d(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 11);
    }

    public static String e(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 11);
    }

    public static final InterfaceC7000t0 f(H h3, Object obj, InterfaceC6988n interfaceC6988n, int i10) {
        C c10 = (C) interfaceC6988n.y(p333q3.c.f69365a);
        Object objA = interfaceC6988n.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (objA == c0912a) {
            if (h3.isInitialized()) {
                obj = h3.getValue();
            }
            objA = C4.f.h(obj);
            interfaceC6988n.t(objA);
        }
        InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA;
        boolean zC = interfaceC6988n.C(h3) | interfaceC6988n.C(c10);
        Object objA2 = interfaceC6988n.A();
        if (zC || objA2 == c0912a) {
            objA2 = new I0.a(h3, c10, interfaceC7000t0, 0);
            interfaceC6988n.t(objA2);
        }
        V.a(h3, c10, (p308oi.l) objA2, interfaceC6988n);
        return interfaceC7000t0;
    }

    public static final InterfaceC7000t0 g(H h3, InterfaceC6988n interfaceC6988n) {
        return f(h3, h3.getValue(), interfaceC6988n, 0);
    }

    public static final Object h(Set set, Enum r10, Enum r11, Enum r12, boolean z10) {
        Enum r13;
        if (!z10) {
            if (r12 != null) {
                set = v.R0(L.v(set, r12));
            }
            return v.A0(set);
        }
        if (set.contains(r10)) {
            r13 = r10;
        } else {
            r13 = set.contains(r11) ? r11 : null;
        }
        if (kotlin.jvm.internal.l.c(r13, r10) && kotlin.jvm.internal.l.c(r12, r11)) {
            return null;
        }
        return r12 == null ? r13 : r12;
    }

    public static void i(int i10, String str) {
        if (i10 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i10);
    }

    @Override // Re.Q
    public Object a() {
        switch (this.f44710a) {
            case 3:
                return Boolean.valueOf(((InterfaceC4635k5) C4642l5.f53812b.get()).a());
            default:
                return Boolean.valueOf(((S4) T4.f53605b.get()).b());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    @Override // Wc.c
    public Kc.v b(Kc.v vVar, Ic.i iVar) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((Vc.c) vVar.get()).f24119a.f24129a.f24131a.f5283d.asReadOnlyBuffer();
        AtomicReference<byte[]> atomicReference = p103ed.a.f57216a;
        ed.a.b bVar = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new ed.a.b(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (bVar == null || bVar.f57219a != 0) {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        } else {
            if (bVar.f57220b == bVar.f57221c.length) {
                bArrArray = byteBufferAsReadOnlyBuffer.array();
            } else {
                ByteBuffer byteBufferAsReadOnlyBuffer3 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
                byte[] bArr2 = new byte[byteBufferAsReadOnlyBuffer3.limit()];
                byteBufferAsReadOnlyBuffer3.get(bArr2);
                bArrArray = bArr2;
            }
        }
        return new Sc.b(bArrArray);
    }

    @Override // p326pg.d
    public Object c(p326pg.v vVar) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(vVar);
    }
}
