package Qj;

import Rj.AbstractC2044b;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 extends Rj.d<y0<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<Object> f15920a = new AtomicReference<>(null);

    @Override // Rj.d
    public final boolean a(AbstractC2044b abstractC2044b) {
        AtomicReference<Object> atomicReference = this.f15920a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(z0.f16279a);
        return true;
    }

    @Override // Rj.d
    public final Continuation[] b(AbstractC2044b abstractC2044b) {
        this.f15920a.set(null);
        return Rj.c.f18466a;
    }
}
