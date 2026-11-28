package p855rf;

import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import java.util.WeakHashMap;
import p943x2.C24861E;
import p943x2.C24873Q;
import p943x2.C24877V;

/* JADX INFO: renamed from: rf.z */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22986z implements C22957A.b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ boolean f76857a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f76858b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f76859c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ BottomAppBar.C17550c f76860d;

    public C22986z(boolean z10, boolean z11, boolean z12, BottomAppBar.C17550c c17550c) {
        this.f76857a = z10;
        this.f76858b = z11;
        this.f76859c = z12;
        this.f76860d = c17550c;
    }

    @Override // p855rf.C22957A.b
    /* JADX INFO: renamed from: b */
    public final C24877V mo224b(View view, C24877V c24877v, C22957A.c cVar) {
        if (this.f76857a) {
            cVar.f76676d = c24877v.m30979a() + cVar.f76676d;
        }
        boolean zM29278d = C22957A.m29278d(view);
        if (this.f76858b) {
            if (zM29278d) {
                cVar.f76675c = c24877v.m30980b() + cVar.f76675c;
            } else {
                cVar.f76673a = c24877v.m30980b() + cVar.f76673a;
            }
        }
        if (this.f76859c) {
            if (zM29278d) {
                cVar.f76673a = c24877v.m30981c() + cVar.f76673a;
            } else {
                cVar.f76675c = c24877v.m30981c() + cVar.f76675c;
            }
        }
        int i10 = cVar.f76673a;
        int i11 = cVar.f76675c;
        int i12 = cVar.f76676d;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        view.setPaddingRelative(i10, cVar.f76674b, i11, i12);
        this.f76860d.mo224b(view, c24877v, cVar);
        return c24877v;
    }
}
