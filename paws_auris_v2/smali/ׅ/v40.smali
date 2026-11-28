.class public final Lׅ/v40;
.super Lׅ/qd;
.source "_"

# interfaces
.implements Lׅ/b9;


# instance fields
.field public final c:Lׅ/kl0;


# direct methods
.method public constructor <init>([Ljava/lang/String;Landroid/net/Uri;Z[Ljava/lang/String;Landroid/net/Uri;)V
    .locals 8

    .line 1
    const/4 v6, -0x1

    .line 2
    const/4 v7, 0x4

    .line 3
    const/4 v4, -0x1

    .line 4
    const/4 v5, 0x0

    .line 5
    move-object v0, p0

    .line 6
    move-object v1, p1

    .line 7
    move-object v2, p2

    .line 8
    move v3, p3

    .line 9
    invoke-direct/range {v0 .. v7}, Lׅ/qd;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;II)V

    .line 10
    .line 11
    .line 12
    if-eqz p5, :cond_0

    .line 13
    .line 14
    new-instance v1, Lׅ/kl0;

    .line 15
    .line 16
    const/4 v7, -0x1

    .line 17
    const/4 v5, -0x1

    .line 18
    const/4 v4, 0x1

    .line 19
    const/4 v6, 0x0

    .line 20
    move-object v2, p4

    .line 21
    move-object v3, p5

    .line 22
    invoke-direct/range {v1 .. v7}, Lׅ/kl0;-><init>([Ljava/lang/String;Landroid/net/Uri;ZILjava/lang/String;I)V

    .line 23
    .line 24
    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v1, 0x0

    .line 27
    :goto_0
    iput-object v1, v0, Lׅ/v40;->c:Lׅ/kl0;

    .line 28
    .line 29
    return-void
.end method


# virtual methods
.method public final В(Lׅ/nc;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lׅ/v40;->c:Lׅ/kl0;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lׅ/nc;->у(Lׅ/kl0;)Z

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public final х()V
    .locals 1

    .line 1
    invoke-super {p0}, Lׅ/kl0;->х()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lׅ/v40;->c:Lׅ/kl0;

    .line 5
    .line 6
    if-eqz v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {v0}, Lׅ/kl0;->A()V

    .line 9
    .line 10
    .line 11
    :cond_0
    return-void
.end method
