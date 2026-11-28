package p120f9;

import F.C1093a;
import N6.k;
import U9.d;
import Z6.f;
import android.content.Context;
import com.apple.android.medialibrary.results.l;
import com.apple.android.music.R;
import com.apple.android.music.common.w0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.model.BaseShow;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.CommonHeaderCollectionItem;
import com.apple.android.music.model.Show;
import com.apple.android.music.model.Song;
import com.apple.android.music.model.TvEpisode;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class b extends w0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f58011H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public String f58012L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public boolean f58013M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public boolean f58014Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public int f58015T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public List<Integer> f58016U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public HashMap<Integer, CollectionItemView> f58017V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public int f58018W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public boolean f58019X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final HashSet f58020Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final C1093a<Long, Integer> f58021Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final C1093a<String, Integer> f58022a0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public l f58023c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WeakReference<l> f58024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public List<MediaEntity> f58025e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public CollectionItemView[] f58026f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public f.a f58027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f58028h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f58029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CollectionItemView f58030k;
    public final int l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final String f58031x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public ArrayList f58032y;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends CommonHeaderCollectionItem {
        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            return "recent_playlist_header";
        }
    }

    /* JADX INFO: renamed from: f9.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0683b extends CommonHeaderCollectionItem {
        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            return "recent_playlist_header";
        }
    }

    public b(Context context, l lVar, String str, int i10) {
        this.f58026f = null;
        this.f58029j = 0;
        this.f58011H = 0L;
        this.f58013M = false;
        this.f58016U = Collections.EMPTY_LIST;
        this.f58019X = true;
        this.f58020Y = new HashSet();
        this.f58021Z = new C1093a<>(500);
        this.f58022a0 = new C1093a<>(500);
        this.f58023c = lVar;
        this.f58028h = context.getApplicationContext();
        l lVar2 = this.f58023c;
        if (lVar2 != null) {
            int itemCount = lVar2.getItemCount();
            this.f58029j = itemCount;
            if (itemCount == 0) {
                this.f42691b = false;
            }
        } else {
            this.f42691b = false;
        }
        this.f58031x = str;
        this.l = i10;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public final void addObserver(f.a aVar) {
        this.f58027g = aVar;
    }

    @Override // com.apple.android.music.common.w0, com.apple.android.music.L1
    public final int f(int i10) {
        if (getItemAtIndex(i10) != null) {
            return getItemAtIndex(i10).getContentType();
        }
        return 0;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView itemAtIndex;
        CollectionItemView collectionItemView = this.f58030k;
        if (collectionItemView != null && this.f58029j > 0) {
            if (i10 == 0) {
                return new a(this.f58028h.getString(R.string.recently_edited_playlist));
            }
            if (i10 == 1) {
                return collectionItemView;
            }
            if (i10 == 2) {
                return new C0683b(this.f58028h.getString(R.string.all_playlists));
            }
            i10 -= 3;
        }
        l lVar = this.f58023c;
        if (lVar != null) {
            itemAtIndex = lVar.getItemAtIndex(i10);
        } else {
            List<MediaEntity> list = this.f58025e;
            if (list == null || list.size() <= 0 || i10 < 0 || i10 >= this.f58025e.size()) {
                itemAtIndex = null;
            } else {
                try {
                    CollectionItemView collectionItemView2 = this.f58026f[i10];
                    if (collectionItemView2 == null) {
                        collectionItemView2 = this.f58025e.get(i10).toCollectionItemView(null);
                        try {
                            this.f58026f[i10] = collectionItemView2;
                        } catch (Exception unused) {
                        }
                    }
                    itemAtIndex = collectionItemView2;
                } catch (Exception unused2) {
                    itemAtIndex = null;
                }
            }
        }
        if (itemAtIndex == null) {
            return null;
        }
        if (itemAtIndex.getContentType() == 33 || itemAtIndex.getContentType() == 26) {
            int episodeCount = itemAtIndex.getContentType() == 33 ? ((Show) itemAtIndex).getEpisodeCount() : ((BaseShow) itemAtIndex).getItemCount();
            itemAtIndex.setSubTitle(this.f58028h.getResources().getQuantityString(R.plurals.show_episodes, episodeCount, Integer.valueOf(episodeCount)));
        } else if (itemAtIndex.getContentType() == 27) {
            BaseShow baseShow = (BaseShow) itemAtIndex;
            int trackNumber = baseShow.getTrackNumber();
            String episodeTypeDisplayName = ((TvEpisode) itemAtIndex).getEpisodeTypeDisplayName();
            if (episodeTypeDisplayName == null) {
                episodeTypeDisplayName = this.f58028h.getString(R.string.episode, Integer.valueOf(trackNumber));
            }
            itemAtIndex.setSubTitle(episodeTypeDisplayName.toUpperCase());
            baseShow.setBookMarkPercentage(o(baseShow));
        } else if (itemAtIndex.getContentType() == 30) {
            BaseShow baseShow2 = (BaseShow) itemAtIndex;
            long playbackDuration = baseShow2.getPlaybackDuration();
            if (playbackDuration > 0) {
                int i11 = (int) (playbackDuration / DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
                int i12 = i11 / 60;
                int i13 = i11 % 60;
                StringBuilder sb2 = new StringBuilder();
                if (i12 > 0) {
                    sb2.append(this.f58028h.getResources().getString(R.string.show_duration_hr, Integer.valueOf(i12)));
                    sb2.append(" ");
                }
                if (i13 > 0) {
                    sb2.append(this.f58028h.getResources().getString(R.string.show_duration_min, Integer.valueOf(i13)));
                }
                itemAtIndex.setSubTitle(sb2.toString());
            }
            baseShow2.setBookMarkPercentage(o(baseShow2));
        }
        if (itemAtIndex instanceof Song) {
            if (r(itemAtIndex)) {
                itemAtIndex.setPlaying(this.f58013M);
            } else {
                itemAtIndex.setPlaying(false);
            }
        }
        return itemAtIndex;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public int getItemCount() {
        l lVar = this.f58023c;
        if ((lVar == null || lVar.h()) && this.f58025e == null) {
            return 0;
        }
        return this.f58029j + (this.f58030k != null ? 3 : 0);
    }

    @Override // com.apple.android.music.common.w0
    public final boolean isEnabled() {
        l lVar;
        return this.f42691b && (lVar = this.f58023c) != null && !lVar.h() && this.f58029j > 0;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    public final ArrayList n(Vector vector) {
        ArrayList arrayList = new ArrayList(vector.size());
        if (this.f58017V == null) {
            this.f58017V = new HashMap<>();
        }
        int i10 = this.f58018W;
        Iterator it = vector.iterator();
        while (it.hasNext()) {
            k kVar = (k) it.next();
            arrayList.add(Integer.valueOf(i10));
            this.f58017V.put(Integer.valueOf(i10), new CommonHeaderCollectionItem(kVar.f13203a));
            i10 = (int) (((long) i10) + kVar.f13205c + 1);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int o(BaseShow baseShow) {
        U9.b bVar;
        if (baseShow.getBookMarkPercentage() == 0) {
            HashSet hashSet = this.f58020Y;
            if (!hashSet.contains(baseShow.getId())) {
                d dVar = new d(this.f58028h);
                ArrayList arrayList = new ArrayList();
                arrayList.add(baseShow.getId());
                hashSet.add(baseShow.getId());
                C1093a c1093aA = dVar.a(arrayList);
                if (c1093aA.f3590c == 0 || (bVar = (U9.b) c1093aA.get(baseShow.getId())) == null) {
                    return 0;
                }
                long j10 = bVar.f22228b;
                if (baseShow.getPlaybackDuration() > 0) {
                    return (int) ((j10 * 100000) / baseShow.getPlaybackDuration());
                }
                return 0;
            }
        }
        return baseShow.getBookMarkPercentage();
    }

    public final int p(long j10, String str) {
        C1093a<Long, Integer> c1093a = this.f58021Z;
        if (c1093a.containsKey(Long.valueOf(j10))) {
            return c1093a.get(Long.valueOf(j10)).intValue();
        }
        C1093a<String, Integer> c1093a2 = this.f58022a0;
        if (c1093a2.containsKey(str)) {
            return c1093a2.get(str).intValue();
        }
        return -1;
    }

    public final boolean r(CollectionItemView collectionItemView) {
        long j10 = this.f58011H;
        String str = this.f58012L;
        if (j10 == 0 || j10 != collectionItemView.getPersistentId()) {
            return str != null && str.equals(collectionItemView.getId());
        }
        return true;
    }

    @Override // com.apple.android.music.common.w0
    public void release() {
        l lVar = this.f58023c;
        if (lVar != null && this.f58019X) {
            lVar.release();
        }
        this.f58028h = null;
        this.f58026f = null;
        this.f58030k = null;
        this.f58017V = null;
    }

    public boolean t(int i10) {
        if (this.f58032y == null) {
            ArrayList arrayList = new ArrayList();
            if (this.f58030k != null) {
                arrayList.add(0);
                arrayList.add(2);
            }
            this.f58032y = arrayList;
        }
        return this.f58032y.contains(Integer.valueOf(i10));
    }

    public b(int i10, Context context, String str, List list) {
        this.f58026f = null;
        this.f58029j = 0;
        this.f58011H = 0L;
        this.f58013M = false;
        this.f58016U = Collections.EMPTY_LIST;
        this.f58019X = true;
        this.f58020Y = new HashSet();
        this.f58021Z = new C1093a<>(500);
        this.f58022a0 = new C1093a<>(500);
        this.f58025e = list;
        this.f58028h = context.getApplicationContext();
        List<MediaEntity> list2 = this.f58025e;
        if (list2 != null) {
            int size = list2.size();
            this.f58029j = size;
            this.f58026f = new CollectionItemView[size];
            if (size == 0) {
                this.f42691b = false;
            }
        } else {
            this.f42691b = false;
        }
        this.f58031x = str;
        this.l = i10;
    }

    @Override // com.apple.android.music.common.w0, Z6.f
    public void removeObserver(f.a aVar) {
    }

    public b() {
        this.f58026f = null;
        this.f58029j = 0;
        this.f58011H = 0L;
        this.f58013M = false;
        this.f58016U = Collections.EMPTY_LIST;
        this.f58019X = true;
        this.f58020Y = new HashSet();
        this.f58021Z = new C1093a<>(500);
        this.f58022a0 = new C1093a<>(500);
    }
}
