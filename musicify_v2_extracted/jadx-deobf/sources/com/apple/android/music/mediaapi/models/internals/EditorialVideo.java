package com.apple.android.music.mediaapi.models.internals;

import ai.C8537n;
import ai.InterfaceC8527d;
import android.os.Parcel;
import android.os.Parcelable;
import bi.C10083v;
import com.apple.android.music.model.EditorialImageType;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.gms.internal.measurement.C17167h0;
import dk.InterfaceC18177e;
import fk.C18545e;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u0000 72\u00020\u00012\u00020\u0002:\u0003879B-\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bB?\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010 ¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b#\u0010\u001bJ\u000f\u0010$\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b$\u0010\u001bJ\u001d\u0010(\u001a\u00020\u00162\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\f¢\u0006\u0004\b(\u0010)J\r\u0010*\u001a\u00020\f¢\u0006\u0004\b*\u0010+R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010,\u0012\u0004\b/\u00100\u001a\u0004\b-\u0010.R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b2\u0010\u001bR(\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\t\u00103\u0012\u0004\b6\u00100\u001a\u0004\b4\u00105¨\u0006:"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "Ljava/io/Serializable;", "Landroid/os/Parcelable;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "previewFrame", "", MimeTypes.BASE_TYPE_VIDEO, "", "Lcom/apple/android/music/mediaapi/models/internals/VideoFile;", "videoFile", "<init>", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/internals/Artwork;Ljava/lang/String;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;Lek/b;Ldk/e;)V", "write$Self", "getPreviewFrameImageUrl", "()Ljava/lang/String;", "getPreviewFrameArtworkBGColor", "Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "getPreviewFrameArtworkGradient", "()Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "", "getPreviewFrameTextGradient", "()[Ljava/lang/String;", "getVideoAssetUrl", "getHlsVideoUrl", "Landroid/os/Parcel;", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "getPreviewFrame", "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "getPreviewFrame$annotations", "()V", "Ljava/lang/String;", "getVideo", "Ljava/util/List;", "getVideoFile", "()Ljava/util/List;", "getVideoFile$annotations", "Companion", "Flavor", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class EditorialVideo implements Serializable, Parcelable {
    private static final long serialVersionUID = 1;
    private final Artwork previewFrame;
    private final String video;
    private final List<VideoFile> videoFile;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<EditorialVideo> CREATOR = new Creator();
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, new C18545e(VideoFile$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "serializer", "()Lbk/c;", "", "serialVersionUID", "J", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<EditorialVideo> serializer() {
            return EditorialVideo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Creator implements Parcelable.Creator<EditorialVideo> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorialVideo createFromParcel(Parcel parcel) {
            C19981l.m26525g(parcel, "parcel");
            ArrayList arrayList = null;
            Artwork artworkCreateFromParcel = parcel.readInt() == 0 ? null : Artwork.CREATOR.createFromParcel(parcel);
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                int i10 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i10);
                for (int i11 = 0; i11 != i10; i11++) {
                    arrayList2.add(VideoFile.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new EditorialVideo(artworkCreateFromParcel, string, arrayList);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final EditorialVideo[] newArray(int i10) {
            return new EditorialVideo[i10];
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u001a2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001aB\u0019\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0018\u001a\u00020\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u001b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;", "", "title", "", "aspectRatio", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;F)V", "getTitle", "()Ljava/lang/String;", "getAspectRatio", "()F", "SQUARE_1x1", "DETAIL_SQUARE", "MEDIUM_16x9", "WIDE_21x9", "TALL_3x4", "DETAIL_TALL", "MOTION_ARTIST_SQUARE_1X1", "MOTION_ARTIST_WIDE_16X9", "MOTION_ARTIST_SINGULAR_16X9", "MOTION_ARTIST_FULLSCREEN_16X9", "BACKGROUND_MOTION_1X1", "VIP_SQUARE", "getFallbackArt", "Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Flavor {
        SQUARE_1x1("motionSquareVideo1x1", 1.0f),
        DETAIL_SQUARE("motionDetailSquare", 1.0f),
        MEDIUM_16x9("motionMediumVideo16x9", 1.7777778f),
        WIDE_21x9("motionWideVideo21x9", 2.3333333f),
        TALL_3x4("motionTallVideo3x4", 0.75f),
        DETAIL_TALL("motionDetailTall", 0.75f),
        MOTION_ARTIST_SQUARE_1X1("motionArtistSquare1x1", 1.0f),
        MOTION_ARTIST_WIDE_16X9("motionArtistWide16x9", 1.7777778f),
        MOTION_ARTIST_SINGULAR_16X9("motionArtistSingular16x9", 1.7777778f),
        MOTION_ARTIST_FULLSCREEN_16X9("motionArtistFullscreen16x9", 1.7777778f),
        BACKGROUND_MOTION_1X1("backgroundMotion1x1", 1.0f),
        VIP_SQUARE(EditorialImageType.VIP_SQUARE, 1.0f);

        private final float aspectRatio;
        private final String title;
        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor$Companion;", "", "<init>", "()V", "fromTitle", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;", "title", "", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final Flavor fromTitle(String title) {
                Flavor next;
                C19981l.m26525g(title, "title");
                Iterator<Flavor> it = Flavor.getEntries().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!C19981l.m26521c(next.getTitle(), title));
                Flavor flavor = next;
                if (flavor != null) {
                    return flavor;
                }
                throw new IllegalArgumentException(title.concat(" not recognized!"));
            }

            private Companion() {
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26488k = 3, m26489mv = {2, 1, 0}, m26491xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Flavor.values().length];
                try {
                    iArr[Flavor.VIP_SQUARE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Flavor.SQUARE_1x1.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Flavor.DETAIL_SQUARE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Flavor.MEDIUM_16x9.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Flavor.WIDE_21x9.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Flavor.TALL_3x4.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Flavor.DETAIL_TALL.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Flavor.MOTION_ARTIST_SQUARE_1X1.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Flavor.MOTION_ARTIST_WIDE_16X9.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[Flavor.MOTION_ARTIST_SINGULAR_16X9.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[Flavor.MOTION_ARTIST_FULLSCREEN_16X9.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[Flavor.BACKGROUND_MOTION_1X1.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        Flavor(String str, float f10) {
            this.title = str;
            this.aspectRatio = f10;
        }

        public static InterfaceC18961a<Flavor> getEntries() {
            return $ENTRIES;
        }

        public final float getAspectRatio() {
            return this.aspectRatio;
        }

        public final Artwork.EditorialFlavor getFallbackArt() {
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return Artwork.EditorialFlavor.VIP_SQUARE;
                case 2:
                    return Artwork.EditorialFlavor.SUBSCRIPTION_COVER;
                case 3:
                    return Artwork.EditorialFlavor.STATIC_DETAIL_SQUARE;
                case 4:
                    return Artwork.EditorialFlavor.SUBSCRIPTION_HERO;
                case 5:
                    return Artwork.EditorialFlavor.SUPER_HERO_WIDE;
                case 6:
                    return Artwork.EditorialFlavor.SUPER_HERO_TALL;
                case 7:
                    return Artwork.EditorialFlavor.STATIC_DETAIL_TALL;
                case 8:
                    return Artwork.EditorialFlavor.VIP_SQUARE;
                case 9:
                    return Artwork.EditorialFlavor.CENTERED_FULLSCREEN;
                case 10:
                    return Artwork.EditorialFlavor.CENTERED_FULLSCREEN;
                case 11:
                    return Artwork.EditorialFlavor.CENTERED_FULLSCREEN;
                case 12:
                    return Artwork.EditorialFlavor.BACKGROUND_STATIC_1X1;
                default:
                    throw new C8537n();
            }
        }

        public final String getTitle() {
            return this.title;
        }
    }

    public /* synthetic */ EditorialVideo(int i10, Artwork artwork, String str, List list, C18558k0 c18558k0) {
        if (3 != (i10 & 3)) {
            C2933e.m4762h(i10, 3, EditorialVideo$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.previewFrame = artwork;
        this.video = str;
        if ((i10 & 4) == 0) {
            this.videoFile = null;
        } else {
            this.videoFile = list;
        }
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(EditorialVideo self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        output.mo3434Z(serialDesc, 0, ArtworkSerializer.INSTANCE, self.previewFrame);
        output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.video);
        if (!output.mo24452u0(serialDesc) && self.videoFile == null) {
            return;
        }
        output.mo3434Z(serialDesc, 2, interfaceC10091cArr[2], self.videoFile);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* JADX INFO: renamed from: getHlsVideoUrl, reason: from getter */
    public final String getVideo() {
        return this.video;
    }

    public final Artwork getPreviewFrame() {
        return this.previewFrame;
    }

    public final String getPreviewFrameArtworkBGColor() {
        Artwork artwork = this.previewFrame;
        if (artwork != null) {
            return artwork.getBgColor();
        }
        return null;
    }

    public final Gradient getPreviewFrameArtworkGradient() {
        Artwork artwork = this.previewFrame;
        if (artwork != null) {
            return artwork.getGradient();
        }
        return null;
    }

    public final String getPreviewFrameImageUrl() {
        Artwork artwork = this.previewFrame;
        if (artwork != null) {
            return artwork.getUrl();
        }
        return null;
    }

    public final String[] getPreviewFrameTextGradient() {
        Artwork artwork = this.previewFrame;
        if (artwork != null) {
            return artwork.getTextGradient();
        }
        return null;
    }

    public final String getVideo() {
        return this.video;
    }

    @InterfaceC8527d
    public final String getVideoAssetUrl() {
        VideoFile videoFile;
        List<VideoFile> list = this.videoFile;
        if (list == null || (videoFile = (VideoFile) C10083v.m14448d0(list)) == null) {
            return null;
        }
        return videoFile.getAssetUrl();
    }

    public final List<VideoFile> getVideoFile() {
        return this.videoFile;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        C19981l.m26525g(dest, "dest");
        Artwork artwork = this.previewFrame;
        if (artwork == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            artwork.writeToParcel(dest, flags);
        }
        dest.writeString(this.video);
        List<VideoFile> list = this.videoFile;
        if (list == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list.size());
        Iterator<VideoFile> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
    }

    public EditorialVideo(Artwork artwork, String str, List<VideoFile> list) {
        this.previewFrame = artwork;
        this.video = str;
        this.videoFile = list;
    }

    public /* synthetic */ EditorialVideo(Artwork artwork, String str, List list, int i10, C19976g c19976g) {
        this(artwork, str, (i10 & 4) != 0 ? null : list);
    }

    @InterfaceC10096h(with = ArtworkSerializer.class)
    public static /* synthetic */ void getPreviewFrame$annotations() {
    }

    @InterfaceC10096h
    public static /* synthetic */ void getVideoFile$annotations() {
    }
}
