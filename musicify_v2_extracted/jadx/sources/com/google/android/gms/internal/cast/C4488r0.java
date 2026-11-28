package com.google.android.gms.internal.cast;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import p146ge.C4993b;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4488r0 {
    public static final C4993b l = new C4993b("ConnectivityMonitor", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceExecutorServiceC4367b6 f53258a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ConnectivityManager f53260c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f53263f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f53264g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f53266i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C4473p0 f53267j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f53268k;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4465o0 f53259b = new C4465o0(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f53261d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f53262e = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f53265h = new Object();

    public C4488r0(Context context, InterfaceExecutorServiceC4367b6 interfaceExecutorServiceC4367b6) {
        this.f53266i = Build.VERSION.SDK_INT >= 31;
        this.f53267j = new C4473p0(this);
        this.f53268k = new HashSet();
        this.f53258a = interfaceExecutorServiceC4367b6;
        this.f53264g = context;
        this.f53260c = (ConnectivityManager) context.getSystemService("connectivity");
    }

    public final void a(Network network, LinkProperties linkProperties) {
        synchronized (this.f53265h) {
            try {
                l.a("a new network is available", new Object[0]);
                HashMap map = this.f53261d;
                if (map.containsKey(network)) {
                    this.f53262e.remove(network);
                }
                map.put(network, linkProperties);
                this.f53262e.add(network);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        b();
    }

    public final void b() {
        InterfaceExecutorServiceC4367b6 interfaceExecutorServiceC4367b6 = this.f53258a;
        if (interfaceExecutorServiceC4367b6 == null) {
            return;
        }
        HashSet<InterfaceC4457n0> hashSet = this.f53268k;
        synchronized (hashSet) {
            try {
                for (final InterfaceC4457n0 interfaceC4457n0 : hashSet) {
                    if (!interfaceExecutorServiceC4367b6.isShutdown()) {
                        interfaceExecutorServiceC4367b6.execute(new Runnable() { // from class: com.google.android.gms.internal.cast.q0
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                boolean zIsEmpty;
                                ConnectivityManager connectivityManager;
                                NetworkInfo activeNetworkInfo;
                                C4488r0 c4488r0 = this.f53248a;
                                InterfaceC4457n0 interfaceC4457n1 = interfaceC4457n0;
                                synchronized (c4488r0.f53265h) {
                                    zIsEmpty = c4488r0.f53262e.isEmpty();
                                }
                                if (!zIsEmpty && !c4488r0.f53266i && (connectivityManager = c4488r0.f53260c) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                                    activeNetworkInfo.isConnected();
                                }
                                interfaceC4457n1.a();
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
