package p355Qj;

import com.google.android.exoplayer2.util.Log;
import p118F9.C1357c;
import p334Pj.EnumC4675a;
import p376Rj.C5495j;
import p436Uj.C6898y;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Qj.q0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4885q0 {

    /* JADX INFO: renamed from: a */
    public static final C6898y f16386a = new C6898y("NO_VALUE");

    /* JADX INFO: renamed from: a */
    public static final C4881o0 m7124a(int i10, int i11, EnumC4675a enumC4675a) {
        if (i10 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "replay cannot be negative, but was ").toString());
        }
        if (i11 < 0) {
            throw new IllegalArgumentException(C1357c.m2282a(i11, "extraBufferCapacity cannot be negative, but was ").toString());
        }
        if (i10 <= 0 && i11 <= 0 && enumC4675a != EnumC4675a.SUSPEND) {
            throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + enumC4675a).toString());
        }
        int i12 = i11 + i10;
        if (i12 < 0) {
            i12 = Log.LOG_LEVEL_OFF;
        }
        return new C4881o0(i10, i12, enumC4675a);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ C4881o0 m7125b(int i10, int i11, EnumC4675a enumC4675a, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        if ((i12 & 4) != 0) {
            enumC4675a = EnumC4675a.SUSPEND;
        }
        return m7124a(i10, i11, enumC4675a);
    }

    /* JADX INFO: renamed from: c */
    public static final void m7126c(Object[] objArr, long j10, Object obj) {
        objArr[((int) j10) & (objArr.length - 1)] = obj;
    }

    /* JADX INFO: renamed from: d */
    public static final <T> InterfaceC4864g<T> m7127d(InterfaceC4879n0<? extends T> interfaceC4879n0, InterfaceC18310e interfaceC18310e, int i10, EnumC4675a enumC4675a) {
        return ((i10 == 0 || i10 == -3) && enumC4675a == EnumC4675a.SUSPEND) ? interfaceC4879n0 : new C5495j(i10, enumC4675a, interfaceC4879n0, interfaceC18310e);
    }
}
