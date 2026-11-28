package p311Oh;

import p1000zh.AbstractC25926l;

/* JADX INFO: renamed from: Oh.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4510g extends AbstractC25926l {

    /* JADX INFO: renamed from: d */
    public static final ThreadFactoryC4512i f15314d = new ThreadFactoryC4512i("RxNewThreadScheduler", Math.max(1, Math.min(10, Integer.getInteger("rx3.newthread-priority", 5).intValue())), false);

    /* JADX INFO: renamed from: c */
    public final ThreadFactoryC4512i f15315c = f15314d;

    @Override // p1000zh.AbstractC25926l
    /* JADX INFO: renamed from: b */
    public final AbstractC25926l.b mo6834b() {
        return new C4511h(this.f15315c);
    }
}
