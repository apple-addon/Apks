package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4612h3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C4612h3 f53772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4612h3 f53773c = new C4612h3(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<a, AbstractC4695t3.f<?, ?>> f53774a;

    /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h3$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final T3 f53775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f53776b;

        public a(T3 t9, int i10) {
            this.f53775a = t9;
            this.f53776b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f53775a == aVar.f53775a && this.f53776b == aVar.f53776b;
        }

        public final int hashCode() {
            return (System.identityHashCode(this.f53775a) * 65535) + this.f53776b;
        }
    }

    public C4612h3() {
        this.f53774a = new HashMap();
    }

    public final <ContainingType extends T3> AbstractC4695t3.f<ContainingType, ?> a(ContainingType containingtype, int i10) {
        return (AbstractC4695t3.f) this.f53774a.get(new a(containingtype, i10));
    }

    public C4612h3(int i10) {
        this.f53774a = Collections.EMPTY_MAP;
    }
}
