package p389Sb;

import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.common.views.VocalAttenuationControl;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p151H0.C1852h;
import p159H8.C1909b;
import p418U.InterfaceC6502E;
import p438V0.InterfaceC6967M;
import p558b0.InterfaceC9632R0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p822q0.C21751L;
import p822q0.C21753M;
import p829q8.AbstractC22598q4;
import p984z0.InterfaceC25516D1;
import p992z8.C25762h;
import p992z8.InterfaceC25760f;

/* JADX INFO: renamed from: Sb.N2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5916N2 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f19898a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f19899b;

    public /* synthetic */ C5916N2(Object obj, int i10) {
        this.f19898a = i10;
        this.f19899b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        InterfaceC25760f interfaceC25760f;
        Object obj2 = null;
        Object obj3 = this.f19899b;
        switch (this.f19898a) {
            case 0:
                InterfaceC6502E LazyRow = (InterfaceC6502E) obj;
                C19981l.m26525g(LazyRow, "$this$LazyRow");
                List list = (List) obj3;
                LazyRow.mo8745b(list.size(), null, new C5930P2.b(list), new C1852h(802480018, new C5930P2.c(list), true));
                return Unit.f64582a;
            case 1:
                InterfaceC9632R0 KeyboardActions = (InterfaceC9632R0) obj;
                C19981l.m26525g(KeyboardActions, "$this$KeyboardActions");
                ((InterfaceC21222a) obj3).invoke();
                return Unit.f64582a;
            case 2:
                String str = DialogHostFragment.f39579d;
                ((AbstractC22598q4) obj3).mo29024q0(((Boolean) obj).booleanValue());
                return Unit.f64582a;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                return Boolean.valueOf(((PlaylistEditFragment) obj3).m15517A1().isTrackSelectedForDeletion(iIntValue));
            case 4:
                return AddMusicSuggestionsViewModel.replayTracksResult$lambda$8((AddMusicSuggestionsViewModel) obj3, (Boolean) obj);
            case 5:
                return VocalAttenuationControl.m16175a((VocalAttenuationControl) obj3, (Throwable) obj);
            case 6:
                InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.mo9354r(((Number) ((InterfaceC25516D1) obj3).getValue()).floatValue());
                return Unit.f64582a;
            case 7:
                ((Float) obj).floatValue();
                return Float.valueOf(((C21753M) obj3).m28472a().mo6312A1(C21751L.f70673a));
            default:
                InterfaceC25760f.d event = (InterfaceC25760f.d) obj;
                C19981l.m26525g(event, "event");
                C1909b c1909b = event.f89218b;
                C25762h c25762h = (C25762h) obj3;
                C1909b c1909b2 = c25762h.f89224a;
                if (c1909b.f6232a != c1909b2.f6232a) {
                    for (Object obj4 : c25762h.f89225b) {
                        if (C19981l.m26521c(((InterfaceC25760f) obj4).mo236id(), event.f89219c)) {
                            obj2 = obj4;
                            interfaceC25760f = (InterfaceC25760f) obj2;
                            if (interfaceC25760f != null) {
                                long j10 = c1909b2.f6232a;
                                Objects.toString(interfaceC25760f.state());
                                InterfaceC25760f.c cVar = event.f89223d;
                                Objects.toString(cVar);
                                interfaceC25760f.mo229a(cVar);
                            }
                        }
                    }
                    interfaceC25760f = (InterfaceC25760f) obj2;
                    if (interfaceC25760f != null) {
                        long j11 = c1909b2.f6232a;
                        Objects.toString(interfaceC25760f.state());
                        InterfaceC25760f.c cVar2 = event.f89223d;
                        Objects.toString(cVar2);
                        interfaceC25760f.mo229a(cVar2);
                    }
                }
                return Unit.f64582a;
        }
    }
}
