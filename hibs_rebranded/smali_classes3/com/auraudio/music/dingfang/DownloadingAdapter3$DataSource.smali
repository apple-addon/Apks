.class public abstract Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/dingfang/DownloadingAdapter3$IDataSource;
.implements Lcom/auraudio/music/dingfang/DownloadingAdapter3$IDataSourceAction;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/DownloadingAdapter3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "DataSource"
.end annotation


# instance fields
.field protected name:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/dingfang/DownloadingAdapter3$DataSource;->name:Ljava/lang/String;

    .line 5
    .line 6
    return-void
.end method
