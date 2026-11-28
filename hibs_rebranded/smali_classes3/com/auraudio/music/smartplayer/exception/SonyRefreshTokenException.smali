.class public Lcom/auraudio/music/smartplayer/exception/SonyRefreshTokenException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field resCode:I


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public getResCode()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/exception/SonyRefreshTokenException;->resCode:I

    .line 2
    .line 3
    return v0
.end method
