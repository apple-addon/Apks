package p389Sb;

import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.common.C11497D0;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.utils.C15597y;
import com.apple.android.music.utils.C15597y.h;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import org.json.JSONObject;
import p158H7.C1906c;
import p177I6.C2307t;
import p270Mh.C3747a;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: Sb.h5 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC6065h5 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20458a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f20459b;

    public /* synthetic */ RunnableC6065h5(Object obj, int i10) {
        this.f20458a = i10;
        this.f20459b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        Object obj = this.f20459b;
        switch (this.f20458a) {
            case 0:
                ((InterfaceC21222a) obj).invoke();
                break;
            case 1:
                PlaylistFragment.C10894a c10894a = PlaylistFragment.f40088g0;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                if (playlistFragment.isVisible() && (view = playlistFragment.getView()) != null && view.isAttachedToWindow()) {
                    playlistFragment.invalidateOptionsMenu();
                    break;
                }
                break;
            case 2:
                String str = PlayerSongViewFragment.f47959t0;
                ((PlayerSongViewFragment) obj).m17413O1();
                break;
            case 3:
                C15597y c15597y = (C15597y) obj;
                String str2 = c15597y.f52862q;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("responseCode", String.valueOf(c15597y.f52861p));
                    jSONObject.put("responseMessage", c15597y.f52862q);
                    jSONObject.put("sessionId", c15597y.f52853h);
                    jSONObject.put("guid", C20236f0.m26744z().m6894a().m16345a());
                    if (c15597y.f52852g) {
                        jSONObject.put("deepLink", "true");
                    }
                    jSONObject.toString();
                    String string = jSONObject.toString();
                    C19981l.m26524f(string, "toString(...)");
                    C3747a c3747a = new C3747a(new C1906c(string));
                    C15597y.h hVar = c15597y.new h();
                    C11497D0 c11497d0 = new C11497D0();
                    c11497d0.f41620a = new C2307t(c15597y, 5);
                    c3747a.m32295j(hVar, c11497d0.m15767a());
                } catch (Exception unused) {
                    c15597y.m19490d(C15597y.c.STATUS_UNKNOWN);
                    return;
                }
                break;
            default:
                ((AdsLoader) obj).stop();
                break;
        }
    }
}
