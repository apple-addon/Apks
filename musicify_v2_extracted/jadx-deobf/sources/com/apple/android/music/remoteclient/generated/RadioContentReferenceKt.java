package com.apple.android.music.remoteclient.generated;

import com.apple.android.music.mediaapi.models.internals.Artwork;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bÆ\u0002\u0018\u00002\u00020\u0001:\u0005\u001b\u001c\u001d\u001e\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0010\u001a\u00020\r2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00122\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J'\u0010\u001a\u001a\u00020\u00172\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00060\u0004H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryAlbumContentReferenceKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;", "-initializelibraryAlbumContentReference", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;", "libraryAlbumContentReference", "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryArtistContentReferenceKt$Dsl;", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;", "-initializelibraryArtistContentReference", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;", "libraryArtistContentReference", "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryItemContentReferenceKt$Dsl;", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;", "-initializelibraryItemContentReference", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;", "libraryItemContentReference", "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$StoreContentReferenceKt$Dsl;", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;", "-initializestoreContentReference", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;", "storeContentReference", "Dsl", "LibraryAlbumContentReferenceKt", "LibraryArtistContentReferenceKt", "LibraryItemContentReferenceKt", "StoreContentReferenceKt", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RadioContentReferenceKt {
    public static final RadioContentReferenceKt INSTANCE = new RadioContentReferenceKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u0000 72\u00020\u0001:\u00017B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u001c\u001a\u00020\u0010J\u0006\u0010\u001d\u001a\u00020\u0012J\u0006\u0010'\u001a\u00020\u0010J\u0006\u0010(\u001a\u00020\u0012J\u0006\u00102\u001a\u00020\u0010J\u0006\u00103\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0017\u0010\u0013\u001a\u0004\u0018\u00010\t*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R$\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00168G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001e\u001a\u0004\u0018\u00010\u0016*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R$\u0010\"\u001a\u00020!2\u0006\u0010\b\u001a\u00020!8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0017\u0010)\u001a\u0004\u0018\u00010!*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b*\u0010+R$\u0010-\u001a\u00020,2\u0006\u0010\b\u001a\u00020,8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0017\u00104\u001a\u0004\u0018\u00010,*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b5\u00106¨\u00068"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference;", "value", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;", "libraryAlbumContentReference", "getLibraryAlbumContentReference", "()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;", "setLibraryAlbumContentReference", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;)V", "clearLibraryAlbumContentReference", "", "hasLibraryAlbumContentReference", "", "libraryAlbumContentReferenceOrNull", "getLibraryAlbumContentReferenceOrNull", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;", "libraryArtistContentReference", "getLibraryArtistContentReference", "()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;", "setLibraryArtistContentReference", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;)V", "clearLibraryArtistContentReference", "hasLibraryArtistContentReference", "libraryArtistContentReferenceOrNull", "getLibraryArtistContentReferenceOrNull", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;", "libraryItemContentReference", "getLibraryItemContentReference", "()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;", "setLibraryItemContentReference", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;)V", "clearLibraryItemContentReference", "hasLibraryItemContentReference", "libraryItemContentReferenceOrNull", "getLibraryItemContentReferenceOrNull", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;", "storeContentReference", "getStoreContentReference", "()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;", "setStoreContentReference", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;)V", "clearStoreContentReference", "hasStoreContentReference", "storeContentReferenceOrNull", "getStoreContentReferenceOrNull", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final RadioContentReference.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C19976g c19976g) {
                this();
            }

            public final /* synthetic */ Dsl _create(RadioContentReference.Builder builder) {
                C19981l.m26525g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(RadioContentReference.Builder builder, C19976g c19976g) {
            this(builder);
        }

        public final /* synthetic */ RadioContentReference _build() {
            RadioContentReference radioContentReferenceBuild = this._builder.build();
            C19981l.m26524f(radioContentReferenceBuild, "build(...)");
            return radioContentReferenceBuild;
        }

        public final void clearLibraryAlbumContentReference() {
            this._builder.clearLibraryAlbumContentReference();
        }

        public final void clearLibraryArtistContentReference() {
            this._builder.clearLibraryArtistContentReference();
        }

        public final void clearLibraryItemContentReference() {
            this._builder.clearLibraryItemContentReference();
        }

        public final void clearStoreContentReference() {
            this._builder.clearStoreContentReference();
        }

        public final RadioContentReference.LibraryAlbumContentReference getLibraryAlbumContentReference() {
            RadioContentReference.LibraryAlbumContentReference libraryAlbumContentReference = this._builder.getLibraryAlbumContentReference();
            C19981l.m26524f(libraryAlbumContentReference, "getLibraryAlbumContentReference(...)");
            return libraryAlbumContentReference;
        }

        public final RadioContentReference.LibraryAlbumContentReference getLibraryAlbumContentReferenceOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return RadioContentReferenceKtKt.getLibraryAlbumContentReferenceOrNull(dsl._builder);
        }

        public final RadioContentReference.LibraryArtistContentReference getLibraryArtistContentReference() {
            RadioContentReference.LibraryArtistContentReference libraryArtistContentReference = this._builder.getLibraryArtistContentReference();
            C19981l.m26524f(libraryArtistContentReference, "getLibraryArtistContentReference(...)");
            return libraryArtistContentReference;
        }

        public final RadioContentReference.LibraryArtistContentReference getLibraryArtistContentReferenceOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return RadioContentReferenceKtKt.getLibraryArtistContentReferenceOrNull(dsl._builder);
        }

        public final RadioContentReference.LibraryItemContentReference getLibraryItemContentReference() {
            RadioContentReference.LibraryItemContentReference libraryItemContentReference = this._builder.getLibraryItemContentReference();
            C19981l.m26524f(libraryItemContentReference, "getLibraryItemContentReference(...)");
            return libraryItemContentReference;
        }

        public final RadioContentReference.LibraryItemContentReference getLibraryItemContentReferenceOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return RadioContentReferenceKtKt.getLibraryItemContentReferenceOrNull(dsl._builder);
        }

        public final RadioContentReference.StoreContentReference getStoreContentReference() {
            RadioContentReference.StoreContentReference storeContentReference = this._builder.getStoreContentReference();
            C19981l.m26524f(storeContentReference, "getStoreContentReference(...)");
            return storeContentReference;
        }

        public final RadioContentReference.StoreContentReference getStoreContentReferenceOrNull(Dsl dsl) {
            C19981l.m26525g(dsl, "<this>");
            return RadioContentReferenceKtKt.getStoreContentReferenceOrNull(dsl._builder);
        }

        public final boolean hasLibraryAlbumContentReference() {
            return this._builder.hasLibraryAlbumContentReference();
        }

        public final boolean hasLibraryArtistContentReference() {
            return this._builder.hasLibraryArtistContentReference();
        }

        public final boolean hasLibraryItemContentReference() {
            return this._builder.hasLibraryItemContentReference();
        }

        public final boolean hasStoreContentReference() {
            return this._builder.hasStoreContentReference();
        }

        public final void setLibraryAlbumContentReference(RadioContentReference.LibraryAlbumContentReference value) {
            C19981l.m26525g(value, "value");
            this._builder.setLibraryAlbumContentReference(value);
        }

        public final void setLibraryArtistContentReference(RadioContentReference.LibraryArtistContentReference value) {
            C19981l.m26525g(value, "value");
            this._builder.setLibraryArtistContentReference(value);
        }

        public final void setLibraryItemContentReference(RadioContentReference.LibraryItemContentReference value) {
            C19981l.m26525g(value, "value");
            this._builder.setLibraryItemContentReference(value);
        }

        public final void setStoreContentReference(RadioContentReference.StoreContentReference value) {
            C19981l.m26525g(value, "value");
            this._builder.setStoreContentReference(value);
        }

        private Dsl(RadioContentReference.Builder builder) {
            this._builder = builder;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryAlbumContentReferenceKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class LibraryAlbumContentReferenceKt {
        public static final LibraryAlbumContentReferenceKt INSTANCE = new LibraryAlbumContentReferenceKt();

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0002\b\u0013\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0012J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001b\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R$\u0010 \u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000e¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryAlbumContentReferenceKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference;", "value", "", "albumName", "getAlbumName", "()Ljava/lang/String;", "setAlbumName", "(Ljava/lang/String;)V", "clearAlbumName", "", "hasAlbumName", "", "", "representativeItemCloudID", "getRepresentativeItemCloudID", "()J", "setRepresentativeItemCloudID", "(J)V", "clearRepresentativeItemCloudID", "hasRepresentativeItemCloudID", "storeAdamID", "getStoreAdamID", "setStoreAdamID", "clearStoreAdamID", "hasStoreAdamID", "playbackAuthorizationToken", "getPlaybackAuthorizationToken", "setPlaybackAuthorizationToken", "clearPlaybackAuthorizationToken", "hasPlaybackAuthorizationToken", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final RadioContentReference.LibraryAlbumContentReference.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryAlbumContentReferenceKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryAlbumContentReferenceKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryAlbumContentReference$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(C19976g c19976g) {
                    this();
                }

                public final /* synthetic */ Dsl _create(RadioContentReference.LibraryAlbumContentReference.Builder builder) {
                    C19981l.m26525g(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(RadioContentReference.LibraryAlbumContentReference.Builder builder, C19976g c19976g) {
                this(builder);
            }

            public final /* synthetic */ RadioContentReference.LibraryAlbumContentReference _build() {
                RadioContentReference.LibraryAlbumContentReference libraryAlbumContentReferenceBuild = this._builder.build();
                C19981l.m26524f(libraryAlbumContentReferenceBuild, "build(...)");
                return libraryAlbumContentReferenceBuild;
            }

            public final void clearAlbumName() {
                this._builder.clearAlbumName();
            }

            public final void clearPlaybackAuthorizationToken() {
                this._builder.clearPlaybackAuthorizationToken();
            }

            public final void clearRepresentativeItemCloudID() {
                this._builder.clearRepresentativeItemCloudID();
            }

            public final void clearStoreAdamID() {
                this._builder.clearStoreAdamID();
            }

            public final String getAlbumName() {
                String albumName = this._builder.getAlbumName();
                C19981l.m26524f(albumName, "getAlbumName(...)");
                return albumName;
            }

            public final String getPlaybackAuthorizationToken() {
                String playbackAuthorizationToken = this._builder.getPlaybackAuthorizationToken();
                C19981l.m26524f(playbackAuthorizationToken, "getPlaybackAuthorizationToken(...)");
                return playbackAuthorizationToken;
            }

            public final long getRepresentativeItemCloudID() {
                return this._builder.getRepresentativeItemCloudID();
            }

            public final long getStoreAdamID() {
                return this._builder.getStoreAdamID();
            }

            public final boolean hasAlbumName() {
                return this._builder.hasAlbumName();
            }

            public final boolean hasPlaybackAuthorizationToken() {
                return this._builder.hasPlaybackAuthorizationToken();
            }

            public final boolean hasRepresentativeItemCloudID() {
                return this._builder.hasRepresentativeItemCloudID();
            }

            public final boolean hasStoreAdamID() {
                return this._builder.hasStoreAdamID();
            }

            public final void setAlbumName(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setAlbumName(value);
            }

            public final void setPlaybackAuthorizationToken(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setPlaybackAuthorizationToken(value);
            }

            public final void setRepresentativeItemCloudID(long j10) {
                this._builder.setRepresentativeItemCloudID(j10);
            }

            public final void setStoreAdamID(long j10) {
                this._builder.setStoreAdamID(j10);
            }

            private Dsl(RadioContentReference.LibraryAlbumContentReference.Builder builder) {
                this._builder = builder;
            }
        }

        private LibraryAlbumContentReferenceKt() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryArtistContentReferenceKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class LibraryArtistContentReferenceKt {
        public static final LibraryArtistContentReferenceKt INSTANCE = new LibraryArtistContentReferenceKt();

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\t\n\u0002\b\u0013\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010\u001e\u001a\u00020\u0010J\u0006\u0010\u001f\u001a\u00020\u0012J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001b\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0016\"\u0004\b\u001d\u0010\u0018R$\u0010 \u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b!\u0010\f\"\u0004\b\"\u0010\u000e¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryArtistContentReferenceKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference;", "value", "", "artistName", "getArtistName", "()Ljava/lang/String;", "setArtistName", "(Ljava/lang/String;)V", "clearArtistName", "", "hasArtistName", "", "", "representativeItemCloudID", "getRepresentativeItemCloudID", "()J", "setRepresentativeItemCloudID", "(J)V", "clearRepresentativeItemCloudID", "hasRepresentativeItemCloudID", "storeAdamID", "getStoreAdamID", "setStoreAdamID", "clearStoreAdamID", "hasStoreAdamID", "playbackAuthorizationToken", "getPlaybackAuthorizationToken", "setPlaybackAuthorizationToken", "clearPlaybackAuthorizationToken", "hasPlaybackAuthorizationToken", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final RadioContentReference.LibraryArtistContentReference.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryArtistContentReferenceKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryArtistContentReferenceKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryArtistContentReference$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(C19976g c19976g) {
                    this();
                }

                public final /* synthetic */ Dsl _create(RadioContentReference.LibraryArtistContentReference.Builder builder) {
                    C19981l.m26525g(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(RadioContentReference.LibraryArtistContentReference.Builder builder, C19976g c19976g) {
                this(builder);
            }

            public final /* synthetic */ RadioContentReference.LibraryArtistContentReference _build() {
                RadioContentReference.LibraryArtistContentReference libraryArtistContentReferenceBuild = this._builder.build();
                C19981l.m26524f(libraryArtistContentReferenceBuild, "build(...)");
                return libraryArtistContentReferenceBuild;
            }

            public final void clearArtistName() {
                this._builder.clearArtistName();
            }

            public final void clearPlaybackAuthorizationToken() {
                this._builder.clearPlaybackAuthorizationToken();
            }

            public final void clearRepresentativeItemCloudID() {
                this._builder.clearRepresentativeItemCloudID();
            }

            public final void clearStoreAdamID() {
                this._builder.clearStoreAdamID();
            }

            public final String getArtistName() {
                String artistName = this._builder.getArtistName();
                C19981l.m26524f(artistName, "getArtistName(...)");
                return artistName;
            }

            public final String getPlaybackAuthorizationToken() {
                String playbackAuthorizationToken = this._builder.getPlaybackAuthorizationToken();
                C19981l.m26524f(playbackAuthorizationToken, "getPlaybackAuthorizationToken(...)");
                return playbackAuthorizationToken;
            }

            public final long getRepresentativeItemCloudID() {
                return this._builder.getRepresentativeItemCloudID();
            }

            public final long getStoreAdamID() {
                return this._builder.getStoreAdamID();
            }

            public final boolean hasArtistName() {
                return this._builder.hasArtistName();
            }

            public final boolean hasPlaybackAuthorizationToken() {
                return this._builder.hasPlaybackAuthorizationToken();
            }

            public final boolean hasRepresentativeItemCloudID() {
                return this._builder.hasRepresentativeItemCloudID();
            }

            public final boolean hasStoreAdamID() {
                return this._builder.hasStoreAdamID();
            }

            public final void setArtistName(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setArtistName(value);
            }

            public final void setPlaybackAuthorizationToken(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setPlaybackAuthorizationToken(value);
            }

            public final void setRepresentativeItemCloudID(long j10) {
                this._builder.setRepresentativeItemCloudID(j10);
            }

            public final void setStoreAdamID(long j10) {
                this._builder.setStoreAdamID(j10);
            }

            private Dsl(RadioContentReference.LibraryArtistContentReference.Builder builder) {
                this._builder = builder;
            }
        }

        private LibraryArtistContentReferenceKt() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryItemContentReferenceKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class LibraryItemContentReferenceKt {
        public static final LibraryItemContentReferenceKt INSTANCE = new LibraryItemContentReferenceKt();

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0006\n\u0002\b\u001d\n\u0002\u0010\t\n\u0002\b\"\b\u0007\u0018\u0000 {2\u00020\u0001:\u0001{B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0016\u001a\u00020\u0010J\u0006\u0010\u0017\u001a\u00020\u0012J\u0006\u0010\u001b\u001a\u00020\u0010J\u0006\u0010\u001c\u001a\u00020\u0012J\u0006\u0010 \u001a\u00020\u0010J\u0006\u0010!\u001a\u00020\u0012J\u0006\u0010(\u001a\u00020\u0010J\u0006\u0010)\u001a\u00020\u0012J\u0006\u0010-\u001a\u00020\u0010J\u0006\u0010.\u001a\u00020\u0012J\u0006\u00105\u001a\u00020\u0010J\u0006\u00106\u001a\u00020\u0012J\u0006\u0010:\u001a\u00020\u0010J\u0006\u0010;\u001a\u00020\u0012J\u0006\u0010B\u001a\u00020\u0010J\u0006\u0010C\u001a\u00020\u0012J\u0006\u0010G\u001a\u00020\u0010J\u0006\u0010H\u001a\u00020\u0012J\u0006\u0010N\u001a\u00020\u0010J\u0006\u0010O\u001a\u00020\u0012J\u0006\u0010S\u001a\u00020\u0010J\u0006\u0010T\u001a\u00020\u0012J\u0006\u0010X\u001a\u00020\u0010J\u0006\u0010Y\u001a\u00020\u0012J\u0006\u0010`\u001a\u00020\u0010J\u0006\u0010a\u001a\u00020\u0012J\u0006\u0010e\u001a\u00020\u0010J\u0006\u0010f\u001a\u00020\u0012J\u0006\u0010j\u001a\u00020\u0010J\u0006\u0010k\u001a\u00020\u0012J\u0006\u0010o\u001a\u00020\u0010J\u0006\u0010p\u001a\u00020\u0012J\u0006\u0010t\u001a\u00020\u0010J\u0006\u0010u\u001a\u00020\u0012J\u0006\u0010y\u001a\u00020\u0010J\u0006\u0010z\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0013\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR$\u0010\u0018\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001a\u0010\u000eR$\u0010\u001d\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001e\u0010\f\"\u0004\b\u001f\u0010\u000eR$\u0010#\u001a\u00020\"2\u0006\u0010\b\u001a\u00020\"8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010*\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b+\u0010\f\"\u0004\b,\u0010\u000eR$\u00100\u001a\u00020/2\u0006\u0010\b\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u00107\u001a\u00020/2\u0006\u0010\b\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b8\u00102\"\u0004\b9\u00104R$\u0010=\u001a\u00020<2\u0006\u0010\b\u001a\u00020<8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR$\u0010D\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bE\u0010\f\"\u0004\bF\u0010\u000eR$\u0010I\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR$\u0010P\u001a\u00020<2\u0006\u0010\b\u001a\u00020<8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bQ\u0010?\"\u0004\bR\u0010AR$\u0010U\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bV\u0010\f\"\u0004\bW\u0010\u000eR$\u0010[\u001a\u00020Z2\u0006\u0010\b\u001a\u00020Z8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010b\u001a\u00020Z2\u0006\u0010\b\u001a\u00020Z8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bc\u0010]\"\u0004\bd\u0010_R$\u0010g\u001a\u00020/2\u0006\u0010\b\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bh\u00102\"\u0004\bi\u00104R$\u0010l\u001a\u00020/2\u0006\u0010\b\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bm\u00102\"\u0004\bn\u00104R$\u0010q\u001a\u00020/2\u0006\u0010\b\u001a\u00020/8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\br\u00102\"\u0004\bs\u00104R$\u0010v\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\bw\u0010\f\"\u0004\bx\u0010\u000e¨\u0006|"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryItemContentReferenceKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference;", "value", "", "albumArtistName", "getAlbumArtistName", "()Ljava/lang/String;", "setAlbumArtistName", "(Ljava/lang/String;)V", "clearAlbumArtistName", "", "hasAlbumArtistName", "", "albumName", "getAlbumName", "setAlbumName", "clearAlbumName", "hasAlbumName", "artistName", "getArtistName", "setArtistName", "clearArtistName", "hasArtistName", "composerName", "getComposerName", "setComposerName", "clearComposerName", "hasComposerName", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;", "contentType", "getContentType", "()Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;", "setContentType", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$ContentType;)V", "clearContentType", "hasContentType", "copyrightText", "getCopyrightText", "setCopyrightText", "clearCopyrightText", "hasCopyrightText", "", "albumDiscCount", "getAlbumDiscCount", "()I", "setAlbumDiscCount", "(I)V", "clearAlbumDiscCount", "hasAlbumDiscCount", "discNumber", "getDiscNumber", "setDiscNumber", "clearDiscNumber", "hasDiscNumber", "", "fileSize", "getFileSize", "()D", "setFileSize", "(D)V", "clearFileSize", "hasFileSize", "genreName", "getGenreName", "setGenreName", "clearGenreName", "hasGenreName", "isCompilation", "getIsCompilation", "()Z", "setIsCompilation", "(Z)V", "clearIsCompilation", "hasIsCompilation", "duration", "getDuration", "setDuration", "clearDuration", "hasDuration", "title", "getTitle", "setTitle", "clearTitle", Artwork.ImageTrait.HAS_TITLE, "", "storeAdamID", "getStoreAdamID", "()J", "setStoreAdamID", "(J)V", "clearStoreAdamID", "hasStoreAdamID", "cloudID", "getCloudID", "setCloudID", "clearCloudID", "hasCloudID", "albumTrackCount", "getAlbumTrackCount", "setAlbumTrackCount", "clearAlbumTrackCount", "hasAlbumTrackCount", "trackNumber", "getTrackNumber", "setTrackNumber", "clearTrackNumber", "hasTrackNumber", "year", "getYear", "setYear", "clearYear", "hasYear", "playbackAuthorizationToken", "getPlaybackAuthorizationToken", "setPlaybackAuthorizationToken", "clearPlaybackAuthorizationToken", "hasPlaybackAuthorizationToken", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final RadioContentReference.LibraryItemContentReference.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryItemContentReferenceKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$LibraryItemContentReferenceKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$LibraryItemContentReference$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(C19976g c19976g) {
                    this();
                }

                public final /* synthetic */ Dsl _create(RadioContentReference.LibraryItemContentReference.Builder builder) {
                    C19981l.m26525g(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(RadioContentReference.LibraryItemContentReference.Builder builder, C19976g c19976g) {
                this(builder);
            }

            public final /* synthetic */ RadioContentReference.LibraryItemContentReference _build() {
                RadioContentReference.LibraryItemContentReference libraryItemContentReferenceBuild = this._builder.build();
                C19981l.m26524f(libraryItemContentReferenceBuild, "build(...)");
                return libraryItemContentReferenceBuild;
            }

            public final void clearAlbumArtistName() {
                this._builder.clearAlbumArtistName();
            }

            public final void clearAlbumDiscCount() {
                this._builder.clearAlbumDiscCount();
            }

            public final void clearAlbumName() {
                this._builder.clearAlbumName();
            }

            public final void clearAlbumTrackCount() {
                this._builder.clearAlbumTrackCount();
            }

            public final void clearArtistName() {
                this._builder.clearArtistName();
            }

            public final void clearCloudID() {
                this._builder.clearCloudID();
            }

            public final void clearComposerName() {
                this._builder.clearComposerName();
            }

            public final void clearContentType() {
                this._builder.clearContentType();
            }

            public final void clearCopyrightText() {
                this._builder.clearCopyrightText();
            }

            public final void clearDiscNumber() {
                this._builder.clearDiscNumber();
            }

            public final void clearDuration() {
                this._builder.clearDuration();
            }

            public final void clearFileSize() {
                this._builder.clearFileSize();
            }

            public final void clearGenreName() {
                this._builder.clearGenreName();
            }

            public final void clearIsCompilation() {
                this._builder.clearIsCompilation();
            }

            public final void clearPlaybackAuthorizationToken() {
                this._builder.clearPlaybackAuthorizationToken();
            }

            public final void clearStoreAdamID() {
                this._builder.clearStoreAdamID();
            }

            public final void clearTitle() {
                this._builder.clearTitle();
            }

            public final void clearTrackNumber() {
                this._builder.clearTrackNumber();
            }

            public final void clearYear() {
                this._builder.clearYear();
            }

            public final String getAlbumArtistName() {
                String albumArtistName = this._builder.getAlbumArtistName();
                C19981l.m26524f(albumArtistName, "getAlbumArtistName(...)");
                return albumArtistName;
            }

            public final int getAlbumDiscCount() {
                return this._builder.getAlbumDiscCount();
            }

            public final String getAlbumName() {
                String albumName = this._builder.getAlbumName();
                C19981l.m26524f(albumName, "getAlbumName(...)");
                return albumName;
            }

            public final int getAlbumTrackCount() {
                return this._builder.getAlbumTrackCount();
            }

            public final String getArtistName() {
                String artistName = this._builder.getArtistName();
                C19981l.m26524f(artistName, "getArtistName(...)");
                return artistName;
            }

            public final long getCloudID() {
                return this._builder.getCloudID();
            }

            public final String getComposerName() {
                String composerName = this._builder.getComposerName();
                C19981l.m26524f(composerName, "getComposerName(...)");
                return composerName;
            }

            public final RadioContentReference.LibraryItemContentReference.ContentType getContentType() {
                RadioContentReference.LibraryItemContentReference.ContentType contentType = this._builder.getContentType();
                C19981l.m26524f(contentType, "getContentType(...)");
                return contentType;
            }

            public final String getCopyrightText() {
                String copyrightText = this._builder.getCopyrightText();
                C19981l.m26524f(copyrightText, "getCopyrightText(...)");
                return copyrightText;
            }

            public final int getDiscNumber() {
                return this._builder.getDiscNumber();
            }

            public final double getDuration() {
                return this._builder.getDuration();
            }

            public final double getFileSize() {
                return this._builder.getFileSize();
            }

            public final String getGenreName() {
                String genreName = this._builder.getGenreName();
                C19981l.m26524f(genreName, "getGenreName(...)");
                return genreName;
            }

            public final boolean getIsCompilation() {
                return this._builder.getIsCompilation();
            }

            public final String getPlaybackAuthorizationToken() {
                String playbackAuthorizationToken = this._builder.getPlaybackAuthorizationToken();
                C19981l.m26524f(playbackAuthorizationToken, "getPlaybackAuthorizationToken(...)");
                return playbackAuthorizationToken;
            }

            public final long getStoreAdamID() {
                return this._builder.getStoreAdamID();
            }

            public final String getTitle() {
                String title = this._builder.getTitle();
                C19981l.m26524f(title, "getTitle(...)");
                return title;
            }

            public final int getTrackNumber() {
                return this._builder.getTrackNumber();
            }

            public final int getYear() {
                return this._builder.getYear();
            }

            public final boolean hasAlbumArtistName() {
                return this._builder.hasAlbumArtistName();
            }

            public final boolean hasAlbumDiscCount() {
                return this._builder.hasAlbumDiscCount();
            }

            public final boolean hasAlbumName() {
                return this._builder.hasAlbumName();
            }

            public final boolean hasAlbumTrackCount() {
                return this._builder.hasAlbumTrackCount();
            }

            public final boolean hasArtistName() {
                return this._builder.hasArtistName();
            }

            public final boolean hasCloudID() {
                return this._builder.hasCloudID();
            }

            public final boolean hasComposerName() {
                return this._builder.hasComposerName();
            }

            public final boolean hasContentType() {
                return this._builder.hasContentType();
            }

            public final boolean hasCopyrightText() {
                return this._builder.hasCopyrightText();
            }

            public final boolean hasDiscNumber() {
                return this._builder.hasDiscNumber();
            }

            public final boolean hasDuration() {
                return this._builder.hasDuration();
            }

            public final boolean hasFileSize() {
                return this._builder.hasFileSize();
            }

            public final boolean hasGenreName() {
                return this._builder.hasGenreName();
            }

            public final boolean hasIsCompilation() {
                return this._builder.hasIsCompilation();
            }

            public final boolean hasPlaybackAuthorizationToken() {
                return this._builder.hasPlaybackAuthorizationToken();
            }

            public final boolean hasStoreAdamID() {
                return this._builder.hasStoreAdamID();
            }

            public final boolean hasTitle() {
                return this._builder.hasTitle();
            }

            public final boolean hasTrackNumber() {
                return this._builder.hasTrackNumber();
            }

            public final boolean hasYear() {
                return this._builder.hasYear();
            }

            public final void setAlbumArtistName(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setAlbumArtistName(value);
            }

            public final void setAlbumDiscCount(int i10) {
                this._builder.setAlbumDiscCount(i10);
            }

            public final void setAlbumName(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setAlbumName(value);
            }

            public final void setAlbumTrackCount(int i10) {
                this._builder.setAlbumTrackCount(i10);
            }

            public final void setArtistName(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setArtistName(value);
            }

            public final void setCloudID(long j10) {
                this._builder.setCloudID(j10);
            }

            public final void setComposerName(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setComposerName(value);
            }

            public final void setContentType(RadioContentReference.LibraryItemContentReference.ContentType value) {
                C19981l.m26525g(value, "value");
                this._builder.setContentType(value);
            }

            public final void setCopyrightText(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setCopyrightText(value);
            }

            public final void setDiscNumber(int i10) {
                this._builder.setDiscNumber(i10);
            }

            public final void setDuration(double d10) {
                this._builder.setDuration(d10);
            }

            public final void setFileSize(double d10) {
                this._builder.setFileSize(d10);
            }

            public final void setGenreName(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setGenreName(value);
            }

            public final void setIsCompilation(boolean z10) {
                this._builder.setIsCompilation(z10);
            }

            public final void setPlaybackAuthorizationToken(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setPlaybackAuthorizationToken(value);
            }

            public final void setStoreAdamID(long j10) {
                this._builder.setStoreAdamID(j10);
            }

            public final void setTitle(String value) {
                C19981l.m26525g(value, "value");
                this._builder.setTitle(value);
            }

            public final void setTrackNumber(int i10) {
                this._builder.setTrackNumber(i10);
            }

            public final void setYear(int i10) {
                this._builder.setYear(i10);
            }

            private Dsl(RadioContentReference.LibraryItemContentReference.Builder builder) {
                this._builder = builder;
            }
        }

        private LibraryItemContentReferenceKt() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$StoreContentReferenceKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class StoreContentReferenceKt {
        public static final StoreContentReferenceKt INSTANCE = new StoreContentReferenceKt();

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$StoreContentReferenceKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference;", "value", "", "storeAdamID", "getStoreAdamID", "()J", "setStoreAdamID", "(J)V", "clearStoreAdamID", "", "hasStoreAdamID", "", "Companion", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Dsl {

            /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
            public static final Companion INSTANCE = new Companion(null);
            private final RadioContentReference.StoreContentReference.Builder _builder;

            /* JADX INFO: compiled from: MusicApp */
            @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$StoreContentReferenceKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/RadioContentReferenceKt$StoreContentReferenceKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference$StoreContentReference$Builder;", "SV_RemoteClient_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
            public static final class Companion {
                public /* synthetic */ Companion(C19976g c19976g) {
                    this();
                }

                public final /* synthetic */ Dsl _create(RadioContentReference.StoreContentReference.Builder builder) {
                    C19981l.m26525g(builder, "builder");
                    return new Dsl(builder, null);
                }

                private Companion() {
                }
            }

            public /* synthetic */ Dsl(RadioContentReference.StoreContentReference.Builder builder, C19976g c19976g) {
                this(builder);
            }

            public final /* synthetic */ RadioContentReference.StoreContentReference _build() {
                RadioContentReference.StoreContentReference storeContentReferenceBuild = this._builder.build();
                C19981l.m26524f(storeContentReferenceBuild, "build(...)");
                return storeContentReferenceBuild;
            }

            public final void clearStoreAdamID() {
                this._builder.clearStoreAdamID();
            }

            public final long getStoreAdamID() {
                return this._builder.getStoreAdamID();
            }

            public final boolean hasStoreAdamID() {
                return this._builder.hasStoreAdamID();
            }

            public final void setStoreAdamID(long j10) {
                this._builder.setStoreAdamID(j10);
            }

            private Dsl(RadioContentReference.StoreContentReference.Builder builder) {
                this._builder = builder;
            }
        }

        private StoreContentReferenceKt() {
        }
    }

    private RadioContentReferenceKt() {
    }

    /* JADX INFO: renamed from: -initializelibraryAlbumContentReference, reason: not valid java name */
    public final RadioContentReference.LibraryAlbumContentReference m32414initializelibraryAlbumContentReference(InterfaceC21233l<? super LibraryAlbumContentReferenceKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        LibraryAlbumContentReferenceKt.Dsl.Companion companion = LibraryAlbumContentReferenceKt.Dsl.INSTANCE;
        RadioContentReference.LibraryAlbumContentReference.Builder builderNewBuilder = RadioContentReference.LibraryAlbumContentReference.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        LibraryAlbumContentReferenceKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX INFO: renamed from: -initializelibraryArtistContentReference, reason: not valid java name */
    public final RadioContentReference.LibraryArtistContentReference m32415initializelibraryArtistContentReference(InterfaceC21233l<? super LibraryArtistContentReferenceKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        LibraryArtistContentReferenceKt.Dsl.Companion companion = LibraryArtistContentReferenceKt.Dsl.INSTANCE;
        RadioContentReference.LibraryArtistContentReference.Builder builderNewBuilder = RadioContentReference.LibraryArtistContentReference.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        LibraryArtistContentReferenceKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX INFO: renamed from: -initializelibraryItemContentReference, reason: not valid java name */
    public final RadioContentReference.LibraryItemContentReference m32416initializelibraryItemContentReference(InterfaceC21233l<? super LibraryItemContentReferenceKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        LibraryItemContentReferenceKt.Dsl.Companion companion = LibraryItemContentReferenceKt.Dsl.INSTANCE;
        RadioContentReference.LibraryItemContentReference.Builder builderNewBuilder = RadioContentReference.LibraryItemContentReference.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        LibraryItemContentReferenceKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    /* JADX INFO: renamed from: -initializestoreContentReference, reason: not valid java name */
    public final RadioContentReference.StoreContentReference m32417initializestoreContentReference(InterfaceC21233l<? super StoreContentReferenceKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        StoreContentReferenceKt.Dsl.Companion companion = StoreContentReferenceKt.Dsl.INSTANCE;
        RadioContentReference.StoreContentReference.Builder builderNewBuilder = RadioContentReference.StoreContentReference.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        StoreContentReferenceKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
