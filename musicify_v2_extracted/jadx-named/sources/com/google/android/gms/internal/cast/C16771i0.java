package com.google.android.gms.internal.cast;

import android.content.Context;
import android.os.Looper;
import ge.C18732b;
import ke.AbstractC19925f;
import ke.C19920a;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.i0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C16771i0 {

    /* JADX INFO: renamed from: d */
    public static final C18732b f54596d = new C18732b("AnalyticsConsent", null);

    /* JADX INFO: renamed from: a */
    public final C16508C0 f54597a;

    /* JADX INFO: renamed from: b */
    public final long f54598b;

    /* JADX INFO: renamed from: c */
    public final HandlerC16861s0 f54599c;

    public C16771i0(Context context, long j10) {
        C19920a c19920a = C16564J0.f54370a;
        this.f54597a = new C16508C0(context, null, C16564J0.f54370a, new C16548H0(), AbstractC19925f.a.f64494c);
        this.f54598b = j10;
        this.f54599c = new HandlerC16861s0(Looper.getMainLooper());
    }
}
