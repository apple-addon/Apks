package p106Ei;

import android.graphics.BlendMode;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.View;
import be.C9969Q;
import com.apple.android.music.R;
import com.google.android.gms.internal.cast.C16717c0;
import com.google.android.gms.internal.cast.C16863s2;
import dj.C18164c;
import ge.C18730K;
import ge.C18732b;
import ge.C18740j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Executor;
import ke.C19922c;
import kotlin.jvm.internal.C19981l;
import p025B3.C0236h;
import p101Ed.EnumC1063e;
import p205Jd.InterfaceC2864b;
import p286Nd.AbstractC3975e;
import p286Nd.C3972b;
import p286Nd.C3973c;
import p292Nj.AbstractC4044C;
import p292Nj.C4108j0;
import p292Nj.ExecutorC4085X;
import p419U0.C6544d;
import p419U0.C6545e;
import p452Ve.C7202l;
import p609e.InterfaceC18185C;
import p750le.InterfaceC20374n;

/* JADX INFO: renamed from: Ei.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1118N implements InterfaceC2864b, InterfaceC20374n {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ C1118N f3426a = new C1118N();

    /* JADX INFO: renamed from: a */
    public static final C6545e m1828a(C6544d c6544d, long j10, long j11, long j12, long j13) {
        return new C6545e(c6544d.f22021a, c6544d.f22022b, c6544d.f22023c, c6544d.f22024d, j10, j11, j12, j13);
    }

    /* JADX INFO: renamed from: b */
    public static final C6545e m1829b(float f10, float f11, float f12, float f13, long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j10 & 4294967295L));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(fIntBitsToFloat2)));
        return new C6545e(f10, f11, f12, f13, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits, jFloatToRawIntBits);
    }

    /* JADX INFO: renamed from: c */
    public static final void m1830c(InterfaceC1114J interfaceC1114J, C18164c fqName, ArrayList arrayList) {
        C19981l.m26525g(interfaceC1114J, "<this>");
        C19981l.m26525g(fqName, "fqName");
        if (interfaceC1114J instanceof InterfaceC1119O) {
            ((InterfaceC1119O) interfaceC1114J).mo1827c(fqName, arrayList);
        } else {
            arrayList.addAll(interfaceC1114J.mo1824b(fqName));
        }
    }

    /* JADX INFO: renamed from: d */
    public static final AbstractC4044C m1831d(Executor executor) {
        AbstractC4044C abstractC4044C;
        ExecutorC4085X executorC4085X = executor instanceof ExecutorC4085X ? (ExecutorC4085X) executor : null;
        return (executorC4085X == null || (abstractC4044C = executorC4085X.f13767a) == null) ? new C4108j0(executor) : abstractC4044C;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m1832e(InterfaceC1114J interfaceC1114J, C18164c fqName) {
        C19981l.m26525g(interfaceC1114J, "<this>");
        C19981l.m26525g(fqName, "fqName");
        return interfaceC1114J instanceof InterfaceC1119O ? ((InterfaceC1119O) interfaceC1114J).mo1826a(fqName) : m1834g(interfaceC1114J, fqName).isEmpty();
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m1833f(C6545e c6545e) {
        long j10 = c6545e.f22029e;
        return (j10 >>> 32) == (4294967295L & j10) && j10 == c6545e.f22030f && j10 == c6545e.f22031g && j10 == c6545e.f22032h;
    }

    /* JADX INFO: renamed from: g */
    public static final ArrayList m1834g(InterfaceC1114J interfaceC1114J, C18164c fqName) {
        C19981l.m26525g(interfaceC1114J, "<this>");
        C19981l.m26525g(fqName, "fqName");
        ArrayList arrayList = new ArrayList();
        m1830c(interfaceC1114J, fqName, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: h */
    public static final void m1835h(View view, InterfaceC18185C interfaceC18185C) {
        C19981l.m26525g(view, "<this>");
        view.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, interfaceC18185C);
    }

    /* JADX INFO: renamed from: i */
    public static final BlendMode m1836i(int i10) {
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
    @Override // p750le.InterfaceC20374n
    public void accept(Object obj, Object obj2) throws RemoteException {
        C18732b c18732b = C9969Q.f36485H;
        C18740j c18740j = (C18740j) ((C18730K) obj).m27411z();
        C19922c c19922cM20649a = C16863s2.m20649a();
        Parcel parcelM20487s = c18740j.m20487s();
        C16717c0.m20495b(parcelM20487s, c19922cM20649a);
        c18740j.m20485M3(parcelM20487s, 19);
        ((C7202l) obj2).m9686b(Boolean.TRUE);
    }

    @Override // p535Zh.InterfaceC8343a
    public Object get() {
        C0236h c0236h = new C0236h();
        HashMap map = new HashMap();
        EnumC1063e enumC1063e = EnumC1063e.DEFAULT;
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC1063e, new C3973c(30000L, 86400000L, set));
        EnumC1063e enumC1063e2 = EnumC1063e.HIGHEST;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC1063e2, new C3973c(1000L, 86400000L, set));
        EnumC1063e enumC1063e3 = EnumC1063e.VERY_LOW;
        if (set == null) {
            throw new NullPointerException("Null flags");
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(AbstractC3975e.b.DEVICE_IDLE)));
        if (setUnmodifiableSet == null) {
            throw new NullPointerException("Null flags");
        }
        map.put(enumC1063e3, new C3973c(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() < EnumC1063e.values().length) {
            throw new IllegalStateException("Not all priorities have been configured");
        }
        new HashMap();
        return new C3972b(c0236h, map);
    }
}
