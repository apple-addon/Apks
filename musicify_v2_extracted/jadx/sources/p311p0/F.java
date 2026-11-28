package p311p0;

import p308oi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67510a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f67511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f67512c;

    public /* synthetic */ F(int i10, C7.a aVar) {
        this.f67511b = i10;
        this.f67512c = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f67510a) {
            case 0:
                return Integer.valueOf(((B) this.f67512c).f67494d.f86314b.d(this.f67511b));
            default:
                return "related-shelf index=" + this.f67511b + " key=" + ((C7.a) this.f67512c).f1915a;
        }
    }

    public /* synthetic */ F(B b10, int i10) {
        this.f67512c = b10;
        this.f67511b = i10;
    }
}
