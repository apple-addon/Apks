package si;

import java.util.Random;

/* JADX INFO: renamed from: si.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC23207a extends AbstractC23209c {
    @Override // si.AbstractC23209c
    /* JADX INFO: renamed from: a */
    public final int mo29501a(int i10) {
        return (mo29503d().nextInt() >>> (32 - i10)) & ((-i10) >> 31);
    }

    @Override // si.AbstractC23209c
    /* JADX INFO: renamed from: b */
    public final int mo29502b() {
        return mo29503d().nextInt();
    }

    /* JADX INFO: renamed from: d */
    public abstract Random mo29503d();

    /* JADX INFO: renamed from: e */
    public final int m29504e(int i10) {
        return mo29503d().nextInt(i10);
    }
}
