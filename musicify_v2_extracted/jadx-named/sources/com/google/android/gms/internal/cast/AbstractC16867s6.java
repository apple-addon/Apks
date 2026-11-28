package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import p047C3.C0517c0;
import p195J3.C2446B;
import p195J3.C2456G;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s6 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC16867s6 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b */
    public static final C16858r6 f54726b = new C16858r6(C16626Q6.f54410b);

    /* JADX INFO: renamed from: a */
    public int f54727a = 0;

    static {
        int i10 = C16813m6.f54648a;
    }

    /* JADX INFO: renamed from: r */
    public static void m20659r(int i10) {
        if (((i10 - 47) | 47) >= 0) {
            return;
        }
        throw new IndexOutOfBoundsException(C0517c0.m955a(i10, "End index: 47 >= ", new StringBuilder(String.valueOf(47).length() + 15 + String.valueOf(i10).length())));
    }

    /* JADX INFO: renamed from: d */
    public abstract byte mo20633d(int i10);

    /* JADX INFO: renamed from: e */
    public abstract byte mo20634e(int i10);

    public abstract boolean equals(Object obj);

    /* JADX INFO: renamed from: f */
    public abstract int mo20635f();

    /* JADX INFO: renamed from: g */
    public abstract C16858r6 mo20645g();

    public final int hashCode() {
        int iMo20647q = this.f54727a;
        if (iMo20647q == 0) {
            int iMo20635f = mo20635f();
            iMo20647q = mo20647q(iMo20635f, iMo20635f);
            if (iMo20647q == 0) {
                iMo20647q = 1;
            }
            this.f54727a = iMo20647q;
        }
        return iMo20647q;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C16831o6(this);
    }

    /* JADX INFO: renamed from: n */
    public abstract void mo20646n(C16876t6 c16876t6) throws IOException;

    /* JADX INFO: renamed from: q */
    public abstract int mo20647q(int i10, int i11);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return C2446B.m3847a(C2456G.m3869c("<ByteString@", mo20635f(), hexString, " size=", " contents=\""), mo20635f() <= 50 ? C16924z1.m20728a(this) : C16924z1.m20728a(mo20645g()).concat("..."), "\">");
    }
}
