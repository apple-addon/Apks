package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.InterfaceC4661o3;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4647m3<T extends InterfaceC4661o3<T>> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4647m3<?> f53820d = new C4647m3<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C4620i4 f53821a = new C4620i4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f53822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f53823c;

    public C4647m3() {
    }

    public static int a(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        entry.getValue();
        key.c();
        throw null;
    }

    public static <T extends InterfaceC4661o3<T>> boolean c(Map.Entry<T, Object> entry) {
        entry.getKey().c();
        throw null;
    }

    public final void b(Map.Entry<T, Object> entry) {
        T key = entry.getKey();
        boolean z10 = entry.getValue() instanceof G3;
        key.d();
        throw null;
    }

    public final Object clone() throws CloneNotSupportedException {
        C4647m3 c4647m3 = new C4647m3();
        C4620i4 c4620i4 = this.f53821a;
        if (c4620i4.f53757b > 0) {
            C4627j4 c4627j4B = c4620i4.b(0);
            InterfaceC4661o3 interfaceC4661o3 = (InterfaceC4661o3) c4627j4B.f53789a;
            Object obj = c4627j4B.f53790b;
            interfaceC4661o3.d();
            throw null;
        }
        Iterator it = c4620i4.f().iterator();
        if (!it.hasNext()) {
            c4647m3.f53823c = this.f53823c;
            return c4647m3;
        }
        Map.Entry entry = (Map.Entry) it.next();
        InterfaceC4661o3 interfaceC4661o4 = (InterfaceC4661o3) entry.getKey();
        entry.getValue();
        interfaceC4661o4.d();
        throw null;
    }

    public final Iterator<Map.Entry<T, Object>> d() {
        C4620i4 c4620i4 = this.f53821a;
        if (c4620i4.isEmpty()) {
            return Collections.emptyIterator();
        }
        if (!this.f53823c) {
            return ((C4634k4) c4620i4.entrySet()).iterator();
        }
        Iterator it = ((C4634k4) c4620i4.entrySet()).iterator();
        H3 h3 = new H3();
        h3.f53449a = it;
        return h3;
    }

    public final void e() {
        if (this.f53822b) {
            return;
        }
        C4620i4 c4620i4 = this.f53821a;
        int i10 = c4620i4.f53757b;
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = c4620i4.b(i11).f53790b;
            if (obj instanceof AbstractC4695t3) {
                ((AbstractC4695t3) obj).q();
            }
        }
        Iterator it = c4620i4.f().iterator();
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            if (value instanceof AbstractC4695t3) {
                ((AbstractC4695t3) value).q();
            }
        }
        c4620i4.h();
        this.f53822b = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C4647m3) {
            return this.f53821a.equals(((C4647m3) obj).f53821a);
        }
        return false;
    }

    public final boolean f() {
        C4620i4 c4620i4 = this.f53821a;
        if (c4620i4.f53757b > 0) {
            c(c4620i4.b(0));
            throw null;
        }
        Iterator it = c4620i4.f().iterator();
        if (!it.hasNext()) {
            return true;
        }
        c((Map.Entry) it.next());
        throw null;
    }

    public final int hashCode() {
        return this.f53821a.hashCode();
    }

    public C4647m3(Object obj) {
        e();
        e();
    }
}
