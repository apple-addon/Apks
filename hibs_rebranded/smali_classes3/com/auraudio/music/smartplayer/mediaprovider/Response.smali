.class public Lcom/auraudio/music/smartplayer/mediaprovider/Response;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final ERR_SUCCESS:I


# instance fields
.field respCode:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/smartplayer/mediaprovider/Response;->respCode:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public respCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/mediaprovider/Response;->respCode:I

    .line 2
    .line 3
    return v0
.end method
