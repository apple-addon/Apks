package N6;

import java.util.LinkedList;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public l f13162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f13163b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g.a f13164c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g.b f13165d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f13166e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f13167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13168g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f13169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f13170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinkedList<M6.d> f13171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public M6.d f13172k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f13173m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f13174n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public b f13175o;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public boolean f13186k;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public l f13176a = l.a(l.a.BY_TITLE);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public j f13177b = new j(0);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public g.a f13178c = g.a.None;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public g.b f13179d = g.b.Unknown;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public d f13180e = new d();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f13181f = true;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public boolean f13182g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f13183h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f13184i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public boolean f13185j = false;
        public boolean l = false;

        public abstract g a();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
        private static final /* synthetic */ b[] $VALUES;
        public static final b ALBUMS_FROM_ARTIST;
        public static final b ALBUMS_FROM_COMPOSER;
        public static final b ALBUMS_FROM_GENRE;
        public static final b ALBUMS_FROM_LIBRARY;
        public static final b ARTISTS_FROM_LIBRARY;
        public static final b COLLABORATORS_FROM_PLAYLIST;
        public static final b COMPOSERS_FROM_LIBRARY;
        public static final b ENTITIES_FROM_LIBRARY;
        public static final b GENRES_FROM_LIBRARY;
        public static final b ITEMS_FROM_ALBUM;
        public static final b ITEMS_FROM_ARTIST;
        public static final b ITEMS_FROM_COMPOSER;
        public static final b ITEMS_FROM_LIBRARY;
        public static final b ITEMS_FROM_PLAYLIST;
        public static final b ITEMS_METADATA;
        public static final b ITEM_METADATA;
        public static final b NONE;
        public static final b PLAYLISTS_FROM_LIBRARY;
        public static final b REACTIONS_FROM_PLAYLIST;
        public static final b REACTIONS_FROM_PLAYLIST_ITEM;
        public static final b TVEPISODES_FROM_SEASON;
        public static final b TVSEASONS_FROM_LIBRARY;
        public static final b TVSEASONS_FROM_SHOW;
        public static final b TVSHOWS_FROM_LIBRARY;

        static {
            b bVar = new b("NONE", 0);
            NONE = bVar;
            b bVar2 = new b("ITEMS_FROM_LIBRARY", 1);
            ITEMS_FROM_LIBRARY = bVar2;
            b bVar3 = new b("ALBUMS_FROM_LIBRARY", 2);
            ALBUMS_FROM_LIBRARY = bVar3;
            b bVar4 = new b("ARTISTS_FROM_LIBRARY", 3);
            ARTISTS_FROM_LIBRARY = bVar4;
            b bVar5 = new b("PLAYLISTS_FROM_LIBRARY", 4);
            PLAYLISTS_FROM_LIBRARY = bVar5;
            b bVar6 = new b("GENRES_FROM_LIBRARY", 5);
            GENRES_FROM_LIBRARY = bVar6;
            b bVar7 = new b("COMPOSERS_FROM_LIBRARY", 6);
            COMPOSERS_FROM_LIBRARY = bVar7;
            b bVar8 = new b("ITEMS_FROM_ALBUM", 7);
            ITEMS_FROM_ALBUM = bVar8;
            b bVar9 = new b("ITEMS_FROM_ARTIST", 8);
            ITEMS_FROM_ARTIST = bVar9;
            b bVar10 = new b("ITEMS_FROM_PLAYLIST", 9);
            ITEMS_FROM_PLAYLIST = bVar10;
            b bVar11 = new b("COLLABORATORS_FROM_PLAYLIST", 10);
            COLLABORATORS_FROM_PLAYLIST = bVar11;
            b bVar12 = new b("REACTIONS_FROM_PLAYLIST", 11);
            REACTIONS_FROM_PLAYLIST = bVar12;
            b bVar13 = new b("REACTIONS_FROM_PLAYLIST_ITEM", 12);
            REACTIONS_FROM_PLAYLIST_ITEM = bVar13;
            b bVar14 = new b("ALBUMS_FROM_ARTIST", 13);
            ALBUMS_FROM_ARTIST = bVar14;
            b bVar15 = new b("ALBUMS_FROM_GENRE", 14);
            ALBUMS_FROM_GENRE = bVar15;
            b bVar16 = new b("ALBUMS_FROM_COMPOSER", 15);
            ALBUMS_FROM_COMPOSER = bVar16;
            b bVar17 = new b("ITEMS_FROM_COMPOSER", 16);
            ITEMS_FROM_COMPOSER = bVar17;
            b bVar18 = new b("ITEM_METADATA", 17);
            ITEM_METADATA = bVar18;
            b bVar19 = new b("ITEMS_METADATA", 18);
            ITEMS_METADATA = bVar19;
            b bVar20 = new b("TVSHOWS_FROM_LIBRARY", 19);
            TVSHOWS_FROM_LIBRARY = bVar20;
            b bVar21 = new b("TVSEASONS_FROM_LIBRARY", 20);
            TVSEASONS_FROM_LIBRARY = bVar21;
            b bVar22 = new b("TVSEASONS_FROM_SHOW", 21);
            TVSEASONS_FROM_SHOW = bVar22;
            b bVar23 = new b("TVEPISODES_FROM_SEASON", 22);
            TVEPISODES_FROM_SEASON = bVar23;
            b bVar24 = new b("ENTITIES_FROM_LIBRARY", 23);
            ENTITIES_FROM_LIBRARY = bVar24;
            $VALUES = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14, bVar15, bVar16, bVar17, bVar18, bVar19, bVar20, bVar21, bVar22, bVar23, bVar24};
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

    public h(l lVar, j jVar, g.a aVar, g.b bVar, d dVar, boolean z10, boolean z11, int i10, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f13162a = lVar;
        this.f13163b = jVar;
        this.f13164c = aVar;
        this.f13165d = bVar;
        this.f13166e = dVar;
        this.f13167f = z10;
        this.f13168g = z11;
        this.f13169h = i10;
        this.f13170i = z12;
        this.l = z13;
        this.f13173m = z14;
        this.f13174n = z15;
    }

    @Override // N6.g
    public final boolean a() {
        return this.f13168g;
    }

    @Override // N6.g
    public final void b(g.a aVar) {
        this.f13164c = aVar;
    }

    @Override // N6.g
    public final void c(boolean z10) {
        this.l = z10;
    }

    @Override // N6.g
    public final void d(l lVar) {
        this.f13162a = lVar;
    }

    @Override // N6.g
    public final boolean e() {
        return this.l;
    }

    @Override // N6.g
    public final void f(d dVar) {
        this.f13166e = dVar;
    }

    @Override // N6.g
    public final j g() {
        return this.f13163b;
    }

    @Override // N6.g
    public final g.a getDownloadState() {
        return this.f13164c;
    }

    @Override // N6.g
    public final void h(M6.d dVar) {
        this.f13172k = dVar;
    }

    @Override // N6.g
    public final boolean j() {
        return this.f13167f;
    }

    public final List<M6.d> k() {
        return (List) this.f13171j.clone();
    }

    public final void l(List<M6.d> list) {
        this.f13171j = new LinkedList<>(list);
    }

    public void finalize() throws Throwable {
    }
}
