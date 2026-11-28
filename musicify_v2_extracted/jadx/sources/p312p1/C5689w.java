package p312p1;

import kotlin.jvm.internal.n;
import p291o1.E;
import p308oi.l;
import p447w1.C6562q;
import p447w1.D;

/* JADX INFO: renamed from: p1.w, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5689w extends n implements l<E, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C5689w f68046a = new C5689w(1);

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    @Override // p308oi.l
    public final Boolean invoke(E e10) {
        boolean z10;
        C6562q c6562qU = e10.u();
        if (c6562qU != null) {
            if (c6562qU.f80180c) {
                z10 = c6562qU.f80178a.b(D.f80055F);
            }
        }
        return Boolean.valueOf(z10);
    }
}
