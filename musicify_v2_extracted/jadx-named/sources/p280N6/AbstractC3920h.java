package p280N6;

import java.util.LinkedList;
import java.util.List;
import p259M6.C3651d;

/* JADX INFO: renamed from: N6.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3920h implements InterfaceC3919g {

    /* JADX INFO: renamed from: a */
    public C3924l f13327a;

    /* JADX INFO: renamed from: b */
    public final C3922j f13328b;

    /* JADX INFO: renamed from: c */
    public InterfaceC3919g.a f13329c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC3919g.b f13330d;

    /* JADX INFO: renamed from: e */
    public C3916d f13331e;

    /* JADX INFO: renamed from: f */
    public boolean f13332f;

    /* JADX INFO: renamed from: g */
    public final boolean f13333g;

    /* JADX INFO: renamed from: h */
    public final int f13334h;

    /* JADX INFO: renamed from: i */
    public final boolean f13335i;

    /* JADX INFO: renamed from: j */
    public LinkedList<C3651d> f13336j;

    /* JADX INFO: renamed from: k */
    public C3651d f13337k;

    /* JADX INFO: renamed from: l */
    public boolean f13338l;

    /* JADX INFO: renamed from: m */
    public final boolean f13339m;

    /* JADX INFO: renamed from: n */
    public final boolean f13340n;

    /* JADX INFO: renamed from: o */
    public b f13341o;

    /* JADX INFO: renamed from: N6.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a {

        /* JADX INFO: renamed from: k */
        public boolean f13352k;

        /* JADX INFO: renamed from: a */
        public C3924l f13342a = C3924l.m6016a(C3924l.a.BY_TITLE);

        /* JADX INFO: renamed from: b */
        public C3922j f13343b = new C3922j(0);

        /* JADX INFO: renamed from: c */
        public InterfaceC3919g.a f13344c = InterfaceC3919g.a.None;

        /* JADX INFO: renamed from: d */
        public InterfaceC3919g.b f13345d = InterfaceC3919g.b.Unknown;

        /* JADX INFO: renamed from: e */
        public C3916d f13346e = new C3916d();

        /* JADX INFO: renamed from: f */
        public boolean f13347f = true;

        /* JADX INFO: renamed from: g */
        public boolean f13348g = false;

        /* JADX INFO: renamed from: h */
        public boolean f13349h = false;

        /* JADX INFO: renamed from: i */
        public int f13350i = 0;

        /* JADX INFO: renamed from: j */
        public boolean f13351j = false;

        /* JADX INFO: renamed from: l */
        public boolean f13353l = false;

        /* JADX INFO: renamed from: a */
        public abstract InterfaceC3919g mo5990a();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: N6.h$b */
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

    public AbstractC3920h(C3924l c3924l, C3922j c3922j, InterfaceC3919g.a aVar, InterfaceC3919g.b bVar, C3916d c3916d, boolean z10, boolean z11, int i10, boolean z12, boolean z13, boolean z14, boolean z15) {
        this.f13327a = c3924l;
        this.f13328b = c3922j;
        this.f13329c = aVar;
        this.f13330d = bVar;
        this.f13331e = c3916d;
        this.f13332f = z10;
        this.f13333g = z11;
        this.f13334h = i10;
        this.f13335i = z12;
        this.f13338l = z13;
        this.f13339m = z14;
        this.f13340n = z15;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: a */
    public final boolean mo5998a() {
        return this.f13333g;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: b */
    public final void mo5999b(InterfaceC3919g.a aVar) {
        this.f13329c = aVar;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: c */
    public final void mo6000c(boolean z10) {
        this.f13338l = z10;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: d */
    public final void mo6001d(C3924l c3924l) {
        this.f13327a = c3924l;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: e */
    public final boolean mo6002e() {
        return this.f13338l;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: f */
    public final void mo6003f(C3916d c3916d) {
        this.f13331e = c3916d;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: g */
    public final C3922j mo6004g() {
        return this.f13328b;
    }

    @Override // p280N6.InterfaceC3919g
    public final InterfaceC3919g.a getDownloadState() {
        return this.f13329c;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: h */
    public final void mo6005h(C3651d c3651d) {
        this.f13337k = c3651d;
    }

    @Override // p280N6.InterfaceC3919g
    /* JADX INFO: renamed from: j */
    public final boolean mo6006j() {
        return this.f13332f;
    }

    /* JADX INFO: renamed from: k */
    public final List<C3651d> m6011k() {
        return (List) this.f13336j.clone();
    }

    /* JADX INFO: renamed from: l */
    public final void m6012l(List<C3651d> list) {
        this.f13336j = new LinkedList<>(list);
    }

    public void finalize() throws Throwable {
    }
}
