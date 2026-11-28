package p033b9;

import D1.v;
import Nj.C1699g;
import T0.InterfaceC2347o;
import androidx.lifecycle.C;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditFragment;
import com.apple.mediaservices.amsuikit.pageview.sheets.VerifySMSViewKt;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;
import p446w0.W4;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: b9.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3110y implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f35585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f35586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f35587c;

    public /* synthetic */ C3110y(Object obj, int i10, Object obj2) {
        this.f35585a = i10;
        this.f35586b = obj;
        this.f35587c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.a
    public final Object invoke() {
        Object obj = this.f35587c;
        Object obj2 = this.f35586b;
        switch (this.f35585a) {
            case 0:
                int i10 = AbstractC3109x.f35576j;
                AbstractC3109x abstractC3109x = (AbstractC3109x) obj2;
                String str = (String) abstractC3109x.f35579g.getValue();
                if (str != null) {
                    String strUserEmail = v.e().a().userEmail();
                    String string = abstractC3109x.getString(R.string.sent_by_email_confirmation, abstractC3109x.getString(abstractC3109x.A1()), strUserEmail);
                    l.f(string, "getString(...)");
                    C viewLifecycleOwner = abstractC3109x.getViewLifecycleOwner();
                    l.f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                    C1699g.c(E.a.g(viewLifecycleOwner), null, null, new A(abstractC3109x, strUserEmail, str, (W4) obj, string, null), 3);
                }
                return Unit.f62964a;
            case 1:
                ((InterfaceC2347o) obj2).x(false);
                HashMap<String, String> map = PlaylistEditFragment.f38861e;
                J9.a playlistEditSession = ((PlaylistEditFragment) obj).A1().getPlaylistEditSession();
                if (playlistEditSession != null) {
                    playlistEditSession.t(J9.a.EnumC0078a.START);
                }
                return Unit.f62964a;
            default:
                return VerifySMSViewKt.VerifyView$lambda$16$lambda$15((p308oi.l) obj2, (InterfaceC7000t0) obj);
        }
    }
}
