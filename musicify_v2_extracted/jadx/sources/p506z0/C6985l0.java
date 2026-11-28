package p506z0;

import p308oi.l;

/* JADX INFO: renamed from: z0.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6985l0 implements l<Long, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l<Long, Object> f86066a;

    /* JADX WARN: Multi-variable type inference failed */
    public C6985l0(l<? super Long, Object> lVar) {
        this.f86066a = lVar;
    }

    @Override // p308oi.l
    public final Object invoke(Long l) {
        return this.f86066a.invoke(Long.valueOf(l.longValue() / 1000000));
    }
}
