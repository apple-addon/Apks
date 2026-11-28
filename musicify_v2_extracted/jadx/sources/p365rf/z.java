package p365rf;

import android.view.View;
import com.google.android.material.bottomappbar.BottomAppBar;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;
import p468x2.V;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements A.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f75131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f75132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f75133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar.c f75134d;

    public z(boolean z10, boolean z11, boolean z12, BottomAppBar.c cVar) {
        this.f75131a = z10;
        this.f75132b = z11;
        this.f75133c = z12;
        this.f75134d = cVar;
    }

    @Override // rf.A.b
    public final V b(View view, V v9, A.c cVar) {
        if (this.f75131a) {
            cVar.f74954d = v9.a() + cVar.f74954d;
        }
        boolean zD = A.d(view);
        if (this.f75132b) {
            if (zD) {
                cVar.f74953c = v9.b() + cVar.f74953c;
            } else {
                cVar.f74951a = v9.b() + cVar.f74951a;
            }
        }
        if (this.f75133c) {
            if (zD) {
                cVar.f74951a = v9.c() + cVar.f74951a;
            } else {
                cVar.f74953c = v9.c() + cVar.f74953c;
            }
        }
        int i10 = cVar.f74951a;
        int i11 = cVar.f74953c;
        int i12 = cVar.f74954d;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        view.setPaddingRelative(i10, cVar.f74952b, i11, i12);
        this.f75134d.b(view, v9, cVar);
        return v9;
    }
}
