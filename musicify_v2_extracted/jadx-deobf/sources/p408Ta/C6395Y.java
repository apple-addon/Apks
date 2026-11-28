package p408Ta;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import com.apple.android.music.replayinapp.EnumC14507a;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p201J9.InterfaceC2854a;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ta.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C6395Y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f21513a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f21514b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f21515c;

    public /* synthetic */ C6395Y(Object obj, int i10, Object obj2) {
        this.f21513a = i10;
        this.f21514b = obj;
        this.f21515c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f21515c;
        Object obj2 = this.f21514b;
        switch (this.f21513a) {
            case 0:
                float f10 = ((C4292f) ((InterfaceC21222a) ((InterfaceC25623t0) obj).getValue()).invoke()).f14580a;
                InterfaceC4289c density = (InterfaceC4289c) obj2;
                C19981l.m26525g(density, "density");
                return Float.valueOf(((int) (density.mo6312A1(f10) / 5.0f)) * 5.0f);
            case 1:
                return FamilyMemberDetailsViewModel.getPreferenceItems$lambda$23$lambda$22((InterfaceC21233l) obj2, (FamilyMemberDetailsViewModel.AbstractC12550e.a) obj);
            case 2:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                InterfaceC2854a playlistEditSession = playlistEditFragment.m15517A1().getPlaylistEditSession();
                if (playlistEditSession != null) {
                    playlistEditSession.mo3695t(InterfaceC2854a.a.END);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) obj;
                if (((Number) ((Pair) interfaceC25623t0.getValue()).getFirst()).intValue() != -1 && ((Number) ((Pair) interfaceC25623t0.getValue()).getSecond()).intValue() != -1) {
                    playlistEditFragment.m15517A1().moveItem(((Number) ((Pair) interfaceC25623t0.getValue()).getFirst()).intValue(), ((Number) ((Pair) interfaceC25623t0.getValue()).getSecond()).intValue());
                }
                interfaceC25623t0.setValue(new Pair(-1, -1));
                return Unit.f64582a;
            default:
                EnumC14507a.a aVar = EnumC14507a.Companion;
                String type = ((Comparison) obj2).getType();
                aVar.getClass();
                EnumC14507a enumC14507aM18814c = EnumC14507a.a.m18814c(type, true);
                if (enumC14507aM18814c != null) {
                    ((InterfaceC21233l) obj).invoke(enumC14507aM18814c);
                }
                return Unit.f64582a;
        }
    }
}
