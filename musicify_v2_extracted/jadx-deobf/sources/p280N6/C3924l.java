package p280N6;

import com.apple.android.medialibrary.javanative.medialibrary.query.params.SVSortDescriptor;

/* JADX INFO: renamed from: N6.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3924l {

    /* JADX INFO: renamed from: a */
    public SVSortDescriptor f13373a;

    /* JADX INFO: renamed from: N6.l$a */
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

        /* JADX INFO: renamed from: a */
        public static a m6017a(int i10) {
            return allValues[i10];
        }

        /* JADX INFO: renamed from: e */
        public final int m6018e() {
            return this.descriptor;
        }
    }

    /* JADX INFO: renamed from: N6.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum b {
        ASCENDING_ORDER(0),
        DESCENDING_ORDER(1);

        private static b[] allValues = values();
        private int ordering;

        b(int i10) {
            this.ordering = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m6019a() {
            return this.ordering;
        }
    }

    public C3924l(a aVar, b bVar) {
        this.f13373a = new SVSortDescriptor(aVar.m6018e(), bVar.m6019a());
    }

    /* JADX INFO: renamed from: a */
    public static C3924l m6016a(a aVar) {
        b bVar = b.ASCENDING_ORDER;
        if (a.BY_RECENTLY_ADDED == aVar) {
            bVar = b.DESCENDING_ORDER;
        }
        return new C3924l(aVar, bVar);
    }

    public final void finalize() throws Throwable {
        SVSortDescriptor sVSortDescriptor = this.f13373a;
        if (sVSortDescriptor != null) {
            sVSortDescriptor.deallocate();
            this.f13373a = null;
        }
    }
}
