package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\"\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0011*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;", "-initializecontentItemMetadataProtobuf", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;", "contentItemMetadataProtobuf", "copy", "(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;Loi/l;)Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobuf;", "Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;", "getPreferredFormatOrNull", "(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/AudioFormatProtobuf;", "preferredFormatOrNull", "getActiveFormatOrNull", "activeFormatOrNull", "Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;", "getAudioRouteOrNull", "(Lcom/apple/android/music/remoteclient/generated/ContentItemMetadataProtobufOrBuilder;)Lcom/apple/android/music/remoteclient/generated/AudioRouteProtobuf;", "audioRouteOrNull", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ContentItemMetadataProtobufKtKt {
    /* JADX INFO: renamed from: -initializecontentItemMetadataProtobuf, reason: not valid java name */
    public static final ContentItemMetadataProtobuf m32362initializecontentItemMetadataProtobuf(InterfaceC21233l<? super ContentItemMetadataProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        ContentItemMetadataProtobufKt.Dsl.Companion companion = ContentItemMetadataProtobufKt.Dsl.INSTANCE;
        ContentItemMetadataProtobuf.Builder builderNewBuilder = ContentItemMetadataProtobuf.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        ContentItemMetadataProtobufKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ ContentItemMetadataProtobuf copy(ContentItemMetadataProtobuf contentItemMetadataProtobuf, InterfaceC21233l<? super ContentItemMetadataProtobufKt.Dsl, Unit> block) {
        C19981l.m26525g(contentItemMetadataProtobuf, "<this>");
        C19981l.m26525g(block, "block");
        ContentItemMetadataProtobufKt.Dsl.Companion companion = ContentItemMetadataProtobufKt.Dsl.INSTANCE;
        ContentItemMetadataProtobuf.Builder builder = contentItemMetadataProtobuf.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        ContentItemMetadataProtobufKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AudioFormatProtobuf getActiveFormatOrNull(ContentItemMetadataProtobufOrBuilder contentItemMetadataProtobufOrBuilder) {
        C19981l.m26525g(contentItemMetadataProtobufOrBuilder, "<this>");
        if (contentItemMetadataProtobufOrBuilder.hasActiveFormat()) {
            return contentItemMetadataProtobufOrBuilder.getActiveFormat();
        }
        return null;
    }

    public static final AudioRouteProtobuf getAudioRouteOrNull(ContentItemMetadataProtobufOrBuilder contentItemMetadataProtobufOrBuilder) {
        C19981l.m26525g(contentItemMetadataProtobufOrBuilder, "<this>");
        if (contentItemMetadataProtobufOrBuilder.hasAudioRoute()) {
            return contentItemMetadataProtobufOrBuilder.getAudioRoute();
        }
        return null;
    }

    public static final AudioFormatProtobuf getPreferredFormatOrNull(ContentItemMetadataProtobufOrBuilder contentItemMetadataProtobufOrBuilder) {
        C19981l.m26525g(contentItemMetadataProtobufOrBuilder, "<this>");
        if (contentItemMetadataProtobufOrBuilder.hasPreferredFormat()) {
            return contentItemMetadataProtobufOrBuilder.getPreferredFormat();
        }
        return null;
    }
}
