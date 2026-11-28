package p443vg;

import X3.A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f77861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f77862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f77863c;

    public /* synthetic */ x(z zVar, long j10, String str) {
        this.f77861a = zVar;
        this.f77862b = j10;
        this.f77863c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f77861a;
        zVar.f77879p.f82339b.a(new A(zVar, this.f77862b, this.f77863c));
    }
}
