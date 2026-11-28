.class public abstract LA0/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LA0/d$a;,
        LA0/d$b;,
        LA0/d$c;,
        LA0/d$d;,
        LA0/d$e;,
        LA0/d$f;,
        LA0/d$g;,
        LA0/d$h;,
        LA0/d$i;,
        LA0/d$j;,
        LA0/d$k;,
        LA0/d$l;,
        LA0/d$m;,
        LA0/d$n;,
        LA0/d$o;,
        LA0/d$p;,
        LA0/d$q;,
        LA0/d$r;,
        LA0/d$s;,
        LA0/d$t;,
        LA0/d$u;,
        LA0/d$v;,
        LA0/d$w;,
        LA0/d$x;,
        LA0/d$y;,
        LA0/d$z;,
        LA0/d$A;,
        LA0/d$B;,
        LA0/d$C;,
        LA0/d$D;,
        LA0/d$E;,
        LA0/d$F;,
        LA0/d$G;,
        LA0/d$H;,
        LA0/d$I;,
        LA0/d$J;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LA0/d;->a:I

    iput p2, p0, LA0/d;->b:I

    return-void
.end method

.method public synthetic constructor <init>(III)V
    .locals 2

    and-int/lit8 v0, p3, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move p1, v1

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    move p2, v1

    .line 2
    :cond_1
    invoke-direct {p0, p1, p2}, LA0/d;-><init>(II)V

    return-void
.end method


# virtual methods
.method public abstract a(LA0/h$a;Lz0/c;Lz0/o1;LH0/o;LA0/e;)V
.end method

.method public b(LA0/h$a;)Lz0/a;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-interface {p0}, Lvi/d;->i()Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    if-nez p0, :cond_0

    .line 16
    .line 17
    const-string p0, ""

    .line 18
    .line 19
    :cond_0
    return-object p0
.end method
