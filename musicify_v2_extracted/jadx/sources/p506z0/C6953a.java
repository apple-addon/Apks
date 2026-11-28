package p506z0;

import G8.m;

/* JADX INFO: renamed from: z0.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6953a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85995a;

    public C6953a(int i10) {
        this.f85995a = i10;
    }

    public final boolean a() {
        return this.f85995a != Integer.MIN_VALUE;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append("{ location = ");
        return m.b(this.f85995a, " }", sb2);
    }
}
