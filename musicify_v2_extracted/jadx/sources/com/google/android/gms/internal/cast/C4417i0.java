package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.Looper;
import p146ge.C4993b;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4417i0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C4993b f53157d = new C4993b("AnalyticsConsent", null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0 f53158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f53159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HandlerC4496s0 f53160c;

    public C4417i0(Context context, long j10) {
        p227ke.a aVar = J0.f52934a;
        this.f53158a = new C0(context, null, J0.f52934a, new H0(), ke.f.a.f62878c);
        this.f53159b = j10;
        this.f53160c = new HandlerC4496s0(Looper.getMainLooper());
    }
}
