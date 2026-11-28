package p394t4;

import C3.d0;
import Yf.a;
import Z3.J;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p implements J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f76062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f76063b;

    public p(int i10, int[] iArr) {
        a aVar;
        this.f76062a = i10;
        if (iArr != null) {
            a aVar2 = a.f26975c;
            aVar = iArr.length == 0 ? a.f26975c : new a(Arrays.copyOf(iArr, iArr.length));
        } else {
            aVar = a.f26975c;
        }
        this.f76063b = aVar;
    }

    public final String toString() {
        a aVar = this.f76063b;
        ArrayList arrayList = new ArrayList(aVar.f26977b);
        for (int i10 = 0; i10 < aVar.f26977b; i10++) {
            arrayList.add(d0.b0(aVar.a(i10)));
        }
        return "UnsupportedBrands{major=" + d0.b0(this.f76062a) + ", compatible=" + arrayList + "}";
    }
}
