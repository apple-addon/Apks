.class public abstract Lb1/g;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb1/g$a;,
        Lb1/g$b;,
        Lb1/g$c;,
        Lb1/g$d;,
        Lb1/g$e;,
        Lb1/g$f;,
        Lb1/g$g;,
        Lb1/g$h;,
        Lb1/g$i;,
        Lb1/g$j;,
        Lb1/g$k;,
        Lb1/g$l;,
        Lb1/g$m;,
        Lb1/g$n;,
        Lb1/g$o;,
        Lb1/g$p;,
        Lb1/g$q;,
        Lb1/g$r;,
        Lb1/g$s;
    }
.end annotation


# instance fields
.field public final a:Z

.field public final b:Z


# direct methods
.method public constructor <init>(I)V
    .locals 3

    .line 1
    and-int/lit8 v0, p1, 0x1

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v1

    .line 10
    :goto_0
    and-int/lit8 p1, p1, 0x2

    .line 11
    .line 12
    if-eqz p1, :cond_1

    .line 13
    .line 14
    move v1, v2

    .line 15
    :cond_1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-boolean v0, p0, Lb1/g;->a:Z

    .line 19
    .line 20
    iput-boolean v1, p0, Lb1/g;->b:Z

    .line 21
    .line 22
    return-void
.end method
