package p053C9;

import ai.C8541r;
import com.apple.android.medialibrary.library.C10503a;
import com.apple.android.medialibrary.library.MediaLibrary;
import com.apple.android.medialibrary.results.AbstractC10525l;
import com.apple.android.music.mediaapi.models.Artist;
import com.apple.android.music.mediaapi.models.Composer;
import com.apple.android.music.mediaapi.models.Genre;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Movie;
import com.apple.android.music.mediaapi.models.MusicVideo;
import com.apple.android.music.mediaapi.models.RadioStation;
import com.apple.android.music.mediaapi.models.Reaction;
import com.apple.android.music.mediaapi.models.Recommendation;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.mediaapi.models.Song;
import com.apple.android.music.mediaapi.models.TvEpisode;
import com.apple.android.music.mediaapi.models.TvSeason;
import com.apple.android.music.mediaapi.models.UploadedVideo;
import com.apple.android.music.mediaapi.repository.MediaApiPage;
import com.apple.android.music.model.AlbumCollectionItem;
import com.apple.android.music.model.ArtistCollectionItem;
import com.apple.android.music.model.Collaborator;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaylistCollectionItem;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import java.io.InvalidObjectException;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.C19981l;
import p1000zh.AbstractC25927m;
import p259M6.C3651d;
import p280N6.C3913a;
import p280N6.C3918f;
import p280N6.C3924l;
import p280N6.InterfaceC3919g;
import p292Nj.C4068O;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p993z9.C25772j;
import p993z9.EnumC25767e;

