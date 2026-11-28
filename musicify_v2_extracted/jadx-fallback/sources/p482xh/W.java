package p482xh;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class W<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f83986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O1.c f83987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f83988c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.LinkedHashMap f83989d;

    public W(int r2, int r3, O1.c r4) {
            r1 = this;
            java.lang.String r0 = "density"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.f83986a = r2
            r1.f83987b = r4
            int r2 = r2 - r3
            float r2 = (float) r2
            r1.f83988c = r2
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            r1.f83989d = r2
            return
    }

    public final void a(com.apple.android.music.ui.modal.EnumC4126u0 r2, float r3) {
            r1 = this;
            java.lang.String r0 = "$this$at"
            kotlin.jvm.internal.l.g(r2, r0)
            java.util.LinkedHashMap r0 = r1.f83989d
            float r1 = r1.f83988c
            float r1 = java.lang.Math.max(r3, r1)
            java.lang.Float r1 = java.lang.Float.valueOf(r1)
            r0.put(r2, r1)
            return
    }
}
