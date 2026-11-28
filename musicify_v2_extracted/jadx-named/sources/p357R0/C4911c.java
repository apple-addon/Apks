package p357R0;

import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View;
import kotlin.Unit;
import p295O1.C4290d;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p438V0.C6982b;
import p438V0.C6984c;
import p438V0.InterfaceC7016x;
import p478X0.C7564a;
import p478X0.InterfaceC7568e;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: R0.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4911c extends View.DragShadowBuilder {

    /* JADX INFO: renamed from: a */
    public final C4290d f16488a;

    /* JADX INFO: renamed from: b */
    public final long f16489b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC21233l<InterfaceC7568e, Unit> f16490c;

    public C4911c(C4290d c4290d, long j10, InterfaceC21233l interfaceC21233l) {
        this.f16488a = c4290d;
        this.f16489b = j10;
        this.f16490c = interfaceC21233l;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(Canvas canvas) {
        C7564a c7564a = new C7564a();
        EnumC4300n enumC4300n = EnumC4300n.Ltr;
        C6982b c6982bM9426a = C6984c.m9426a(canvas);
        C7564a.a aVar = c7564a.f25709a;
        InterfaceC4289c interfaceC4289c = aVar.f25713a;
        EnumC4300n enumC4300n2 = aVar.f25714b;
        InterfaceC7016x interfaceC7016x = aVar.f25715c;
        long j10 = aVar.f25716d;
        aVar.f25713a = this.f16488a;
        aVar.f25714b = enumC4300n;
        aVar.f25715c = c6982bM9426a;
        aVar.f25716d = this.f16489b;
        c6982bM9426a.save();
        this.f16490c.invoke(c7564a);
        c6982bM9426a.mo9412g();
        aVar.f25713a = interfaceC4289c;
        aVar.f25714b = enumC4300n2;
        aVar.f25715c = interfaceC7016x;
        aVar.f25716d = j10;
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(Point point, Point point2) {
        long j10 = this.f16489b;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        C4290d c4290d = this.f16488a;
        point.set(c4290d.mo6324x0(fIntBitsToFloat / c4290d.getDensity()), c4290d.mo6324x0(Float.intBitsToFloat((int) (j10 & 4294967295L)) / c4290d.getDensity()));
        point2.set(point.x / 2, point.y / 2);
    }
}
