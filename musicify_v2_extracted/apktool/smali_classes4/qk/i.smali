.class public final Lqk/i;
.super Lmk/a;
.source "MusicApp"


# instance fields
.field public final synthetic e:Lqk/f;

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Lqk/f;II)V
    .locals 0

    .line 1
    iput-object p2, p0, Lqk/i;->e:Lqk/f;

    .line 2
    .line 3
    iput p3, p0, Lqk/i;->f:I

    .line 4
    .line 5
    iput p4, p0, Lqk/i;->g:I

    .line 6
    .line 7
    const/4 p2, 0x1

    .line 8
    invoke-direct {p0, p1, p2}, Lmk/a;-><init>(Ljava/lang/String;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 4

    .line 1
    iget v0, p0, Lqk/i;->f:I

    .line 2
    .line 3
    iget v1, p0, Lqk/i;->g:I

    .line 4
    .line 5
    iget-object p0, p0, Lqk/i;->e:Lqk/f;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    :try_start_0
    iget-object v2, p0, Lqk/f;->Y:Lqk/s;

    .line 11
    .line 12
    const/4 v3, 0x1

    .line 13
    invoke-virtual {v2, v0, v1, v3}, Lqk/s;->j(IIZ)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    .line 15
    .line 16
    goto :goto_0

    .line 17
    :catch_0
    move-exception v0

    .line 18
    invoke-virtual {p0, v0}, Lqk/f;->b(Ljava/io/IOException;)V

    .line 19
    .line 20
    .line 21
    :goto_0
    const-wide/16 v0, -0x1

    .line 22
    .line 23
    return-wide v0
.end method
