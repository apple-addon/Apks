package com.google.android.gms.internal.cast;

import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p060ce.C3205e;
import p146ge.C4993b;
import p146ge.C4995d;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4360b {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C4993b f53063v = new C4993b("SessionFlowSummary", null);
    public static final String w = "22.2.0";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static long f53064x = System.currentTimeMillis();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C4521v1 f53070f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f53071g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f53073i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3205e f53074j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public String f53075k;
    public String l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public C4469o4 f53076m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f53077n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f53078o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f53079p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public String f53080q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f53081r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f53082s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f53084u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0 f53065a = new Z0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f53066b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f53067c = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f53068d = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f53069e = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f53083t = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f53072h = System.currentTimeMillis();

    public C4360b(C4521v1 c4521v1, String str) {
        this.f53070f = c4521v1;
        this.f53071g = str;
        long j10 = f53064x;
        f53064x = 1 + j10;
        this.f53073i = j10;
    }

    public final void a(C3205e c3205e) {
        if (c3205e == null) {
            b(2);
            return;
        }
        CastDevice castDeviceJ = c3205e.j();
        if (castDeviceJ == null) {
            b(3);
            return;
        }
        this.f53074j = c3205e;
        String str = this.l;
        String str2 = castDeviceJ.f52759x;
        if (str != null) {
            if (TextUtils.equals(str, str2)) {
                return;
            }
            b(5);
            return;
        }
        this.l = str2;
        this.f53077n = castDeviceJ.f52753e;
        this.f53083t = castDeviceJ.d0();
        C4995d c4995dB0 = castDeviceJ.b0();
        if (c4995dB0 != null) {
            this.f53078o = c4995dB0.f58777d;
            this.f53079p = c4995dB0.f58778e;
            this.f53080q = c4995dB0.f58779f;
            this.f53081r = c4995dB0.f58780g;
            this.f53082s = c4995dB0.f58781h;
        }
        c3205e.i();
    }

    public final void b(int i10) {
        Integer numValueOf = Integer.valueOf(i10 - 1);
        Map map = this.f53069e;
        D d10 = (D) map.get(numValueOf);
        if (d10 != null) {
            d10.f52884d.incrementAndGet();
            d10.f52882b = System.currentTimeMillis();
        } else {
            D d11 = new D(new I.v1(i10));
            d11.f52883c = this.f53072h;
            map.put(numValueOf, d11);
        }
    }
}
