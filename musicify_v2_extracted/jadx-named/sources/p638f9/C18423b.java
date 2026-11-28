package p638f9;

import android.content.Context;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.R;
import com.apple.android.music.common.C12174w0;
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
import p108F.C1199a;
import p280N6.C3923k;
import p428U9.C6673b;
import p428U9.C6675d;
import p524Z6.InterfaceC8239f;

/* JADX INFO: renamed from: f9.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C18423b extends C12174w0 {

    /* JADX INFO: renamed from: H */
    public long f59554H;

    /* JADX INFO: renamed from: L */
    public String f59555L;

    /* JADX INFO: renamed from: M */
    public boolean f59556M;

    /* JADX INFO: renamed from: Q */
    public boolean f59557Q;

    /* JADX INFO: renamed from: T */
    public int f59558T;

    /* JADX INFO: renamed from: U */
    public List<Integer> f59559U;

    /* JADX INFO: renamed from: V */
    public HashMap<Integer, CollectionItemView> f59560V;

    /* JADX INFO: renamed from: W */
    public int f59561W;

    /* JADX INFO: renamed from: X */
    public boolean f59562X;

    /* JADX INFO: renamed from: Y */
    public final HashSet f59563Y;

    /* JADX INFO: renamed from: Z */
    public final C1199a<Long, Integer> f59564Z;

    /* JADX INFO: renamed from: a0 */
    public final C1199a<String, Integer> f59565a0;

    /* JADX INFO: renamed from: c */
    public AbstractC10525l f59566c;

    /* JADX INFO: renamed from: d */
    public WeakReference<AbstractC10525l> f59567d;

    /* JADX INFO: renamed from: e */
    public List<MediaEntity> f59568e;

    /* JADX INFO: renamed from: f */
    public CollectionItemView[] f59569f;

    /* JADX INFO: renamed from: g */
    public InterfaceC8239f.a f59570g;

    /* JADX INFO: renamed from: h */
    public Context f59571h;

    /* JADX INFO: renamed from: j */
    public int f59572j;

    /* JADX INFO: renamed from: k */
    public CollectionItemView f59573k;

    /* JADX INFO: renamed from: l */
    public final int f59574l;

    /* JADX INFO: renamed from: x */
    public final String f59575x;

    /* JADX INFO: renamed from: y */
    public ArrayList f59576y;

    /* JADX INFO: renamed from: f9.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends CommonHeaderCollectionItem {
        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            return "recent_playlist_header";
        }
    }

    /* JADX INFO: renamed from: f9.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public class b extends CommonHeaderCollectionItem {
        @Override // com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.BaseCollectionItemView, com.apple.android.music.model.CollectionItemView
        public final String getLabel() {
            return "recent_playlist_header";
        }
    }

    public C18423b(Context context, AbstractC10525l abstractC10525l, String str, int i10) {
        this.f59569f = null;
        this.f59572j = 0;
        this.f59554H = 0L;
        this.f59556M = false;
        this.f59559U = Collections.EMPTY_LIST;
        this.f59562X = true;
        this.f59563Y = new HashSet();
        this.f59564Z = new C1199a<>(500);
        this.f59565a0 = new C1199a<>(500);
        this.f59566c = abstractC10525l;
        this.f59571h = context.getApplicationContext();
        AbstractC10525l abstractC10525l2 = this.f59566c;
        if (abstractC10525l2 != null) {
            int itemCount = abstractC10525l2.getItemCount();
            this.f59572j = itemCount;
            if (itemCount == 0) {
                this.f43897b = false;
            }
        } else {
            this.f43897b = false;
        }
        this.f59575x = str;
        this.f59574l = i10;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public final void addObserver(InterfaceC8239f.a aVar) {
        this.f59570g = aVar;
    }

    @Override // com.apple.android.music.common.C12174w0, com.apple.android.music.InterfaceC10579L1
    /* JADX INFO: renamed from: f */
    public final int mo7344f(int i10) {
        if (getItemAtIndex(i10) != null) {
            return getItemAtIndex(i10).getContentType();
        }
        return 0;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public List<CollectionItemView> getGroupedCollectionItemAtIndex(int i10) {
        return null;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public CollectionItemView getItemAtIndex(int i10) {
        CollectionItemView itemAtIndex;
        CollectionItemView collectionItemView = this.f59573k;
        if (collectionItemView != null && this.f59572j > 0) {
            if (i10 == 0) {
                return new a(this.f59571h.getString(R.string.recently_edited_playlist));
            }
            if (i10 == 1) {
                return collectionItemView;
            }
            if (i10 == 2) {
                return new b(this.f59571h.getString(R.string.all_playlists));
            }
            i10 -= 3;
        }
        AbstractC10525l abstractC10525l = this.f59566c;
        if (abstractC10525l != null) {
            itemAtIndex = abstractC10525l.getItemAtIndex(i10);
        } else {
            List<MediaEntity> list = this.f59568e;
            if (list == null || list.size() <= 0 || i10 < 0 || i10 >= this.f59568e.size()) {
                itemAtIndex = null;
            } else {
                try {
                    CollectionItemView collectionItemView2 = this.f59569f[i10];
                    if (collectionItemView2 == null) {
                        collectionItemView2 = this.f59568e.get(i10).toCollectionItemView(null);
                        try {
                            this.f59569f[i10] = collectionItemView2;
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
            itemAtIndex.setSubTitle(this.f59571h.getResources().getQuantityString(R.plurals.show_episodes, episodeCount, Integer.valueOf(episodeCount)));
        } else if (itemAtIndex.getContentType() == 27) {
            BaseShow baseShow = (BaseShow) itemAtIndex;
            int trackNumber = baseShow.getTrackNumber();
            String episodeTypeDisplayName = ((TvEpisode) itemAtIndex).getEpisodeTypeDisplayName();
            if (episodeTypeDisplayName == null) {
                episodeTypeDisplayName = this.f59571h.getString(R.string.episode, Integer.valueOf(trackNumber));
            }
            itemAtIndex.setSubTitle(episodeTypeDisplayName.toUpperCase());
            baseShow.setBookMarkPercentage(m24578o(baseShow));
        } else if (itemAtIndex.getContentType() == 30) {
            BaseShow baseShow2 = (BaseShow) itemAtIndex;
            long playbackDuration = baseShow2.getPlaybackDuration();
            if (playbackDuration > 0) {
                int i11 = (int) (playbackDuration / DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
                int i12 = i11 / 60;
                int i13 = i11 % 60;
                StringBuilder sb2 = new StringBuilder();
                if (i12 > 0) {
                    sb2.append(this.f59571h.getResources().getString(R.string.show_duration_hr, Integer.valueOf(i12)));
                    sb2.append(" ");
                }
                if (i13 > 0) {
                    sb2.append(this.f59571h.getResources().getString(R.string.show_duration_min, Integer.valueOf(i13)));
                }
                itemAtIndex.setSubTitle(sb2.toString());
            }
            baseShow2.setBookMarkPercentage(m24578o(baseShow2));
        }
        if (itemAtIndex instanceof Song) {
            if (m24580r(itemAtIndex)) {
                itemAtIndex.setPlaying(this.f59556M);
            } else {
                itemAtIndex.setPlaying(false);
            }
        }
        return itemAtIndex;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public int getItemCount() {
        AbstractC10525l abstractC10525l = this.f59566c;
        if ((abstractC10525l == null || abstractC10525l.m15162h()) && this.f59568e == null) {
            return 0;
        }
        return this.f59572j + (this.f59573k != null ? 3 : 0);
    }

    @Override // com.apple.android.music.common.C12174w0
    public final boolean isEnabled() {
        AbstractC10525l abstractC10525l;
        return this.f43897b && (abstractC10525l = this.f59566c) != null && !abstractC10525l.m15162h() && this.f59572j > 0;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public boolean isGroupedCollectionItemDataSource() {
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final ArrayList m24577n(Vector vector) {
        ArrayList arrayList = new ArrayList(vector.size());
        if (this.f59560V == null) {
            this.f59560V = new HashMap<>();
        }
        int i10 = this.f59561W;
        Iterator it = vector.iterator();
        while (it.hasNext()) {
            C3923k c3923k = (C3923k) it.next();
            arrayList.add(Integer.valueOf(i10));
            this.f59560V.put(Integer.valueOf(i10), new CommonHeaderCollectionItem(c3923k.f13370a));
            i10 = (int) (((long) i10) + c3923k.f13372c + 1);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    public final int m24578o(BaseShow baseShow) {
        C6673b c6673b;
        if (baseShow.getBookMarkPercentage() == 0) {
            HashSet hashSet = this.f59563Y;
            if (!hashSet.contains(baseShow.getId())) {
                C6675d c6675d = new C6675d(this.f59571h);
                ArrayList arrayList = new ArrayList();
                arrayList.add(baseShow.getId());
                hashSet.add(baseShow.getId());
                C1199a c1199aM9038a = c6675d.m9038a(arrayList);
                if (c1199aM9038a.f3600c == 0 || (c6673b = (C6673b) c1199aM9038a.get(baseShow.getId())) == null) {
                    return 0;
                }
                long j10 = c6673b.f22514b;
                if (baseShow.getPlaybackDuration() > 0) {
                    return (int) ((j10 * 100000) / baseShow.getPlaybackDuration());
                }
                return 0;
            }
        }
        return baseShow.getBookMarkPercentage();
    }

    /* JADX INFO: renamed from: p */
    public final int m24579p(long j10, String str) {
        C1199a<Long, Integer> c1199a = this.f59564Z;
        if (c1199a.containsKey(Long.valueOf(j10))) {
            return c1199a.get(Long.valueOf(j10)).intValue();
        }
        C1199a<String, Integer> c1199a2 = this.f59565a0;
        if (c1199a2.containsKey(str)) {
            return c1199a2.get(str).intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: r */
    public final boolean m24580r(CollectionItemView collectionItemView) {
        long j10 = this.f59554H;
        String str = this.f59555L;
        if (j10 == 0 || j10 != collectionItemView.getPersistentId()) {
            return str != null && str.equals(collectionItemView.getId());
        }
        return true;
    }

    @Override // com.apple.android.music.common.C12174w0
    public void release() {
        AbstractC10525l abstractC10525l = this.f59566c;
        if (abstractC10525l != null && this.f59562X) {
            abstractC10525l.release();
        }
        this.f59571h = null;
        this.f59569f = null;
        this.f59573k = null;
        this.f59560V = null;
    }

    /* JADX INFO: renamed from: t */
    public boolean mo24581t(int i10) {
        if (this.f59576y == null) {
            ArrayList arrayList = new ArrayList();
            if (this.f59573k != null) {
                arrayList.add(0);
                arrayList.add(2);
            }
            this.f59576y = arrayList;
        }
        return this.f59576y.contains(Integer.valueOf(i10));
    }

    public C18423b(int i10, Context context, String str, List list) {
        this.f59569f = null;
        this.f59572j = 0;
        this.f59554H = 0L;
        this.f59556M = false;
        this.f59559U = Collections.EMPTY_LIST;
        this.f59562X = true;
        this.f59563Y = new HashSet();
        this.f59564Z = new C1199a<>(500);
        this.f59565a0 = new C1199a<>(500);
        this.f59568e = list;
        this.f59571h = context.getApplicationContext();
        List<MediaEntity> list2 = this.f59568e;
        if (list2 != null) {
            int size = list2.size();
            this.f59572j = size;
            this.f59569f = new CollectionItemView[size];
            if (size == 0) {
                this.f43897b = false;
            }
        } else {
            this.f43897b = false;
        }
        this.f59575x = str;
        this.f59574l = i10;
    }

    @Override // com.apple.android.music.common.C12174w0, p524Z6.InterfaceC8239f
    public void removeObserver(InterfaceC8239f.a aVar) {
    }

    public C18423b() {
        this.f59569f = null;
        this.f59572j = 0;
        this.f59554H = 0L;
        this.f59556M = false;
        this.f59559U = Collections.EMPTY_LIST;
        this.f59562X = true;
        this.f59563Y = new HashSet();
        this.f59564Z = new C1199a<>(500);
        this.f59565a0 = new C1199a<>(500);
    }
}
