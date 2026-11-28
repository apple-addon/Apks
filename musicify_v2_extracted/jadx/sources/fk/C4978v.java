package fk;

import hk.C5039v;

/* JADX INFO: renamed from: fk.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4978v {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long[] f58360e = new long[0];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p088dk.e f58361a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C5039v.a f58362b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f58363c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f58364d;

    public C4978v(p088dk.e descriptor, C5039v.a aVar) {
        kotlin.jvm.internal.l.g(descriptor, "descriptor");
        this.f58361a = descriptor;
        this.f58362b = aVar;
        int iD = descriptor.d();
        if (iD <= 64) {
            this.f58363c = iD != 64 ? (-1) << iD : 0L;
            this.f58364d = f58360e;
            return;
        }
        this.f58363c = 0L;
        int i10 = (iD - 1) >>> 6;
        long[] jArr = new long[i10];
        if ((iD & 63) != 0) {
            jArr[i10 - 1] = (-1) << iD;
        }
        this.f58364d = jArr;
    }
}
