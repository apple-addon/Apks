package C8;

import com.apple.android.music.model.BaseContentItem;
import com.google.android.gms.internal.measurement.C4609h0;
import java.util.List;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f1945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<H8.b> f1946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BaseContentItem f1947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1948d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a NONE;
        public static final a ON_COLLECTIONS_DOWNLOADING_REFRESH;
        public static final a ON_COLLECTION_DOWNLOADED;
        public static final a ON_COLLECTION_DOWNLOADING;
        public static final a ON_DOWNLOAD_AUDIO_ANALYSIS;
        public static final a ON_DOWNLOAD_LYRICS;
        public static final a ON_ITEMS_ADDED;
        public static final a ON_ITEM_ADDED;
        public static final a ON_ITEM_PAUSED;
        public static final a ON_ITEM_REMOVED;
        public static final a ON_QUEUE_CHANGED;
        public static final a ON_QUEUE_CLEARED;
        public static final a ON_QUEUE_CONSUMED;
        public static final a ON_QUEUE_RESTORED;
        public static final a ON_START_SANITIZER;

        static {
            a aVar = new a("NONE", 0);
            NONE = aVar;
            a aVar2 = new a("ON_QUEUE_RESTORED", 1);
            ON_QUEUE_RESTORED = aVar2;
            a aVar3 = new a("ON_QUEUE_CHANGED", 2);
            ON_QUEUE_CHANGED = aVar3;
            a aVar4 = new a("ON_QUEUE_CONSUMED", 3);
            ON_QUEUE_CONSUMED = aVar4;
            a aVar5 = new a("ON_COLLECTION_DOWNLOADING", 4);
            ON_COLLECTION_DOWNLOADING = aVar5;
            a aVar6 = new a("ON_COLLECTIONS_DOWNLOADING_REFRESH", 5);
            ON_COLLECTIONS_DOWNLOADING_REFRESH = aVar6;
            a aVar7 = new a("ON_COLLECTION_DOWNLOADED", 6);
            ON_COLLECTION_DOWNLOADED = aVar7;
            a aVar8 = new a("ON_ITEM_ADDED", 7);
            ON_ITEM_ADDED = aVar8;
            a aVar9 = new a("ON_ITEMS_ADDED", 8);
            ON_ITEMS_ADDED = aVar9;
            a aVar10 = new a("ON_ITEM_REMOVED", 9);
            ON_ITEM_REMOVED = aVar10;
            a aVar11 = new a("ON_QUEUE_CLEARED", 10);
            ON_QUEUE_CLEARED = aVar11;
            a aVar12 = new a("ON_START_SANITIZER", 11);
            ON_START_SANITIZER = aVar12;
            a aVar13 = new a("ON_ITEM_PAUSED", 12);
            ON_ITEM_PAUSED = aVar13;
            a aVar14 = new a("ON_DOWNLOAD_AUDIO_ANALYSIS", 13);
            ON_DOWNLOAD_AUDIO_ANALYSIS = aVar14;
            a aVar15 = new a("ON_DOWNLOAD_LYRICS", 14);
            ON_DOWNLOAD_LYRICS = aVar15;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9, aVar10, aVar11, aVar12, aVar13, aVar14, aVar15};
            $VALUES = aVarArr;
            $ENTRIES = C4609h0.e(aVarArr);
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    public h(a type, List<H8.b> queueItems, int i10, BaseContentItem baseContentItem) {
        kotlin.jvm.internal.l.g(type, "type");
        kotlin.jvm.internal.l.g(queueItems, "queueItems");
        this.f1945a = type;
        this.f1946b = queueItems;
        this.f1947c = baseContentItem;
        this.f1948d = i10;
    }

    public /* synthetic */ h(a aVar, List list, int i10, BaseContentItem baseContentItem, int i11) {
        this(aVar, (i11 & 2) != 0 ? x.f36258a : list, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? null : baseContentItem);
    }
}
