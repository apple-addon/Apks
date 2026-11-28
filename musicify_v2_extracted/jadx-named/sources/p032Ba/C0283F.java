package p032Ba;

import bi.C10086y;
import com.apple.android.music.browse.C10648l;
import com.apple.android.music.browse.C10649m;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.android.music.icloud2.model.AbstractC12559a;
import com.apple.android.music.icloud2.model.FamilyInfoViewModel;
import com.apple.android.music.player2.FullScreenVideoActivity;
import java.util.HashMap;
import kotlin.Unit;
import p064Ck.C0663K;
import p064Ck.C0672U;
import p064Ck.C0716t;
import p064Ck.C0719u0;
import p064Ck.C0727y0;
import p064Ck.InterfaceC0700l;
import p201J9.InterfaceC2854a;
import p234L0.C3419l;
import p234L0.InterfaceC3421n;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p295O1.C4296j;
import p419U0.C6543c;
import p457W.C7357v0;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C24154n4;
import p984z0.C25512C0;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0283F implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1003a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f1004b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f1005c;

    public /* synthetic */ C0283F(Object obj, int i10, Object obj2) {
        this.f1003a = i10;
        this.f1004b = obj;
        this.f1005c = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f1005c;
        Object obj2 = this.f1004b;
        switch (this.f1003a) {
            case 0:
                ((C0280C.d) obj2).f988e.invoke();
                ((InterfaceC25623t0) obj).setValue(Boolean.FALSE);
                return Unit.f64582a;
            case 1:
                C0663K<?> c0663k = ((C0716t) obj2).f2401a;
                InterfaceC0700l<?> interfaceC0700lM1256d = c0663k.m1256d();
                C4296j c4296j = interfaceC0700lM1256d != null ? new C4296j(interfaceC0700lM1256d.mo1265d()) : null;
                InterfaceC0700l<?> interfaceC0700lM1256d2 = c0663k.m1256d();
                Integer numValueOf = interfaceC0700lM1256d2 != null ? Integer.valueOf(interfaceC0700lM1256d2.getIndex()) : null;
                C25512C0 c25512c0 = c0663k.f2226k;
                if (numValueOf != null) {
                    c0663k.f2234s.setValue(c25512c0.getValue());
                    c0663k.m1257e();
                    C4101g.m6221c(c0663k.f2217b, null, null, new C0672U(c0663k, null), 3);
                }
                c0663k.f2228m.setValue(new C6543c(0L));
                c25512c0.setValue(null);
                c0663k.f2229n.setValue(new C4296j(c4296j != null ? c4296j.f14583a : 0L));
                C0719u0 c0719u0 = c0663k.f2221f;
                c0719u0.getClass();
                C4101g.m6221c(c0719u0.f2412b, null, null, new C0727y0(c0719u0, null), 3);
                c0663k.f2230o.setValue(null);
                c0663k.f2231p.setValue(null);
                ((InterfaceC21222a) obj).invoke();
                return Unit.f64582a;
            case 2:
                return new C7357v0((InterfaceC3421n) obj2, C10086y.f36820a, (C3419l) obj);
            case 3:
                return FamilyInfoViewModel.getPreferenceItems$lambda$16$lambda$15((InterfaceC21233l) obj2, (AbstractC12559a.c) obj);
            case 4:
                C24154n4 c24154n4 = (C24154n4) obj;
                return C4101g.m6221c((InterfaceC4052G) obj2, null, null, new C10649m.a(c24154n4, null), 3).mo6129G(new C10648l(c24154n4, 0));
            case 5:
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                PlaylistEditFragment playlistEditFragment = (PlaylistEditFragment) obj2;
                InterfaceC2854a playlistEditSession = playlistEditFragment.m15517A1().getPlaylistEditSession();
                if (playlistEditSession == null || !playlistEditSession.mo3664B()) {
                    playlistEditFragment.onBackPressed();
                } else {
                    ((InterfaceC25623t0) obj).setValue(Boolean.TRUE);
                }
                return Unit.f64582a;
            default:
                ((FullScreenVideoActivity) obj2).mo12340a((FullScreenVideoActivity.C13919c.a) obj);
                return Unit.f64582a;
        }
    }
}
