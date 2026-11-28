.class public interface abstract Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Action"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Buy;,
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$ChannelLink;,
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Link;,
        Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008v\u0018\u00002\u00020\u0001:\u0004\u000c\r\u000e\u000fR\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\tR\u0012\u0010\n\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\u0005\u0082\u0001\u0002\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action;",
        "",
        "label",
        "",
        "getLabel",
        "()Ljava/lang/String;",
        "clickMetricsOverlay",
        "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "getClickMetricsOverlay",
        "()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;",
        "metricsActionType",
        "getMetricsActionType",
        "Transacting",
        "Buy",
        "ChannelLink",
        "Link",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Link;",
        "Lcom/apple/mediaservices/amsuikit/pageview/PageViewContents$DisplayPage$ServiceProduct$Action$Transacting;",
        "AMSUIKit_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract getClickMetricsOverlay()Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;
.end method

.method public abstract getLabel()Ljava/lang/String;
.end method

.method public abstract getMetricsActionType()Ljava/lang/String;
.end method
