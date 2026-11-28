package p941x0;

import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import kotlin.Unit;
import p170I.C2047D;
import p170I.C2075R0;
import p170I.C2098c;
import p170I.C2158w;
import p295O1.C4292f;
import p335Q.C4700b;
import p335Q.C4702d;
import p335Q.C4705g;
import p335Q.InterfaceC4708j;
import p335Q.InterfaceC4711m;

/* JADX INFO: renamed from: x0.Z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24798Z {

    /* JADX INFO: renamed from: a */
    public static final C2075R0<C4292f> f84429a;

    /* JADX INFO: renamed from: b */
    public static final C2075R0<C4292f> f84430b;

    /* JADX INFO: renamed from: c */
    public static final C2075R0<C4292f> f84431c;

    static {
        C2158w c2158w = new C2158w(0.4f, 0.0f, 0.6f, 1.0f);
        f84429a = new C2075R0<>(120, C2047D.f6659a, 2);
        f84430b = new C2075R0<>(C13449BR.friendsSetting, c2158w, 2);
        f84431c = new C2075R0<>(120, c2158w, 2);
    }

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
    /* JADX INFO: renamed from: a */
    public static final Object m30882a(C2098c c2098c, float f10, InterfaceC4708j interfaceC4708j, InterfaceC4708j interfaceC4708j2, AbstractC18781i abstractC18781i) {
        C2075R0<C4292f> c2075r0;
        C2075R0<C4292f> c2075r1 = null;
        if (interfaceC4708j2 != null) {
            boolean z10 = interfaceC4708j2 instanceof InterfaceC4711m.b;
            c2075r0 = f84429a;
            if (z10 || (interfaceC4708j2 instanceof C4700b) || (interfaceC4708j2 instanceof C4705g) || (interfaceC4708j2 instanceof C4702d)) {
                c2075r1 = c2075r0;
            }
        } else if (interfaceC4708j != null) {
            boolean z11 = interfaceC4708j instanceof InterfaceC4711m.b;
            c2075r0 = f84430b;
            if (z11 || (interfaceC4708j instanceof C4700b)) {
                c2075r1 = c2075r0;
            } else if (interfaceC4708j instanceof C4705g) {
                c2075r1 = f84431c;
            } else if (interfaceC4708j instanceof C4702d) {
                c2075r1 = c2075r0;
            }
        }
        C2075R0<C4292f> c2075r2 = c2075r1;
        if (c2075r2 != null) {
            Object objM3480c = C2098c.m3480c(c2098c, new C4292f(f10), c2075r2, null, abstractC18781i, 12);
            return objM3480c == EnumC18475a.COROUTINE_SUSPENDED ? objM3480c : Unit.f64582a;
        }
        Object objM3482e = c2098c.m3482e(new C4292f(f10), abstractC18781i);
        return objM3482e == EnumC18475a.COROUTINE_SUSPENDED ? objM3482e : Unit.f64582a;
    }
}
