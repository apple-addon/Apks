package p482xh;

import p506z0.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q f83938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ G f83939b;

    public F(Q q2, G g10) {
        this.f83938a = q2;
        this.f83939b = g10;
    }

    @Override // p506z0.Q
    public final void dispose() {
        this.f83938a.f83970d.remove(this.f83939b);
    }
}
