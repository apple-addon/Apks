package D7;

import android.net.Uri;
import android.os.Bundle;
import com.apple.android.music.playback.queue.radio.LiveRadioConstants;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2708a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f2708a) {
            case 0:
                a work = (a) obj;
                List groupRowIds = (List) obj2;
                kotlin.jvm.internal.l.g(work, "work");
                kotlin.jvm.internal.l.g(groupRowIds, "groupRowIds");
                return new j.b(work, groupRowIds);
            case 1:
                Bundle bundle = (Bundle) obj2;
                kotlin.jvm.internal.l.g((Uri) obj, "<unused var>");
                kotlin.jvm.internal.l.g(bundle, "bundle");
                bundle.putString("url", "https://music.apple.com/us/curator/the-apple-music-1-list-live/1194191879");
                bundle.putString("adamId", "1194191879");
                bundle.putInt("intent_key_content_type", 12);
                bundle.putString("intent_key_auto_play_station_id", LiveRadioConstants.APPLE_MUSIC_1_STATION_ID);
                return Unit.f62964a;
            default:
                return Integer.valueOf(((K1.n.a) obj2).f9891a);
        }
    }
}
