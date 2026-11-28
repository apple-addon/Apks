package Nd;

import J4.C1436n1;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class f implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f13390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Hd.l f13391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f13392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f13393d;

    public /* synthetic */ f(l lVar, Hd.l lVar2, int i10, Runnable runnable) {
        this.f13390a = lVar;
        this.f13391b = lVar2;
        this.f13392c = i10;
        this.f13393d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Hd.l lVar = this.f13391b;
        int i10 = this.f13392c;
        Runnable runnable = this.f13393d;
        l lVar2 = this.f13390a;
        Pd.b bVar = lVar2.f13413f;
        try {
            Od.d dVar = lVar2.f13410c;
            Objects.requireNonNull(dVar);
            bVar.b(new C1436n1(dVar));
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) lVar2.f13408a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                bVar.b(new g(lVar2, i10, lVar));
            } else {
                lVar2.a(lVar, i10);
            }
        } catch (Pd.a unused) {
            lVar2.f13411d.b(lVar, i10 + 1);
        } finally {
            runnable.run();
        }
    }
}
