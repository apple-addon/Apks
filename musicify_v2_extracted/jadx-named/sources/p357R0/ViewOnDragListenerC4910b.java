package p357R0;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.p555ui.platform.ViewTreeObserverOnGlobalLayoutListenerC8824a;
import kotlin.jvm.internal.C19960B;
import p108F.C1201b;
import p363R6.C5033b;
import p786o1.EnumC20969K0;

/* JADX INFO: renamed from: R0.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnDragListenerC4910b implements View.OnDragListener, InterfaceC4913e {

    /* JADX INFO: renamed from: a */
    public final C4916h f16485a = new C4916h(null, 3);

    /* JADX INFO: renamed from: b */
    public final C1201b<InterfaceC4919k> f16486b = new C1201b<>(null);

    /* JADX INFO: renamed from: c */
    public final C4909a f16487c = new C4909a(this);

    public ViewOnDragListenerC4910b(ViewTreeObserverOnGlobalLayoutListenerC8824a.f fVar) {
    }

    @Override // p357R0.InterfaceC4913e
    /* JADX INFO: renamed from: a */
    public final void mo7144a(C4916h c4916h) {
        this.f16486b.add(c4916h);
    }

    @Override // p357R0.InterfaceC4913e
    /* JADX INFO: renamed from: b */
    public final boolean mo7145b(C4916h c4916h) {
        return this.f16486b.contains(c4916h);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        C4912d c4912d = new C4912d(dragEvent);
        int action = dragEvent.getAction();
        C1201b<InterfaceC4919k> c1201b = this.f16486b;
        C4916h c4916h = this.f16485a;
        switch (action) {
            case 1:
                c4916h.getClass();
                C19960B c19960b = new C19960B();
                C4915g c4915g = new C4915g(c4912d, c4916h, c19960b);
                if (c4915g.invoke(c4916h) == EnumC20969K0.ContinueTraversal) {
                    C5033b.m7336l(c4916h, c4915g);
                }
                boolean z10 = c19960b.f64583a;
                c1201b.getClass();
                C1201b.a aVar = new C1201b.a();
                while (aVar.hasNext()) {
                    ((InterfaceC4919k) aVar.next()).mo7149i1(c4912d);
                }
                return z10;
            case 2:
                c4916h.mo7146A0(c4912d);
                return false;
            case 3:
                return c4916h.mo7148Q(c4912d);
            case 4:
                c4916h.mo7147B0(c4912d);
                c1201b.clear();
                return false;
            case 5:
                c4916h.mo7151z1(c4912d);
                return false;
            case 6:
                c4916h.mo7150t1(c4912d);
                return false;
            default:
                return false;
        }
    }
}
