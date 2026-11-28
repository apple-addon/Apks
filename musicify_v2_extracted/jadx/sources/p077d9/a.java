package p077d9;

import p253m2.g;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f56667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f56668c;

    public /* synthetic */ a(int i10, int i11, Object obj) {
        this.f56666a = i11;
        this.f56668c = obj;
        this.f56667b = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f56666a) {
            case 0:
                ((d) this.f56668c).f56676v.q0(this.f56667b);
                break;
            default:
                ((g.c) this.f56668c).b(this.f56667b);
                break;
        }
    }
}
