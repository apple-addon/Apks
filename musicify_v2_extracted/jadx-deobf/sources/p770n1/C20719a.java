package p770n1;

import de.AbstractC18125f;
import p741l1.C20115a;

/* JADX INFO: renamed from: n1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20719a extends AbstractC18125f {

    /* JADX INFO: renamed from: b */
    public InterfaceC20725g<?> f67314b;

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: H0 */
    public final boolean mo24103H0(AbstractC20721c<?> abstractC20721c) {
        return abstractC20721c == this.f67314b.getKey();
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: O0 */
    public final Object mo24109O0(C20726h c20726h) {
        if (c20726h != this.f67314b.getKey()) {
            C20115a.m26657b("Check failed.");
        }
        return this.f67314b.getValue();
    }
}
