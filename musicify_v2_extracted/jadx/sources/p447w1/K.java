package p447w1;

import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class K<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80114a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p<T, T, T> f80115b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f80116c;

    public K() {
        throw null;
    }

    public /* synthetic */ K(String str) {
        this(str, J.f80113a);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f80114a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public K(String str, p<? super T, ? super T, ? extends T> pVar) {
        this.f80114a = str;
        this.f80115b = pVar;
    }

    public K(String str, int i10) {
        this(str);
        this.f80116c = true;
    }

    public K(String str, boolean z10, p pVar) {
        this(str, pVar);
        this.f80116c = z10;
    }
}
