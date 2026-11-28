package I3;

import K3.C1598a;
import X3.C2715i;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: renamed from: I3.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1288i implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O3.i f7085b;

    public C1288i(Context context) {
        this.f7084a = context;
        this.f7085b = new O3.i(context);
    }

    @Override // I3.y0
    public final androidx.media3.exoplayer.j[] a(Handler handler, androidx.media3.exoplayer.c.b bVar, androidx.media3.exoplayer.c.b bVar2, androidx.media3.exoplayer.c.b bVar3, androidx.media3.exoplayer.c.b bVar4) {
        ArrayList arrayList = new ArrayList();
        Context context = this.f7084a;
        C2715i.c cVar = new C2715i.c(context);
        O3.i iVar = this.f7085b;
        cVar.f25659c = iVar;
        cVar.f25660d = 5000L;
        cVar.f25661e = handler;
        cVar.f25662f = bVar;
        cVar.f25663g = 50;
        F3.m.y(!cVar.f25658b);
        Handler handler2 = cVar.f25661e;
        F3.m.y((handler2 == null && cVar.f25662f == null) || !(handler2 == null || cVar.f25662f == null));
        cVar.f25658b = true;
        arrayList.add(new C2715i(cVar));
        K3.M.c cVar2 = new K3.M.c(context);
        F3.m.y(!cVar2.f10248d);
        cVar2.f10248d = true;
        if (cVar2.f10247c == null) {
            cVar2.f10247c = new K3.M.e(new A3.l[0]);
        }
        if (cVar2.f10250f == null) {
            if (cVar2.f10251g == null) {
                cVar2.f10251g = new K3.J(context);
            }
            if (cVar2.f10249e == null) {
                cVar2.f10249e = K3.M.b.f10244a;
            }
            K3.E.a aVar = new K3.E.a(context);
            C1598a c1598a = context != null ? null : cVar2.f10246b;
            Context context2 = aVar.f10150a;
            if (context2 == null) {
                aVar.f10153d = c1598a;
            }
            K3.J j10 = cVar2.f10251g;
            aVar.f10151b = j10;
            aVar.f10152c = cVar2.f10249e;
            if (j10 == null) {
                aVar.f10151b = new K3.J(context2);
            }
            cVar2.f10250f = new K3.E(aVar);
        } else {
            F3.m.y(cVar2.f10251g == null);
            F3.m.y(cVar2.f10249e == null);
        }
        arrayList.add(new K3.Q(this.f7084a, iVar, handler, bVar2, new K3.M(cVar2)));
        arrayList.add(new T3.e(bVar3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i10 = 0; i10 < 4; i10++) {
            arrayList.add(new P3.b(bVar4, looper));
        }
        arrayList.add(new Y3.b());
        arrayList.add(new N3.f(new N3.b.a(context)));
        return (androidx.media3.exoplayer.j[]) arrayList.toArray(new androidx.media3.exoplayer.j[0]);
    }

    @Override // I3.y0
    public final void b(androidx.media3.exoplayer.j jVar) {
        jVar.getClass();
    }
}
