package p921w1;

import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: w1.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24252K<T> {

    /* JADX INFO: renamed from: a */
    public final String f81939a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC21237p<T, T, T> f81940b;

    /* JADX INFO: renamed from: c */
    public final boolean f81941c;

    public C24252K() {
        throw null;
    }

    public /* synthetic */ C24252K(String str) {
        this(str, C24251J.f81938a);
    }

    public final String toString() {
        return "AccessibilityKey: " + this.f81939a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C24252K(String str, InterfaceC21237p<? super T, ? super T, ? extends T> interfaceC21237p) {
        this.f81939a = str;
        this.f81940b = interfaceC21237p;
    }

    public C24252K(String str, int i10) {
        this(str);
        this.f81941c = true;
    }

    public C24252K(String str, boolean z10, InterfaceC21237p interfaceC21237p) {
        this(str, interfaceC21237p);
        this.f81941c = z10;
    }
}
