.class public final LO/F$b;
.super LO/F;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LO/F;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:J

.field public final b:Z


# direct methods
.method public constructor <init>(JZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, LO/F;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, LO/F$b;->a:J

    .line 5
    .line 6
    iput-boolean p3, p0, LO/F$b;->b:Z

    .line 7
    .line 8
    return-void
.end method
