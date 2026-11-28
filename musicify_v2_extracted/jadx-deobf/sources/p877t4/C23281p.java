package p877t4;

import java.util.ArrayList;
import java.util.Arrays;
import p047C3.C0519d0;
import p512Yf.C7991a;
import p521Z3.InterfaceC8180J;

/* JADX INFO: renamed from: t4.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23281p implements InterfaceC8180J {

    /* JADX INFO: renamed from: a */
    public final int f77806a;

    /* JADX INFO: renamed from: b */
    public final C7991a f77807b;

    public C23281p(int i10, int[] iArr) {
        C7991a c7991a;
        this.f77806a = i10;
        if (iArr != null) {
            C7991a c7991a2 = C7991a.f27342c;
            c7991a = iArr.length == 0 ? C7991a.f27342c : new C7991a(Arrays.copyOf(iArr, iArr.length));
        } else {
            c7991a = C7991a.f27342c;
        }
        this.f77807b = c7991a;
    }

    public final String toString() {
        C7991a c7991a = this.f77807b;
        ArrayList arrayList = new ArrayList(c7991a.f27344b);
        for (int i10 = 0; i10 < c7991a.f27344b; i10++) {
            arrayList.add(C0519d0.m985b0(c7991a.m10447a(i10)));
        }
        return "UnsupportedBrands{major=" + C0519d0.m985b0(this.f77806a) + ", compatible=" + arrayList + "}";
    }
}
