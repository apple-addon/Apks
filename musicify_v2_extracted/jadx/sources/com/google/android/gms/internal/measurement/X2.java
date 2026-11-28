package com.google.android.gms.internal.measurement;

import J3.C1358q;
import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Locale;
import p242la.C5335f0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class X2 implements Serializable, Iterable<Byte> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C4577c3 f53652b = new C4577c3(C4709v3.f53902b);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p221k8.V f53653c = new p221k8.V(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f53654a = 0;

    public static int e(int i10, int i11, int i12) {
        int i13 = i11 - i10;
        if ((i10 | i11 | i13 | (i12 - i11)) >= 0) {
            return i13;
        }
        if (i10 < 0) {
            throw new IndexOutOfBoundsException(C1358q.d(i10, "Beginning index: ", " < 0"));
        }
        if (i11 < i10) {
            throw new IndexOutOfBoundsException(J3.r.d(i10, i11, "Beginning index larger than ending index: ", ", "));
        }
        throw new IndexOutOfBoundsException(J3.r.d(i11, i12, "End index: ", " >= "));
    }

    public static C4577c3 g(byte[] bArr, int i10, int i11) {
        e(i10, i10 + i11, bArr.length);
        f53653c.getClass();
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        return new C4577c3(bArr2);
    }

    public abstract byte d(int i10);

    public abstract boolean equals(Object obj);

    public abstract C4577c3 f();

    public final int hashCode() {
        int iS = this.f53654a;
        if (iS == 0) {
            int iR = r();
            iS = s(iR, iR);
            if (iS == 0) {
                iS = 1;
            }
            this.f53654a = iS;
        }
        return iS;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator<Byte> iterator() {
        return new Z2(this);
    }

    public abstract void n(AbstractC4591e3.a aVar) throws IOException;

    public abstract byte q(int i10);

    public abstract int r();

    public abstract int s(int i10, int i11);

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        return J3.B.a(J3.G.c("<ByteString@", r(), hexString, " size=", " contents=\""), r() <= 50 ? C5335f0.J(this) : A.c.d(C5335f0.J(f()), "..."), "\">");
    }
}
