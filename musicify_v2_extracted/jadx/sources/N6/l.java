package N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SVSortDescriptor f13206a;

    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        NONE(0),
        BY_TITLE(1),
        BY_DATE_ADDED(2),
        BY_ARTIST_NAME(3),
        BY_ALBUM_NAME(4),
        BY_RECENTLY_ADDED(5),
        BY_DATE_MODIFIED(6),
        BY_DATE_RELEASED(7),
        BY_TITLE_ONLY(8),
        BY_PLAYBACK_INFO(9),
        BY_DATE_PLAYED(10),
        BY_RECENTLY_DOWNLOADED(11),
        BY_ENTITY_FILTER(12),
        BY_ENTITY_LIKE_DATE(13),
        BY_FOLDERS_FIRST(14),
        BY_PIN_POSITION(15),
        BY_EXPECTED_RELEASE_DATE(16);

        private static a[] allValues = values();
        private int descriptor;

        a(int i10) {
            this.descriptor = i10;
        }

        public static a a(int i10) {
            return allValues[i10];
        }

        public final int e() {
            return this.descriptor;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        ASCENDING_ORDER(0),
        DESCENDING_ORDER(1);

        private static b[] allValues = values();
        private int ordering;

        b(int i10) {
            this.ordering = i10;
        }

        public final int a() {
            return this.ordering;
        }
    }

    public l(a aVar, b bVar) {
        this.f13206a = new SVSortDescriptor(aVar.e(), bVar.a());
    }

    public static l a(a aVar) {
        b bVar = b.ASCENDING_ORDER;
        if (a.BY_RECENTLY_ADDED == aVar) {
            bVar = b.DESCENDING_ORDER;
        }
        return new l(aVar, bVar);
    }

    public final void finalize() throws Throwable {
        SVSortDescriptor sVSortDescriptor = this.f13206a;
        if (sVSortDescriptor != null) {
            sVSortDescriptor.deallocate();
            this.f13206a = null;
        }
    }
}
