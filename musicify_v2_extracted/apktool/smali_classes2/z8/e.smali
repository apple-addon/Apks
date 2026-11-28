.class public Lz8/e;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Z

.field public final b:Z

.field public final c:D


# direct methods
.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x7

    .line 1
    invoke-direct {p0, v0}, Lz8/e;-><init>(I)V

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 4

    const/4 v0, 0x1

    and-int/2addr p1, v0

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    move v0, v1

    :cond_0
    const-wide/16 v2, 0x0

    .line 2
    invoke-direct {p0, v0, v1, v2, v3}, Lz8/e;-><init>(ZZD)V

    return-void
.end method

.method public constructor <init>(ZZD)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lz8/e;->a:Z

    .line 4
    iput-boolean p2, p0, Lz8/e;->b:Z

    .line 5
    iput-wide p3, p0, Lz8/e;->c:D

    return-void
.end method
