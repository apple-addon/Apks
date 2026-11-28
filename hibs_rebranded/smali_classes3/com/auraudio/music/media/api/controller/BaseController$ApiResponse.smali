.class public Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/media/api/controller/BaseController;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "ApiResponse"
.end annotation


# instance fields
.field public code:I

.field public data:Ljava/lang/Object;

.field public msg:Ljava/lang/String;


# direct methods
.method public constructor <init>(ILjava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;->code:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;->msg:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/media/api/controller/BaseController$ApiResponse;->data:Ljava/lang/Object;

    .line 9
    .line 10
    return-void
.end method
