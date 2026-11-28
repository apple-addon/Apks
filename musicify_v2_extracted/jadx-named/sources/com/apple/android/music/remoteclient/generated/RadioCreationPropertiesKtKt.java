package com.apple.android.music.remoteclient.generated;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0086\bø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\"\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u0017\u0010\u0010\u001a\u0004\u0018\u00010\u000b*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r\"\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u0011*\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0015"}, m26487d2 = {"Lkotlin/Function1;", "Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesKt$Dsl;", "", "block", "Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;", "-initializeradioCreationProperties", "(Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;", "radioCreationProperties", "copy", "(Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;Loi/l;)Lcom/apple/android/music/remoteclient/generated/RadioCreationProperties;", "Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;", "Lcom/apple/android/music/remoteclient/generated/RadioContentReference;", "getSeedContentReferenceOrNull", "(Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;)Lcom/apple/android/music/remoteclient/generated/RadioContentReference;", "seedContentReferenceOrNull", "getNowPlayingContentReferenceOrNull", "nowPlayingContentReferenceOrNull", "Lcom/apple/android/music/remoteclient/generated/DelegateInfo;", "getAccountInfoOrNull", "(Lcom/apple/android/music/remoteclient/generated/RadioCreationPropertiesOrBuilder;)Lcom/apple/android/music/remoteclient/generated/DelegateInfo;", "accountInfoOrNull", "SV_RemoteClient_release"}, m26488k = 2, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class RadioCreationPropertiesKtKt {
    /* JADX INFO: renamed from: -initializeradioCreationProperties, reason: not valid java name */
    public static final RadioCreationProperties m32419initializeradioCreationProperties(InterfaceC21233l<? super RadioCreationPropertiesKt.Dsl, Unit> block) {
        C19981l.m26525g(block, "block");
        RadioCreationPropertiesKt.Dsl.Companion companion = RadioCreationPropertiesKt.Dsl.INSTANCE;
        RadioCreationProperties.Builder builderNewBuilder = RadioCreationProperties.newBuilder();
        C19981l.m26524f(builderNewBuilder, "newBuilder(...)");
        RadioCreationPropertiesKt.Dsl dsl_create = companion._create(builderNewBuilder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final /* synthetic */ RadioCreationProperties copy(RadioCreationProperties radioCreationProperties, InterfaceC21233l<? super RadioCreationPropertiesKt.Dsl, Unit> block) {
        C19981l.m26525g(radioCreationProperties, "<this>");
        C19981l.m26525g(block, "block");
        RadioCreationPropertiesKt.Dsl.Companion companion = RadioCreationPropertiesKt.Dsl.INSTANCE;
        RadioCreationProperties.Builder builder = radioCreationProperties.toBuilder();
        C19981l.m26524f(builder, "toBuilder(...)");
        RadioCreationPropertiesKt.Dsl dsl_create = companion._create(builder);
        block.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final DelegateInfo getAccountInfoOrNull(RadioCreationPropertiesOrBuilder radioCreationPropertiesOrBuilder) {
        C19981l.m26525g(radioCreationPropertiesOrBuilder, "<this>");
        if (radioCreationPropertiesOrBuilder.hasAccountInfo()) {
            return radioCreationPropertiesOrBuilder.getAccountInfo();
        }
        return null;
    }

    public static final RadioContentReference getNowPlayingContentReferenceOrNull(RadioCreationPropertiesOrBuilder radioCreationPropertiesOrBuilder) {
        C19981l.m26525g(radioCreationPropertiesOrBuilder, "<this>");
        if (radioCreationPropertiesOrBuilder.hasNowPlayingContentReference()) {
            return radioCreationPropertiesOrBuilder.getNowPlayingContentReference();
        }
        return null;
    }

    public static final RadioContentReference getSeedContentReferenceOrNull(RadioCreationPropertiesOrBuilder radioCreationPropertiesOrBuilder) {
        C19981l.m26525g(radioCreationPropertiesOrBuilder, "<this>");
        if (radioCreationPropertiesOrBuilder.hasSeedContentReference()) {
            return radioCreationPropertiesOrBuilder.getSeedContentReference();
        }
        return null;
    }
}
