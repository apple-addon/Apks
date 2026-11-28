package Ei;

import Nj.C1706j0;
import android.graphics.BlendMode;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import com.apple.android.music.R;
import com.google.android.gms.internal.cast.C4369c0;
import com.google.android.gms.internal.cast.C4498s2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import p146ge.C4993b;
import p146ge.C5001j;
import p245le.InterfaceC5409n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N implements Jd.b, InterfaceC5409n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ N f3418a = new N();

    public static final U0.e a(U0.d dVar, long j10, long j11, long j12, long j13) {
        return new U0.e(dVar.f21745a, dVar.f21746b, dVar.f21747c, dVar.f21748d, j10, j11, j12, j13);
    }

    public static final U0.e b(float f10, float f11, float f12, float f13, long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
        return new U0.e(f10, f11, f12, f13, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    public static final void c(J j10, p087dj.c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.l.g(j10, "<this>");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        if (j10 instanceof O) {
            ((O) j10).c(fqName, arrayList);
        } else {
            arrayList.addAll(j10.b(fqName));
        }
    }

    public static final Nj.C d(Executor executor) {
        Nj.C c10;
        Nj.X x10 = executor instanceof Nj.X ? (Nj.X) executor : null;
        return (x10 == null || (c10 = x10.f13593a) == null) ? new C1706j0(executor) : c10;
    }

    public static final boolean e(J j10, p087dj.c fqName) {
        kotlin.jvm.internal.l.g(j10, "<this>");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        return j10 instanceof O ? ((O) j10).a(fqName) : g(j10, fqName).isEmpty();
    }

    public static final boolean f(U0.e eVar) {
        long j10 = eVar.f21753e;
        return (j10 >>> 32) == (4294967295L & j10) && j10 == eVar.f21754f && j10 == eVar.f21755g && j10 == eVar.f21756h;
    }

    public static final ArrayList g(J j10, p087dj.c fqName) {
        kotlin.jvm.internal.l.g(j10, "<this>");
        kotlin.jvm.internal.l.g(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        c(j10, fqName, arrayList);
        return arrayList;
    }

    public static final void h(View view, p089e.C c10) {
        kotlin.jvm.internal.l.g(view, "<this>");
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, c10);
    }

    public static final BlendMode i(int i10) {
        if (i10 == 0) {
            return BlendMode.CLEAR;
        }
        if (i10 == 27) {
            return BlendMode.COLOR;
        }
        if (i10 == 19) {
            return BlendMode.COLOR_BURN;
        }
        if (i10 == 18) {
            return BlendMode.COLOR_DODGE;
        }
        if (i10 == 16) {
            return BlendMode.DARKEN;
        }
        if (i10 == 22) {
            return BlendMode.DIFFERENCE;
        }
        if (i10 == 2) {
            return BlendMode.DST;
        }
        if (i10 == 10) {
            return BlendMode.DST_ATOP;
        }
        if (i10 == 6) {
            return BlendMode.DST_IN;
        }
        if (i10 == 8) {
            return BlendMode.DST_OUT;
        }
        if (i10 == 4) {
            return BlendMode.DST_OVER;
        }
        if (i10 == 23) {
            return BlendMode.EXCLUSION;
        }
        if (i10 == 20) {
            return BlendMode.HARD_LIGHT;
        }
        if (i10 == 25) {
            return BlendMode.HUE;
        }
        if (i10 == 17) {
            return BlendMode.LIGHTEN;
        }
        if (i10 == 28) {
            return BlendMode.LUMINOSITY;
        }
        if (i10 == 13) {
            return BlendMode.MODULATE;
        }
        if (i10 == 24) {
            return BlendMode.MULTIPLY;
        }
        if (i10 == 15) {
            return BlendMode.OVERLAY;
        }
        if (i10 == 26) {
            return BlendMode.SATURATION;
        }
        if (i10 == 14) {
            return BlendMode.SCREEN;
        }
        if (i10 == 21) {
            return BlendMode.SOFT_LIGHT;
        }
        if (i10 == 1) {
            return BlendMode.SRC;
        }
        if (i10 == 9) {
            return BlendMode.SRC_ATOP;
        }
        if (i10 == 5) {
            return BlendMode.SRC_IN;
        }
        if (i10 == 7) {
            return BlendMode.SRC_OUT;
        }
        return i10 == 3 ? BlendMode.SRC_OVER : BlendMode.SRC_IN;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p245le.InterfaceC5409n
    public void accept(Object obj, Object obj2) throws RemoteException {
        C4993b c4993b = p038be.Q.f35930H;
        C5001j c5001j = (C5001j) ((p146ge.K) obj).z();
        p227ke.c cVarA = C4498s2.a();
        Parcel parcelS = c5001j.s();
        C4369c0.b(parcelS, cVarA);
        c5001j.M3(parcelS, 19);
        ((Ve.l) obj2).b(Boolean.TRUE);
    }

    @Override // Zh.a
    public Object get() {
        B3.h hVar = new B3.h();
        HashMap map = new HashMap();
        Ed.e eVar = Ed.e.DEFAULT;
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(eVar, new Nd.c(30000L, 86400000L, set));
        Ed.e eVar2 = Ed.e.HIGHEST;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(eVar2, new Nd.c(1000L, 86400000L, set));
        Ed.e eVar3 = Ed.e.VERY_LOW;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(Nd.e.b.DEVICE_IDLE)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(eVar3, new Nd.c(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() < Ed.e.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new Nd.b(hVar, map);
    }
}
