.class public Lcom/hiby/music/sdk/HibySdkConfiguration;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public deviceType:I

.field public supportDstDecode:Z


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(ZI)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lcom/hiby/music/sdk/HibySdkConfiguration;->supportDstDecode:Z

    .line 4
    iput p2, p0, Lcom/hiby/music/sdk/HibySdkConfiguration;->deviceType:I

    return-void
.end method
