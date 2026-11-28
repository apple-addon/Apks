package com.google.android.gms.internal.cast;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.cast.s6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC4502s6 implements Iterable, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4494r6 f53286b = new C4494r6(Q6.f52974b);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53287a = 0;

    static {
        int i10 = C4455m6.f53209a;
    }

    public static void r(int i10) {
        if (((i10 - 47) | 47) >= 0) {
            return;
        }
        throw new IndexOutOfBoundsException(C3.c0.a(i10, "End index: 47 >= ", new StringBuilder(String.valueOf(47).length() + 15 + String.valueOf(i10).length())));
    }

    public abstract byte d(int i10);

    public abstract byte e(int i10);

    public abstract boolean equals(Object obj);

    public abstract int f();

    public abstract C4494r6 g();

    public final int hashCode() {
        int iQ = this.f53287a;
        if (iQ == 0) {
            int iF = f();
            iQ = q(iF, iF);
            if (iQ == 0) {
                iQ = 1;
            }
            this.f53287a = iQ;
        }
        return iQ;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C4471o6(this);
    }

    public abstract void n(C4510t6 c4510t6) throws IOException;

    public abstract int q(int i10, int i11);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return J3.B.a(J3.G.c("<ByteString@", f(), hexString, " size=", " contents=\""), f() <= 50 ? C4553z1.a(this) : C4553z1.a(g()).concat("..."), "\">");
    }
}
