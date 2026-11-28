package Sb;

import I6.C1323t;
import android.view.View;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistFragment;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.utils.C4184y;
import com.apple.android.music.utils.C4184y.h;
import com.google.android.exoplayer2.source.ads.AdsLoader;
import org.json.JSONObject;
import p242la.C5335f0;

/* JADX INFO: renamed from: Sb.h5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC2207h5 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20200b;

    public /* synthetic */ RunnableC2207h5(Object obj, int i10) {
        this.f20199a = i10;
        this.f20200b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        Object obj = this.f20200b;
        switch (this.f20199a) {
            case 0:
                ((p308oi.a) obj).invoke();
                break;
            case 1:
                PlaylistFragment.a aVar = PlaylistFragment.f38916g0;
                PlaylistFragment playlistFragment = (PlaylistFragment) obj;
                if (playlistFragment.isVisible() && (view = playlistFragment.getView()) != null && view.isAttachedToWindow()) {
                    playlistFragment.invalidateOptionsMenu();
                    break;
                }
                break;
            case 2:
                String str = PlayerSongViewFragment.f46687t0;
                ((PlayerSongViewFragment) obj).O1();
                break;
            case 3:
                C4184y c4184y = (C4184y) obj;
                String str2 = c4184y.f51478q;
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("responseCode", String.valueOf(c4184y.f51477p));
                    jSONObject.put("responseMessage", c4184y.f51478q);
                    jSONObject.put("sessionId", c4184y.f51470h);
                    jSONObject.put("guid", C5335f0.z().a().a());
                    if (c4184y.f51469g) {
                        jSONObject.put("deepLink", "true");
                    }
                    jSONObject.toString();
                    String string = jSONObject.toString();
                    kotlin.jvm.internal.l.f(string, "toString(...)");
                    Mh.a aVar2 = new Mh.a(new H7.c(string));
                    C4184y.h hVar = c4184y.new h();
                    com.apple.android.music.common.D0 d10 = new com.apple.android.music.common.D0();
                    d10.f40435a = new C1323t(c4184y, 5);
                    aVar2.j(hVar, d10.a());
                } catch (Exception unused) {
                    c4184y.d(C4184y.c.STATUS_UNKNOWN);
                    return;
                }
                break;
            default:
                ((AdsLoader) obj).stop();
                break;
        }
    }
}
