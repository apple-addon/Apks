package p387si;

import java.util.Random;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a extends c {
    @Override // p387si.c
    public final int a(int i10) {
        return (d().nextInt() >>> (32 - i10)) & ((-i10) >> 31);
    }

    @Override // p387si.c
    public final int b() {
        return d().nextInt();
    }

    public abstract Random d();

    public final int e(int i10) {
        return d().nextInt(i10);
    }
}
