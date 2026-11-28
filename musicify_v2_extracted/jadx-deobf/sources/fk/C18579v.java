package fk;

import dk.InterfaceC18177e;
import hk.C19016v;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18579v {

    /* JADX INFO: renamed from: e */
    public static final long[] f59911e = new long[0];

    /* JADX INFO: renamed from: a */
    public final InterfaceC18177e f59912a;

    /* JADX INFO: renamed from: b */
    public final C19016v.a f59913b;

    /* JADX INFO: renamed from: c */
    public long f59914c;

    /* JADX INFO: renamed from: d */
    public final long[] f59915d;

    public C18579v(InterfaceC18177e descriptor, C19016v.a aVar) {
        C19981l.m26525g(descriptor, "descriptor");
        this.f59912a = descriptor;
        this.f59913b = aVar;
        int iMo24197d = descriptor.mo24197d();
        if (iMo24197d <= 64) {
            this.f59914c = iMo24197d != 64 ? (-1) << iMo24197d : 0L;
            this.f59915d = f59911e;
            return;
        }
        this.f59914c = 0L;
        int i10 = (iMo24197d - 1) >>> 6;
        long[] jArr = new long[i10];
        if ((iMo24197d & 63) != 0) {
            jArr[i10 - 1] = (-1) << iMo24197d;
        }
        this.f59915d = jArr;
    }
}
