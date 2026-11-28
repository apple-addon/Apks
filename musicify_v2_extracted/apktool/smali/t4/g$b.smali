.class public final Lt4/g$b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt4/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:Lt4/l;

.field public final b:Lt4/o;

.field public final c:LZ3/M;

.field public final d:LZ3/N;

.field public e:I

.field public f:Lz3/r;


# direct methods
.method public constructor <init>(Lt4/l;Lt4/o;LZ3/M;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lt4/g$b;->a:Lt4/l;

    .line 5
    .line 6
    iput-object p2, p0, Lt4/g$b;->b:Lt4/o;

    .line 7
    .line 8
    iput-object p3, p0, Lt4/g$b;->c:LZ3/M;

    .line 9
    .line 10
    iget-object p1, p1, Lt4/l;->g:Lz3/r;

    .line 11
    .line 12
    iget-object p1, p1, Lz3/r;->o:Ljava/lang/String;

    .line 13
    .line 14
    const-string p2, "audio/true-hd"

    .line 15
    .line 16
    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 17
    .line 18
    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_0

    .line 21
    .line 22
    new-instance p1, LZ3/N;

    .line 23
    .line 24
    invoke-direct {p1}, LZ3/N;-><init>()V

    .line 25
    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    :goto_0
    iput-object p1, p0, Lt4/g$b;->d:LZ3/N;

    .line 30
    .line 31
    return-void
.end method
