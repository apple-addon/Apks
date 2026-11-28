package p073D7;

import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.playback.queue.radio.LiveRadioConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p214K1.C3082n;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: D7.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0806l implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2710a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2710a) {
            case 0:
                C0795a work = (C0795a) obj;
                List groupRowIds = (List) obj2;
                C19981l.m26525g(work, "work");
                C19981l.m26525g(groupRowIds, "groupRowIds");
                return new InterfaceC0804j.b(work, groupRowIds);
            case 1:
                Bundle bundle = (Bundle) obj2;
                C19981l.m26525g((Uri) obj, "<unused var>");
                C19981l.m26525g(bundle, "bundle");
                bundle.putString("url", "https://music.apple.com/us/curator/the-apple-music-1-list-live/1194191879");
                bundle.putString("adamId", "1194191879");
                bundle.putInt("intent_key_content_type", 12);
                bundle.putString("intent_key_auto_play_station_id", LiveRadioConstants.APPLE_MUSIC_1_STATION_ID);
                return Unit.f64582a;
            default:
                return Integer.valueOf(((C3082n.a) obj2).f10003a);
        }
    }
}
