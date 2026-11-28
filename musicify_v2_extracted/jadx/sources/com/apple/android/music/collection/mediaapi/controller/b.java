package com.apple.android.music.collection.mediaapi.controller;

import F9.j;
import Gj.A;
import J3.B;
import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.common.N;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.EditorialNotes;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.model.ArtworkVariant;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.ArtworkVariants;
import com.apple.android.music.model.ArtworkVariantsInfo;
import com.apple.android.music.model.AudioCapability;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ColorInfo;
import com.apple.android.music.model.CoverArtworkRecipe;
import com.apple.android.music.model.JoeColor;
import com.apple.android.music.model.extensions.DelegatingCollectionItemView;
import com.apple.android.music.playback.preferences.MediaPlaybackPreferences;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.util.AudioDeviceCapabilities;
import com.apple.android.music.utils.C4153i;
import java.text.DateFormat;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.format.TextStyle;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.l;
import p042bi.n;
import p089e.i;
import p200j8.w;
import p202ja.C5143u0;
import p202ja.r;
import p242la.C5329d0;
import p242la.C5335f0;
import p258m7.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f38569g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f38571b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f38572c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Boolean f38573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final DateFormat f38574e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f38575f;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Artwork f38576a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f38577b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f38578c;

        public a(Artwork artwork, boolean z10, String str) {
            this.f38576a = artwork;
            this.f38577b = z10;
            this.f38578c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return l.c(this.f38576a, aVar.f38576a) && this.f38577b == aVar.f38577b && l.c(this.f38578c, aVar.f38578c);
        }

        public final int hashCode() {
            int iB = j.b(this.f38576a.hashCode() * 31, 31, this.f38577b);
            String str = this.f38578c;
            return iB + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ArtistArtworkResolution(artwork=");
            sb2.append(this.f38576a);
            sb2.append(", isWideFriendly=");
            sb2.append(this.f38577b);
            sb2.append(", cropCode=");
            return B.a(sb2, this.f38578c, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0463b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f38579a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Concert f38580b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f38581c;

        public C0463b(int i10, Concert concert, String str) {
            this.f38579a = i10;
            this.f38580b = concert;
            this.f38581c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0463b)) {
                return false;
            }
            C0463b c0463b = (C0463b) obj;
            return this.f38579a == c0463b.f38579a && l.c(this.f38580b, c0463b.f38580b) && l.c(this.f38581c, c0463b.f38581c);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.f38579a) * 31;
            Concert concert = this.f38580b;
            int iHashCode2 = (iHashCode + (concert == null ? 0 : concert.hashCode())) * 31;
            String str = this.f38581c;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BadgeConcertCounts(nearbyCount=");
            sb2.append(this.f38579a);
            sb2.append(", firstNearbyConcert=");
            sb2.append(this.f38580b);
            sb2.append(", selectedCity=");
            return B.a(sb2, this.f38581c, ")");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        public static boolean a(Integer num) {
            return (num != null && num.intValue() == 4) || (num != null && num.intValue() == 6) || ((num != null && num.intValue() == 3) || ((num != null && num.intValue() == 1) || ((num != null && num.intValue() == 36) || ((num != null && num.intValue() == 2) || (num != null && num.intValue() == 5)))));
        }

        public static String b(Context context, MediaEntity mediaEntity, boolean z10) {
            DayOfWeek dayOfWeek;
            l.g(context, "context");
            Concert concert = mediaEntity instanceof Concert ? (Concert) mediaEntity : null;
            LocalDateTime startLocalDateTime = concert != null ? concert.getStartLocalDateTime() : null;
            String displayName = (startLocalDateTime == null || (dayOfWeek = startLocalDateTime.getDayOfWeek()) == null) ? null : dayOfWeek.getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
            String strO = startLocalDateTime != null ? C4153i.o(context, startLocalDateTime, z10) : null;
            StringBuilder sb2 = new StringBuilder();
            if (displayName != null && displayName.length() != 0) {
                sb2.append(displayName);
            }
            if (strO != null && strO.length() != 0) {
                sb2.append(" • ");
                sb2.append(strO);
            }
            return sb2.toString();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:124:0x014d  */
        /* JADX WARN: Code duplicated, block: B:126:0x0153  */
        /* JADX WARN: Code duplicated, block: B:151:0x0196  */
        /* JADX WARN: Code duplicated, block: B:153:0x019c  */
        /* JADX WARN: Code restructure failed: missing block: B:103:0x0112, code lost:
        
            r9 = r9.getAttributes();
         */
        /* JADX WARN: Code restructure failed: missing block: B:104:0x0116, code lost:
        
            if (r9 == null) goto L157;
         */
        /* JADX WARN: Code restructure failed: missing block: B:105:0x0118, code lost:
        
            r9 = r9.getEditorialNotes();
         */
        /* JADX WARN: Code restructure failed: missing block: B:106:0x011c, code lost:
        
            if (r9 == null) goto L157;
         */
        /* JADX WARN: Code restructure failed: missing block: B:108:0x0122, code lost:
        
            return r9.getShort();
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0054, code lost:
        
            return r9.getShortName();
         */
        /* JADX WARN: Code restructure failed: missing block: B:46:0x0079, code lost:
        
            r9 = r9.getAttributes();
         */
        /* JADX WARN: Code restructure failed: missing block: B:47:0x007d, code lost:
        
            if (r9 == null) goto L157;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x007f, code lost:
        
            r9 = r9.getEditorialNotes();
         */
        /* JADX WARN: Code restructure failed: missing block: B:49:0x0083, code lost:
        
            if (r9 == null) goto L157;
         */
        /* JADX WARN: Code restructure failed: missing block: B:51:0x0089, code lost:
        
            return r9.getShort();
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.String c(com.apple.android.music.mediaapi.models.MediaEntity r9, java.lang.String r10) {
            /*
                Method dump skipped, instruction units count: 460
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.controller.b.c.c(com.apple.android.music.mediaapi.models.MediaEntity, java.lang.String):java.lang.String");
        }

        public static String d(long j10) {
            long j11 = j10 / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            long j12 = 3600;
            long j13 = j11 / j12;
            long j14 = 60;
            long j15 = (j11 % j12) / j14;
            long j16 = j11 % j14;
            return j13 > 0 ? String.format("%d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j13), Long.valueOf(j15), Long.valueOf(j16)}, 3)) : String.format("%d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j15), Long.valueOf(j16)}, 2));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0020, code lost:
        
            if (r4.equals("Grid+ShortCopy") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:15:0x0029, code lost:
        
            if (r4.equals("Grid") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0032, code lost:
        
            if (r4.equals("Spotlight+ShortCopy") == false) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x003b, code lost:
        
            if (r4.equals("Default+Copy") != false) goto L25;
         */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static float e(com.apple.android.music.mediaapi.models.MediaEntity r1, p089e.i r2, java.lang.Integer r3, java.lang.String r4) {
            /*
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)
                if (r3 != 0) goto L8
                goto L58
            L8:
                int r3 = r3.intValue()
                r0 = 27
                if (r3 != r0) goto L58
                if (r4 == 0) goto L43
                int r3 = r4.hashCode()
                switch(r3) {
                    case -535407425: goto L35;
                    case -4463014: goto L2c;
                    case 2228070: goto L23;
                    case 854434316: goto L1a;
                    default: goto L19;
                }
            L19:
                goto L3e
            L1a:
                java.lang.String r3 = "Grid+ShortCopy"
                boolean r3 = r4.equals(r3)
                if (r3 != 0) goto L43
                goto L3e
            L23:
                java.lang.String r3 = "Grid"
                boolean r3 = r4.equals(r3)
                if (r3 != 0) goto L43
                goto L3e
            L2c:
                java.lang.String r3 = "Spotlight+ShortCopy"
                boolean r3 = r4.equals(r3)
                if (r3 != 0) goto L43
                goto L3e
            L35:
                java.lang.String r3 = "Default+Copy"
                boolean r3 = r4.equals(r3)
                if (r3 == 0) goto L3e
                goto L43
            L3e:
                float r1 = r1.getImageAspectRatio()
                return r1
            L43:
                android.util.TypedValue r1 = new android.util.TypedValue
                r1.<init>()
                android.content.res.Resources r2 = r2.getResources()
                r3 = 2131427434(0x7f0b006a, float:1.8476484E38)
                r4 = 1
                r2.getValue(r3, r1, r4)
                float r1 = r1.getFloat()
                return r1
            L58:
                float r1 = r1.getImageAspectRatio()
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.controller.b.c.e(com.apple.android.music.mediaapi.models.MediaEntity, e.i, java.lang.Integer, java.lang.String):float");
        }

        public static String f(MediaEntity mediaEntity, i context, Integer num, String str) {
            String episodeCount;
            EditorialNotes editorialNotes;
            l.g(context, "context");
            if (num != null && num.intValue() == 6 && l.c(str, "Default+Copy")) {
                return null;
            }
            if ((num != null && num.intValue() == 4) || (num != null && num.intValue() == 2)) {
                return mediaEntity.getSubtitle();
            }
            if (num != null && num.intValue() == 9) {
                Attributes attributes = mediaEntity.getAttributes();
                if (attributes == null || (editorialNotes = attributes.getEditorialNotes()) == null) {
                    return null;
                }
                return editorialNotes.getShort();
            }
            if (num != null && num.intValue() == 33) {
                Attributes attributes2 = mediaEntity.getAttributes();
                int i10 = (attributes2 == null || (episodeCount = attributes2.getEpisodeCount()) == null) ? -1 : Integer.parseInt(episodeCount);
                return context.getResources().getQuantityString(R.plurals.show_episodes, i10, Integer.valueOf(i10));
            }
            Attributes attributes3 = mediaEntity.getAttributes();
            if (attributes3 != null) {
                return attributes3.getArtistName();
            }
            return null;
        }

        public static boolean g(MediaEntity mediaEntity) {
            return (mediaEntity != null && mediaEntity.isFavorite()) && a(mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null);
        }

        public static boolean h(Context context, Integer num) {
            l.g(context, "context");
            if (MediaPlaybackPreferences.getInstance().isEnhancedAudioEnabled()) {
                return AudioDeviceCapabilities.a(num, AudioCapability.DolbyAtmos) || AudioDeviceCapabilities.a(num, AudioCapability.Lossless) || AudioDeviceCapabilities.a(num, AudioCapability.HiResLossless);
            }
            return false;
        }
    }

    public b(Context context, boolean z10, boolean z11, Boolean bool) {
        this.f38570a = context;
        this.f38571b = z10;
        this.f38572c = z11;
        this.f38573d = bool;
        DateFormat dateInstance = DateFormat.getDateInstance(1, context.getResources().getConfiguration().getLocales().get(0));
        l.f(dateInstance, "getDateInstance(...)");
        this.f38574e = dateInstance;
        this.f38575f = context.getResources().getBoolean(R.bool.is_tablet);
    }

    public static EditorialVideo g(MediaEntity item, boolean z10) {
        l.g(item, "item");
        return z10 ? item.getEditorialVideo(EditorialVideo.Flavor.DETAIL_SQUARE) : item.getEditorialVideo(EditorialVideo.Flavor.DETAIL_TALL);
    }

    public static Artwork i(MediaEntity item) {
        l.g(item, "item");
        return item.getEditorialArtwork(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true);
    }

    public static String j(MediaEntity item, boolean z10) {
        l.g(item, "item");
        return z10 ? item.getEditorialArtworkBGColor(EditorialVideo.Flavor.DETAIL_SQUARE.getFallbackArt(), true) : item.getEditorialArtworkBGColor(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true);
    }

    public static String k(MediaEntity item, boolean z10) {
        l.g(item, "item");
        return z10 ? item.getEditorialArtworkImageUrl(EditorialVideo.Flavor.DETAIL_SQUARE.getFallbackArt(), true) : item.getEditorialArtworkImageUrl(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true);
    }

    public static final boolean p(CollectionItemView collectionItemView) {
        return (collectionItemView != null && collectionItemView.getLikeState() == 2) && c.a(collectionItemView != null ? Integer.valueOf(collectionItemView.getContentType()) : null);
    }

    public static void r(MediaEntity mediaEntity, ArtworkVariantType artworkTokenFlavor, MutableLiveData liveImageUrls) {
        CollectionItemView collectionItemView;
        Map<ArtworkVariantType, String> allArtworkTokens;
        l.g(mediaEntity, "mediaEntity");
        l.g(artworkTokenFlavor, "artworkTokenFlavor");
        l.g(liveImageUrls, "liveImageUrls");
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        String str = (libraryAttributes == null || (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) == null) ? null : allArtworkTokens.get(artworkTokenFlavor);
        if (str == null || str.length() == 0 || (collectionItemView = mediaEntity.toCollectionItemView(null)) == null) {
            return;
        }
        DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView, liveImageUrls, false, 4, null);
        artworkTokenFlavor.toString();
        N.INSTANCE.x(delegatingCollectionItemView, artworkTokenFlavor);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    public static C0463b t(MediaEntity mediaEntity) {
        int length;
        MediaEntity[] entities;
        MediaEntity mediaEntity2;
        Map<String, Relationship> relationships;
        Relationship relationship;
        MediaEntity mediaEntity3;
        Map<String, Relationship> relationships2;
        Relationship relationship2;
        MediaEntity[] entities2;
        Relationship relationship3;
        if (w.c()) {
            l.g(mediaEntity, "<this>");
            MediaEntity[] mediaEntityArrS = C5335f0.s(mediaEntity, C5329d0.f63910a);
            MediaEntity mediaEntity4 = mediaEntityArrS != null ? (MediaEntity) n.S(mediaEntityArrS) : null;
            if (!(mediaEntity4 instanceof Concert) || !Hj.d.c(mediaEntity4)) {
                Map<String, Relationship> views = mediaEntity.getViews();
                MediaEntity[] entities3 = (views == null || (relationship3 = views.get(Relationship.CANVAS_RELATIONSHIP_KEY)) == null) ? null : relationship3.getEntities();
                if (entities3 != null) {
                    int length2 = entities3.length;
                    int i10 = 0;
                    while (true) {
                        if (i10 >= length2) {
                            mediaEntity3 = null;
                            break;
                        }
                        mediaEntity3 = entities3[i10];
                        Attributes attributes = mediaEntity3.getAttributes();
                        if (l.c(attributes != null ? attributes.getKind() : null, "ALL_UPCOMING_CONCERTS")) {
                            break;
                        }
                        i10++;
                    }
                    if (mediaEntity3 == null || (relationships2 = mediaEntity3.getRelationships()) == null || (relationship2 = relationships2.get("contents")) == null || (entities2 = relationship2.getEntities()) == null) {
                        length = 0;
                    } else {
                        length = entities2.length;
                    }
                } else {
                    length = 0;
                }
                if (length > 0) {
                    if (entities3 != null) {
                        int length3 = entities3.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length3) {
                                mediaEntity2 = null;
                                break;
                            }
                            mediaEntity2 = entities3[i11];
                            Attributes attributes2 = mediaEntity2.getAttributes();
                            if (l.c(attributes2 != null ? attributes2.getKind() : null, BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) {
                                break;
                            }
                            i11++;
                        }
                        if (mediaEntity2 == null || (relationships = mediaEntity2.getRelationships()) == null || (relationship = relationships.get("contents")) == null) {
                            entities = null;
                        } else {
                            entities = relationship.getEntities();
                        }
                    } else {
                        entities = null;
                    }
                    String strC = r.c();
                    int length4 = entities != null ? entities.length : 0;
                    MediaEntity mediaEntity5 = entities != null ? (MediaEntity) n.S(entities) : null;
                    return new C0463b(length4, mediaEntity5 instanceof Concert ? (Concert) mediaEntity5 : null, strC.length() == 0 ? null : strC);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:96:0x0124 A[PHI: r8
      0x0124: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String), (r8v6 java.lang.String), (r8v7 java.lang.String) binds: [B:73:0x00e0, B:94:0x011d, B:90:0x0111, B:88:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
    public final f a(MediaEntity mediaEntity, boolean z10) {
        String color;
        String strJ;
        String artworkBGColor;
        CoverArtworkRecipe coverArtworkRecipe;
        ColorInfo colorInfo;
        String color4;
        ArtworkVariants artworkContentMap;
        JoeColor joeColor;
        JoeColor joeColor2;
        JoeColor joeColor3;
        JoeColor joeColor4;
        JoeColor joeColor5;
        JoeColor joeColor6;
        Gradient editorialArtworkGradient;
        EditorialVideo.Flavor flavor = EditorialVideo.Flavor.DETAIL_TALL;
        EditorialVideo editorialVideo = mediaEntity.getEditorialVideo(flavor);
        if (z10) {
            EditorialVideo editorialVideoG = g(mediaEntity, false);
            if (!q() || editorialVideoG == null || (editorialArtworkGradient = editorialVideoG.getPreviewFrameArtworkGradient()) == null) {
                editorialArtworkGradient = mediaEntity.getEditorialArtworkGradient(flavor.getFallbackArt(), true);
            }
            if (editorialArtworkGradient != null) {
                color = editorialArtworkGradient.getColor();
            } else {
                color = null;
            }
        } else {
            color = null;
        }
        boolean z11 = true ^ z10;
        if (color == null) {
            CollectionItemView collectionItemView = mediaEntity.toCollectionItemView(null);
            ArtworkVariantsInfo artworkVariantsInfo = collectionItemView != null ? collectionItemView.getArtworkVariantsInfo() : null;
            if (artworkVariantsInfo == null || (artworkContentMap = artworkVariantsInfo.getArtworkContentMap()) == null) {
                strJ = null;
            } else {
                if (q()) {
                    if (z10) {
                        ArtworkVariant motion3x4 = artworkContentMap.getMotion3x4();
                        if (motion3x4 == null || (joeColor4 = motion3x4.getJoeColor()) == null || (strJ = joeColor4.getBgColor()) == null) {
                            ArtworkVariant static3x4 = artworkContentMap.getStatic3x4();
                            strJ = (static3x4 == null || (joeColor3 = static3x4.getJoeColor()) == null) ? null : joeColor3.getBgColor();
                            if (strJ == null) {
                                strJ = collectionItemView.getArtworkBGColor();
                            }
                        }
                    } else {
                        ArtworkVariant motionSquare = artworkContentMap.getMotionSquare();
                        if (motionSquare == null || (joeColor6 = motionSquare.getJoeColor()) == null || (strJ = joeColor6.getBgColor()) == null) {
                            ArtworkVariant staticSquare = artworkContentMap.getStaticSquare();
                            strJ = (staticSquare == null || (joeColor5 = staticSquare.getJoeColor()) == null) ? null : joeColor5.getBgColor();
                            if (strJ == null) {
                                strJ = collectionItemView.getArtworkBGColor();
                            }
                        }
                    }
                } else if (z10) {
                    ArtworkVariant static3x5 = artworkContentMap.getStatic3x4();
                    if (static3x5 == null || (joeColor = static3x5.getJoeColor()) == null || (strJ = joeColor.getBgColor()) == null) {
                        strJ = collectionItemView.getArtworkBGColor();
                    }
                } else {
                    ArtworkVariant staticSquare2 = artworkContentMap.getStaticSquare();
                    if (staticSquare2 == null || (joeColor2 = staticSquare2.getJoeColor()) == null || (strJ = joeColor2.getBgColor()) == null) {
                        strJ = collectionItemView.getArtworkBGColor();
                    }
                }
                if (strJ == null) {
                    strJ = null;
                }
            }
            if (strJ != null) {
                color = strJ;
            } else {
                color = (collectionItemView == null || (coverArtworkRecipe = collectionItemView.getCoverArtworkRecipe()) == null || (colorInfo = coverArtworkRecipe.getColorInfo()) == null || (color4 = colorInfo.getColor4()) == null) ? null : color4;
                if (color == null) {
                    EditorialVideo editorialVideoG2 = g(mediaEntity, z11);
                    if (!q()) {
                        strJ = j(mediaEntity, z11);
                        if (strJ == null) {
                            artworkBGColor = mediaEntity.getArtworkBGColor();
                            color = artworkBGColor;
                        } else {
                            color = strJ;
                        }
                    } else if ((editorialVideoG2 == null || (strJ = editorialVideoG2.getPreviewFrameArtworkBGColor()) == null) && (strJ = j(mediaEntity, z11)) == null) {
                        artworkBGColor = mediaEntity.getArtworkBGColor();
                        color = artworkBGColor;
                    } else {
                        color = strJ;
                    }
                }
            }
        }
        int i10 = f.f65148k;
        return f.a.c(this.f38570a, color, editorialVideo != null ? editorialVideo.getPreviewFrame() : null);
    }

    public final String b(Album album) {
        String[] genreNames;
        Attributes attributes = album.getAttributes();
        String str = (attributes == null || (genreNames = attributes.getGenreNames()) == null) ? null : (String) n.W(0, genreNames);
        Attributes attributes2 = album.getAttributes();
        Date releaseDate = attributes2 != null ? attributes2.getReleaseDate() : null;
        Date time = Calendar.getInstance().getTime();
        Context context = this.f38570a;
        if (releaseDate != null && releaseDate.after(time)) {
            return context.getResources().getString(R.string.upcoming_album);
        }
        if (str == null || A.Q(str)) {
            if (releaseDate == null) {
                return null;
            }
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(releaseDate);
            return String.valueOf(calendar.get(1));
        }
        if (releaseDate == null) {
            return str;
        }
        Resources resources = context.getResources();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(releaseDate);
        return resources.getString(R.string.collection_page_caption, str, String.valueOf(calendar2.get(1)));
    }

    public final String c(int i10, long j10) {
        if (j10 <= 0) {
            return "";
        }
        Resources resources = this.f38570a.getResources();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(j10);
        long minutes = timeUnit.toMinutes(j10) - TimeUnit.HOURS.toMinutes(hours);
        if (hours <= 0) {
            int i11 = (int) minutes;
            String string = resources.getString(R.string.collection_duration, resources.getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10)), resources.getQuantityString(R.plurals.duration_in_minutes, i11, Integer.valueOf(i11)));
            l.d(string);
            return string;
        }
        if (minutes <= 0) {
            int i12 = (int) hours;
            String string2 = resources.getString(R.string.collection_duration, resources.getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10)), resources.getQuantityString(R.plurals.duration_in_hours, i12, Integer.valueOf(i12)));
            l.d(string2);
            return string2;
        }
        int i13 = (int) hours;
        int i14 = (int) minutes;
        String string3 = resources.getString(R.string.collection_duration_with_hour, resources.getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10)), resources.getQuantityString(R.plurals.duration_in_hours, i13, Integer.valueOf(i13)), resources.getQuantityString(R.plurals.duration_in_minutes, i14, Integer.valueOf(i14)));
        l.d(string3);
        return string3;
    }

    public final ArtworkVariantType d(MediaEntity mediaEntity) {
        l.g(mediaEntity, "mediaEntity");
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        Map<ArtworkVariantType, String> allArtworkTokens = libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null;
        if (allArtworkTokens == null || allArtworkTokens.isEmpty()) {
            return ArtworkVariantType.DEFAULT;
        }
        if (!q()) {
            ArtworkVariantType artworkVariantType = ArtworkVariantType.PORTRAIT;
            return allArtworkTokens.get(artworkVariantType) != null ? artworkVariantType : ArtworkVariantType.DEFAULT;
        }
        ArtworkVariantType artworkVariantType2 = ArtworkVariantType.PORTRAIT_MOTION;
        String str = allArtworkTokens.get(artworkVariantType2);
        if (str != null && str.length() != 0) {
            return artworkVariantType2;
        }
        ArtworkVariantType artworkVariantType3 = ArtworkVariantType.PORTRAIT;
        String str2 = allArtworkTokens.get(artworkVariantType3);
        return (str2 == null || str2.length() == 0) ? ArtworkVariantType.DEFAULT : artworkVariantType3;
    }

    public final String e(MediaEntity mediaEntity, ArtworkVariantType artworkTokenFlavor, EditorialVideo editorialVideo, boolean z10) {
        Map<ArtworkVariantType, String> allArtworkTokens;
        String str;
        l.g(mediaEntity, "mediaEntity");
        l.g(artworkTokenFlavor, "artworkTokenFlavor");
        if ((mediaEntity instanceof LibraryAlbum) || (mediaEntity instanceof LibraryPlaylist)) {
            Long persistentId = mediaEntity.getPersistentId();
            long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes != null && (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) != null) {
                String str2 = allArtworkTokens.get(artworkTokenFlavor);
                if (str2 != null && str2.length() != 0) {
                    String strQ = N.q(jLongValue, str2, artworkTokenFlavor);
                    String strQ2 = strQ != null ? p179i7.j.INSTANCE.q(strQ) : null;
                    if (strQ2 != null) {
                        return strQ2;
                    }
                }
                ArtworkVariantType artworkVariantType = ArtworkVariantType.DEFAULT;
                if (artworkTokenFlavor != artworkVariantType && (str = allArtworkTokens.get(artworkVariantType)) != null && str.length() != 0) {
                    String strQ3 = N.q(jLongValue, str, artworkVariantType);
                    if (strQ3 != null) {
                        return p179i7.j.INSTANCE.q(strQ3);
                    }
                }
            }
            return null;
        }
        if (!q()) {
            return k(mediaEntity, z10);
        }
        String previewFrameImageUrl = editorialVideo != null ? editorialVideo.getPreviewFrameImageUrl() : null;
        return previewFrameImageUrl == null ? k(mediaEntity, z10) : previewFrameImageUrl;
    }

    public final String f(MediaEntity mediaEntity) {
        LibraryAttributes libraryAttributes;
        Map<ArtworkVariantType, String> allArtworkTokens;
        l.g(mediaEntity, "mediaEntity");
        if ((!(mediaEntity instanceof LibraryAlbum) && !(mediaEntity instanceof LibraryPlaylist)) || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null || (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) == null) {
            return null;
        }
        boolean zO = o(mediaEntity);
        boolean zQ = q();
        if (zO && zQ) {
            String str = allArtworkTokens.get(ArtworkVariantType.PORTRAIT_MOTION);
            return str == null ? allArtworkTokens.get(ArtworkVariantType.PORTRAIT) : str;
        }
        if (zO && !zQ) {
            return allArtworkTokens.get(ArtworkVariantType.PORTRAIT);
        }
        if (zO || !zQ) {
            return allArtworkTokens.get(ArtworkVariantType.DEFAULT);
        }
        String str2 = allArtworkTokens.get(ArtworkVariantType.MOTION);
        return str2 == null ? allArtworkTokens.get(ArtworkVariantType.DEFAULT) : str2;
    }

    public final ArtworkVariantType h(MediaEntity mediaEntity) {
        l.g(mediaEntity, "mediaEntity");
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        Map<ArtworkVariantType, String> allArtworkTokens = libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null;
        if (q() && allArtworkTokens != null) {
            ArtworkVariantType artworkVariantType = ArtworkVariantType.MOTION;
            if (allArtworkTokens.containsKey(artworkVariantType)) {
                return artworkVariantType;
            }
        }
        return ArtworkVariantType.DEFAULT;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0026, code lost:
    
        if (r4.equals(r1 != null ? r1.getArtwork() : null) == false) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int l(com.apple.android.music.mediaapi.models.MediaEntity r2, com.apple.android.music.mediaapi.models.internals.EditorialVideo r3, com.apple.android.music.mediaapi.models.internals.Artwork r4, java.lang.String r5, java.lang.String r6, boolean r7) {
        /*
            r1 = this;
            java.lang.String r0 = "mediaEntity"
            kotlin.jvm.internal.l.g(r2, r0)
            mb.a r0 = p080dc.d.a()
            android.content.Context r1 = r1.f38570a
            boolean r1 = r0.g(r1)
            if (r1 != 0) goto L12
            goto L44
        L12:
            if (r3 != 0) goto L33
            if (r4 == 0) goto L29
            com.apple.android.music.mediaapi.models.internals.Attributes r1 = r2.getAttributes()
            if (r1 == 0) goto L21
            com.apple.android.music.mediaapi.models.internals.Artwork r1 = r1.getArtwork()
            goto L22
        L21:
            r1 = 0
        L22:
            boolean r1 = r4.equals(r1)
            if (r1 != 0) goto L29
            goto L33
        L29:
            q8.W2 r1 = new q8.W2
            r1.<init>()
            int r1 = r1.b(r2)
            return r1
        L33:
            if (r5 == 0) goto L3b
            int r1 = r5.length()
            if (r1 != 0) goto L44
        L3b:
            if (r6 == 0) goto L46
            int r1 = r6.length()
            if (r1 != 0) goto L44
            goto L46
        L44:
            r1 = 0
            return r1
        L46:
            q8.W2 r1 = new q8.W2
            r1.<init>()
            int r1 = p338q8.W2.O(r2, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apple.android.music.collection.mediaapi.controller.b.l(com.apple.android.music.mediaapi.models.MediaEntity, com.apple.android.music.mediaapi.models.internals.EditorialVideo, com.apple.android.music.mediaapi.models.internals.Artwork, java.lang.String, java.lang.String, boolean):int");
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    public final boolean m(MediaEntity mediaEntity) {
        boolean z10;
        ArtworkVariantType artworkVariantType;
        String str;
        boolean z11;
        ArtworkVariantType artworkVariantType2;
        String str2;
        boolean z12;
        boolean zQ = q();
        Context context = this.f38570a;
        if (zQ) {
            if (context.getResources().getBoolean(R.bool.is_tablet)) {
                z12 = false;
            } else {
                LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
                Map<ArtworkVariantType, String> allArtworkTokens = libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null;
                if (allArtworkTokens == null || (str2 = allArtworkTokens.get((artworkVariantType2 = ArtworkVariantType.PORTRAIT_MOTION))) == null || str2.length() <= 0) {
                    z12 = false;
                } else {
                    String str3 = allArtworkTokens.get(artworkVariantType2);
                    Long persistentId = mediaEntity.getPersistentId();
                    long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
                    if (jLongValue == 0) {
                        z12 = false;
                    } else {
                        String strQ = N.q(jLongValue, str3, artworkVariantType2);
                        String strQ2 = strQ != null ? p179i7.j.INSTANCE.q(strQ) : null;
                        z12 = !(strQ2 == null || strQ2.length() == 0);
                    }
                }
            }
            if (z12) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        if (context.getResources().getBoolean(R.bool.is_tablet)) {
            z11 = false;
        } else {
            LibraryAttributes libraryAttributes2 = mediaEntity.getLibraryAttributes();
            Map<ArtworkVariantType, String> allArtworkTokens2 = libraryAttributes2 != null ? libraryAttributes2.getAllArtworkTokens() : null;
            if (allArtworkTokens2 == null || (str = allArtworkTokens2.get((artworkVariantType = ArtworkVariantType.PORTRAIT))) == null || str.length() <= 0) {
                z11 = false;
            } else {
                String str4 = allArtworkTokens2.get(artworkVariantType);
                Long persistentId2 = mediaEntity.getPersistentId();
                long jLongValue2 = persistentId2 != null ? persistentId2.longValue() : 0L;
                if (jLongValue2 == 0) {
                    z11 = false;
                } else {
                    String strQ3 = N.q(jLongValue2, str4, artworkVariantType);
                    String strQ4 = strQ3 != null ? p179i7.j.INSTANCE.q(strQ3) : null;
                    z11 = !(strQ4 == null || strQ4.length() == 0);
                }
            }
        }
        return z10 || z11;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    public final boolean n(MediaEntity mediaEntity) {
        boolean z10;
        boolean zQ = q();
        Context context = this.f38570a;
        if (zQ) {
            if (context.getResources().getBoolean(R.bool.is_tablet) ? false : mediaEntity.hasEditorialVideo(EditorialVideo.Flavor.DETAIL_TALL)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return z10 || (context.getResources().getBoolean(R.bool.is_tablet) ? false : mediaEntity.hasEditorialArtwork(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt()));
    }

    public final boolean o(MediaEntity item) {
        l.g(item, "item");
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        Objects.toString(libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null);
        if (this.f38571b || this.f38572c) {
            return false;
        }
        boolean z10 = item instanceof Playlist;
        if ((z10 && ((Playlist) item).isFavoritePlaylist()) || this.f38570a.getResources().getBoolean(R.bool.is_tablet)) {
            return false;
        }
        if (z10 && item.isUserCreatedPlaylist()) {
            return m(item) || n(item);
        }
        return ((item instanceof LibraryPlaylist) || (item instanceof LibraryAlbum)) ? m(item) : n(item);
    }

    public final boolean q() {
        return C5143u0.c() && p080dc.d.a().g(this.f38570a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    public final a s(MediaEntity item) {
        Artwork previewFrame;
        Artwork hero;
        l.g(item, "item");
        boolean zQ = q();
        boolean z10 = this.f38575f;
        if (zQ) {
            EditorialVideo editorialVideo = item.getEditorialVideo(z10 ? EditorialVideo.Flavor.MOTION_ARTIST_WIDE_16X9 : EditorialVideo.Flavor.MOTION_ARTIST_SQUARE_1X1);
            if (editorialVideo != null) {
                previewFrame = editorialVideo.getPreviewFrame();
            } else {
                previewFrame = null;
            }
        } else {
            previewFrame = null;
        }
        boolean z11 = true;
        if (previewFrame != null) {
            return new a(previewFrame, true, null);
        }
        Artwork editorialArtwork$default = MediaEntity.getEditorialArtwork$default(item, z10 ? Artwork.EditorialFlavor.CENTERED_FULLSCREEN : Artwork.EditorialFlavor.VIP_SQUARE, false, 2, null);
        if (editorialArtwork$default != null) {
            return new a(editorialArtwork$default, true, null);
        }
        Attributes attributes = item.getAttributes();
        if (attributes == null || (hero = attributes.getHero()) == null) {
            return null;
        }
        String[] recommendedCropCodes = hero.getRecommendedCropCodes();
        if (recommendedCropCodes == null) {
            z11 = false;
            break;
        }
        int length = recommendedCropCodes.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                z11 = false;
                break;
            }
            if (Gj.w.y(recommendedCropCodes[i10], p199j7.a.vc.a(), true)) {
                break;
            }
            i10++;
        }
        return new a(hero, z11, z11 ? p199j7.a.vc.a() : null);
    }
}
