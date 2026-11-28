package p383S5;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p341Q5.C4733f;
import p443V5.C7046c;

/* JADX INFO: renamed from: S5.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5745l extends AbstractC5742i<C4733f> {

    /* JADX INFO: renamed from: f */
    public final ConnectivityManager f19380f;

    /* JADX INFO: renamed from: g */
    public final Object f19381g;

    /* JADX INFO: renamed from: h */
    public volatile boolean f19382h;

    /* JADX INFO: renamed from: i */
    public final C5744k f19383i;

    public C5745l(Context context, C7046c c7046c) {
        super(context, c7046c);
        Object systemService = this.f19374b.getSystemService("connectivity");
        C19981l.m26523e(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.f19380f = (ConnectivityManager) systemService;
        this.f19381g = new Object();
        this.f19383i = new C5744k(this);
    }

    @Override // p383S5.AbstractC5742i
    /* JADX INFO: renamed from: a */
    public final C4733f mo8294a() {
        boolean zHasCapability;
        ConnectivityManager connectivityManager = this.f19380f;
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
        if (networkCapabilities != null) {
            return C5746m.m8300a(networkCapabilities, this.f19382h);
        }
        ConnectivityManager connectivityManager2 = this.f19380f;
        boolean z10 = this.f19382h;
        C19981l.m26525g(connectivityManager2, "connectivityManager");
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
                AbstractC3639r.m5643a().getClass();
            }
            return new C4733f(z11, zHasCapability, connectivityManager2.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true, z10);
        } catch (SecurityException unused2) {
            AbstractC3639r.m5643a().getClass();
            return new C4733f(false, false, false, true, z10);
        }
    }

    @Override // p383S5.AbstractC5742i
    /* JADX INFO: renamed from: c */
    public final void mo8297c() {
        try {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            int i10 = C5746m.f19384a;
            abstractC3639rM5643a.getClass();
            ConnectivityManager connectivityManager = this.f19380f;
            C5744k networkCallback = this.f19383i;
            C19981l.m26525g(connectivityManager, "<this>");
            C19981l.m26525g(networkCallback, "networkCallback");
            connectivityManager.registerDefaultNetworkCallback(networkCallback);
        } catch (IllegalArgumentException unused) {
            AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
            int i11 = C5746m.f19384a;
            abstractC3639rM5643a2.getClass();
        } catch (SecurityException unused2) {
            AbstractC3639r abstractC3639rM5643a3 = AbstractC3639r.m5643a();
            int i12 = C5746m.f19384a;
            abstractC3639rM5643a3.getClass();
        }
    }

    @Override // p383S5.AbstractC5742i
    /* JADX INFO: renamed from: d */
    public final void mo8298d() {
        try {
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            int i10 = C5746m.f19384a;
            abstractC3639rM5643a.getClass();
            this.f19380f.unregisterNetworkCallback(this.f19383i);
        } catch (IllegalArgumentException unused) {
            AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
            int i11 = C5746m.f19384a;
            abstractC3639rM5643a2.getClass();
        } catch (SecurityException unused2) {
            AbstractC3639r abstractC3639rM5643a3 = AbstractC3639r.m5643a();
            int i12 = C5746m.f19384a;
            abstractC3639rM5643a3.getClass();
        }
    }
}
