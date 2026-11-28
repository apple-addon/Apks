package p984z0;

import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import p016Ag.C0134b;
import p195J3.C2533x;

/* JADX INFO: renamed from: z0.k1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25597k1 {

    /* JADX INFO: renamed from: a */
    public final C25600l1 f87958a;

    /* JADX INFO: renamed from: b */
    public final int[] f87959b;

    /* JADX INFO: renamed from: c */
    public final int f87960c;

    /* JADX INFO: renamed from: d */
    public Object[] f87961d;

    /* JADX INFO: renamed from: e */
    public final int f87962e;

    /* JADX INFO: renamed from: f */
    public boolean f87963f;

    /* JADX INFO: renamed from: g */
    public int f87964g;

    /* JADX INFO: renamed from: h */
    public int f87965h;

    /* JADX INFO: renamed from: i */
    public int f87966i;

    /* JADX INFO: renamed from: j */
    public final C0134b f87967j;

    /* JADX INFO: renamed from: k */
    public int f87968k;

    /* JADX INFO: renamed from: l */
    public int f87969l;

    /* JADX INFO: renamed from: m */
    public int f87970m;

    /* JADX INFO: renamed from: n */
    public boolean f87971n;

    public C25597k1(C25600l1 c25600l1) {
        this.f87958a = c25600l1;
        this.f87959b = c25600l1.f87977a;
        int i10 = c25600l1.f87978b;
        this.f87960c = i10;
        this.f87961d = c25600l1.f87979c;
        this.f87962e = c25600l1.f87980d;
        this.f87965h = i10;
        this.f87966i = -1;
        this.f87967j = new C0134b();
    }

    /* JADX INFO: renamed from: a */
    public final C25565a m31766a(int i10) {
        ArrayList<C25565a> arrayList = this.f87958a.f87985j;
        int iM31841e = C25606n1.m31841e(arrayList, i10, this.f87960c);
        if (iM31841e >= 0) {
            return arrayList.get(iM31841e);
        }
        C25565a c25565a = new C25565a(i10);
        arrayList.add(-(iM31841e + 1), c25565a);
        return c25565a;
    }

    /* JADX INFO: renamed from: b */
    public final Object m31767b(int i10, int[] iArr) {
        int i11 = i10 * 5;
        int i12 = iArr[i11 + 1];
        if ((268435456 & i12) != 0) {
            return this.f87961d[i11 >= iArr.length ? iArr.length : iArr[i11 + 4] + Integer.bitCount(i12 >> 29)];
        }
        return InterfaceC25604n.a.f87992a;
    }

    /* JADX INFO: renamed from: c */
    public final void m31768c() {
        this.f87963f = true;
        C25600l1 c25600l1 = this.f87958a;
        c25600l1.getClass();
        if (this.f87958a != c25600l1 || c25600l1.f87981e <= 0) {
            C25628v.m31960a("Unexpected reader close()");
        }
        c25600l1.f87981e--;
        this.f87961d = new Object[0];
    }

    /* JADX INFO: renamed from: d */
    public final boolean m31769d(int i10) {
        return (this.f87959b[(i10 * 5) + 1] & 67108864) != 0;
    }

    /* JADX INFO: renamed from: e */
    public final void m31770e() {
        if (this.f87968k == 0) {
            if (!(this.f87964g == this.f87965h)) {
                C25628v.m31960a("endGroup() not called at the end of a group");
            }
            int i10 = (this.f87966i * 5) + 2;
            int[] iArr = this.f87959b;
            int i11 = iArr[i10];
            this.f87966i = i11;
            int i12 = this.f87960c;
            this.f87965h = i11 < 0 ? i12 : C25606n1.m31837a(i11, iArr) + i11;
            int iM311b = this.f87967j.m311b();
            if (iM311b < 0) {
                this.f87969l = 0;
                this.f87970m = 0;
            } else {
                this.f87969l = iM311b;
                this.f87970m = i11 >= i12 - 1 ? this.f87962e : iArr[((i11 + 1) * 5) + 4];
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final Object m31771f() {
        int i10 = this.f87964g;
        if (i10 < this.f87965h) {
            return m31767b(i10, this.f87959b);
        }
        return 0;
    }

    /* JADX INFO: renamed from: g */
    public final int m31772g() {
        int i10 = this.f87964g;
        if (i10 >= this.f87965h) {
            return 0;
        }
        return this.f87959b[i10 * 5];
    }

    /* JADX INFO: renamed from: h */
    public final Object m31773h(int i10, int i11) {
        int[] iArr = this.f87959b;
        int iM31839c = C25606n1.m31839c(i10, iArr);
        int i12 = i10 + 1;
        int i13 = iM31839c + i11;
        return i13 < (i12 < this.f87960c ? iArr[(i12 * 5) + 4] : this.f87962e) ? this.f87961d[i13] : InterfaceC25604n.a.f87992a;
    }

    /* JADX INFO: renamed from: i */
    public final int m31774i(int i10) {
        return this.f87959b[i10 * 5];
    }

    /* JADX INFO: renamed from: j */
    public final boolean m31775j(int i10) {
        return (this.f87959b[(i10 * 5) + 1] & 134217728) != 0;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m31776k(int i10) {
        return (this.f87959b[(i10 * 5) + 1] & 536870912) != 0;
    }

    /* JADX INFO: renamed from: l */
    public final boolean m31777l(int i10) {
        return (this.f87959b[(i10 * 5) + 1] & C16311C.BUFFER_FLAG_ENCRYPTED) != 0;
    }

    /* JADX INFO: renamed from: m */
    public final Object m31778m() {
        int i10;
        if (this.f87968k > 0 || (i10 = this.f87969l) >= this.f87970m) {
            this.f87971n = false;
            return InterfaceC25604n.a.f87992a;
        }
        this.f87971n = true;
        Object[] objArr = this.f87961d;
        this.f87969l = i10 + 1;
        return objArr[i10];
    }

    /* JADX INFO: renamed from: n */
    public final Object m31779n(int i10) {
        int i11 = i10 * 5;
        int[] iArr = this.f87959b;
        int i12 = iArr[i11 + 1] & C16311C.BUFFER_FLAG_ENCRYPTED;
        if (i12 != 0) {
            return i12 != 0 ? this.f87961d[iArr[i11 + 4]] : InterfaceC25604n.a.f87992a;
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final int m31780o(int i10) {
        return this.f87959b[(i10 * 5) + 1] & 67108863;
    }

    /* JADX INFO: renamed from: p */
    public final Object m31781p(int i10, int[] iArr) {
        int i11 = i10 * 5;
        int i12 = iArr[i11 + 1];
        if ((536870912 & i12) == 0) {
            return null;
        }
        return this.f87961d[Integer.bitCount(i12 >> 30) + iArr[i11 + 4]];
    }

    /* JADX INFO: renamed from: q */
    public final int m31782q(int i10) {
        return this.f87959b[(i10 * 5) + 2];
    }

    /* JADX INFO: renamed from: r */
    public final void m31783r(int i10) {
        if (!(this.f87968k == 0)) {
            C25628v.m31960a("Cannot reposition while in an empty region");
        }
        this.f87964g = i10;
        int[] iArr = this.f87959b;
        int i11 = this.f87960c;
        int i12 = i10 < i11 ? iArr[(i10 * 5) + 2] : -1;
        if (i12 != this.f87966i) {
            this.f87966i = i12;
            if (i12 < 0) {
                this.f87965h = i11;
            } else {
                this.f87965h = C25606n1.m31837a(i12, iArr) + i12;
            }
            this.f87969l = 0;
            this.f87970m = 0;
        }
    }

    /* JADX INFO: renamed from: s */
    public final int m31784s() {
        if (!(this.f87968k == 0)) {
            C25628v.m31960a("Cannot skip while in an empty region");
        }
        int i10 = this.f87964g;
        int[] iArr = this.f87959b;
        int i11 = (iArr[(i10 * 5) + 1] & C16311C.BUFFER_FLAG_ENCRYPTED) == 0 ? iArr[(i10 * 5) + 1] & 67108863 : 1;
        this.f87964g = C25606n1.m31837a(i10, iArr) + i10;
        return i11;
    }

    /* JADX INFO: renamed from: t */
    public final void m31785t() {
        if (!(this.f87968k == 0)) {
            C25628v.m31960a("Cannot skip the enclosing group while in an empty region");
        }
        this.f87964g = this.f87965h;
        this.f87969l = 0;
        this.f87970m = 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SlotReader(current=");
        sb2.append(this.f87964g);
        sb2.append(", key=");
        sb2.append(m31772g());
        sb2.append(", parent=");
        sb2.append(this.f87966i);
        sb2.append(", end=");
        return C2533x.m4043d(sb2, this.f87965h, ')');
    }

    /* JADX INFO: renamed from: u */
    public final void m31786u() {
        if (this.f87968k <= 0) {
            int i10 = this.f87966i;
            int i11 = this.f87964g;
            int[] iArr = this.f87959b;
            if (!(iArr[(i11 * 5) + 2] == i10)) {
                C25535K0.m31694a("Invalid slot table detected");
            }
            int i12 = this.f87969l;
            int i13 = this.f87970m;
            C0134b c0134b = this.f87967j;
            if (i12 == 0 && i13 == 0) {
                c0134b.m312c(-1);
            } else {
                c0134b.m312c(i12);
            }
            this.f87966i = i11;
            this.f87965h = C25606n1.m31837a(i11, iArr) + i11;
            int i14 = i11 + 1;
            this.f87964g = i14;
            this.f87969l = C25606n1.m31839c(i11, iArr);
            this.f87970m = i11 >= this.f87960c - 1 ? this.f87962e : iArr[(i14 * 5) + 4];
        }
    }
}
