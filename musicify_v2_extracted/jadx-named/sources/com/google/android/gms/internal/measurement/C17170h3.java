package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h3 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C17170h3 {

    /* JADX INFO: renamed from: b */
    public static volatile C17170h3 f55216b;

    /* JADX INFO: renamed from: c */
    public static final C17170h3 f55217c = new C17170h3(0);

    /* JADX INFO: renamed from: a */
    public final Map<a, AbstractC17254t3.f<?, ?>> f55218a;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC17066T3 f55219a;

        /* JADX INFO: renamed from: b */
        public final int f55220b;

        public a(InterfaceC17066T3 interfaceC17066T3, int i10) {
            this.f55219a = interfaceC17066T3;
            this.f55220b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f55219a == aVar.f55219a && this.f55220b == aVar.f55220b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f55219a) * 65535) + this.f55220b;
        }
    }

    public C17170h3() {
        this.f55218a = new HashMap();
    }

    /* JADX INFO: renamed from: a */
    public final <ContainingType extends InterfaceC17066T3> AbstractC17254t3.f<ContainingType, ?> m21498a(ContainingType containingtype, int i10) {
        return (AbstractC17254t3.f) this.f55218a.get(new a(containingtype, i10));
    }

    public C17170h3(int i10) {
        this.f55218a = Collections.EMPTY_MAP;
    }
}
