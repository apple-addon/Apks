package Sb;

import com.apple.android.music.collection.fragment.DialogHostFragment;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.collection.mediaapi.viewmodel.AddMusicSuggestionsViewModel;
import com.apple.android.music.common.views.VocalAttenuationControl;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import p338q8.AbstractC6074q4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class N2 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f19645b;

    public /* synthetic */ N2(Object obj, int i10) {
        this.f19644a = i10;
        this.f19645b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0041  */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        p514z8.f fVar;
        Object obj2 = null;
        Object obj3 = this.f19645b;
        switch (this.f19644a) {
            case 0:
                U.E LazyRow = (U.E) obj;
                kotlin.jvm.internal.l.g(LazyRow, "$this$LazyRow");
                List list = (List) obj3;
                LazyRow.b(list.size(), null, new P2.b(list), new H0.h(802480018, new P2.c(list), true));
                return Unit.f62964a;
            case 1:
                p024b0.R0 KeyboardActions = (p024b0.R0) obj;
                kotlin.jvm.internal.l.g(KeyboardActions, "$this$KeyboardActions");
                ((p308oi.a) obj3).invoke();
                return Unit.f62964a;
            case 2:
                String str = DialogHostFragment.f38410d;
                ((AbstractC6074q4) obj3).q0(((Boolean) obj).booleanValue());
                return Unit.f62964a;
            case 3:
                int iIntValue = ((Integer) obj).intValue();
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                return Boolean.valueOf(((PlaylistEditFragment) obj3).A1().isTrackSelectedForDeletion(iIntValue));
            case 4:
                return AddMusicSuggestionsViewModel.replayTracksResult$lambda$8((AddMusicSuggestionsViewModel) obj3, (Boolean) obj);
            case 5:
                return VocalAttenuationControl.a((VocalAttenuationControl) obj3, (Throwable) obj);
            case 6:
                V0.M graphicsLayer = (V0.M) obj;
                kotlin.jvm.internal.l.g(graphicsLayer, "$this$graphicsLayer");
                graphicsLayer.r(((Number) ((p506z0.D1) obj3).getValue()).floatValue());
                return Unit.f62964a;
            case 7:
                ((Float) obj).floatValue();
                return Float.valueOf(((p331q0.M) obj3).a().A1(p331q0.L.f68976a));
            default:
                z8.f.d event = (z8.f.d) obj;
                kotlin.jvm.internal.l.g(event, "event");
                H8.b bVar = event.f87272b;
                p514z8.h hVar = (p514z8.h) obj3;
                H8.b bVar2 = hVar.f87278a;
                if (bVar.f6179a != bVar2.f6179a) {
                    for (Object obj4 : hVar.f87279b) {
                        if (kotlin.jvm.internal.l.c(((p514z8.f) obj4).id(), event.f87273c)) {
                            obj2 = obj4;
                            fVar = (p514z8.f) obj2;
                            if (fVar != null) {
                                long j10 = bVar2.f6179a;
                                Objects.toString(fVar.state());
                                z8.f.c cVar = event.f87277d;
                                Objects.toString(cVar);
                                fVar.a(cVar);
                            }
                        }
                    }
                    fVar = (p514z8.f) obj2;
                    if (fVar != null) {
                        long j11 = bVar2.f6179a;
                        Objects.toString(fVar.state());
                        z8.f.c cVar2 = event.f87277d;
                        Objects.toString(cVar2);
                        fVar.a(cVar2);
                    }
                }
                return Unit.f62964a;
        }
    }
}
