package com.google.android.gms.internal.cast;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import ge.C18732b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.r0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16852r0 {

    /* JADX INFO: renamed from: l */
    public static final C18732b f54697l = new C18732b("ConnectivityMonitor", null);

    /* JADX INFO: renamed from: a */
    public final InterfaceExecutorServiceC16714b6 f54698a;

    /* JADX INFO: renamed from: c */
    public final ConnectivityManager f54700c;

    /* JADX INFO: renamed from: f */
    public boolean f54703f;

    /* JADX INFO: renamed from: g */
    public final Context f54704g;

    /* JADX INFO: renamed from: i */
    public final boolean f54706i;

    /* JADX INFO: renamed from: j */
    public final C16834p0 f54707j;

    /* JADX INFO: renamed from: k */
    public final HashSet f54708k;

    /* JADX INFO: renamed from: b */
    public final C16825o0 f54699b = new C16825o0(this);

    /* JADX INFO: renamed from: d */
    public final HashMap f54701d = new HashMap();

    /* JADX INFO: renamed from: e */
    public final ArrayList f54702e = new ArrayList();

    /* JADX INFO: renamed from: h */
    public final Object f54705h = new Object();

    public C16852r0(Context context, InterfaceExecutorServiceC16714b6 interfaceExecutorServiceC16714b6) {
        this.f54706i = Build.VERSION.SDK_INT >= 31;
        this.f54707j = new C16834p0(this);
        this.f54708k = new HashSet();
        this.f54698a = interfaceExecutorServiceC16714b6;
        this.f54704g = context;
        this.f54700c = (ConnectivityManager) context.getSystemService("connectivity");
    }

    /* JADX INFO: renamed from: a */
    public final void m20643a(Network network, LinkProperties linkProperties) {
        synchronized (this.f54705h) {
            try {
                f54697l.m24856a("a new network is available", new Object[0]);
                HashMap map = this.f54701d;
                if (map.containsKey(network)) {
                    this.f54702e.remove(network);
                }
                map.put(network, linkProperties);
                this.f54702e.add(network);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m20644b();
    }

    /* JADX INFO: renamed from: b */
    public final void m20644b() {
        InterfaceExecutorServiceC16714b6 interfaceExecutorServiceC16714b6 = this.f54698a;
        if (interfaceExecutorServiceC16714b6 == null) {
            return;
        }
        HashSet<InterfaceC16816n0> hashSet = this.f54708k;
        synchronized (hashSet) {
            try {
                for (final InterfaceC16816n0 interfaceC16816n0 : hashSet) {
                    if (!interfaceExecutorServiceC16714b6.isShutdown()) {
                        interfaceExecutorServiceC16714b6.execute(new Runnable() { // from class: com.google.android.gms.internal.cast.q0
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                boolean zIsEmpty;
                                ConnectivityManager connectivityManager;
                                NetworkInfo activeNetworkInfo;
                                C16852r0 c16852r0 = this.f54687a;
                                InterfaceC16816n0 interfaceC16816n1 = interfaceC16816n0;
                                synchronized (c16852r0.f54705h) {
                                    zIsEmpty = c16852r0.f54702e.isEmpty();
                                }
                                if (!zIsEmpty && !c16852r0.f54706i && (connectivityManager = c16852r0.f54700c) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                                    activeNetworkInfo.isConnected();
                                }
                                interfaceC16816n1.m20626a();
                            }
                        });
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
