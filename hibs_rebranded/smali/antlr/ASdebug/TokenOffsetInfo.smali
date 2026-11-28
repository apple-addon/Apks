.class public Lantlr/ASdebug/TokenOffsetInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final beginOffset:I

.field public final length:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, Lantlr/ASdebug/TokenOffsetInfo;->beginOffset:I

    .line 5
    .line 6
    iput p2, p0, Lantlr/ASdebug/TokenOffsetInfo;->length:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public getEndOffset()I
    .locals 2

    .line 1
    iget v0, p0, Lantlr/ASdebug/TokenOffsetInfo;->beginOffset:I

    .line 2
    .line 3
    iget v1, p0, Lantlr/ASdebug/TokenOffsetInfo;->length:I

    .line 4
    .line 5
    add-int/2addr v0, v1

    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 7
    .line 8
    return v0
.end method
