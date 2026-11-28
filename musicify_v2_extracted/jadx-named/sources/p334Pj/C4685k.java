package p334Pj;

import com.google.android.exoplayer2.util.Log;

/* JADX INFO: renamed from: Pj.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4685k {
    /* JADX INFO: renamed from: a */
    public static C4677c m6971a(int i10, int i11, EnumC4675a enumC4675a) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            enumC4675a = EnumC4675a.SUSPEND;
        }
        if (i10 == -2) {
            if (enumC4675a != EnumC4675a.SUSPEND) {
                return new C4691q(1, enumC4675a);
            }
            InterfaceC4682h.f15734p.getClass();
            return new C4677c(InterfaceC4682h.a.f15736b);
        }
        if (i10 == -1) {
            if (enumC4675a == EnumC4675a.SUSPEND) {
                return new C4691q(1, EnumC4675a.DROP_OLDEST);
            }
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow");
        }
        if (i10 == 0) {
            return enumC4675a == EnumC4675a.SUSPEND ? new C4677c(0) : new C4691q(1, enumC4675a);
        }
        if (i10 != Integer.MAX_VALUE) {
            return enumC4675a == EnumC4675a.SUSPEND ? new C4677c(i10) : new C4691q(i10, enumC4675a);
        }
        return new C4677c(Log.LOG_LEVEL_OFF);
    }
}
