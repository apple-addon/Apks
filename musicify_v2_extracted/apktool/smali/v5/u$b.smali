.class public final Lv5/u$b;
.super Lv5/s;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv5/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public a:Lv5/u;


# virtual methods
.method public final e(Lv5/p;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lv5/u$b;->a:Lv5/u;

    .line 2
    .line 3
    iget v1, v0, Lv5/u;->g0:I

    .line 4
    .line 5
    add-int/lit8 v1, v1, -0x1

    .line 6
    .line 7
    iput v1, v0, Lv5/u;->g0:I

    .line 8
    .line 9
    if-nez v1, :cond_0

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, v0, Lv5/u;->h0:Z

    .line 13
    .line 14
    invoke-virtual {v0}, Lv5/p;->n()V

    .line 15
    .line 16
    .line 17
    :cond_0
    invoke-virtual {p1, p0}, Lv5/p;->y(Lv5/p$d;)Lv5/p;

    .line 18
    .line 19
    .line 20
    return-void
.end method

.method public final f(Lv5/p;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lv5/u$b;->a:Lv5/u;

    .line 2
    .line 3
    iget-boolean p1, p0, Lv5/u;->h0:Z

    .line 4
    .line 5
    if-nez p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lv5/p;->I()V

    .line 8
    .line 9
    .line 10
    const/4 p1, 0x1

    .line 11
    iput-boolean p1, p0, Lv5/u;->h0:Z

    .line 12
    .line 13
    :cond_0
    return-void
.end method
