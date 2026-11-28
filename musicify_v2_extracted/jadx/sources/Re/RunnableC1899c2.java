package Re;

import android.os.Bundle;

/* JADX INFO: renamed from: Re.c2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC1899c2 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f17735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f17736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f17737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bundle f17738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f17739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f17740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f17741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ I1 f17742h;

    public RunnableC1899c2(I1 i10, String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12) {
        this.f17735a = str;
        this.f17736b = str2;
        this.f17737c = j10;
        this.f17738d = bundle;
        this.f17739e = z10;
        this.f17740f = z11;
        this.f17741g = z12;
        this.f17742h = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17742h.y(this.f17735a, this.f17736b, this.f17737c, this.f17738d, this.f17739e, this.f17740f, this.f17741g);
    }
}
