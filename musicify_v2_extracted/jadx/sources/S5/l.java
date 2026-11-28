package S5;

import M5.r;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l extends i<Q5.f> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ConnectivityManager f19135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f19136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile boolean f19137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f19138i;

    public l(Context context, V5.c cVar) {
        super(context, cVar);
        Object systemService = this.f19129b.getSystemService("connectivity");
        kotlin.jvm.internal.l.e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f19135f = (ConnectivityManager) systemService;
        this.f19136g = new Object();
        this.f19138i = new k(this);
    }

    @Override // S5.i
    public final Q5.f a() {
        boolean zHasCapability;
        ConnectivityManager connectivityManager = this.f19135f;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            return m.a(networkCapabilities, this.f19137h);
        }
        ConnectivityManager connectivityManager2 = this.f19135f;
        boolean z10 = this.f19137h;
        kotlin.jvm.internal.l.g(connectivityManager2, "connectivityManager");
        try {
            NetworkInfo activeNetworkInfo = connectivityManager2.getActiveNetworkInfo();
            boolean z11 = false;
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                z11 = true;
            }
            try {
                NetworkCapabilities networkCapabilities2 = connectivityManager2.getNetworkCapabilities(connectivityManager2.getActiveNetwork());
                zHasCapability = networkCapabilities2 != null ? networkCapabilities2.hasCapability(16) : z11;
            } catch (SecurityException unused) {
                r.a().getClass();
            }
            return new Q5.f(z11, zHasCapability, connectivityManager2.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true, z10);
        } catch (SecurityException unused2) {
            r.a().getClass();
            return new Q5.f(false, false, false, true, z10);
        }
    }

    @Override // S5.i
    public final void c() {
        try {
            r rVarA = r.a();
            int i10 = m.f19139a;
            rVarA.getClass();
            ConnectivityManager connectivityManager = this.f19135f;
            k networkCallback = this.f19138i;
            kotlin.jvm.internal.l.g(connectivityManager, "<this>");
            kotlin.jvm.internal.l.g(networkCallback, "networkCallback");
            connectivityManager.registerDefaultNetworkCallback(networkCallback);
        } catch (IllegalArgumentException unused) {
            r rVarA2 = r.a();
            int i11 = m.f19139a;
            rVarA2.getClass();
        } catch (SecurityException unused2) {
            r rVarA3 = r.a();
            int i12 = m.f19139a;
            rVarA3.getClass();
        }
    }

    @Override // S5.i
    public final void d() {
        try {
            r rVarA = r.a();
            int i10 = m.f19139a;
            rVarA.getClass();
            this.f19135f.unregisterNetworkCallback(this.f19138i);
        } catch (IllegalArgumentException unused) {
            r rVarA2 = r.a();
            int i11 = m.f19139a;
            rVarA2.getClass();
        } catch (SecurityException unused2) {
            r rVarA3 = r.a();
            int i12 = m.f19139a;
            rVarA3.getClass();
        }
    }
}
