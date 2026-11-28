package com.apple.android.medialibrary.library;

import com.apple.android.medialibrary.javanative.medialibrary.library.SVMediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.medialibrary.results.C10516c;
import com.apple.android.medialibrary.results.C10521h;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.model.CollectionItemView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;
import p280N6.InterfaceC3919g;
import p494Xh.C7846b;
import p494Xh.C7847c;
import p911v6.C23670a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface MediaLibrary {

    /* JADX INFO: compiled from: MusicApp */
    public enum MediaLibraryState {
        IDLE(0),
        VALIDATING(1),
        INITIAL_IMPORT_IN_PROGRESS(2),
        IMPORT_IN_PROGRESS(3),
        INITIALIZED(4),
        ERROR(5),
        ITEMS_INITIALIZED(6),
        CONTAINERS_INITIALIZED(7),
        TASTES_INITIALIZED(8),
        LYRICS_INITIALIZED(9),
        RESET_SYNC_IMPORT_IN_PROGRESS(10);

        private static MediaLibraryState[] allValues = values();
        private final int state;

        MediaLibraryState(int i10) {
            this.state = i10;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.MediaLibrary$a */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC10496a {
        AddToFavoritesBehaviorUndecided(0),
        AddToFavoritesBehaviorAddToLibrary(1),
        AddToFavoritesBehaviorAddToFavoritesPlaylistOnly(2);

        private static EnumC10496a[] allValues = values();
        private final int type;

        EnumC10496a(int i10) {
            this.type = i10;
        }

        /* JADX INFO: renamed from: a */
        public static EnumC10496a m15102a(int i10) {
            return allValues[i10];
        }
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.MediaLibrary$b */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC10497b {
        AddToPlaylistBehaviorUndecided(0),
        AddToPlaylistBehaviorAddToLibrary(1),
        AddToPlaylistBehaviorAddToPlaylistOnly(2);

        private static EnumC10497b[] allValues = values();
        private final int type;

        EnumC10497b(int i10) {
            this.type = i10;
        }

        /* JADX INFO: renamed from: a */
        public static EnumC10497b m15103a(int i10) {
            return allValues[i10];
        }

        /* JADX INFO: renamed from: e */
        public final int m15104e() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.MediaLibrary$c */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC10498c {
        Unknown(0),
        Item(1),
        Screenshot(2),
        Chapter(3),
        ArtistHero(4),
        Playlist(5);

        private final int type;

        EnumC10498c(int i10) {
            this.type = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m15105a() {
            return this.type;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.MediaLibrary$d */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC10499d {
        SourceNone(0),
        SourceLibraryPage(1),
        SourceStorePage(2);

        private int sourceType;

        EnumC10499d(int i10) {
            this.sourceType = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m15106a() {
            return this.sourceType;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.MediaLibrary$e */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC10500e {
        EntityTypeUnknown(-1),
        EntityTypeTrack(0),
        EntityTypeContainer(1),
        EntityTypeArtist(2),
        EntityTypeGenre(3),
        EntityTypeAlbum(4),
        EntityTypeComposer(5),
        EntityTypeStoreLink(6),
        EntityTypeAlbumArtist(7),
        EntityTypeLibraryProperty(8),
        EntityTypeContainerItem(9),
        EntityTypePerson(10),
        EntityTypeContainerItemPerson(11);

        private static EnumC10500e[] allValues = values();
        private final int entityType;

        EnumC10500e(int i10) {
            this.entityType = i10;
        }

        /* JADX INFO: renamed from: a */
        public static EnumC10500e m15107a(int i10) {
            EnumC10500e enumC10500e = EntityTypeUnknown;
            for (EnumC10500e enumC10500e2 : allValues) {
                if (enumC10500e2.entityType == i10) {
                    return enumC10500e2;
                }
            }
            return enumC10500e;
        }

        /* JADX INFO: renamed from: e */
        public final int m15108e() {
            return this.entityType;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.MediaLibrary$f */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC10501f {
        Unknown(0),
        None(1),
        Liked(2),
        Unliked(3);

        private static EnumC10501f[] allValues = values();
        private int state;

        EnumC10501f(int i10) {
            this.state = i10;
        }

        /* JADX INFO: renamed from: a */
        public static EnumC10501f m15109a(int i10) {
            return allValues[i10];
        }

        /* JADX INFO: renamed from: e */
        public final int m15110e() {
            return this.state;
        }
    }

    /* JADX INFO: renamed from: com.apple.android.medialibrary.library.MediaLibrary$g */
    /* JADX INFO: compiled from: MusicApp */
    public enum EnumC10502g {
        Undefined(0),
        InitialLoad(1),
        Push(2),
        UserInitiatedPoll(3),
        PeriodicPoll(4),
        PeriodicReload(5),
        UserInitiatedReload(6),
        AppLaunchPoll(7),
        EditInitiatedPoll(8),
        EditErrorReload(9),
        SubscribedPlaylistPoll(10),
        SubscribedPlaylistTTL(11),
        SubscribedPlaylistManual(12),
        DeferredPush(13),
        ForcePins(14);

        private int reason;

        EnumC10502g(int i10) {
            this.reason = i10;
        }

        /* JADX INFO: renamed from: a */
        public final int m15111a() {
            return this.reason;
        }
    }

    /* JADX INFO: renamed from: A */
    C7846b mo15061A();

    /* JADX INFO: renamed from: B */
    AbstractC25927m<C10516c> mo15062B(EnumC10496a enumC10496a);

    /* JADX INFO: renamed from: C */
    AbstractC25927m<AbstractC10525l> mo15063C(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: D */
    AbstractC25927m<AbstractC10525l> mo15064D(List<C3651d> list, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: F */
    AbstractC25927m<AbstractC10525l> mo15065F(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: G */
    AbstractC25927m<AbstractC10525l> mo15066G(InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: H */
    AbstractC25927m<AbstractC10525l> mo15067H(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: I */
    AbstractC25927m<C10516c> mo15068I(EnumC10497b enumC10497b);

    /* JADX INFO: renamed from: K */
    AbstractC25927m<AbstractC10525l> mo15069K(InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: L */
    AbstractC25927m<AbstractC10525l> mo15070L(InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: M */
    AbstractC25927m<AbstractC10525l> mo15071M(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: N */
    AbstractC25927m<AbstractC10525l> mo15072N(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: O */
    AbstractC25927m<AbstractC10525l> mo15073O(InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: P */
    AbstractC25927m<AbstractC10525l> mo15074P(C3651d c3651d);

    /* JADX INFO: renamed from: Q */
    AbstractC25927m<AbstractC10525l> mo15075Q(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: R */
    AbstractC25927m<AbstractC10525l> mo15076R(InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: S */
    C7846b mo15077S();

    /* JADX INFO: renamed from: a */
    AbstractC25927m mo15078a(ArrayList arrayList);

    /* JADX INFO: renamed from: b */
    AbstractC25927m mo15079b(List list, List list2);

    /* JADX INFO: renamed from: c */
    C10521h mo15080c();

    /* JADX INFO: renamed from: d */
    AbstractC25927m<AbstractC10525l> mo15081d(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: e */
    AbstractC25927m<AbstractC10525l> mo15082e(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: f */
    C7847c mo15083f();

    /* JADX INFO: renamed from: g */
    AbstractC25927m<AbstractC10525l> mo15084g(InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: h */
    AbstractC25927m<AbstractC10525l> mo15085h(InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: i */
    C7847c mo15086i();

    boolean isReady();

    /* JADX INFO: renamed from: j */
    AbstractC25927m<AbstractC10525l> mo15087j(Map<EnumC10500e, InterfaceC3919g> map);

    /* JADX INFO: renamed from: k */
    AbstractC25927m<AbstractC10525l> mo15088k(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: m */
    AbstractC25927m<C10516c> mo15089m(C3651d c3651d, boolean z10);

    /* JADX INFO: renamed from: n */
    SVMediaLibrary.SVMediaLibraryPtr mo15090n();

    /* JADX INFO: renamed from: o */
    AbstractC25927m<SVMediaError> mo15091o(boolean z10);

    /* JADX INFO: renamed from: p */
    AbstractC25927m<Boolean> mo15092p(InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: q */
    AbstractC25927m<C23670a> mo15093q(List<C3651d> list);

    /* JADX INFO: renamed from: r */
    boolean mo15094r();

    /* JADX INFO: renamed from: s */
    AbstractC25927m<C10516c> mo15095s(List<C3651d> list, List<CollectionItemView> list2);

    MediaLibraryState state();

    /* JADX INFO: renamed from: t */
    AbstractC25927m<AbstractC10525l> mo15096t(C3651d c3651d, InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: u */
    AbstractC25927m<SVMediaError> mo15097u(C3651d c3651d, EnumC10499d enumC10499d);

    /* JADX INFO: renamed from: v */
    AbstractC25927m<AbstractC10525l> mo15098v(InterfaceC3919g interfaceC3919g);

    /* JADX INFO: renamed from: w */
    AbstractC25927m<C23670a> mo15099w(List<C3651d> list, EnumC10498c enumC10498c, boolean z10);

    /* JADX INFO: renamed from: x */
    AbstractC25927m<AbstractC10525l> mo15100x(C3651d c3651d);

    /* JADX INFO: renamed from: y */
    C7846b mo15101y();
}
