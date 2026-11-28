package p567b9;

import androidx.lifecycle.InterfaceC9131C;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p067D1.C0767v;
import p087E.C0911a;
import p201J9.InterfaceC2854a;
import p292Nj.C4101g;
import p398T0.InterfaceC6251o;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p920w0.C24022W4;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: b9.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C9904y implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f36132a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f36133b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f36134c;

    public /* synthetic */ C9904y(Object obj, int i10, Object obj2) {
        this.f36132a = i10;
        this.f36133b = obj;
        this.f36134c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        Object obj = this.f36134c;
        Object obj2 = this.f36133b;
        switch (this.f36132a) {
            case 0:
                int i10 = AbstractC9903x.f36123j;
                AbstractC9903x abstractC9903x = (AbstractC9903x) obj2;
                String str = (String) abstractC9903x.f36126g.getValue();
                if (str != null) {
                    String strUserEmail = C0767v.m1394e().m26791a().userEmail();
                    String string = abstractC9903x.getString(R.string.sent_by_email_confirmation, abstractC9903x.getString(abstractC9903x.mo14184A1()), strUserEmail);
                    C19981l.m26524f(string, "getString(...)");
                    InterfaceC9131C viewLifecycleOwner = abstractC9903x.getViewLifecycleOwner();
                    C19981l.m26524f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    C4101g.m6221c(C0911a.m1575g(viewLifecycleOwner), null, null, new C9849A(abstractC9903x, strUserEmail, str, (C24022W4) obj, string, null), 3);
                }
                return Unit.f64582a;
            case 1:
                ((InterfaceC6251o) obj2).mo8556x(false);
                HashMap<String, String> map = PlaylistEditFragment.f40032e;
                InterfaceC2854a playlistEditSession = ((PlaylistEditFragment) obj).m15517A1().getPlaylistEditSession();
                if (playlistEditSession != null) {
                    playlistEditSession.mo3695t(InterfaceC2854a.a.START);
                }
                return Unit.f64582a;
            default:
                return VerifySMSViewKt.VerifyView$lambda$16$lambda$15((InterfaceC21233l) obj2, (InterfaceC25623t0) obj);
        }
    }
}
