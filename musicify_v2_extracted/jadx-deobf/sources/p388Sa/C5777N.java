package p388Sa;

import kotlin.jvm.internal.C19981l;
import p296O2.AbstractC4310e;

/* JADX INFO: renamed from: Sa.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5777N<T> {

    /* JADX INFO: renamed from: a */
    public final AbstractC4310e.a<T> f19468a;

    /* JADX INFO: renamed from: b */
    public final Boolean f19469b;

    public C5777N(AbstractC4310e.a key, Boolean bool) {
        C19981l.m26525g(key, "key");
        this.f19468a = key;
        this.f19469b = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5777N)) {
            return false;
        }
        C5777N c5777n = (C5777N) obj;
        return C19981l.m26521c(this.f19468a, c5777n.f19468a) && this.f19469b.equals(c5777n.f19469b);
    }

    public final int hashCode() {
        return this.f19469b.hashCode() + (this.f19468a.f14605a.hashCode() * 31);
    }

    public final String toString() {
        return "PreferenceValue(key=" + this.f19468a + ", defaultValue=" + this.f19469b + ")";
    }
}
