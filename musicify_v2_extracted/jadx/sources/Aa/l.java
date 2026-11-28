package Aa;

import Ta.AbstractC2377b;
import Ta.C2381f;
import V.M;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f402c;

    public /* synthetic */ l(Object obj, int i10, Object obj2) {
        this.f400a = i10;
        this.f401b = obj;
        this.f402c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f402c;
        Object obj3 = this.f401b;
        switch (this.f400a) {
            case 0:
                M StackedGridScreen = (M) obj;
                kotlin.jvm.internal.l.g(StackedGridScreen, "$this$StackedGridScreen");
                com.apple.android.music.room2.b.c cVar = (com.apple.android.music.room2.b.c) obj2;
                ((PathRoomFragment) obj3).headers(StackedGridScreen, cVar.f48695b, cVar.f48696c);
                break;
            case 1:
                X0.g colorBlob = (X0.g) obj;
                kotlin.jvm.internal.l.g(colorBlob, "$this$colorBlob");
                Pair pair = (Pair) obj3;
                C2381f c2381f = (C2381f) obj2;
                colorBlob.a(0.0f, (((Number) pair.getSecond()).floatValue() * (-c2381f.f21290c.b().getSecond().floatValue())) + (((Number) pair.getSecond()).floatValue() * (-0.25f)));
                AbstractC2377b abstractC2377b = c2381f.f21289b;
                colorBlob.b(abstractC2377b.b().getFirst().floatValue() * 0.1275f, abstractC2377b.b().getSecond().floatValue() * 0.35f, colorBlob.t());
                break;
            case 2:
                c3.b.a aVar = (c3.b.a) obj;
                int i10 = androidx.glance.appwidget.a.f31181b;
                p049c3.b.C0445b.a aVarW = p049c3.b.C0445b.w();
                String canonicalName = ((androidx.glance.appwidget.a) obj3).getClass().getCanonicalName();
                aVarW.f();
                p049c3.b.C0445b.r((p049c3.b.C0445b) aVarW.f31385b, canonicalName);
                List<Integer> listK0 = p042bi.n.k0((int[]) obj2);
                aVarW.f();
                p049c3.b.C0445b.s((p049c3.b.C0445b) aVarW.f31385b, listK0);
                p049c3.b.C0445b c0445bC = aVarW.c();
                aVar.f();
                p049c3.b.t((p049c3.b) aVar.f31385b, c0445bC);
                break;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                ((p308oi.l) obj3).invoke(num);
                ((p308oi.a) obj2).invoke();
                break;
        }
        return Unit.f62964a;
    }
}
