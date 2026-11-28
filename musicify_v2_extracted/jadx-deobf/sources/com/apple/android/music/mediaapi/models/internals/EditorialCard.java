package com.apple.android.music.mediaapi.models.internals;

import bi.C10075n;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.firebase.messaging.Constants;
import dk.InterfaceC18177e;
import fk.C18523L;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0007\u0018\u0000 @2\u00020\u0001:\u0002@ABs\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\b¢\u0006\u0004\b\u000f\u0010\u0010By\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b!\u0010 J\u0017\u0010$\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u0004\u0018\u00010\u00022\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u0004\u0018\u00010*2\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b+\u0010,J\u001d\u0010.\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010-2\u0006\u0010#\u001a\u00020&¢\u0006\u0004\b.\u0010/J\r\u00101\u001a\u000200¢\u0006\u0004\b1\u00102R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00103\u001a\u0004\b4\u0010 R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00103\u001a\u0004\b5\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u00103\u001a\u0004\b6\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b8\u00109R%\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010?R%\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\r\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010:\u001a\u0004\b$\u0010<¨\u0006B"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;", "Ljava/io/Serializable;", "", "kind", "title", "subtitle", "Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "editorialNotes", "", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "editorialArtwork", "Lcom/apple/android/music/mediaapi/models/internals/Display;", Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION, "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "editorialVideo", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Display;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;Lek/b;Ldk/e;)V", "write$Self", "getExplanation", "()Ljava/lang/String;", "getCaption", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "getEditorialVideo", "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;", "getEditorialArtworkBGColor", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Ljava/lang/String;", "getEditorialArtworkImageUrl", "Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "getEditorialArtworkGradient", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "", "getEditorialArtworkTextGradient", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)[Ljava/lang/String;", "", "hasGradient", "()Z", "Ljava/lang/String;", "getKind", "getTitle", "getSubtitle", "Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "getEditorialNotes", "()Lcom/apple/android/music/mediaapi/models/internals/EditorialNotes;", "Ljava/util/Map;", "getEditorialArtwork", "()Ljava/util/Map;", "Lcom/apple/android/music/mediaapi/models/internals/Display;", "getDisplay", "()Lcom/apple/android/music/mediaapi/models/internals/Display;", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class EditorialCard implements Serializable {
    private static final InterfaceC10091c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final String KIND_MUSIC_SUPERHERO = "musicSuperHero";
    private final Display display;
    private final Map<String, Artwork> editorialArtwork;
    private final EditorialNotes editorialNotes;
    private final Map<String, EditorialVideo> editorialVideo;
    private final String kind;
    private final String subtitle;
    private final String title;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/internals/EditorialCard$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;", "serializer", "()Lbk/c;", "", "KIND_MUSIC_SUPERHERO", "Ljava/lang/String;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final InterfaceC10091c<EditorialCard> serializer() {
            return EditorialCard$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        C18566o0 c18566o0 = C18566o0.f59891a;
        $childSerializers = new InterfaceC10091c[]{null, null, null, null, new C18523L(c18566o0, Artwork$$serializer.INSTANCE), null, new C18523L(c18566o0, EditorialVideo$$serializer.INSTANCE)};
    }

    public EditorialCard() {
        this((String) null, (String) null, (String) null, (EditorialNotes) null, (Map) null, (Display) null, (Map) null, 127, (C19976g) null);
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(EditorialCard self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.kind != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.kind);
        }
        if (output.mo24452u0(serialDesc) || self.title != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.title);
        }
        if (output.mo24452u0(serialDesc) || self.subtitle != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.subtitle);
        }
        if (output.mo24452u0(serialDesc) || self.editorialNotes != null) {
            output.mo3434Z(serialDesc, 3, EditorialNotes$$serializer.INSTANCE, self.editorialNotes);
        }
        if (output.mo24452u0(serialDesc) || self.editorialArtwork != null) {
            output.mo3434Z(serialDesc, 4, interfaceC10091cArr[4], self.editorialArtwork);
        }
        if (output.mo24452u0(serialDesc) || self.display != null) {
            output.mo3434Z(serialDesc, 5, Display$$serializer.INSTANCE, self.display);
        }
        if (!output.mo24452u0(serialDesc) && self.editorialVideo == null) {
            return;
        }
        output.mo3434Z(serialDesc, 6, interfaceC10091cArr[6], self.editorialVideo);
    }

    public final String getCaption() {
        EditorialNotes editorialNotes = this.editorialNotes;
        if (editorialNotes != null) {
            return editorialNotes.getShort();
        }
        return null;
    }

    public final Display getDisplay() {
        return this.display;
    }

    public final Map<String, Artwork> getEditorialArtwork() {
        return this.editorialArtwork;
    }

    public final String getEditorialArtworkBGColor(Artwork.EditorialFlavor flavor) {
        Artwork artwork;
        C19981l.m26525g(flavor, "flavor");
        Map<String, Artwork> map = this.editorialArtwork;
        if (map == null || (artwork = map.get(flavor.getTitle())) == null) {
            return null;
        }
        return artwork.getBgColor();
    }

    public final Gradient getEditorialArtworkGradient(Artwork.EditorialFlavor flavor) {
        Artwork artwork;
        C19981l.m26525g(flavor, "flavor");
        Map<String, Artwork> map = this.editorialArtwork;
        if (map == null || (artwork = map.get(flavor.getTitle())) == null) {
            return null;
        }
        return artwork.getGradient();
    }

    public final String getEditorialArtworkImageUrl(Artwork.EditorialFlavor flavor) {
        Artwork artwork;
        C19981l.m26525g(flavor, "flavor");
        Map<String, Artwork> map = this.editorialArtwork;
        if (map == null || (artwork = map.get(flavor.getTitle())) == null) {
            return null;
        }
        return artwork.getUrl();
    }

    public final String[] getEditorialArtworkTextGradient(Artwork.EditorialFlavor flavor) {
        Artwork artwork;
        C19981l.m26525g(flavor, "flavor");
        Map<String, Artwork> map = this.editorialArtwork;
        if (map == null || (artwork = map.get(flavor.getTitle())) == null) {
            return null;
        }
        return artwork.getTextGradient();
    }

    public final EditorialNotes getEditorialNotes() {
        return this.editorialNotes;
    }

    public final Map<String, EditorialVideo> getEditorialVideo() {
        return this.editorialVideo;
    }

    public final String getExplanation() {
        EditorialNotes editorialNotes = this.editorialNotes;
        if (editorialNotes != null) {
            return editorialNotes.getTagline();
        }
        return null;
    }

    public final String getKind() {
        return this.kind;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean hasGradient() {
        String[] decorations;
        Display display = this.display;
        if (display == null || (decorations = display.getDecorations()) == null) {
            return false;
        }
        return C10075n.m14354N(decorations, Display.DECORATION_GRADIENT);
    }

    public /* synthetic */ EditorialCard(int i10, String str, String str2, String str3, EditorialNotes editorialNotes, Map map, Display display, Map map2, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.kind = null;
        } else {
            this.kind = str;
        }
        if ((i10 & 2) == 0) {
            this.title = null;
        } else {
            this.title = str2;
        }
        if ((i10 & 4) == 0) {
            this.subtitle = null;
        } else {
            this.subtitle = str3;
        }
        if ((i10 & 8) == 0) {
            this.editorialNotes = null;
        } else {
            this.editorialNotes = editorialNotes;
        }
        if ((i10 & 16) == 0) {
            this.editorialArtwork = null;
        } else {
            this.editorialArtwork = map;
        }
        if ((i10 & 32) == 0) {
            this.display = null;
        } else {
            this.display = display;
        }
        if ((i10 & 64) == 0) {
            this.editorialVideo = null;
        } else {
            this.editorialVideo = map2;
        }
    }

    public final EditorialVideo getEditorialVideo(EditorialVideo.Flavor flavor) {
        C19981l.m26525g(flavor, "flavor");
        Map<String, EditorialVideo> map = this.editorialVideo;
        if (map != null) {
            return map.get(flavor.getTitle());
        }
        return null;
    }

    public EditorialCard(String str, String str2, String str3, EditorialNotes editorialNotes, Map<String, Artwork> map, Display display, Map<String, EditorialVideo> map2) {
        this.kind = str;
        this.title = str2;
        this.subtitle = str3;
        this.editorialNotes = editorialNotes;
        this.editorialArtwork = map;
        this.display = display;
        this.editorialVideo = map2;
    }

    public /* synthetic */ EditorialCard(String str, String str2, String str3, EditorialNotes editorialNotes, Map map, Display display, Map map2, int i10, C19976g c19976g) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : editorialNotes, (i10 & 16) != 0 ? null : map, (i10 & 32) != 0 ? null : display, (i10 & 64) != 0 ? null : map2);
    }
}
