package p331q0;

import I.C1231c;
import I.C1270w;
import I.D;
import I.R0;
import O1.f;
import Q.b;
import Q.d;
import Q.g;
import Q.j;
import Q.m;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p129fi.a;
import p150gi.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final R0<f> f68990a = new R0<>(120, D.f6594a, 2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final R0<f> f68991b = new R0<>(BR.friendsSetting, new C1270w(0.4f, 0.0f, 0.6f, 1.0f), 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final R0<f> f68992c = new R0<>(120, new C1270w(0.4f, 0.0f, 0.6f, 1.0f), 2);

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r1
      0x0009: PHI (r1v3 I.R0<O1.f>) = 
      (r1v0 I.R0<O1.f>)
      (r1v0 I.R0<O1.f>)
      (r1v0 I.R0<O1.f>)
      (r1v4 I.R0<O1.f>)
      (r1v4 I.R0<O1.f>)
      (r1v4 I.R0<O1.f>)
      (r1v4 I.R0<O1.f>)
     binds: [B:19:0x0022, B:22:0x0027, B:28:0x0033, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object a(C1231c c1231c, float f10, j jVar, j jVar2, c cVar) {
        R0<f> r10;
        R0<f> r11 = null;
        if (jVar2 != null) {
            boolean z10 = jVar2 instanceof m.b;
            r10 = f68990a;
            if (z10 || (jVar2 instanceof b) || (jVar2 instanceof g) || (jVar2 instanceof d)) {
                r11 = r10;
            }
        } else if (jVar != null) {
            boolean z11 = jVar instanceof m.b;
            r10 = f68991b;
            if (z11 || (jVar instanceof b)) {
                r11 = r10;
            } else if (jVar instanceof g) {
                r11 = f68992c;
            } else if (jVar instanceof d) {
                r11 = r10;
            }
        }
        R0<f> r12 = r11;
        if (r12 != null) {
            Object objC = C1231c.c(c1231c, new f(f10), r12, null, cVar, 12);
            return objC == a.COROUTINE_SUSPENDED ? objC : Unit.f62964a;
        }
        Object objE = c1231c.e(new f(f10), cVar);
        return objE == a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }
}
