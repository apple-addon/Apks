package androidx.room;

import com.apple.android.music.R;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.search.C14660d;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;
import p089E1.C0953M;
import p262M9.C3671p;

/* JADX INFO: renamed from: androidx.room.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC9460C implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34128a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34129b;

    public /* synthetic */ RunnableC9460C(Object obj, int i10) {
        this.f34128a = i10;
        this.f34129b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f34129b;
        switch (this.f34128a) {
            case 0:
                ((RoomTrackingLiveData) obj).invalidated();
                break;
            case 1:
                String str = PlayerSongViewFragment.f47959t0;
                ((PlayerSongViewFragment) obj).m17413O1();
                break;
            default:
                C14660d c14660d = SearchLandingFragment.f50202l;
                C3671p.m5699p(C0953M.m1666g((SearchLandingFragment) obj), R.id.recently_search_fragment, null, null, null, 14);
                break;
        }
    }
}
