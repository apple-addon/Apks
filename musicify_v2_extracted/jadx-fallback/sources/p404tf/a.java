package p404tf;

import android.view.View;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a<V extends android.view.View> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.animation.TimeInterpolator f76250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final V f76251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f76252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f76253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f76254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public p089e.C4946b f76255f;

    public a(V r4) {
            r3 = this;
            r3.<init>()
            r3.f76251b = r4
            android.content.Context r4 = r4.getContext()
            android.view.animation.PathInterpolator r0 = new android.view.animation.PathInterpolator
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r1, r1, r1, r2)
            r1 = 2130969625(0x7f040419, float:1.7547937E38)
            android.animation.TimeInterpolator r0 = p404tf.k.d(r4, r1, r0)
            r3.f76250a = r0
            r0 = 2130969608(0x7f040408, float:1.7547903E38)
            r1 = 300(0x12c, float:4.2E-43)
            int r0 = p404tf.k.c(r4, r0, r1)
            r3.f76252c = r0
            r0 = 2130969613(0x7f04040d, float:1.7547913E38)
            r1 = 150(0x96, float:2.1E-43)
            int r0 = p404tf.k.c(r4, r0, r1)
            r3.f76253d = r0
            r0 = 2130969612(0x7f04040c, float:1.754791E38)
            r1 = 100
            int r4 = p404tf.k.c(r4, r0, r1)
            r3.f76254e = r4
            return
    }
}
