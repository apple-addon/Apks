package com.apple.android.music.mediaapi.models.mli;

import com.apple.android.music.mediaapi.models.Error;
import com.apple.android.music.mediaapi.models.Error$$serializer;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18554i0;
import fk.C18558k0;
import fk.C18566o0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000  2\u00020\u0001:\u0004!\"# B\u0007¢\u0006\u0004\b\u0002\u0010\u0003B5\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0002\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R0\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b\n\u0010\u001a\u0012\u0004\b\u001f\u0010\u0003\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006$"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "", "<init>", "()V", "", "seen0", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "results", "", "Lcom/apple/android/music/mediaapi/models/Error;", "errors", "Lfk/k0;", "serializationConstructorMarker", "(ILcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;[Lcom/apple/android/music/mediaapi/models/Error;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress;Lek/b;Ldk/e;)V", "write$Self", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "getResults", "()Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "[Lcom/apple/android/music/mediaapi/models/Error;", "getErrors", "()[Lcom/apple/android/music/mediaapi/models/Error;", "setErrors", "([Lcom/apple/android/music/mediaapi/models/Error;)V", "getErrors$annotations", "Companion", "MliProgressResult", "ReviewItems", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class MliProgress {
    private Error[] errors;
    private final MliProgressResult results;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC10091c<Object>[] $childSerializers = {null, new C18554i0(C19965G.f64588a.mo26494b(Error.class), Error$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<MliProgress> serializer() {
            return MliProgress$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u001b2\u00020\u0001:\u0002\u001c\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B3\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0002\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R \u0010\b\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0012\n\u0004\b\b\u0010\u0015\u0012\u0004\b\u001a\u0010\u0003\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001d"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "", "<init>", "()V", "", "seen0", Relationship.ALBUMS_RELATIONSHIP_KEY, "songs", "musicVideos", "Lfk/k0;", "serializationConstructorMarker", "(IIIILfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;Lek/b;Ldk/e;)V", "write$Self", "I", "getAlbums", "()I", "getSongs", "getMusicVideos", "getMusicVideos$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC10096h
    public static final class ReviewItems {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final int albums;
        private final int musicVideos;
        private final int songs;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final InterfaceC10091c<ReviewItems> serializer() {
                return MliProgress$ReviewItems$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }
        }

        public ReviewItems() {
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(ReviewItems self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
            if (output.mo24452u0(serialDesc) || self.albums != 0) {
                output.mo3433Y(0, self.albums, serialDesc);
            }
            if (output.mo24452u0(serialDesc) || self.songs != 0) {
                output.mo3433Y(1, self.songs, serialDesc);
            }
            if (!output.mo24452u0(serialDesc) && self.musicVideos == 0) {
                return;
            }
            output.mo3433Y(2, self.musicVideos, serialDesc);
        }

        public final int getAlbums() {
            return this.albums;
        }

        public final int getMusicVideos() {
            return this.musicVideos;
        }

        public final int getSongs() {
            return this.songs;
        }

        public /* synthetic */ ReviewItems(int i10, int i11, int i12, int i13, C18558k0 c18558k0) {
            if ((i10 & 1) == 0) {
                this.albums = 0;
            } else {
                this.albums = i11;
            }
            if ((i10 & 2) == 0) {
                this.songs = 0;
            } else {
                this.songs = i12;
            }
            if ((i10 & 4) == 0) {
                this.musicVideos = 0;
            } else {
                this.musicVideos = i13;
            }
        }

        public static /* synthetic */ void getMusicVideos$annotations() {
        }
    }

    public MliProgress() {
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(MliProgress self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.results != null) {
            output.mo3434Z(serialDesc, 0, MliProgress$MliProgressResult$$serializer.INSTANCE, self.results);
        }
        if (!output.mo24452u0(serialDesc) && self.errors == null) {
            return;
        }
        output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.errors);
    }

    public final Error[] getErrors() {
        return this.errors;
    }

    public final MliProgressResult getResults() {
        return this.results;
    }

    public final void setErrors(Error[] errorArr) {
        this.errors = errorArr;
    }

    public /* synthetic */ MliProgress(int i10, MliProgressResult mliProgressResult, Error[] errorArr, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.results = null;
        } else {
            this.results = mliProgressResult;
        }
        if ((i10 & 2) == 0) {
            this.errors = null;
        } else {
            this.errors = errorArr;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0019\b\u0007\u0018\u0000 22\u00020\u0001:\u000232B\u0007¢\u0006\u0004\b\u0002\u0010\u0003Bs\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0002\u0010\u0015J'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0086D¢\u0006\f\n\u0004\b\u0007\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\n\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\n\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\u000b\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b(\u0010'R\u001a\u0010\f\u001a\u00020\t8\u0006X\u0086D¢\u0006\f\n\u0004\b\f\u0010%\u001a\u0004\b)\u0010'R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0011\u0010%\u001a\u0004\b0\u0010'R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010%\u001a\u0004\b1\u0010'¨\u00064"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "", "<init>", "()V", "", "seen0", "", "progress", "nextRefreshInSeconds", "", "title", "subtitle", "actionString", "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;", "action", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "itemsToReview", "dismissTitle", "dismissSubtitle", "Lfk/k0;", "serializationConstructorMarker", "(IFLjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;Lek/b;Ldk/e;)V", "write$Self", "F", "getProgress", "()F", "Ljava/lang/Integer;", "getNextRefreshInSeconds", "()Ljava/lang/Integer;", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getActionString", "Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;", "getAction", "()Lcom/apple/android/music/mediaapi/models/mli/ProgressAction;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "getItemsToReview", "()Lcom/apple/android/music/mediaapi/models/mli/MliProgress$ReviewItems;", "getDismissTitle", "getDismissSubtitle", "Companion", "$serializer", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @InterfaceC10096h
    public static final class MliProgressResult {
        private final ProgressAction action;
        private final String actionString;
        private final String dismissSubtitle;
        private final String dismissTitle;
        private final ReviewItems itemsToReview;
        private final Integer nextRefreshInSeconds;
        private final float progress;
        private final String subtitle;
        private final String title;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final InterfaceC10091c<Object>[] $childSerializers = {null, null, null, null, null, ProgressAction.INSTANCE.serializer(), null, null, null};

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/mli/MliProgress$MliProgressResult;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            private Companion() {
            }

            public final InterfaceC10091c<MliProgressResult> serializer() {
                return MliProgress$MliProgressResult$$serializer.INSTANCE;
            }

            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }
        }

        public MliProgressResult() {
            this.progress = -1.0f;
            this.title = "";
            this.subtitle = "";
            this.actionString = "";
        }

        public static final /* synthetic */ void write$Self$SV_MediaApi_release(MliProgressResult self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
            InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
            if (output.mo24452u0(serialDesc) || Float.compare(self.progress, -1.0f) != 0) {
                output.mo3425D(serialDesc, 0, self.progress);
            }
            if (output.mo24452u0(serialDesc) || self.nextRefreshInSeconds != null) {
                output.mo3434Z(serialDesc, 1, C18521J.f59822a, self.nextRefreshInSeconds);
            }
            if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.title, "")) {
                output.mo3460w0(serialDesc, 2, self.title);
            }
            if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.subtitle, "")) {
                output.mo3460w0(serialDesc, 3, self.subtitle);
            }
            if (output.mo24452u0(serialDesc) || !C19981l.m26521c(self.actionString, "")) {
                output.mo3460w0(serialDesc, 4, self.actionString);
            }
            if (output.mo24452u0(serialDesc) || self.action != null) {
                output.mo3434Z(serialDesc, 5, interfaceC10091cArr[5], self.action);
            }
            if (output.mo24452u0(serialDesc) || self.itemsToReview != null) {
                output.mo3434Z(serialDesc, 6, MliProgress$ReviewItems$$serializer.INSTANCE, self.itemsToReview);
            }
            if (output.mo24452u0(serialDesc) || self.dismissTitle != null) {
                output.mo3434Z(serialDesc, 7, C18566o0.f59891a, self.dismissTitle);
            }
            if (!output.mo24452u0(serialDesc) && self.dismissSubtitle == null) {
                return;
            }
            output.mo3434Z(serialDesc, 8, C18566o0.f59891a, self.dismissSubtitle);
        }

        public final ProgressAction getAction() {
            return this.action;
        }

        public final String getActionString() {
            return this.actionString;
        }

        public final String getDismissSubtitle() {
            return this.dismissSubtitle;
        }

        public final String getDismissTitle() {
            return this.dismissTitle;
        }

        public final ReviewItems getItemsToReview() {
            return this.itemsToReview;
        }

        public final Integer getNextRefreshInSeconds() {
            return this.nextRefreshInSeconds;
        }

        public final float getProgress() {
            return this.progress;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public /* synthetic */ MliProgressResult(int i10, float f10, Integer num, String str, String str2, String str3, ProgressAction progressAction, ReviewItems reviewItems, String str4, String str5, C18558k0 c18558k0) {
            this.progress = (i10 & 1) == 0 ? -1.0f : f10;
            if ((i10 & 2) == 0) {
                this.nextRefreshInSeconds = null;
            } else {
                this.nextRefreshInSeconds = num;
            }
            if ((i10 & 4) == 0) {
                this.title = "";
            } else {
                this.title = str;
            }
            if ((i10 & 8) == 0) {
                this.subtitle = "";
            } else {
                this.subtitle = str2;
            }
            if ((i10 & 16) == 0) {
                this.actionString = "";
            } else {
                this.actionString = str3;
            }
            if ((i10 & 32) == 0) {
                this.action = null;
            } else {
                this.action = progressAction;
            }
            if ((i10 & 64) == 0) {
                this.itemsToReview = null;
            } else {
                this.itemsToReview = reviewItems;
            }
            if ((i10 & 128) == 0) {
                this.dismissTitle = null;
            } else {
                this.dismissTitle = str4;
            }
            if ((i10 & 256) == 0) {
                this.dismissSubtitle = null;
            } else {
                this.dismissSubtitle = str5;
            }
        }
    }

    public static /* synthetic */ void getErrors$annotations() {
    }
}
