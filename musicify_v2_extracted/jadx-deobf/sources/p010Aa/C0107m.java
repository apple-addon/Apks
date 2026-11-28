package p010Aa;

import android.os.Bundle;
import androidx.glance.appwidget.AbstractC9045a;
import bi.C10075n;
import com.apple.android.music.room2.InterfaceC14612b;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p196J4.RunnableC2800w;
import p304Oa.EnumC4427d;
import p313Oj.C4537d;
import p408Ta.C6418k0;
import p437V.InterfaceC6912M;
import p438V0.C7006n;
import p438V0.InterfaceC6967M;
import p574c3.C10122b;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: Aa.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0107m implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f367a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f368b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f369c;

    public /* synthetic */ C0107m(Object obj, int i10, Object obj2) {
        this.f367a = i10;
        this.f368b = obj;
        this.f369c = obj2;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f369c;
        Object obj3 = this.f368b;
        switch (this.f367a) {
            case 0:
                InterfaceC6912M StackedGridScreen = (InterfaceC6912M) obj;
                C19981l.m26525g(StackedGridScreen, "$this$StackedGridScreen");
                String string = ((InterfaceC14612b.c) obj2).f50055a;
                PathRoomFragment pathRoomFragment = (PathRoomFragment) obj3;
                if (string == null) {
                    Bundle arguments = pathRoomFragment.getArguments();
                    string = arguments != null ? arguments.getString(PathRoomFragment.INTENT_KEY_ACTION_BAR_TITLE) : null;
                }
                PathRoomFragment.headers$default(pathRoomFragment, StackedGridScreen, string, null, 2, null);
                break;
            case 1:
                ((C4537d) obj3).f15380b.removeCallbacks((RunnableC2800w) obj2);
                break;
            case 2:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9342L((C7006n) obj3);
                graphicsLayer.mo9354r(((C6418k0) obj2).f21592a.m8661b().getFirst().floatValue());
                graphicsLayer.mo9346P(1);
                graphicsLayer.mo9356v0(false);
                break;
            case 3:
                C10122b.a aVar = (C10122b.a) obj;
                int i10 = AbstractC9045a.f31644b;
                C10122b.g.a aVarM14640w = C10122b.g.m14640w();
                String canonicalName = ((AbstractC9045a) obj3).getClass().getCanonicalName();
                aVarM14640w.m12760f();
                C10122b.g.m14637r((C10122b.g) aVarM14640w.f31850b, canonicalName);
                List<Integer> listM14377k0 = C10075n.m14377k0((int[]) obj2);
                aVarM14640w.m12760f();
                C10122b.g.m14638s((C10122b.g) aVarM14640w.f31850b, listM14377k0);
                C10122b.g gVarM12758c = aVarM14640w.m12758c();
                aVar.m12760f();
                C10122b.m14584r((C10122b) aVar.f31850b, gVarM12758c);
                break;
            default:
                EnumC4427d selectedSort = (EnumC4427d) obj;
                C19981l.m26525g(selectedSort, "selectedSort");
                ((InterfaceC21233l) obj3).invoke(selectedSort);
                ((InterfaceC21222a) obj2).invoke();
                break;
        }
        return Unit.f64582a;
    }
}
