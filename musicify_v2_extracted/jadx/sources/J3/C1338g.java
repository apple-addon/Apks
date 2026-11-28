package J3;

import C3.C1004w;
import J4.BinderC1495z1;
import J4.C1391e1;
import J4.m4;
import android.os.Bundle;
import android.os.Looper;
import android.text.format.Formatter;
import androidx.car.app.utils.RemoteUtils;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import com.apple.android.music.model.CollectionItemView;
import java.util.Objects;

/* JADX INFO: renamed from: J3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1338g implements C1004w.a, BinderC1495z1.a, RemoteUtils.a, androidx.fragment.app.M, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f7965b;

    public /* synthetic */ C1338g(InterfaceC1328b.a aVar, p509z3.D d10) {
        this.f7964a = 0;
        this.f7965b = d10;
    }

    @Override // androidx.car.app.utils.RemoteUtils.a
    public Object a() {
        androidx.car.app.utils.j.a();
        androidx.car.app.utils.j.a();
        throw null;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        com.apple.android.medialibrary.results.l lVar = (com.apple.android.medialibrary.results.l) obj;
        int i10 = BaseActivity.f41145R0;
        BaseActivity baseActivity = (BaseActivity) this.f7965b;
        baseActivity.getClass();
        if (lVar == null || lVar.getItemCount() <= 0) {
            return;
        }
        CollectionItemView itemAtIndex = lVar.getItemAtIndex(0);
        String fileSize = Formatter.formatFileSize(baseActivity, 100000000L);
        C3368b.c cVar = new C3368b.c();
        cVar.f40223a = baseActivity.getString(R.string.offline_item_too_big_for_network_title, fileSize);
        cVar.f40224b = baseActivity.getString(R.string.offline_item_too_big_for_network_body, itemAtIndex.getTitle());
        baseActivity.l0(cVar);
        lVar.release();
    }

    @Override // androidx.fragment.app.M
    public void b(String p8, Bundle bundle) {
        p308oi.p pVar = (p308oi.p) this.f7965b;
        kotlin.jvm.internal.l.g(p8, "p0");
        pVar.invoke(p8, bundle);
    }

    @Override // J4.BinderC1495z1.a
    public void f(C1391e1 c1391e1) {
        boolean z10;
        boolean z11;
        if (c1391e1.k()) {
            z3.F.a aVar = c1391e1.f8519y;
            z3.F.a aVar2 = (z3.F.a) this.f7965b;
            if (Objects.equals(aVar, aVar2)) {
                return;
            }
            c1391e1.f8519y = aVar2;
            z3.F.a aVar3 = c1391e1.f8520z;
            z3.F.a aVarE = c1391e1.e(c1391e1.f8518x, aVar2);
            c1391e1.f8520z = aVarE;
            if (aVarE.equals(aVar3)) {
                z10 = false;
                z11 = false;
            } else {
                Uf.l0 l0Var = c1391e1.f8516u;
                Uf.l0 l0Var2 = c1391e1.f8517v;
                Uf.l0 l0VarL0 = C1391e1.L0(c1391e1.f8515t, c1391e1.f8514s, c1391e1.w, c1391e1.f8520z, c1391e1.f8496I);
                c1391e1.f8516u = l0VarL0;
                c1391e1.f8517v = C1391e1.K0(l0VarL0, c1391e1.f8514s, c1391e1.f8496I, c1391e1.w, c1391e1.f8520z, c1391e1.x0());
                z10 = !c1391e1.f8516u.equals(l0Var);
                z11 = !c1391e1.f8517v.equals(l0Var2);
                c1391e1.f8505i.f(13, new J4.L(c1391e1));
            }
            if (z11) {
                J4.B bT0 = c1391e1.t0();
                bT0.getClass();
                F3.m.y(Looper.myLooper() == bT0.f7998e.getLooper());
                bT0.f7997d.getClass();
            }
            if (z10) {
                J4.B bT1 = c1391e1.t0();
                bT1.getClass();
                F3.m.y(Looper.myLooper() == bT1.f7998e.getLooper());
                bT1.f7997d.j();
            }
        }
    }

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f7964a) {
            case 0:
                ((InterfaceC1328b) obj).onPlayerError((p509z3.D) this.f7965b);
                break;
            default:
                ((z3.F.c) obj).onPlaylistMetadataChanged(((m4) this.f7965b).f8808m);
                break;
        }
    }

    public /* synthetic */ C1338g(Object obj, int i10) {
        this.f7964a = i10;
        this.f7965b = obj;
    }
}
