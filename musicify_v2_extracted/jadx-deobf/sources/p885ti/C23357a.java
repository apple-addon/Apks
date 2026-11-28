package p885ti;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import kotlin.jvm.internal.C19981l;
import si.AbstractC23207a;

/* JADX INFO: renamed from: ti.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23357a extends AbstractC23207a {
    @Override // si.AbstractC23209c
    /* JADX INFO: renamed from: c */
    public final int mo29505c(int i10, int i11) {
        return ThreadLocalRandom.current().nextInt(i10, i11);
    }

    @Override // si.AbstractC23207a
    /* JADX INFO: renamed from: d */
    public final Random mo29503d() {
        ThreadLocalRandom threadLocalRandomCurrent = ThreadLocalRandom.current();
        C19981l.m26524f(threadLocalRandomCurrent, "current(...)");
        return threadLocalRandomCurrent;
    }
}