/* JADX INFO: renamed from: C9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0589e {

    /* JADX INFO: renamed from: C9.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1990a;

        static {
            int[] iArr = new int[MediaLibrary.EnumC10500e.values().length];
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeAlbum.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeContainer.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeArtist.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeAlbumArtist.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeComposer.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[MediaLibrary.EnumC10500e.EntityTypeGenre.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f1990a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Recommendation m1165a(AbstractC10525l abstractC10525l, EnumC25767e enumC25767e) {
        return new Recommendation(enumC25767e, C0584G.m1159q(abstractC10525l, new MediaApiPage(0, 20)), "offline");
    }

    /* JADX INFO: renamed from: b */
    public static final C3918f m1166b() {
        C3918f.a aVar = new C3918f.a();
        aVar.f13349h = true;
        aVar.f13344c = InterfaceC3919g.a.Downloaded;
        aVar.f13347f = false;
        aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        aVar.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
        return new C3918f(aVar);
    }

    /* JADX INFO: renamed from: c */
    public static final C3918f m1167c() {
        C3918f.a aVar = new C3918f.a();
        aVar.f13344c = InterfaceC3919g.a.Downloaded;
        aVar.f13349h = true;
        aVar.f13347f = true;
        aVar.m5996c(InterfaceC3919g.c.MediaTypeSong);
        aVar.f13342a = new C3924l(C3924l.a.BY_PLAYBACK_INFO, C3924l.b.DESCENDING_ORDER);
        return new C3918f(aVar);
    }

    /* JADX INFO: renamed from: d */
    public static final C4068O m1168d(InterfaceC4052G scope, List itemInfo) {
        C19981l.m26525g(scope, "scope");
        C19981l.m26525g(itemInfo, "itemInfo");
        C7858c c7858c = C4087Y.f13770a;
        return C4101g.m6219a(scope, ExecutorC7857b.f26834b, null, new C0590f(itemInfo, null), 2);
    }

    /* JADX INFO: renamed from: e */
    public static final C3913a m1169e(int i10) {
        C3913a.b bVar = new C3913a.b();
        bVar.f13303o = InterfaceC3919g.a.Downloaded;
        bVar.f13349h = true;
        bVar.f13347f = true;
        bVar.f13350i = i10;
        bVar.m5993d(C3913a.a.ALBUM);
        bVar.m5991b(C3913a.a.COMPILATION);
        return (C3913a) bVar.mo5990a();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x009f A[Catch: Exception -> 0x0033, DONT_GENERATE, TRY_ENTER, TryCatch #3 {Exception -> 0x0033, blocks: (B:14:0x002f, B:50:0x0094, B:53:0x009f, B:57:0x00a6, B:58:0x00a9, B:21:0x0040, B:62:0x00b9, B:65:0x00c4, B:69:0x00cb, B:70:0x00ce, B:24:0x0047, B:74:0x00de, B:77:0x00e9, B:81:0x00f0, B:82:0x00f3, B:27:0x004f, B:29:0x0055, B:32:0x005f, B:35:0x0067, B:43:0x007b, B:45:0x0081, B:47:0x0085, B:59:0x00aa, B:71:0x00cf, B:34:0x0065, B:51:0x0099, B:63:0x00be, B:75:0x00e3), top: B:94:0x0025, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00c4 A[Catch: Exception -> 0x0033, DONT_GENERATE, TRY_ENTER, TryCatch #3 {Exception -> 0x0033, blocks: (B:14:0x002f, B:50:0x0094, B:53:0x009f, B:57:0x00a6, B:58:0x00a9, B:21:0x0040, B:62:0x00b9, B:65:0x00c4, B:69:0x00cb, B:70:0x00ce, B:24:0x0047, B:74:0x00de, B:77:0x00e9, B:81:0x00f0, B:82:0x00f3, B:27:0x004f, B:29:0x0055, B:32:0x005f, B:35:0x0067, B:43:0x007b, B:45:0x0081, B:47:0x0085, B:59:0x00aa, B:71:0x00cf, B:34:0x0065, B:51:0x0099, B:63:0x00be, B:75:0x00e3), top: B:94:0x0025, inners: #0, #1, #2 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00db, code lost:
    
        if (r13 == r1) goto L73;
     */
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1170f(C3651d c3651d, InterfaceC3919g interfaceC3919g, boolean z10, AbstractC18775c abstractC18775c) {
        C0591g c0591g;
        MediaLibrary.EnumC10500e enumC10500eM5648c;
        AbstractC10525l abstractC10525l;
        AbstractC10525l abstractC10525l2;
        if (abstractC18775c instanceof C0591g) {
            c0591g = (C0591g) abstractC18775c;
            int i10 = c0591g.f1995c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0591g.f1995c = i10 - Integer.MIN_VALUE;
            } else {
                c0591g = new C0591g(abstractC18775c);
            }
        } else {
            c0591g = new C0591g(abstractC18775c);
        }
        Object objM32194b = c0591g.f1994b;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0591g.f1995c;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    z10 = c0591g.f1993a;
                    C8541r.m11034b(objM32194b);
                    C19981l.m26524f(objM32194b, "toSuspendable(...)");
                    AbstractC10525l abstractC10525l3 = (AbstractC10525l) objM32194b;
                    try {
                        return C0584G.m1158p(abstractC10525l3, z10, null, 4);
                    } finally {
                        if (!z10) {
                            abstractC10525l3.release();
                        }
                    }
                }
                if (i11 == 2) {
                    z10 = c0591g.f1993a;
                    C8541r.m11034b(objM32194b);
                    C19981l.m26524f(objM32194b, "toSuspendable(...)");
                    abstractC10525l = (AbstractC10525l) objM32194b;
                    try {
                        return C0584G.m1158p(abstractC10525l, z10, null, 4);
                    } finally {
                        if (!z10) {
                            abstractC10525l.release();
                        }
                    }
                }
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = c0591g.f1993a;
                C8541r.m11034b(objM32194b);
                C19981l.m26524f(objM32194b, "toSuspendable(...)");
                abstractC10525l2 = (AbstractC10525l) objM32194b;
                try {
                    return C0584G.m1158p(abstractC10525l2, z10, null, 4);
                } finally {
                    if (!z10) {
                        abstractC10525l2.release();
                    }
                }
            }
            C8541r.m11034b(objM32194b);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.mo15094r()) {
                    if (c3651d == null || (enumC10500eM5648c = c3651d.m5648c()) == null) {
                        enumC10500eM5648c = MediaLibrary.EnumC10500e.EntityTypeUnknown;
                    }
                    int i12 = a.f1990a[enumC10500eM5648c.ordinal()];
                    if (i12 != 3 && i12 != 4) {
                        if (i12 == 5) {
                            AbstractC25927m<AbstractC10525l> abstractC25927mMo15067H = c10503a.mo15067H(c3651d, interfaceC3919g);
                            c0591g.f1993a = z10;
                            c0591g.f1995c = 2;
                            objM32194b = C25772j.m32194b(abstractC25927mMo15067H, c0591g);
                            if (objM32194b == enumC18475a) {
                            }
                            C19981l.m26524f(objM32194b, "toSuspendable(...)");
                            abstractC10525l = (AbstractC10525l) objM32194b;
                            return C0584G.m1158p(abstractC10525l, z10, null, 4);
                        }
                        if (i12 != 6) {
                            Objects.toString(c3651d != null ? c3651d.m5648c() : null);
                            return null;
                        }
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15071M = c10503a.mo15071M(c3651d, interfaceC3919g);
                        c0591g.f1993a = z10;
                        c0591g.f1995c = 3;
                        objM32194b = C25772j.m32194b(abstractC25927mMo15071M, c0591g);
                        if (objM32194b == enumC18475a) {
                        }
                        C19981l.m26524f(objM32194b, "toSuspendable(...)");
                        abstractC10525l2 = (AbstractC10525l) objM32194b;
                        return C0584G.m1158p(abstractC10525l2, z10, null, 4);
                    }
                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15096t = c10503a.mo15096t(c3651d, interfaceC3919g);
                    c0591g.f1993a = z10;
                    c0591g.f1995c = 1;
                    objM32194b = C25772j.m32194b(abstractC25927mMo15096t, c0591g);
                    return enumC18475a;
                }
            }
            return null;
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
            e10.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x0093 A[Catch: Exception -> 0x0031, DONT_GENERATE, TRY_ENTER, TryCatch #2 {Exception -> 0x0031, blocks: (B:13:0x002d, B:42:0x0088, B:45:0x0093, B:49:0x009a, B:50:0x009d, B:20:0x0040, B:54:0x00af, B:57:0x00ba, B:61:0x00c1, B:62:0x00c4, B:23:0x0047, B:25:0x004d, B:28:0x0057, B:31:0x005f, B:35:0x006d, B:37:0x0073, B:39:0x0077, B:51:0x009e, B:30:0x005d, B:43:0x008d, B:55:0x00b4), top: B:71:0x0023, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ac, code lost:
    
        if (r12 == r1) goto L53;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m1171g(C3651d c3651d, InterfaceC3919g interfaceC3919g, boolean z10, MediaApiPage mediaApiPage, AbstractC18775c abstractC18775c) {
        C0592h c0592h;
        MediaLibrary.EnumC10500e enumC10500eM5648c;
        AbstractC10525l abstractC10525l;
        if (abstractC18775c instanceof C0592h) {
            c0592h = (C0592h) abstractC18775c;
            int i10 = c0592h.f1999d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0592h.f1999d = i10 - Integer.MIN_VALUE;
            } else {
                c0592h = new C0592h(abstractC18775c);
            }
        } else {
            c0592h = new C0592h(abstractC18775c);
        }
        Object objM32194b = c0592h.f1998c;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0592h.f1999d;
        try {
            if (i11 != 0) {
                if (i11 == 1) {
                    z10 = c0592h.f1996a;
                    mediaApiPage = c0592h.f1997b;
                    C8541r.m11034b(objM32194b);
                    C19981l.m26524f(objM32194b, "toSuspendable(...)");
                    AbstractC10525l abstractC10525l2 = (AbstractC10525l) objM32194b;
                    try {
                        return C0584G.m1157o(abstractC10525l2, z10, mediaApiPage);
                    } finally {
                        if (!z10) {
                            abstractC10525l2.release();
                        }
                    }
                }
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = c0592h.f1996a;
                mediaApiPage = c0592h.f1997b;
                C8541r.m11034b(objM32194b);
                C19981l.m26524f(objM32194b, "toSuspendable(...)");
                abstractC10525l = (AbstractC10525l) objM32194b;
                try {
                    return C0584G.m1157o(abstractC10525l, z10, mediaApiPage);
                } finally {
                    if (!z10) {
                        abstractC10525l.release();
                    }
                }
            }
            C8541r.m11034b(objM32194b);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.mo15094r()) {
                    if (c3651d == null || (enumC10500eM5648c = c3651d.m5648c()) == null) {
                        enumC10500eM5648c = MediaLibrary.EnumC10500e.EntityTypeUnknown;
                    }
                    int i12 = a.f1990a[enumC10500eM5648c.ordinal()];
                    if (i12 != 1) {
                        if (i12 != 2) {
                            Objects.toString(c3651d != null ? c3651d.m5648c() : null);
                            return null;
                        }
                        AbstractC25927m<AbstractC10525l> abstractC25927mMo15082e = c10503a.mo15082e(c3651d, interfaceC3919g);
                        c0592h.f1997b = mediaApiPage;
                        c0592h.f1996a = z10;
                        c0592h.f1999d = 2;
                        objM32194b = C25772j.m32194b(abstractC25927mMo15082e, c0592h);
                        if (objM32194b == enumC18475a) {
                        }
                        C19981l.m26524f(objM32194b, "toSuspendable(...)");
                        abstractC10525l = (AbstractC10525l) objM32194b;
                        return C0584G.m1157o(abstractC10525l, z10, mediaApiPage);
                    }
                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15081d = c10503a.mo15081d(c3651d, interfaceC3919g);
                    c0592h.f1997b = mediaApiPage;
                    c0592h.f1996a = z10;
                    c0592h.f1999d = 1;
                    objM32194b = C25772j.m32194b(abstractC25927mMo15081d, c0592h);
                    return enumC18475a;
                }
            }
            return null;
        } catch (Exception e10) {
            if (e10 instanceof CancellationException) {
                throw e10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public static final Object m1172h(List list, AbstractC18775c abstractC18775c) {
        C0593i c0593i;
        if (abstractC18775c instanceof C0593i) {
            c0593i = (C0593i) abstractC18775c;
            int i10 = c0593i.f2001b;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0593i.f2001b = i10 - Integer.MIN_VALUE;
            } else {
                c0593i = new C0593i(abstractC18775c);
            }
        } else {
            c0593i = new C0593i(abstractC18775c);
        }
        Object objM32195c = c0593i.f2000a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = c0593i.f2001b;
        if (i11 == 0) {
            C8541r.m11034b(objM32195c);
            MediaLibrary mediaLibraryM15114d0 = C10503a.m15114d0();
            if (mediaLibraryM15114d0 != null) {
                C10503a c10503a = (C10503a) mediaLibraryM15114d0;
                if (c10503a.mo15094r()) {
                    AbstractC25927m<AbstractC10525l> abstractC25927mMo15064D = c10503a.mo15064D(list, null);
                    C0588d c0588d = new C0588d(0);
                    c0593i.f2001b = 1;
                    objM32195c = C25772j.m32195c(abstractC25927mMo15064D, c0588d, c0593i);
                    if (objM32195c == enumC18475a) {
                        return enumC18475a;
                    }
                }
            }
            return null;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C8541r.m11034b(objM32195c);
        AbstractC10525l abstractC10525l = (AbstractC10525l) objM32195c;
        if (abstractC10525l != null) {
            return C0584G.m1158p(abstractC10525l, false, null, 4);
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    public static final MediaEntity m1173i(CollectionItemView collectionItemView) {
        Integer numValueOf = collectionItemView != null ? Integer.valueOf(collectionItemView.getContentType()) : null;
        if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 36)) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Song");
            return new Song((com.apple.android.music.model.Song) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 2) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.MusicVideo");
            return new MusicVideo((com.apple.android.music.model.MusicVideo) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 27) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.TvEpisode");
            return new TvEpisode((com.apple.android.music.model.TvEpisode) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 30) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Movie");
            return new Movie((com.apple.android.music.model.Movie) collectionItemView);
        }
        if ((numValueOf != null && numValueOf.intValue() == 3) || (numValueOf != null && numValueOf.intValue() == 5)) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.AlbumCollectionItem");
            return new LibraryAlbum((AlbumCollectionItem) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 26) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.TvSeason");
            return new TvSeason((com.apple.android.music.model.TvSeason) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 6) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.ArtistCollectionItem");
            return new Artist((ArtistCollectionItem) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 4) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.PlaylistCollectionItem");
            return new LibraryPlaylist((PlaylistCollectionItem) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 8) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Genre");
            return new Genre((com.apple.android.music.model.Genre) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 7) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Composer");
            return new Composer((com.apple.android.music.model.Composer) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 14) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.UploadedVideo");
            return new UploadedVideo((com.apple.android.music.model.UploadedVideo) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 52) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Collaborator");
            return new SocialProfile((Collaborator) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 53) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.Reaction");
            return new Reaction((com.apple.android.music.model.Reaction) collectionItemView);
        }
        if (numValueOf != null && numValueOf.intValue() == 9) {
            C19981l.m26523e(collectionItemView, "null cannot be cast to non-null type com.apple.android.music.model.RadioStation");
            return new RadioStation((com.apple.android.music.model.RadioStation) collectionItemView);
        }
        throw new InvalidObjectException("Invalid contentType: " + (collectionItemView != null ? Integer.valueOf(collectionItemView.getContentType()) : null) + " item " + collectionItemView);
    }
}
