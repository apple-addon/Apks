.class public Lcom/auraudio/music/smartplayer/xmodule/XCommandHeader;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final HIBY_X_MODULE_COMMAND_MAGICCODE:I = 0x5201314


# instance fields
.field dataSize:I

.field public final magicCode:I

.field version:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const v0, 0x5201314

    .line 5
    .line 6
    .line 7
    iput v0, p0, Lcom/auraudio/music/smartplayer/xmodule/XCommandHeader;->magicCode:I

    .line 8
    .line 9
    iput p1, p0, Lcom/auraudio/music/smartplayer/xmodule/XCommandHeader;->version:I

    .line 10
    .line 11
    iput p2, p0, Lcom/auraudio/music/smartplayer/xmodule/XCommandHeader;->dataSize:I

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public dataSize()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/xmodule/XCommandHeader;->dataSize:I

    .line 2
    .line 3
    return v0
.end method

.method public magicCode()I
    .locals 1

    const v0, 0x5201314

    return v0
.end method

.method public version()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/auraudio/music/smartplayer/xmodule/XCommandHeader;->version:I

    .line 2
    .line 3
    return v0
.end method
