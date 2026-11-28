package Aa;

import J4.RunnableC1478w;
import Ta.k0;
import V.M;
import V0.C2548n;
import android.os.Bundle;
import com.apple.android.music.room2.PathRoomFragment;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f404b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f405c;

    public /* synthetic */ m(Object obj, int i10, Object obj2) {
        this.f403a = i10;
        this.f404b = obj;
        this.f405c = obj2;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f405c;
        Object obj3 = this.f404b;
        switch (this.f403a) {
            case 0:
                M StackedGridScreen = (M) obj;
                kotlin.jvm.internal.l.g(StackedGridScreen, "$this$StackedGridScreen");
                String string = ((com.apple.android.music.room2.b.c) obj2).f48694a;
                PathRoomFragment pathRoomFragment = (PathRoomFragment) obj3;
                if (string == null) {
                    Bundle arguments = pathRoomFragment.getArguments();
                    string = arguments != null ? arguments.getString(PathRoomFragment.INTENT_KEY_ACTION_BAR_TITLE) : null;
                }
                PathRoomFragment.headers$default(pathRoomFragment, StackedGridScreen, string, null, 2, null);
                break;
            case 1:
                ((Oj.d) obj3).f15191b.removeCallbacks((RunnableC1478w) obj2);
                break;
            case 2:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.L((C2548n) obj3);
                graphicsLayer.r(((k0) obj2).f21327a.b().getFirst().floatValue());
                graphicsLayer.P(1);
                graphicsLayer.v0(false);
                break;
            case 3:
                c3.b.a aVar = (c3.b.a) obj;
                int i10 = androidx.glance.appwidget.a.f31181b;
                c3.b.g.a aVarW = c3.b.g.w();
                String canonicalName = ((androidx.glance.appwidget.a) obj3).getClass().getCanonicalName();
                aVarW.f();
                c3.b.g.r((c3.b.g) aVarW.f31385b, canonicalName);
                List<Integer> listK0 = p042bi.n.k0((int[]) obj2);
                aVarW.f();
                c3.b.g.s((c3.b.g) aVarW.f31385b, listK0);
                c3.b.g gVarC = aVarW.c();
                aVar.f();
                p049c3.b.r((p049c3.b) aVar.f31385b, gVarC);
                break;
            default:
                Oa.d selectedSort = (Oa.d) obj;
                kotlin.jvm.internal.l.g(selectedSort, "selectedSort");
                ((p308oi.l) obj3).invoke(selectedSort);
                ((p308oi.a) obj2).invoke();
                break;
        }
        return Unit.f62964a;
    }
}
