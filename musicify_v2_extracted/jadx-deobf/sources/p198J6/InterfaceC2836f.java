package p198J6;

import androidx.lifecycle.AbstractC9138H;
import com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem;
import com.apple.android.medialibrary.playlist.events.C10512f;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.List;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: J6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2836f {

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J6.f$a[], still in use, count: 1, list:
      (r0v1 J6.f$a[]) from 0x0038: INVOKE (r0v1 J6.f$a[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:57)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: J6.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        PLAYLIST_NAME(0),
        PLAYLIST_DESCRIPTION(1),
        PLAYLIST_ARTWORK_URL(2),
        PLAYLIST_COVER_ARTWORK_RECIPE(3),
        PLAYLIST_INTELLIGENCE_SESSION_ID(4);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private final int type;
        public static final C25971a Companion = new C25971a();
        private static final a[] allValues = values();

        /* JADX INFO: renamed from: J6.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C25971a {
        }

        static {
            $ENTRIES = C17167h0.m21477e(new a[]{r0, r1, r2, r3, r4});
        }

        public a(int i10) {
            super(str, i);
            this.type = i10;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        /* JADX INFO: renamed from: a */
        public final int m4690a() {
            return this.type;
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 J6.f$b[], still in use, count: 1, list:
      (r0v1 J6.f$b[]) from 0x001a: INVOKE (r0v1 J6.f$b[]) STATIC call: com.google.android.gms.internal.measurement.h0.e(java.lang.Enum[]):hi.b A[MD:(java.lang.Enum[]):hi.b (m), WRAPPED] (LINE:27)
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: renamed from: J6.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        CREATE_PLIST_SESSION(0),
        EDIT_PLIST_SESSION(1);

        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private final int type;
        public static final a Companion = new a();
        private static final b[] allValues = values();

        /* JADX INFO: renamed from: J6.f$b$a */
        /* JADX INFO: compiled from: MusicApp */
        public static final class a {
        }

        static {
            $ENTRIES = C17167h0.m21477e(new b[]{r0, r1});
        }

        public b(int i10) {
            super(str, i);
            this.type = i10;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    void addEntities(AbstractC10525l abstractC10525l, CollectionItemView collectionItemView);

    void addEntities(List<? extends CollectionItemView> list, CollectionItemView collectionItemView);

    void addEntity(C3651d c3651d, LookupItem.LookupItemPtr lookupItemPtr);

    void addEntity(CollectionItemView collectionItemView, CollectionItemView collectionItemView2);

    void discardActiveSession();

    CollectionItemView getItemAtIndex(int i10);

    int getItemsSizeFromCurrentSession();

    List<Long> getPlaylistItemsIdsToSave();

    String getPlaylistProperty(a aVar);

    boolean isPlaylistVisible();

    boolean isSaved();

    void makePlaylistVisible(boolean z10);

    SVMediaError moveItemToIdx(int i10, int i11);

    int numOfItems();

    long playlistPersistentID();

    void release();

    void removeEntities(AbstractC10525l abstractC10525l, CollectionItemView collectionItemView);

    void removeEntities(List<? extends CollectionItemView> list, CollectionItemView collectionItemView);

    void removeEntity(CollectionItemView collectionItemView, CollectionItemView collectionItemView2);

    SVMediaError removeItemAtIdx(int i10);

    AbstractC25927m<C10516c> save();

    void saveActiveSession();

    int sessionID();

    AbstractC9138H<C10512f> sessionLiveData();

    C2835e sessionRegistry();

    b sessionType();

    SVMediaError setPlaylistProperty(a aVar, String str);

    boolean wasChanged();
}
