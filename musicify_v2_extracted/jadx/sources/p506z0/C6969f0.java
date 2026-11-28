package p506z0;

import Nj.C1709l;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: renamed from: z0.f0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6969f0 implements l<Throwable, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C6972g0 f86025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1709l f86026b;

    public C6969f0(C6972g0 c6972g0, C1709l c1709l) {
        this.f86025a = c6972g0;
        this.f86026b = c1709l;
    }

    @Override // p308oi.l
    public final Unit invoke(Throwable th2) {
        C6972g0 c6972g0 = this.f86025a;
        Object obj = c6972g0.f86028a;
        C1709l c1709l = this.f86026b;
        synchronized (obj) {
            c6972g0.f86029b.remove(c1709l);
        }
        return Unit.f62964a;
    }
}
