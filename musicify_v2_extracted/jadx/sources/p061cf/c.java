package p061cf;

import android.view.View;
import java.util.WeakHashMap;
import p365rf.A;
import p468x2.E;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements A.b {
    @Override // rf.A.b
    public final V b(View view, V v9, A.c cVar) {
        cVar.f74954d = v9.a() + cVar.f74954d;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        boolean z10 = view.getLayoutDirection() == 1;
        int iB = v9.b();
        int iC = v9.c();
        int i10 = cVar.f74951a + (z10 ? iC : iB);
        cVar.f74951a = i10;
        int i11 = cVar.f74953c;
        if (!z10) {
            iB = iC;
        }
        int i12 = i11 + iB;
        cVar.f74953c = i12;
        view.setPaddingRelative(i10, cVar.f74952b, i12, cVar.f74954d);
        return v9;
    }
}
