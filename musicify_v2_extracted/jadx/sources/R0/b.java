package R0;

import F.C1094b;
import android.view.DragEvent;
import android.view.View;
import kotlin.jvm.internal.B;
import p291o1.K0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnDragListener, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f16285a = new h(null, 3);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1094b<k> f16286b = new C1094b<>(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f16287c = new a(this);

    public b(androidx.compose.ui.platform.a.f fVar) {
    }

    @Override // R0.e
    public final void a(h hVar) {
        this.f16286b.add(hVar);
    }

    @Override // R0.e
    public final boolean b(h hVar) {
        return this.f16286b.contains(hVar);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        d dVar = new d(dragEvent);
        int action = dragEvent.getAction();
        C1094b<k> c1094b = this.f16286b;
        h hVar = this.f16285a;
        switch (action) {
            case 1:
                hVar.getClass();
                B b10 = new B();
                g gVar = new g(dVar, hVar, b10);
                if (gVar.invoke(hVar) == K0.ContinueTraversal) {
                    R6.b.l(hVar, gVar);
                }
                boolean z10 = b10.f62965a;
                c1094b.getClass();
                C1094b.a aVar = new C1094b.a();
                while (aVar.hasNext()) {
                    ((k) aVar.next()).i1(dVar);
                }
                return z10;
            case 2:
                hVar.A0(dVar);
                return false;
            case 3:
                return hVar.Q(dVar);
            case 4:
                hVar.B0(dVar);
                c1094b.clear();
                return false;
            case 5:
                hVar.z1(dVar);
                return false;
            case 6:
                hVar.t1(dVar);
                return false;
            default:
                return false;
        }
    }
}
