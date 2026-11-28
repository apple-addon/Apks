.class public Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$GenerateSaveFileError;
.super Ljava/lang/Exception;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "GenerateSaveFileError"
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x3b9632edf8e366b8L


# instance fields
.field mMessage:Ljava/lang/String;

.field mStatus:I


# direct methods
.method public constructor <init>(ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$GenerateSaveFileError;->mStatus:I

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/dingfang/libdownloadmanager/Helpers$GenerateSaveFileError;->mMessage:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method
