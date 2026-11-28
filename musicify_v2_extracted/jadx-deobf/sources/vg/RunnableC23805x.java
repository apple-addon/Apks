package vg;

import p481X3.RunnableC7624A;

/* JADX INFO: renamed from: vg.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class RunnableC23805x implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C23807z f79624a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f79625b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f79626c;

    public /* synthetic */ RunnableC23805x(C23807z c23807z, long j10, String str) {
        this.f79624a = c23807z;
        this.f79625b = j10;
        this.f79626c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C23807z c23807z = this.f79624a;
        c23807z.f79643p.f84183b.m30703a(new RunnableC7624A(c23807z, this.f79625b, this.f79626c));
    }
}
