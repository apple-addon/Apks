package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements p506z0.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p482xh.Q f83938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p482xh.G f83939b;

    public F(p482xh.Q r1, p482xh.G r2) {
            r0 = this;
            r0.<init>()
            r0.f83938a = r1
            r0.f83939b = r2
            return
    }

    @Override // p506z0.Q
    public final void dispose() {
            r1 = this;
            xh.Q r0 = r1.f83938a
            java.util.LinkedHashSet r0 = r0.f83970d
            xh.G r1 = r1.f83939b
            r0.remove(r1)
            return
    }
}
