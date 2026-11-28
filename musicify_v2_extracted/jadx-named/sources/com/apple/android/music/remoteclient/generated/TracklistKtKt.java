package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\b\u001a\u00020\n*\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\f\"\u0017\u0010\u0010\u001a\u0004\u0018\u00010\n*\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0011"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/Tracklist;", "-initializetracklist", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist;", "tracklist", "copy", "(Lcom/apple/android/music/remoteclient/generated/Tracklist;Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist;", "Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "Lcom/apple/android/music/remoteclient/generated/TracklistKt$IndexPathKt$Dsl;", "(Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;Loi/l;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "Lcom/apple/android/music/remoteclient/generated/TracklistOrBuilder;", "getStartingItemIndexPathOrNull", "(Lcom/apple/android/music/remoteclient/generated/TracklistOrBuilder;)Lcom/apple/android/music/remoteclient/generated/Tracklist$IndexPath;", "startingItemIndexPathOrNull", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class TracklistKtKt {
    /* JADX INFO: renamed from: -initializetracklist, reason: not valid java name */
    public static final Tracklist m32455initializetracklist(InterfaceC21233l<? super TracklistKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        TracklistKt.Dsl.Companion companion = TracklistKt.Dsl.INSTANCE;
        Tracklist.Builder builderNewBuilder = Tracklist.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        TracklistKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ Tracklist copy(Tracklist tracklist, InterfaceC21233l<? super TracklistKt.Dsl, Unit> block) {
        C19981l.m26525g(tracklist, "<this>");
        C19981l.m26525g(block, "block");
        TracklistKt.Dsl.Companion companion = TracklistKt.Dsl.INSTANCE;
        Tracklist.Builder builder = tracklist.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        TracklistKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final Tracklist.IndexPath getStartingItemIndexPathOrNull(TracklistOrBuilder tracklistOrBuilder) {
        C19981l.m26525g(tracklistOrBuilder, "<this>");
        if (tracklistOrBuilder.hasStartingItemIndexPath()) {
            return tracklistOrBuilder.getStartingItemIndexPath();
        }
        return null;
    }

    public static final /* synthetic */ Tracklist.IndexPath copy(Tracklist.IndexPath indexPath, InterfaceC21233l<? super TracklistKt.IndexPathKt.Dsl, Unit> block) {
        C19981l.m26525g(indexPath, "<this>");
        C19981l.m26525g(block, "block");
        TracklistKt.IndexPathKt.Dsl.Companion companion = TracklistKt.IndexPathKt.Dsl.INSTANCE;
        Tracklist.IndexPath.Builder builder = indexPath.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        TracklistKt.IndexPathKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }
}
