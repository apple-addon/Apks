.class public final Lׅ/O;
.super Lׅ/qd;
.source "_"


# instance fields
.field public c:I


# direct methods
.method public constructor <init>([Ljava/lang/String;Landroid/net/Uri;I)V
    .locals 9

    .line 1
    sget v0, Lcom/maxmpz/audioplayer/scanner/ScanDispatcherService;->x:I

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    const/4 v4, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    :goto_0
    const/4 v7, -0x1

    .line 11
    const/4 v8, -0x1

    .line 12
    const/4 v6, 0x0

    .line 13
    move-object v1, p0

    .line 14
    move-object v2, p1

    .line 15
    move-object v3, p2

    .line 16
    move v5, p3

    .line 17
    invoke-direct/range {v1 .. v8}, Lׅ/qd;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;II)V

    .line 18
    .line 19
    .line 20
    return-void
.end method
