package com.apple.android.music.library3.librarypin;

import android.util.Base64;
import androidx.lifecycle.AbstractC9138H;
import androidx.lifecycle.InterfaceC9131C;
import bi.C10060L;
import bi.C10083v;
import com.google.android.gms.internal.measurement.C17067T4;
import com.google.android.gms.internal.measurement.C17200l5;
import com.google.android.gms.internal.measurement.InterfaceC17060S4;
import com.google.android.gms.internal.measurement.InterfaceC17193k5;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.nio.ByteBuffer;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p171I0.C2168a;
import p183Ic.C2364i;
import p225Kc.InterfaceC3281v;
import p371Re.InterfaceC5193Q;
import p390Sc.C6193b;
import p450Vc.C7175c;
import p470Wc.InterfaceC7466c;
import p622ed.C18268a;
import p803oi.InterfaceC21233l;
import p824q3.C21845c;
import p984z0.C25555V;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13012j implements InterfaceC5193Q, InterfaceC7466c, InterfaceC21642d {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45941a;

    public /* synthetic */ C13012j(int i10) {
        this.f45941a = i10;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m16719d(String str) {
        if (str == null) {
            return null;
        }
        return Base64.decode(str, 11);
    }

    /* JADX INFO: renamed from: e */
    public static String m16720e(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return Base64.encodeToString(bArr, 11);
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC25623t0 m16721f(AbstractC9138H abstractC9138H, Object obj, InterfaceC25604n interfaceC25604n, int i10) {
        InterfaceC9131C interfaceC9131C = (InterfaceC9131C) interfaceC25604n.mo31835y(C21845c.f71070a);
        Object objMo31795A = interfaceC25604n.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (objMo31795A == c26305a) {
            if (abstractC9138H.isInitialized()) {
                obj = abstractC9138H.getValue();
            }
            objMo31795A = C0558f.m1093h(obj);
            interfaceC25604n.mo31830t(objMo31795A);
        }
        InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A;
        boolean zMo31797C = interfaceC25604n.mo31797C(abstractC9138H) | interfaceC25604n.mo31797C(interfaceC9131C);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (zMo31797C || objMo31795A2 == c26305a) {
            objMo31795A2 = new C2168a(abstractC9138H, interfaceC9131C, interfaceC25623t0, 0);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C25555V.m31748a(abstractC9138H, interfaceC9131C, (InterfaceC21233l) objMo31795A2, interfaceC25604n);
        return interfaceC25623t0;
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC25623t0 m16722g(AbstractC9138H abstractC9138H, InterfaceC25604n interfaceC25604n) {
        return m16721f(abstractC9138H, abstractC9138H.getValue(), interfaceC25604n, 0);
    }

    /* JADX INFO: renamed from: h */
    public static final Object m16723h(Set set, Enum r10, Enum r11, Enum r12, boolean z10) {
        Enum r13;
        if (!z10) {
            if (r12 != null) {
                set = C10083v.m14433R0(C10060L.m14339v(set, r12));
            }
            return C10083v.m14414A0(set);
        }
        if (set.contains(r10)) {
            r13 = r10;
        } else {
            r13 = set.contains(r11) ? r11 : null;
        }
        if (C19981l.m26521c(r13, r10) && C19981l.m26521c(r12, r11)) {
            return null;
        }
        return r12 == null ? r13 : r12;
    }

    /* JADX INFO: renamed from: i */
    public static void m16724i(int i10, String str) {
        if (i10 > 0) {
            return;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i10);
    }

    @Override // p371Re.InterfaceC5193Q
    /* JADX INFO: renamed from: a */
    public Object mo500a() {
        switch (this.f45941a) {
            case 3:
                return Boolean.valueOf(((InterfaceC17193k5) C17200l5.f55256b.get()).mo21569a());
            default:
                return Boolean.valueOf(((InterfaceC17060S4) C17067T4.f55048b.get()).mo21290b());
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    @Override // p470Wc.InterfaceC7466c
    /* JADX INFO: renamed from: b */
    public InterfaceC3281v mo2675b(InterfaceC3281v interfaceC3281v, C2364i c2364i) {
        byte[] bArrArray;
        ByteBuffer byteBufferAsReadOnlyBuffer = ((C7175c) interfaceC3281v.get()).f24437a.f24447a.f24449a.f5321d.asReadOnlyBuffer();
        AtomicReference<byte[]> atomicReference = C18268a.f58733a;
        C18268a.b bVar = (byteBufferAsReadOnlyBuffer.isReadOnly() || !byteBufferAsReadOnlyBuffer.hasArray()) ? null : new C18268a.b(byteBufferAsReadOnlyBuffer.array(), byteBufferAsReadOnlyBuffer.arrayOffset(), byteBufferAsReadOnlyBuffer.limit());
        if (bVar == null || bVar.f58736a != 0) {
            ByteBuffer byteBufferAsReadOnlyBuffer2 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
            byte[] bArr = new byte[byteBufferAsReadOnlyBuffer2.limit()];
            byteBufferAsReadOnlyBuffer2.get(bArr);
            bArrArray = bArr;
        } else {
            if (bVar.f58737b == bVar.f58738c.length) {
                bArrArray = byteBufferAsReadOnlyBuffer.array();
            } else {
                ByteBuffer byteBufferAsReadOnlyBuffer3 = byteBufferAsReadOnlyBuffer.asReadOnlyBuffer();
                byte[] bArr2 = new byte[byteBufferAsReadOnlyBuffer3.limit()];
                byteBufferAsReadOnlyBuffer3.get(bArr2);
                bArrArray = bArr2;
            }
        }
        return new C6193b(bArrArray);
    }

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(c21660v);
    }
}
