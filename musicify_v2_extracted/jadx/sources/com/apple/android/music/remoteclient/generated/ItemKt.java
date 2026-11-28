package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/ItemKt;", "", "<init>", "()V", "Dsl", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ItemKt {
    public static final ItemKt INSTANCE = new ItemKt();

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0001J\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0019\u001a\u00020\u0010J\u0006\u0010\u001a\u001a\u00020\u0012J\u0006\u0010#\u001a\u00020\u0010J\u0006\u0010$\u001a\u00020\u0012R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R$\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR$\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00138G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u0013*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00128G@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;", "", "_builder", "Lcom/apple/android/music/remoteclient/generated/Item$Builder;", "<init>", "(Lcom/apple/android/music/remoteclient/generated/Item$Builder;)V", "_build", "Lcom/apple/android/music/remoteclient/generated/Item;", "value", "Lcom/apple/android/music/remoteclient/generated/Item$MediaType;", "mediaType", "getMediaType", "()Lcom/apple/android/music/remoteclient/generated/Item$MediaType;", "setMediaType", "(Lcom/apple/android/music/remoteclient/generated/Item$MediaType;)V", "clearMediaType", "", "hasMediaType", "", "Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;", "identifierSet", "getIdentifierSet", "()Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;", "setIdentifierSet", "(Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;)V", "clearIdentifierSet", "hasIdentifierSet", "identifierSetOrNull", "getIdentifierSetOrNull", "(Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;)Lcom/apple/android/music/remoteclient/generated/ItemIdentifierSet;", "excludeFromShuffle", "getExcludeFromShuffle", "()Z", "setExcludeFromShuffle", "(Z)V", "clearExcludeFromShuffle", "hasExcludeFromShuffle", "Companion", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Dsl {

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private final Item.Builder _builder;

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0001¨\u0006\b"}, d2 = {"Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl$Companion;", "", "<init>", "()V", "_create", "Lcom/apple/android/music/remoteclient/generated/ItemKt$Dsl;", "builder", "Lcom/apple/android/music/remoteclient/generated/Item$Builder;", "SV_RemoteClient_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(C5263g c5263g) {
                this();
            }

            public final /* synthetic */ Dsl _create(Item.Builder builder) {
                l.g(builder, "builder");
                return new Dsl(builder, null);
            }

            private Companion() {
            }
        }

        public /* synthetic */ Dsl(Item.Builder builder, C5263g c5263g) {
            this(builder);
        }

        public final /* synthetic */ Item _build() {
            Item itemBuild = this._builder.build();
            l.f(itemBuild, "build(...)");
            return itemBuild;
        }

        public final void clearExcludeFromShuffle() {
            this._builder.clearExcludeFromShuffle();
        }

        public final void clearIdentifierSet() {
            this._builder.clearIdentifierSet();
        }

        public final void clearMediaType() {
            this._builder.clearMediaType();
        }

        public final boolean getExcludeFromShuffle() {
            return this._builder.getExcludeFromShuffle();
        }

        public final ItemIdentifierSet getIdentifierSet() {
            ItemIdentifierSet identifierSet = this._builder.getIdentifierSet();
            l.f(identifierSet, "getIdentifierSet(...)");
            return identifierSet;
        }

        public final ItemIdentifierSet getIdentifierSetOrNull(Dsl dsl) {
            l.g(dsl, "<this>");
            return ItemKtKt.getIdentifierSetOrNull(dsl._builder);
        }

        public final Item.MediaType getMediaType() {
            Item.MediaType mediaType = this._builder.getMediaType();
            l.f(mediaType, "getMediaType(...)");
            return mediaType;
        }

        public final boolean hasExcludeFromShuffle() {
            return this._builder.hasExcludeFromShuffle();
        }

        public final boolean hasIdentifierSet() {
            return this._builder.hasIdentifierSet();
        }

        public final boolean hasMediaType() {
            return this._builder.hasMediaType();
        }

        public final void setExcludeFromShuffle(boolean z10) {
            this._builder.setExcludeFromShuffle(z10);
        }

        public final void setIdentifierSet(ItemIdentifierSet value) {
            l.g(value, "value");
            this._builder.setIdentifierSet(value);
        }

        public final void setMediaType(Item.MediaType value) {
            l.g(value, "value");
            this._builder.setMediaType(value);
        }

        private Dsl(Item.Builder builder) {
            this._builder = builder;
        }
    }

    private ItemKt() {
    }
}
