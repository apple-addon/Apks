package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.InterfaceC17219o3;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17205m3<T extends InterfaceC17219o3<T>> {

    /* JADX INFO: renamed from: d */
    public static final C17205m3<?> f55264d = new C17205m3<>(null);

    /* JADX INFO: renamed from: a */
    public final C17178i4 f55265a = new C17178i4();

    /* JADX INFO: renamed from: b */
    public boolean f55266b;

    /* JADX INFO: renamed from: c */
    public boolean f55267c;

    public C17205m3() {
    }

    /* JADX INFO: renamed from: a */
    public static int m21606a(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        entry.getValue();
        key.mo21623c();
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public static <T extends InterfaceC17219o3<T>> boolean m21607c(Map.Entry<T, Object> entry) {
        entry.getKey().mo21623c();
        throw null;
    }

    /* JADX INFO: renamed from: b */
    public final void m21608b(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        boolean z10 = entry.getValue() instanceof C16976G3;
        key.mo21624d();
        throw null;
    }

    public final Object clone() throws CloneNotSupportedException {
        C17205m3 c17205m3 = new C17205m3();
        C17178i4 c17178i4 = this.f55265a;
        if (c17178i4.f55201b > 0) {
            C17185j4 c17185j4M21467b = c17178i4.m21467b(0);
            InterfaceC17219o3 interfaceC17219o3 = (InterfaceC17219o3) c17185j4M21467b.f55233a;
            Object obj = c17185j4M21467b.f55234b;
            interfaceC17219o3.mo21624d();
            throw null;
        }
        Iterator it = c17178i4.m21470f().iterator();
        if (!it.hasNext()) {
            c17205m3.f55267c = this.f55267c;
            return c17205m3;
        }
        Map.Entry entry = (Map.Entry) it.next();
        InterfaceC17219o3 interfaceC17219o4 = (InterfaceC17219o3) entry.getKey();
        entry.getValue();
        interfaceC17219o4.mo21624d();
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final Iterator<Map.Entry<T, Object>> m21609d() {
        C17178i4 c17178i4 = this.f55265a;
        if (c17178i4.isEmpty()) {
            return Collections.emptyIterator();
        }
        if (!this.f55267c) {
            return ((C17192k4) c17178i4.entrySet()).iterator();
        }
        Iterator it = ((C17192k4) c17178i4.entrySet()).iterator();
        C16983H3 c16983h3 = new C16983H3();
        c16983h3.f54890a = it;
        return c16983h3;
    }

    /* JADX INFO: renamed from: e */
    public final void m21610e() {
        if (this.f55266b) {
            return;
        }
        C17178i4 c17178i4 = this.f55265a;
        int i10 = c17178i4.f55201b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = c17178i4.m21467b(i11).f55234b;
            if (obj instanceof AbstractC17254t3) {
                ((AbstractC17254t3) obj).m21721q();
            }
        }
        Iterator it = c17178i4.m21470f().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof AbstractC17254t3) {
                ((AbstractC17254t3) value).m21721q();
            }
        }
        c17178i4.mo21471h();
        this.f55266b = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17205m3) {
            return this.f55265a.equals(((C17205m3) obj).f55265a);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m21611f() {
        C17178i4 c17178i4 = this.f55265a;
        if (c17178i4.f55201b > 0) {
            m21607c(c17178i4.m21467b(0));
            throw null;
        }
        Iterator it = c17178i4.m21470f().iterator();
        if (!it.hasNext()) {
            return true;
        }
        m21607c((Map.Entry) it.next());
        throw null;
    }

    public final int hashCode() {
        return this.f55265a.hashCode();
    }

    public C17205m3(Object obj) {
        m21610e();
        m21610e();
    }
}
