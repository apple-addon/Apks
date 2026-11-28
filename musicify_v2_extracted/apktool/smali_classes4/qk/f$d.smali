.class public final Lqk/f$d;
.super Lmk/a;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lqk/f;->l(ILqk/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic e:Lqk/f;

.field public final synthetic f:I

.field public final synthetic g:Lqk/b;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lqk/f;ILqk/b;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lqk/f$d;->e:Lqk/f;

    .line 2
    .line 3
    iput p3, p0, Lqk/f$d;->f:I

    .line 4
    .line 5
    iput-object p4, p0, Lqk/f$d;->g:Lqk/b;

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
    .locals 3

    .line 1
    iget-object v0, p0, Lqk/f$d;->e:Lqk/f;

    .line 2
    .line 3
    :try_start_0
    iget v1, p0, Lqk/f$d;->f:I

    .line 4
    .line 5
    iget-object p0, p0, Lqk/f$d;->g:Lqk/b;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    const-string v2, "statusCode"

    .line 11
    .line 12
    invoke-static {p0, v2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    iget-object v2, v0, Lqk/f;->Y:Lqk/s;

    .line 16
    .line 17
    invoke-virtual {v2, v1, p0}, Lqk/s;->k(ILqk/b;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    .line 19
    .line 20
    goto :goto_0

    .line 21
    :catch_0
    move-exception p0

    .line 22
    invoke-virtual {v0, p0}, Lqk/f;->b(Ljava/io/IOException;)V

    .line 23
    .line 24
    .line 25
    :goto_0
    const-wide/16 v0, -0x1

    .line 26
    .line 27
    return-wide v0
.end method
