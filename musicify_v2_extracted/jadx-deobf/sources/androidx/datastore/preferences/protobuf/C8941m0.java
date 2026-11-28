package androidx.datastore.preferences.protobuf;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8941m0 {

    /* JADX INFO: renamed from: f */
    public static final C8941m0 f31184f = new C8941m0(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a */
    public int f31185a;

    /* JADX INFO: renamed from: b */
    public int[] f31186b;

    /* JADX INFO: renamed from: c */
    public Object[] f31187c;

    /* JADX INFO: renamed from: d */
    public int f31188d;

    /* JADX INFO: renamed from: e */
    public boolean f31189e;

    public C8941m0() {
        this(0, new int[8], new Object[8], true);
    }

    /* JADX INFO: renamed from: a */
    public final void m11999a(int i10) {
        int[] iArr = this.f31186b;
        if (i10 > iArr.length) {
            int i11 = this.f31185a;
            int i12 = (i11 / 2) + i11;
            if (i12 >= i10) {
                i10 = i12;
            }
            if (i10 < 8) {
                i10 = 8;
            }
            this.f31186b = Arrays.copyOf(iArr, i10);
            this.f31187c = Arrays.copyOf(this.f31187c, i10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m12000b() {
        int iM11941h;
        int iM11943j;
        int iM11941h2;
        int i10 = this.f31188d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f31185a; i12++) {
            int i13 = this.f31186b[i12];
            int i14 = i13 >>> 3;
            int i15 = i13 & 7;
            if (i15 != 0) {
                if (i15 == 1) {
                    ((Long) this.f31187c[i12]).getClass();
                    iM11941h2 = AbstractC8936k.m11941h(i14) + 8;
                } else if (i15 == 2) {
                    iM11941h2 = AbstractC8936k.m11935b(i14, (AbstractC8930h) this.f31187c[i12]);
                } else if (i15 == 3) {
                    iM11941h = AbstractC8936k.m11941h(i14) * 2;
                    iM11943j = ((C8941m0) this.f31187c[i12]).m12000b();
                } else {
                    if (i15 != 5) {
                        throw new IllegalStateException(C8960z.m12086b());
                    }
                    ((Integer) this.f31187c[i12]).getClass();
                    iM11941h2 = AbstractC8936k.m11941h(i14) + 4;
                }
                i11 = iM11941h2 + i11;
            } else {
                long jLongValue = ((Long) this.f31187c[i12]).longValue();
                iM11941h = AbstractC8936k.m11941h(i14);
                iM11943j = AbstractC8936k.m11943j(jLongValue);
            }
            i11 = iM11943j + iM11941h + i11;
        }
        this.f31188d = i11;
        return i11;
    }

    /* JADX INFO: renamed from: c */
    public final void m12001c(int i10, Object obj) {
        if (!this.f31189e) {
            throw new UnsupportedOperationException();
        }
        m11999a(this.f31185a + 1);
        int[] iArr = this.f31186b;
        int i11 = this.f31185a;
        iArr[i11] = i10;
        this.f31187c[i11] = obj;
        this.f31185a = i11 + 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m12002d(InterfaceC8953s0 interfaceC8953s0) throws IOException {
        if (this.f31185a == 0) {
            return;
        }
        C8938l c8938l = (C8938l) interfaceC8953s0;
        c8938l.getClass();
        for (int i10 = 0; i10 < this.f31185a; i10++) {
            int i11 = this.f31186b[i10];
            Object obj = this.f31187c[i10];
            int i12 = i11 >>> 3;
            int i13 = i11 & 7;
            if (i13 == 0) {
                c8938l.f31181a.mo11949F(i12, ((Long) obj).longValue());
            } else if (i13 == 1) {
                c8938l.f31181a.mo11959s(i12, ((Long) obj).longValue());
            } else if (i13 == 2) {
                c8938l.m11976a(i12, (AbstractC8930h) obj);
            } else if (i13 == 3) {
                c8938l.getClass();
                AbstractC8936k abstractC8936k = c8938l.f31181a;
                abstractC8936k.mo11946C(i12, 3);
                ((C8941m0) obj).m12002d(interfaceC8953s0);
                abstractC8936k.mo11946C(i12, 4);
            } else {
                if (i13 != 5) {
                    throw new RuntimeException(C8960z.m12086b());
                }
                c8938l.f31181a.mo11957q(i12, ((Integer) obj).intValue());
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C8941m0)) {
            return false;
        }
        C8941m0 c8941m0 = (C8941m0) obj;
        int i10 = this.f31185a;
        if (i10 == c8941m0.f31185a) {
            int[] iArr = this.f31186b;
            int[] iArr2 = c8941m0.f31186b;
            for (int i11 = 0; i11 < i10; i11++) {
                if (iArr[i11] == iArr2[i11]) {
                }
            }
            Object[] objArr = this.f31187c;
            Object[] objArr2 = c8941m0.f31187c;
            int i12 = this.f31185a;
            for (int i13 = 0; i13 < i12; i13++) {
                if (objArr[i13].equals(objArr2[i13])) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10 = this.f31185a;
        int i11 = (527 + i10) * 31;
        int[] iArr = this.f31186b;
        int iHashCode = 17;
        int i12 = 17;
        for (int i13 = 0; i13 < i10; i13++) {
            i12 = (i12 * 31) + iArr[i13];
        }
        int i14 = (i11 + i12) * 31;
        Object[] objArr = this.f31187c;
        int i15 = this.f31185a;
        for (int i16 = 0; i16 < i15; i16++) {
            iHashCode = (iHashCode * 31) + objArr[i16].hashCode();
        }
        return i14 + iHashCode;
    }

    public C8941m0(int i10, int[] iArr, Object[] objArr, boolean z10) {
        this.f31188d = -1;
        this.f31185a = i10;
        this.f31186b = iArr;
        this.f31187c = objArr;
        this.f31189e = z10;
    }
}
