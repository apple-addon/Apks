package Ta;

import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel;
import com.apple.android.music.mediaapi.models.internals.Comparison;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class Y implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f21250c;

    public /* synthetic */ Y(Object obj, int i10, Object obj2) {
        this.f21248a = i10;
        this.f21249b = obj;
        this.f21250c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f21250c;
        Object obj2 = this.f21249b;
        switch (this.f21248a) {
            case 0:
                float f10 = ((O1.f) ((p308oi.a) ((InterfaceC7000t0) obj).getValue()).invoke()).f14397a;
                O1.c density = (O1.c) obj2;
                kotlin.jvm.internal.l.g(density, "density");
                return Float.valueOf(((int) (density.A1(f10) / 5.0f)) * 5.0f);
            case 1:
                return FamilyMemberDetailsViewModel.getPreferenceItems$lambda$23$lambda$22((p308oi.l) obj2, (FamilyMemberDetailsViewModel.e.a) obj);
            case 2:
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                J9.a playlistEditSession = playlistEditFragment.A1().getPlaylistEditSession();
                if (playlistEditSession != null) {
                    playlistEditSession.t(J9.a.EnumC0078a.END);
                }
                InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) obj;
                if (((Number) ((Pair) interfaceC7000t0.getValue()).getFirst()).intValue() != -1 && ((Number) ((Pair) interfaceC7000t0.getValue()).getSecond()).intValue() != -1) {
                    playlistEditFragment.A1().moveItem(((Number) ((Pair) interfaceC7000t0.getValue()).getFirst()).intValue(), ((Number) ((Pair) interfaceC7000t0.getValue()).getSecond()).intValue());
                }
                interfaceC7000t0.setValue(new Pair(-1, -1));
                return Unit.f62964a;
            default:
                com.apple.android.music.replayinapp.a.C0564a c0564a = com.apple.android.music.replayinapp.a.Companion;
                String type = ((Comparison) obj2).getType();
                c0564a.getClass();
                com.apple.android.music.replayinapp.a aVarC = com.apple.android.music.replayinapp.a.C0564a.c(type, true);
                if (aVarC != null) {
                    ((p308oi.l) obj).invoke(aVarC);
                }
                return Unit.f62964a;
        }
    }
}
