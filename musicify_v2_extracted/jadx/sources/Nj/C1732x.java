package Nj;

import V0.C2558y;
import android.widget.RemoteViews;
import com.apple.android.music.library3.LibraryComposeContentFragment;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;

/* JADX INFO: renamed from: Nj.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C1732x implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13665a;

    public /* synthetic */ C1732x(int i10) {
        this.f13665a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f13665a) {
            case 0:
                return Boolean.valueOf(((Boolean) obj).booleanValue() || (((ei.e.a) obj2) instanceof InterfaceC1730w));
            case 1:
                ((Z2.L) obj).f27660f = (RemoteViews) obj2;
                return Unit.f62964a;
            case 2:
                ((Integer) obj).intValue();
                MediaEntity mediaEntity = (MediaEntity) obj2;
                int i10 = LibraryComposeContentFragment.f44381U;
                kotlin.jvm.internal.l.g(mediaEntity, "mediaEntity");
                return "library-pin_item-key-type:" + mediaEntity.getContentType() + "-pid:" + mediaEntity.getPersistentId();
            default:
                L0.w wVar = (L0.w) obj;
                p507z1.L l = (p507z1.L) obj2;
                C2558y c2558y = new C2558y(l.f86281a.a());
                p507z1.I i11 = p507z1.H.f86263r;
                Object objA = p507z1.H.a(c2558y, i11, wVar);
                O1.p pVar = new O1.p(l.f86282b);
                p507z1.I i12 = p507z1.H.f86268x;
                Object objA2 = p507z1.H.a(pVar, i12, wVar);
                D1.p pVar2 = D1.p.f2515b;
                Object objA3 = p507z1.H.a(l.f86283c, p507z1.H.f86259n, wVar);
                Object objA4 = p507z1.H.a(l.f86284d, p507z1.H.f86267v, wVar);
                Object objA5 = p507z1.H.a(l.f86285e, p507z1.H.w, wVar);
                Object objA6 = p507z1.H.a(new O1.p(l.f86288h), i12, wVar);
                Object objA7 = p507z1.H.a(l.f86289i, p507z1.H.f86260o, wVar);
                Object objA8 = p507z1.H.a(l.f86290j, p507z1.H.l, wVar);
                G1.c cVar = G1.c.f4537c;
                Object objA9 = p507z1.H.a(l.f86291k, p507z1.H.f86241A, wVar);
                Object objA10 = p507z1.H.a(new C2558y(l.l), i11, wVar);
                Object objA11 = p507z1.H.a(l.f86292m, p507z1.H.f86257k, wVar);
                V0.e0 e0Var = V0.e0.f23245d;
                return p042bi.o.p(objA, objA2, objA3, objA4, objA5, -1, l.f86287g, objA6, objA7, objA8, objA9, objA10, objA11, p507z1.H.a(l.f86293n, p507z1.H.f86262q, wVar));
        }
    }
}
