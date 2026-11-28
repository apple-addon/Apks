package R0;

import O1.n;
import V0.C2536b;
import V0.C2537c;
import V0.InterfaceC2557x;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final O1.d f16288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f16289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.l<X0.e, Unit> f16290c;

    public c(O1.d dVar, long j10, p308oi.l lVar) {
        this.f16288a = dVar;
        this.f16289b = j10;
        this.f16290c = lVar;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        X0.a aVar = new X0.a();
        n nVar = n.Ltr;
        C2536b c2536bA = C2537c.a(canvas);
        X0.a.C0267a c0267a = aVar.f25366a;
        O1.c cVar = c0267a.f25370a;
        n nVar2 = c0267a.f25371b;
        InterfaceC2557x interfaceC2557x = c0267a.f25372c;
        long j10 = c0267a.f25373d;
        c0267a.f25370a = this.f16288a;
        c0267a.f25371b = nVar;
        c0267a.f25372c = c2536bA;
        c0267a.f25373d = this.f16289b;
        c2536bA.save();
        this.f16290c.invoke(aVar);
        c2536bA.g();
        c0267a.f25370a = cVar;
        c0267a.f25371b = nVar2;
        c0267a.f25372c = interfaceC2557x;
        c0267a.f25373d = j10;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j10 = this.f16289b;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        O1.d dVar = this.f16288a;
        point.set(dVar.x0(fIntBitsToFloat / dVar.getDensity()), dVar.x0(Float.intBitsToFloat((int) (j10 & 4294967295L)) / dVar.getDensity()));
        point2.set(point.x / 2, point.y / 2);
    }
}
