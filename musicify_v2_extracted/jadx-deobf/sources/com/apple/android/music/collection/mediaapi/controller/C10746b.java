package com.apple.android.music.collection.mediaapi.controller;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import androidx.lifecycle.MutableLiveData;
import bi.C10075n;
import com.apple.android.music.R;
import com.apple.android.music.common.EnumC11551N;
import com.apple.android.music.mediaapi.models.Album;
import com.apple.android.music.mediaapi.models.Concert;
import com.apple.android.music.mediaapi.models.LibraryAlbum;
import com.apple.android.music.mediaapi.models.LibraryPlaylist;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.models.Playlist;
import com.apple.android.music.mediaapi.models.RadioStation;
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
import com.apple.android.music.utils.C15564i;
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
import kotlin.jvm.internal.C19981l;
import la.C20228d0;
import la.C20236f0;
import p118F9.C1364j;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p169Hj.C2038d;
import p195J3.C2446B;
import p603dc.C18089d;
import p609e.ActivityC18198i;
import p689i7.EnumC19125j;
import p709j7.EnumC19326a;
import p710j8.C19360w;
import p712ja.C19458r;
import p712ja.C19465u0;
import p763m7.C20587f;
import p829q8.C22245W2;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10746b {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f39738g = 0;

    /* JADX INFO: renamed from: a */
    public final Context f39739a;

    /* JADX INFO: renamed from: b */
    public final boolean f39740b;

    /* JADX INFO: renamed from: c */
    public final boolean f39741c;

    /* JADX INFO: renamed from: d */
    public final Boolean f39742d;

    /* JADX INFO: renamed from: e */
    public final DateFormat f39743e;

    /* JADX INFO: renamed from: f */
    public final boolean f39744f;

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final Artwork f39745a;

        /* JADX INFO: renamed from: b */
        public final boolean f39746b;

        /* JADX INFO: renamed from: c */
        public final String f39747c;

        public a(Artwork artwork, boolean z10, String str) {
            this.f39745a = artwork;
            this.f39746b = z10;
            this.f39747c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return C19981l.m26521c(this.f39745a, aVar.f39745a) && this.f39746b == aVar.f39746b && C19981l.m26521c(this.f39747c, aVar.f39747c);
        }

        public final int hashCode() {
            int iM2296b = C1364j.m2296b(this.f39745a.hashCode() * 31, 31, this.f39746b);
            String str = this.f39747c;
            return iM2296b + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ArtistArtworkResolution(artwork=");
            sb2.append(this.f39745a);
            sb2.append(", isWideFriendly=");
            sb2.append(this.f39746b);
            sb2.append(", cropCode=");
            return C2446B.m3847a(sb2, this.f39747c, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final int f39748a;

        /* JADX INFO: renamed from: b */
        public final Concert f39749b;

        /* JADX INFO: renamed from: c */
        public final String f39750c;

        public b(int i10, Concert concert, String str) {
            this.f39748a = i10;
            this.f39749b = concert;
            this.f39750c = str;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f39748a == bVar.f39748a && C19981l.m26521c(this.f39749b, bVar.f39749b) && C19981l.m26521c(this.f39750c, bVar.f39750c);
        }

        public final int hashCode() {
            int iHashCode = Integer.hashCode(this.f39748a) * 31;
            Concert concert = this.f39749b;
            int iHashCode2 = (iHashCode + (concert == null ? 0 : concert.hashCode())) * 31;
            String str = this.f39750c;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("BadgeConcertCounts(nearbyCount=");
            sb2.append(this.f39748a);
            sb2.append(", firstNearbyConcert=");
            sb2.append(this.f39749b);
            sb2.append(", selectedCity=");
            return C2446B.m3847a(sb2, this.f39750c, ")");
        }
    }

    /* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.controller.b$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public static boolean m15430a(Integer num) {
            return (num != null && num.intValue() == 4) || (num != null && num.intValue() == 6) || ((num != null && num.intValue() == 3) || ((num != null && num.intValue() == 1) || ((num != null && num.intValue() == 36) || ((num != null && num.intValue() == 2) || (num != null && num.intValue() == 5)))));
        }

        /* JADX INFO: renamed from: b */
        public static String m15431b(Context context, MediaEntity mediaEntity, boolean z10) {
            DayOfWeek dayOfWeek;
            C19981l.m26525g(context, "context");
            Concert concert = mediaEntity instanceof Concert ? (Concert) mediaEntity : null;
            LocalDateTime startLocalDateTime = concert != null ? concert.getStartLocalDateTime() : null;
            String displayName = (startLocalDateTime == null || (dayOfWeek = startLocalDateTime.getDayOfWeek()) == null) ? null : dayOfWeek.getDisplayName(TextStyle.FULL_STANDALONE, Locale.getDefault());
            String strM19432o = startLocalDateTime != null ? C15564i.m19432o(context, startLocalDateTime, z10) : null;
            StringBuilder sb2 = new StringBuilder();
            if (displayName != null && displayName.length() != 0) {
                sb2.append(displayName);
            }
            if (strM19432o != null && strM19432o.length() != 0) {
                sb2.append(" • ");
                sb2.append(strM19432o);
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
        /* JADX INFO: renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static String m15432c(MediaEntity mediaEntity, String str) {
            Attributes attributes;
            EditorialNotes editorialNotes;
            Attributes attributes2;
            EditorialNotes editorialNotes2;
            Attributes attributes3;
            EditorialNotes editorialNotes3;
            EditorialNotes editorialNotes4;
            int contentType = mediaEntity.getContentType();
            if (contentType == 2) {
                if (str != null) {
                    switch (str.hashCode()) {
                        case -535407425:
                            if (str.equals("Default+Copy")) {
                                attributes = mediaEntity.getAttributes();
                                if (attributes != null && (editorialNotes = attributes.getEditorialNotes()) != null) {
                                    return editorialNotes.getShort();
                                }
                            }
                            break;
                        case -4463014:
                            if (str.equals("Spotlight+ShortCopy")) {
                                attributes = mediaEntity.getAttributes();
                                if (attributes != null) {
                                    return editorialNotes.getShort();
                                }
                            }
                            break;
                        case 854434316:
                            if (str.equals("Grid+ShortCopy")) {
                                attributes = mediaEntity.getAttributes();
                                if (attributes != null) {
                                    return editorialNotes.getShort();
                                }
                            }
                            break;
                        case 1694602882:
                            if (str.equals("Exclusive+Copy")) {
                                attributes = mediaEntity.getAttributes();
                                if (attributes != null) {
                                    return editorialNotes.getShort();
                                }
                            }
                            break;
                    }
                }
            } else if (contentType != 3) {
                if (contentType == 4) {
                    if (str != null) {
                        switch (str.hashCode()) {
                            case -535407425:
                                if (str.equals("Default+Copy")) {
                                    attributes2 = mediaEntity.getAttributes();
                                    if (attributes2 != null && (editorialNotes2 = attributes2.getEditorialNotes()) != null) {
                                        return editorialNotes2.getShort();
                                    }
                                }
                                break;
                            case -4463014:
                                if (str.equals("Spotlight+ShortCopy")) {
                                    attributes2 = mediaEntity.getAttributes();
                                    if (attributes2 != null) {
                                        return editorialNotes2.getShort();
                                    }
                                }
                                break;
                            case 2228070:
                                if (str.equals("Grid")) {
                                    attributes2 = mediaEntity.getAttributes();
                                    if (attributes2 != null) {
                                        return editorialNotes2.getShort();
                                    }
                                }
                                break;
                            case 854434316:
                                if (str.equals("Grid+ShortCopy")) {
                                    attributes2 = mediaEntity.getAttributes();
                                    if (attributes2 != null) {
                                        return editorialNotes2.getShort();
                                    }
                                }
                                break;
                        }
                    }
                } else if (contentType != 6) {
                    if (contentType != 9) {
                        if (contentType != 27) {
                            if (contentType != 33) {
                                if (str != null) {
                                    if ((r0 = str.hashCode()) != -535407425) {
                                    }
                                }
                            } else if (str != null) {
                                if ((r0 = str.hashCode()) != -535407425) {
                                }
                            }
                        } else if (str != null) {
                            if ((r0 = str.hashCode()) != -535407425) {
                                Attributes attributes4 = mediaEntity.getAttributes();
                                if (attributes4 != null && (editorialNotes4 = attributes4.getEditorialNotes()) != null) {
                                    return editorialNotes4.getShort();
                                }
                            }
                        }
                    } else if (C19981l.m26521c(str, "Default+Copy")) {
                        RadioStation radioStation = mediaEntity instanceof RadioStation ? (RadioStation) mediaEntity : null;
                        if (radioStation != null && radioStation.isVideo() && (attributes3 = mediaEntity.getAttributes()) != null && (editorialNotes3 = attributes3.getEditorialNotes()) != null) {
                            return editorialNotes3.getShort();
                        }
                    }
                } else if (str != null) {
                    if ((r0 = str.hashCode()) != -535407425) {
                    }
                }
            } else if (C19981l.m26521c(str, "Spotlight+ShortCopy") || C19981l.m26521c(str, "Default+Copy")) {
                return mediaEntity.getShortName();
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        public static String m15433d(long j10) {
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
        /* JADX INFO: renamed from: e */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static float m15434e(MediaEntity mediaEntity, ActivityC18198i context, Integer num, String str) {
            C19981l.m26525g(context, "context");
            if (num == null || num.intValue() != 27) {
                return mediaEntity.getImageAspectRatio();
            }
            if (str != null) {
                switch (str.hashCode()) {
                    case -535407425:
                        break;
                    case -4463014:
                        break;
                    case 2228070:
                        break;
                    case 854434316:
                        break;
                    default:
                        return mediaEntity.getImageAspectRatio();
                }
            }
            TypedValue typedValue = new TypedValue();
            context.getResources().getValue(R.integer.multi_room_episode_image_aspect_ratio, typedValue, true);
            return typedValue.getFloat();
        }

        /* JADX INFO: renamed from: f */
        public static String m15435f(MediaEntity mediaEntity, ActivityC18198i context, Integer num, String str) {
            String episodeCount;
            EditorialNotes editorialNotes;
            C19981l.m26525g(context, "context");
            if (num != null && num.intValue() == 6 && C19981l.m26521c(str, "Default+Copy")) {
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

        /* JADX INFO: renamed from: g */
        public static boolean m15436g(MediaEntity mediaEntity) {
            return (mediaEntity != null && mediaEntity.isFavorite()) && m15430a(mediaEntity != null ? Integer.valueOf(mediaEntity.getContentType()) : null);
        }

        /* JADX INFO: renamed from: h */
        public static boolean m15437h(Context context, Integer num) {
            C19981l.m26525g(context, "context");
            if (MediaPlaybackPreferences.getInstance().isEnhancedAudioEnabled()) {
                return AudioDeviceCapabilities.m19267a(num, AudioCapability.DolbyAtmos) || AudioDeviceCapabilities.m19267a(num, AudioCapability.Lossless) || AudioDeviceCapabilities.m19267a(num, AudioCapability.HiResLossless);
            }
            return false;
        }
    }

    public C10746b(Context context, boolean z10, boolean z11, Boolean bool) {
        this.f39739a = context;
        this.f39740b = z10;
        this.f39741c = z11;
        this.f39742d = bool;
        DateFormat dateInstance = DateFormat.getDateInstance(1, context.getResources().getConfiguration().getLocales().get(0));
        C19981l.m26524f(dateInstance, "getDateInstance(...)");
        this.f39743e = dateInstance;
        this.f39744f = context.getResources().getBoolean(R.bool.is_tablet);
    }

    /* JADX INFO: renamed from: g */
    public static EditorialVideo m15410g(MediaEntity item, boolean z10) {
        C19981l.m26525g(item, "item");
        return z10 ? item.getEditorialVideo(EditorialVideo.Flavor.DETAIL_SQUARE) : item.getEditorialVideo(EditorialVideo.Flavor.DETAIL_TALL);
    }

    /* JADX INFO: renamed from: i */
    public static Artwork m15411i(MediaEntity item) {
        C19981l.m26525g(item, "item");
        return item.getEditorialArtwork(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true);
    }

    /* JADX INFO: renamed from: j */
    public static String m15412j(MediaEntity item, boolean z10) {
        C19981l.m26525g(item, "item");
        return z10 ? item.getEditorialArtworkBGColor(EditorialVideo.Flavor.DETAIL_SQUARE.getFallbackArt(), true) : item.getEditorialArtworkBGColor(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true);
    }

    /* JADX INFO: renamed from: k */
    public static String m15413k(MediaEntity item, boolean z10) {
        C19981l.m26525g(item, "item");
        return z10 ? item.getEditorialArtworkImageUrl(EditorialVideo.Flavor.DETAIL_SQUARE.getFallbackArt(), true) : item.getEditorialArtworkImageUrl(EditorialVideo.Flavor.DETAIL_TALL.getFallbackArt(), true);
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m15414p(CollectionItemView collectionItemView) {
        return (collectionItemView != null && collectionItemView.getLikeState() == 2) && c.m15430a(collectionItemView != null ? Integer.valueOf(collectionItemView.getContentType()) : null);
    }

    /* JADX INFO: renamed from: r */
    public static void m15415r(MediaEntity mediaEntity, ArtworkVariantType artworkTokenFlavor, MutableLiveData liveImageUrls) {
        CollectionItemView collectionItemView;
        Map<ArtworkVariantType, String> allArtworkTokens;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        C19981l.m26525g(artworkTokenFlavor, "artworkTokenFlavor");
        C19981l.m26525g(liveImageUrls, "liveImageUrls");
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        String str = (libraryAttributes == null || (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) == null) ? null : allArtworkTokens.get(artworkTokenFlavor);
        if (str == null || str.length() == 0 || (collectionItemView = mediaEntity.toCollectionItemView(null)) == null) {
            return;
        }
        DelegatingCollectionItemView delegatingCollectionItemView = new DelegatingCollectionItemView(collectionItemView, liveImageUrls, false, 4, null);
        artworkTokenFlavor.toString();
        EnumC11551N.INSTANCE.m15831x(delegatingCollectionItemView, artworkTokenFlavor);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b5  */
    /* JADX INFO: renamed from: t */
    public static b m15416t(MediaEntity mediaEntity) {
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
        if (C19360w.m25663c()) {
            C19981l.m26525g(mediaEntity, "<this>");
            MediaEntity[] mediaEntityArrM26737s = C20236f0.m26737s(mediaEntity, C20228d0.f65545a);
            MediaEntity mediaEntity4 = mediaEntityArrM26737s != null ? (MediaEntity) C10075n.m14359S(mediaEntityArrM26737s) : null;
            if (!(mediaEntity4 instanceof Concert) || !C2038d.m3384c(mediaEntity4)) {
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
                        if (C19981l.m26521c(attributes != null ? attributes.getKind() : null, "ALL_UPCOMING_CONCERTS")) {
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
                            if (C19981l.m26521c(attributes2 != null ? attributes2.getKind() : null, BaseProfileEpoxyController.NEARBY_UPCOMING_CONCERTS)) {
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
                    String strM25809c = C19458r.m25809c();
                    int length4 = entities != null ? entities.length : 0;
                    MediaEntity mediaEntity5 = entities != null ? (MediaEntity) C10075n.m14359S(entities) : null;
                    return new b(length4, mediaEntity5 instanceof Concert ? (Concert) mediaEntity5 : null, strM25809c.length() == 0 ? null : strM25809c);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:96:0x0124 A[PHI: r8
      0x0124: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v5 java.lang.String), (r8v6 java.lang.String), (r8v7 java.lang.String) binds: [B:73:0x00e0, B:94:0x011d, B:90:0x0111, B:88:0x010b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: a */
    public final C20587f m15417a(MediaEntity mediaEntity, boolean z10) {
        String color;
        String strM15412j;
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
            EditorialVideo editorialVideoM15410g = m15410g(mediaEntity, false);
            if (!m15428q() || editorialVideoM15410g == null || (editorialArtworkGradient = editorialVideoM15410g.getPreviewFrameArtworkGradient()) == null) {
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
                strM15412j = null;
            } else {
                if (m15428q()) {
                    if (z10) {
                        ArtworkVariant motion3x4 = artworkContentMap.getMotion3x4();
                        if (motion3x4 == null || (joeColor4 = motion3x4.getJoeColor()) == null || (strM15412j = joeColor4.getBgColor()) == null) {
                            ArtworkVariant static3x4 = artworkContentMap.getStatic3x4();
                            strM15412j = (static3x4 == null || (joeColor3 = static3x4.getJoeColor()) == null) ? null : joeColor3.getBgColor();
                            if (strM15412j == null) {
                                strM15412j = collectionItemView.getArtworkBGColor();
                            }
                        }
                    } else {
                        ArtworkVariant motionSquare = artworkContentMap.getMotionSquare();
                        if (motionSquare == null || (joeColor6 = motionSquare.getJoeColor()) == null || (strM15412j = joeColor6.getBgColor()) == null) {
                            ArtworkVariant staticSquare = artworkContentMap.getStaticSquare();
                            strM15412j = (staticSquare == null || (joeColor5 = staticSquare.getJoeColor()) == null) ? null : joeColor5.getBgColor();
                            if (strM15412j == null) {
                                strM15412j = collectionItemView.getArtworkBGColor();
                            }
                        }
                    }
                } else if (z10) {
                    ArtworkVariant static3x5 = artworkContentMap.getStatic3x4();
                    if (static3x5 == null || (joeColor = static3x5.getJoeColor()) == null || (strM15412j = joeColor.getBgColor()) == null) {
                        strM15412j = collectionItemView.getArtworkBGColor();
                    }
                } else {
                    ArtworkVariant staticSquare2 = artworkContentMap.getStaticSquare();
                    if (staticSquare2 == null || (joeColor2 = staticSquare2.getJoeColor()) == null || (strM15412j = joeColor2.getBgColor()) == null) {
                        strM15412j = collectionItemView.getArtworkBGColor();
                    }
                }
                if (strM15412j == null) {
                    strM15412j = null;
                }
            }
            if (strM15412j != null) {
                color = strM15412j;
            } else {
                color = (collectionItemView == null || (coverArtworkRecipe = collectionItemView.getCoverArtworkRecipe()) == null || (colorInfo = coverArtworkRecipe.getColorInfo()) == null || (color4 = colorInfo.getColor4()) == null) ? null : color4;
                if (color == null) {
                    EditorialVideo editorialVideoM15410g2 = m15410g(mediaEntity, z11);
                    if (!m15428q()) {
                        strM15412j = m15412j(mediaEntity, z11);
                        if (strM15412j == null) {
                            artworkBGColor = mediaEntity.getArtworkBGColor();
                            color = artworkBGColor;
                        } else {
                            color = strM15412j;
                        }
                    } else if ((editorialVideoM15410g2 == null || (strM15412j = editorialVideoM15410g2.getPreviewFrameArtworkBGColor()) == null) && (strM15412j = m15412j(mediaEntity, z11)) == null) {
                        artworkBGColor = mediaEntity.getArtworkBGColor();
                        color = artworkBGColor;
                    } else {
                        color = strM15412j;
                    }
                }
            }
        }
        int i10 = C20587f.f66800k;
        return C20587f.a.m27134c(this.f39739a, color, editorialVideo != null ? editorialVideo.getPreviewFrame() : null);
    }

    /* JADX INFO: renamed from: b */
    public final String m15418b(Album album) {
        String[] genreNames;
        Attributes attributes = album.getAttributes();
        String str = (attributes == null || (genreNames = attributes.getGenreNames()) == null) ? null : (String) C10075n.m14363W(0, genreNames);
        Attributes attributes2 = album.getAttributes();
        Date releaseDate = attributes2 != null ? attributes2.getReleaseDate() : null;
        Date time = Calendar.getInstance().getTime();
        Context context = this.f39739a;
        if (releaseDate != null && releaseDate.after(time)) {
            return context.getResources().getString(R.string.upcoming_album);
        }
        if (str == null || C1708A.m2860Q(str)) {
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

    /* JADX INFO: renamed from: c */
    public final String m15419c(int i10, long j10) {
        if (j10 <= 0) {
            return "";
        }
        Resources resources = this.f39739a.getResources();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(j10);
        long minutes = timeUnit.toMinutes(j10) - TimeUnit.HOURS.toMinutes(hours);
        if (hours <= 0) {
            int i11 = (int) minutes;
            String string = resources.getString(R.string.collection_duration, resources.getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10)), resources.getQuantityString(R.plurals.duration_in_minutes, i11, Integer.valueOf(i11)));
            C19981l.m26522d(string);
            return string;
        }
        if (minutes <= 0) {
            int i12 = (int) hours;
            String string2 = resources.getString(R.string.collection_duration, resources.getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10)), resources.getQuantityString(R.plurals.duration_in_hours, i12, Integer.valueOf(i12)));
            C19981l.m26522d(string2);
            return string2;
        }
        int i13 = (int) hours;
        int i14 = (int) minutes;
        String string3 = resources.getString(R.string.collection_duration_with_hour, resources.getQuantityString(R.plurals.song_number, i10, Integer.valueOf(i10)), resources.getQuantityString(R.plurals.duration_in_hours, i13, Integer.valueOf(i13)), resources.getQuantityString(R.plurals.duration_in_minutes, i14, Integer.valueOf(i14)));
        C19981l.m26522d(string3);
        return string3;
    }

    /* JADX INFO: renamed from: d */
    public final ArtworkVariantType m15420d(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        Map<ArtworkVariantType, String> allArtworkTokens = libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null;
        if (allArtworkTokens == null || allArtworkTokens.isEmpty()) {
            return ArtworkVariantType.DEFAULT;
        }
        if (!m15428q()) {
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

    /* JADX INFO: renamed from: e */
    public final String m15421e(MediaEntity mediaEntity, ArtworkVariantType artworkTokenFlavor, EditorialVideo editorialVideo, boolean z10) {
        Map<ArtworkVariantType, String> allArtworkTokens;
        String str;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        C19981l.m26525g(artworkTokenFlavor, "artworkTokenFlavor");
        if ((mediaEntity instanceof LibraryAlbum) || (mediaEntity instanceof LibraryPlaylist)) {
            Long persistentId = mediaEntity.getPersistentId();
            long jLongValue = persistentId != null ? persistentId.longValue() : 0L;
            LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
            if (libraryAttributes != null && (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) != null) {
                String str2 = allArtworkTokens.get(artworkTokenFlavor);
                if (str2 != null && str2.length() != 0) {
                    String strM15823q = EnumC11551N.m15823q(jLongValue, str2, artworkTokenFlavor);
                    String strM25363q = strM15823q != null ? EnumC19125j.INSTANCE.m25363q(strM15823q) : null;
                    if (strM25363q != null) {
                        return strM25363q;
                    }
                }
                ArtworkVariantType artworkVariantType = ArtworkVariantType.DEFAULT;
                if (artworkTokenFlavor != artworkVariantType && (str = allArtworkTokens.get(artworkVariantType)) != null && str.length() != 0) {
                    String strM15823q2 = EnumC11551N.m15823q(jLongValue, str, artworkVariantType);
                    if (strM15823q2 != null) {
                        return EnumC19125j.INSTANCE.m25363q(strM15823q2);
                    }
                }
            }
            return null;
        }
        if (!m15428q()) {
            return m15413k(mediaEntity, z10);
        }
        String previewFrameImageUrl = editorialVideo != null ? editorialVideo.getPreviewFrameImageUrl() : null;
        return previewFrameImageUrl == null ? m15413k(mediaEntity, z10) : previewFrameImageUrl;
    }

    /* JADX INFO: renamed from: f */
    public final String m15422f(MediaEntity mediaEntity) {
        LibraryAttributes libraryAttributes;
        Map<ArtworkVariantType, String> allArtworkTokens;
        C19981l.m26525g(mediaEntity, "mediaEntity");
        if ((!(mediaEntity instanceof LibraryAlbum) && !(mediaEntity instanceof LibraryPlaylist)) || (libraryAttributes = mediaEntity.getLibraryAttributes()) == null || (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) == null) {
            return null;
        }
        boolean zM15427o = m15427o(mediaEntity);
        boolean zM15428q = m15428q();
        if (zM15427o && zM15428q) {
            String str = allArtworkTokens.get(ArtworkVariantType.PORTRAIT_MOTION);
            return str == null ? allArtworkTokens.get(ArtworkVariantType.PORTRAIT) : str;
        }
        if (zM15427o && !zM15428q) {
            return allArtworkTokens.get(ArtworkVariantType.PORTRAIT);
        }
        if (zM15427o || !zM15428q) {
            return allArtworkTokens.get(ArtworkVariantType.DEFAULT);
        }
        String str2 = allArtworkTokens.get(ArtworkVariantType.MOTION);
        return str2 == null ? allArtworkTokens.get(ArtworkVariantType.DEFAULT) : str2;
    }

    /* JADX INFO: renamed from: h */
    public final ArtworkVariantType m15423h(MediaEntity mediaEntity) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        LibraryAttributes libraryAttributes = mediaEntity.getLibraryAttributes();
        Map<ArtworkVariantType, String> allArtworkTokens = libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null;
        if (m15428q() && allArtworkTokens != null) {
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
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int m15424l(MediaEntity mediaEntity, EditorialVideo editorialVideo, Artwork artwork, String str, String str2, boolean z10) {
        C19981l.m26525g(mediaEntity, "mediaEntity");
        if (!C18089d.m24080a().mo27164g(this.f39739a)) {
            return 0;
        }
        if (editorialVideo == null) {
            if (artwork != null) {
                Attributes attributes = mediaEntity.getAttributes();
            }
            return new C22245W2().mo16509b(mediaEntity);
        }
        if (str != null && str.length() != 0) {
            return 0;
        }
        if (str2 != null && str2.length() != 0) {
            return 0;
        }
        new C22245W2();
        return C22245W2.m28824O(mediaEntity, z10);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0070  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    /* JADX INFO: renamed from: m */
    public final boolean m15425m(MediaEntity mediaEntity) {
        boolean z10;
        ArtworkVariantType artworkVariantType;
        String str;
        boolean z11;
        ArtworkVariantType artworkVariantType2;
        String str2;
        boolean z12;
        boolean zM15428q = m15428q();
        Context context = this.f39739a;
        if (zM15428q) {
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
                        String strM15823q = EnumC11551N.m15823q(jLongValue, str3, artworkVariantType2);
                        String strM25363q = strM15823q != null ? EnumC19125j.INSTANCE.m25363q(strM15823q) : null;
                        z12 = !(strM25363q == null || strM25363q.length() == 0);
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
                    String strM15823q2 = EnumC11551N.m15823q(jLongValue2, str4, artworkVariantType);
                    String strM25363q2 = strM15823q2 != null ? EnumC19125j.INSTANCE.m25363q(strM15823q2) : null;
                    z11 = !(strM25363q2 == null || strM25363q2.length() == 0);
                }
            }
        }
        return z10 || z11;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    /* JADX INFO: renamed from: n */
    public final boolean m15426n(MediaEntity mediaEntity) {
        boolean z10;
        boolean zM15428q = m15428q();
        Context context = this.f39739a;
        if (zM15428q) {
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

    /* JADX INFO: renamed from: o */
    public final boolean m15427o(MediaEntity item) {
        C19981l.m26525g(item, "item");
        LibraryAttributes libraryAttributes = item.getLibraryAttributes();
        Objects.toString(libraryAttributes != null ? libraryAttributes.getAllArtworkTokens() : null);
        if (this.f39740b || this.f39741c) {
            return false;
        }
        boolean z10 = item instanceof Playlist;
        if ((z10 && ((Playlist) item).isFavoritePlaylist()) || this.f39739a.getResources().getBoolean(R.bool.is_tablet)) {
            return false;
        }
        if (z10 && item.isUserCreatedPlaylist()) {
            return m15425m(item) || m15426n(item);
        }
        return ((item instanceof LibraryPlaylist) || (item instanceof LibraryAlbum)) ? m15425m(item) : m15426n(item);
    }

    /* JADX INFO: renamed from: q */
    public final boolean m15428q() {
        return C19465u0.m25821c() && C18089d.m24080a().mo27164g(this.f39739a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020  */
    /* JADX INFO: renamed from: s */
    public final a m15429s(MediaEntity item) {
        Artwork previewFrame;
        Artwork hero;
        C19981l.m26525g(item, "item");
        boolean zM15428q = m15428q();
        boolean z10 = this.f39744f;
        if (zM15428q) {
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
            if (C1732w.m2980y(recommendedCropCodes[i10], EnumC19326a.vc.m25649a(), true)) {
                break;
            }
            i10++;
        }
        return new a(hero, z11, z11 ? EnumC19326a.vc.m25649a() : null);
    }
}
