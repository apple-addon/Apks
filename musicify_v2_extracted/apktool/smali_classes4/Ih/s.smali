.class public final LIh/s;
.super Lzh/c;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LIh/s$b;,
        LIh/s$c;,
        LIh/s$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzh/c<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field public final b:I


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lzh/c;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LIh/s;->b:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final h(Lzh/f;)V
    .locals 2

    .line 1
    instance-of v0, p1, LTh/a;

    .line 2
    .line 3
    iget p0, p0, LIh/s;->b:I

    .line 4
    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    new-instance v0, LIh/s$b;

    .line 8
    .line 9
    move-object v1, p1

    .line 10
    check-cast v1, LTh/a;

    .line 11
    .line 12
    invoke-direct {v0, v1, p0}, LIh/s$b;-><init>(LTh/a;I)V

    .line 13
    .line 14
    .line 15
    invoke-interface {p1, v0}, Lzk/b;->d(Lzk/c;)V

    .line 16
    .line 17
    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v0, LIh/s$c;

    .line 20
    .line 21
    invoke-direct {v0, p1, p0}, LIh/s$c;-><init>(Lzh/f;I)V

    .line 22
    .line 23
    .line 24
    invoke-interface {p1, v0}, Lzk/b;->d(Lzk/c;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
