package cf;

import android.view.View;
import java.util.WeakHashMap;
import p855rf.C22957A;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;

/* JADX INFO: renamed from: cf.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C10336c implements C22957A.b {
    @Override // p855rf.C22957A.b
    /* JADX INFO: renamed from: b */
    public final C24877V mo224b(View view, C24877V c24877v, C22957A.c cVar) {
        cVar.f76676d = c24877v.m30979a() + cVar.f76676d;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        boolean z10 = view.getLayoutDirection() == 1;
        int iM30980b = c24877v.m30980b();
        int iM30981c = c24877v.m30981c();
        int i10 = cVar.f76673a + (z10 ? iM30981c : iM30980b);
        cVar.f76673a = i10;
        int i11 = cVar.f76675c;
        if (!z10) {
            iM30980b = iM30981c;
        }
        int i12 = i11 + iM30980b;
        cVar.f76675c = i12;
        view.setPaddingRelative(i10, cVar.f76674b, i12, cVar.f76676d);
        return c24877v;
    }
}
