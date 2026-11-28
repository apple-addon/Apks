.class public final Lׅ/t71;
.super Ljava/lang/Object;
.source "_"


# instance fields
.field public B:Ljava/lang/String;

.field public final В:J


# direct methods
.method public constructor <init>([J)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    array-length v0, p1

    .line 5
    const/4 v1, 0x1

    .line 6
    if-ne v0, v1, :cond_0

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    aget-wide v0, p1, v0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-wide/16 v0, -0x1

    .line 13
    .line 14
    :goto_0
    iput-wide v0, p0, Lׅ/t71;->В:J

    .line 15
    .line 16
    const-string p1, "Presets"

    .line 17
    .line 18
    iput-object p1, p0, Lׅ/t71;->B:Ljava/lang/String;

    .line 19
    .line 20
    return-void
.end method
