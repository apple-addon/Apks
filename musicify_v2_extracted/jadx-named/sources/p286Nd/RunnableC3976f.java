package p286Nd;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;
import p163Hd.C1949l;
import p196J4.C2748n1;
import p307Od.InterfaceC4473d;
import p328Pd.C4611a;
import p328Pd.InterfaceC4612b;

/* JADX INFO: renamed from: Nd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC3976f implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3982l f13560a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1949l f13561b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f13562c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Runnable f13563d;

    public /* synthetic */ RunnableC3976f(C3982l c3982l, C1949l c1949l, int i10, Runnable runnable) {
        this.f13560a = c3982l;
        this.f13561b = c1949l;
        this.f13562c = i10;
        this.f13563d = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1949l c1949l = this.f13561b;
        int i10 = this.f13562c;
        Runnable runnable = this.f13563d;
        C3982l c3982l = this.f13560a;
        InterfaceC4612b interfaceC4612b = c3982l.f13583f;
        try {
            InterfaceC4473d interfaceC4473d = c3982l.f13580c;
            Objects.requireNonNull(interfaceC4473d);
            interfaceC4612b.mo6819b(new C2748n1(interfaceC4473d));
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) c3982l.f13578a.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                interfaceC4612b.mo6819b(new C3977g(c3982l, i10, c1949l));
            } else {
                c3982l.m6068a(c1949l, i10);
            }
        } catch (C4611a unused) {
            c3982l.f13581d.mo6066b(c1949l, i10 + 1);
        } finally {
            runnable.run();
        }
    }
}
