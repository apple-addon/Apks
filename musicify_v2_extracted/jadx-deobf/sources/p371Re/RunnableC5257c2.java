package p371Re;

import android.os.Bundle;

/* JADX INFO: renamed from: Re.c2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC5257c2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f17965a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f17966b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ long f17967c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Bundle f17968d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f17969e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f17970f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean f17971g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C5155I1 f17972h;

    public RunnableC5257c2(C5155I1 c5155i1, String str, String str2, long j10, Bundle bundle, boolean z10, boolean z11, boolean z12) {
        this.f17965a = str;
        this.f17966b = str2;
        this.f17967c = j10;
        this.f17968d = bundle;
        this.f17969e = z10;
        this.f17970f = z11;
        this.f17971g = z12;
        this.f17972h = c5155i1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f17972h.m7478y(this.f17965a, this.f17966b, this.f17967c, this.f17968d, this.f17969e, this.f17970f, this.f17971g);
    }
}
