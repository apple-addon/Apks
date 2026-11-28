package androidx.room;

import com.apple.android.music.R;
import com.apple.android.music.player.fragment.PlayerSongViewFragment;
import com.apple.android.music.search.fragments.activityfragment.SearchLandingFragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f33616b;

    public /* synthetic */ C(Object obj, int i10) {
        this.f33615a = i10;
        this.f33616b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj = this.f33616b;
        switch (this.f33615a) {
            case 0:
                ((RoomTrackingLiveData) obj).invalidated();
                break;
            case 1:
                String str = PlayerSongViewFragment.f46687t0;
                ((PlayerSongViewFragment) obj).O1();
                break;
            default:
                com.apple.android.music.search.d dVar = SearchLandingFragment.l;
                M9.p.p(E1.M.g((SearchLandingFragment) obj), R.id.recently_search_fragment, null, null, null, 14);
                break;
        }
    }
}
