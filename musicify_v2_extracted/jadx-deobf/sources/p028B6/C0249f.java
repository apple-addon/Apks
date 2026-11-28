package p028B6;

/* JADX INFO: renamed from: B6.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C0249f {

    /* JADX INFO: renamed from: B6.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum a {
        NONE(0),
        DOWNLOADING(1),
        DOWNLOADED(2);

        private static a[] allValues = values();
        private final int state;

        a(int i10) {
            this.state = i10;
        }

        /* JADX INFO: renamed from: a */
        public static void m513a(int i10) {
            a aVar = allValues[i10];
        }

        /* JADX INFO: renamed from: e */
        public final int m514e() {
            return this.state;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: B6.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b ALBUM;
        public static final b ARTIST;
        public static final b COMPOSER;
        public static final b GENRE;
        public static final b ITEM_ARTIST;
        public static final b NONE;
        public static final b PLAYLIST;
        public static final b TRACK;

        static {
            b bVar = new b("NONE", 0);
            NONE = bVar;
            b bVar2 = new b("TRACK", 1);
            TRACK = bVar2;
            b bVar3 = new b("ALBUM", 2);
            ALBUM = bVar3;
            b bVar4 = new b("ARTIST", 3);
            ARTIST = bVar4;
            b bVar5 = new b("ITEM_ARTIST", 4);
            ITEM_ARTIST = bVar5;
            b bVar6 = new b("PLAYLIST", 5);
            PLAYLIST = bVar6;
            b bVar7 = new b("GENRE", 6);
            GENRE = bVar7;
            b bVar8 = new b("COMPOSER", 7);
            COMPOSER = bVar8;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }
}
