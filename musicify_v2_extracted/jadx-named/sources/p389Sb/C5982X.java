package p389Sb;

import ai.C8537n;
import com.apple.android.music.collection.mediaapi.fragment.C10989i1;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.C13332c;
import com.apple.android.music.p586ui.modal.C15409Y0;
import com.apple.android.music.p586ui.modal.EnumC15469u0;
import java.util.List;
import kotlin.Unit;
import la.C20176M1;
import la.C20227d;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p984z0.C25611p0;
import p984z0.C25613q;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Sb.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C5982X implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20186a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20187b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f20188c;

    public /* synthetic */ C5982X(Object obj, int i10, Object obj2) {
        this.f20186a = i10;
        this.f20187b = obj;
        this.f20188c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f20186a) {
            case 0:
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) this.f20188c;
                interfaceC25623t0.setValue(Boolean.valueOf(!((Boolean) interfaceC25623t0.getValue()).booleanValue()));
                Boolean bool = (Boolean) interfaceC25623t0.getValue();
                bool.getClass();
                ((InterfaceC21233l) this.f20187b).invoke(bool);
                return Unit.f64582a;
            case 1:
                int i10 = C10989i1.a.f40365a[((EnumC15469u0) ((C15409Y0) this.f20187b).f52205a.f85825a.f85931h.getValue()).ordinal()];
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) this.f20188c;
                if (i10 == 1) {
                    C13332c.m16938i(playlistEditFragment, PlaylistEditFragment.f40032e);
                } else if (i10 == 2) {
                    C13332c.m16938i(playlistEditFragment, PlaylistEditFragment.f40033f);
                } else if (i10 != 3) {
                    throw new C8537n();
                }
                return Unit.f64582a;
            case 2:
                ((C20227d) this.f20187b).f65531f.invoke((MediaEntity) this.f20188c);
                return Unit.f64582a;
            case 3:
                ((C20176M1) this.f20187b).f65276d.invoke(0, (List) this.f20188c, ClickEvent.ClickTargetType.shelfItem);
                return Unit.f64582a;
            default:
                C25611p0 c25611p0 = (C25611p0) this.f20188c;
                ((C25613q) this.f20187b).m31928j0(c25611p0.f88024a, c25611p0.f88030g, c25611p0.f88025b);
                return Unit.f64582a;
        }
    }
}
