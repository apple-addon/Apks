.class public Lcom/hiby/music/smartlink/hl/HlService;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public mActions:[Lcom/hiby/music/smartlink/hl/HlAction;

.field public mFlags:B

.field public mId:I

.field public mName:Ljava/lang/String;

.field public mVersion:B


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;IBB)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/hiby/music/smartlink/hl/HlService;->mName:Ljava/lang/String;

    .line 4
    iput p2, p0, Lcom/hiby/music/smartlink/hl/HlService;->mId:I

    .line 5
    iput-byte p3, p0, Lcom/hiby/music/smartlink/hl/HlService;->mVersion:B

    .line 6
    iput-byte p4, p0, Lcom/hiby/music/smartlink/hl/HlService;->mFlags:B

    return-void
.end method
