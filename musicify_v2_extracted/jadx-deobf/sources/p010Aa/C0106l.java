package p010Aa;

import androidx.glance.appwidget.AbstractC9045a;
import bi.C10075n;
import com.apple.android.music.room2.InterfaceC14612b;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p408Ta.AbstractC6399b;
import p408Ta.C6407f;
import p437V.InterfaceC6912M;
import p478X0.InterfaceC7570g;
import p574c3.C10122b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Aa.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0106l implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f364a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f365b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f366c;

    public /* synthetic */ C0106l(Object obj, int i10, Object obj2) {
        this.f364a = i10;
        this.f365b = obj;
        this.f366c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f366c;
        Object obj3 = this.f365b;
        switch (this.f364a) {
            case 0:
                InterfaceC6912M StackedGridScreen = (InterfaceC6912M) obj;
                C19981l.m26525g(StackedGridScreen, "$this$StackedGridScreen");
                InterfaceC14612b.c cVar = (InterfaceC14612b.c) obj2;
                ((PathRoomFragment) obj3).headers(StackedGridScreen, cVar.f50056b, cVar.f50057c);
                break;
            case 1:
                InterfaceC7570g colorBlob = (InterfaceC7570g) obj;
                C19981l.m26525g(colorBlob, "$this$colorBlob");
                Pair pair = (Pair) obj3;
                C6407f c6407f = (C6407f) obj2;
                colorBlob.mo10027a(0.0f, (((Number) pair.getSecond()).floatValue() * (-c6407f.f21555c.m8661b().getSecond().floatValue())) + (((Number) pair.getSecond()).floatValue() * (-0.25f)));
                AbstractC6399b abstractC6399b = c6407f.f21554b;
                colorBlob.mo10028b(abstractC6399b.m8661b().getFirst().floatValue() * 0.1275f, abstractC6399b.m8661b().getSecond().floatValue() * 0.35f, colorBlob.mo10034t());
                break;
            case 2:
                C10122b.a aVar = (C10122b.a) obj;
                int i10 = AbstractC9045a.f31644b;
                C10122b.b.a aVarM14605w = C10122b.b.m14605w();
                String canonicalName = ((AbstractC9045a) obj3).getClass().getCanonicalName();
                aVarM14605w.m12760f();
                C10122b.b.m14602r((C10122b.b) aVarM14605w.f31850b, canonicalName);
                List<Integer> listM14377k0 = C10075n.m14377k0((int[]) obj2);
                aVarM14605w.m12760f();
                C10122b.b.m14603s((C10122b.b) aVarM14605w.f31850b, listM14377k0);
                C10122b.b bVarM12758c = aVarM14605w.m12758c();
                aVar.m12760f();
                C10122b.m14586t((C10122b) aVar.f31850b, bVarM12758c);
                break;
            default:
                Integer num = (Integer) obj;
                num.intValue();
                ((InterfaceC21233l) obj3).invoke(num);
                ((InterfaceC21222a) obj2).invoke();
                break;
        }
        return Unit.f64582a;
    }
}
