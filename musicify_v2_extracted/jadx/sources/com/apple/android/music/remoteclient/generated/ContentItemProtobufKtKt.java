package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;", "-initializecontentItemProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;", "contentItemProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/ContentItemProtobuf;", "Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;", "getMetadataOrNull", "(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;", "metadataOrNull", "Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;", "getLyricsOrNull", "(Lcom/apple/android/music/remoteclient/generated/ContentItemProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/LyricsItemProtobuf;", "lyricsOrNull", "SV_RemoteClient_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ContentItemProtobufKtKt {
    /* JADX INFO: renamed from: -initializecontentItemProtobuf, reason: not valid java name */
    public static final ContentItemProtobuf m58initializecontentItemProtobuf(l<? super ContentItemProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(block, "block");
        ContentItemProtobufKt.Dsl.Companion companion = ContentItemProtobufKt.Dsl.INSTANCE;
        ContentItemProtobuf.Builder builderNewBuilder = ContentItemProtobuf.newBuilder();
        kotlin.jvm.internal.l.f(builderNewBuilder, "newBuilder(...)");
        ContentItemProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ ContentItemProtobuf copy(ContentItemProtobuf contentItemProtobuf, l<? super ContentItemProtobufKt.Dsl, Unit> block) {
        kotlin.jvm.internal.l.g(contentItemProtobuf, "<this>");
        kotlin.jvm.internal.l.g(block, "block");
        ContentItemProtobufKt.Dsl.Companion companion = ContentItemProtobufKt.Dsl.INSTANCE;
        ContentItemProtobuf.Builder builder = contentItemProtobuf.toBuilder();
        kotlin.jvm.internal.l.f(builder, "toBuilder(...)");
        ContentItemProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final LyricsItemProtobuf getLyricsOrNull(ContentItemProtobufOrBuilder contentItemProtobufOrBuilder) {
        kotlin.jvm.internal.l.g(contentItemProtobufOrBuilder, "<this>");
        if (contentItemProtobufOrBuilder.hasLyrics()) {
            return contentItemProtobufOrBuilder.getLyrics();
        }
        return null;
    }

    public static final ContentItemMetadataProtobuf getMetadataOrNull(ContentItemProtobufOrBuilder contentItemProtobufOrBuilder) {
        kotlin.jvm.internal.l.g(contentItemProtobufOrBuilder, "<this>");
        if (contentItemProtobufOrBuilder.hasMetadata()) {
            return contentItemProtobufOrBuilder.getMetadata();
        }
        return null;
    }
}
