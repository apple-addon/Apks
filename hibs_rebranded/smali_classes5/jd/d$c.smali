.class public Ljd/d$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljd/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ljd/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public a:Lhd/f$a;

.field public b:Lpd/j;

.field public c:Lqd/g;

.field public d:Lqd/c;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static final a()Ljd/d$c;
    .locals 2

    .line 1
    new-instance v0, Ljd/d$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljd/d$c;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, Lpd/j;

    .line 7
    .line 8
    invoke-direct {v1}, Lpd/j;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-virtual {v0, v1}, Ljd/d$c;->f(Lpd/j;)Ljd/d$c;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Lhd/f$a;

    .line 16
    .line 17
    invoke-direct {v1}, Lhd/f$a;-><init>()V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v0, v1}, Ljd/d$c;->g(Lhd/f$a;)Ljd/d$c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Lqd/g;

    .line 25
    .line 26
    invoke-direct {v1}, Lqd/g;-><init>()V

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0, v1}, Ljd/d$c;->h(Lqd/g;)Ljd/d$c;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    new-instance v1, Lqd/i;

    .line 34
    .line 35
    invoke-direct {v1}, Lqd/i;-><init>()V

    .line 36
    .line 37
    .line 38
    invoke-virtual {v0, v1}, Ljd/d$c;->i(Lqd/c;)Ljd/d$c;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method


# virtual methods
.method public b()Lpd/j;
    .locals 1

    .line 1
    iget-object v0, p0, Ljd/d$c;->b:Lpd/j;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Lhd/f$a;
    .locals 1

    .line 1
    iget-object v0, p0, Ljd/d$c;->a:Lhd/f$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Lqd/g;
    .locals 1

    .line 1
    iget-object v0, p0, Ljd/d$c;->c:Lqd/g;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()Lqd/c;
    .locals 1

    .line 1
    iget-object v0, p0, Ljd/d$c;->d:Lqd/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public f(Lpd/j;)Ljd/d$c;
    .locals 0

    .line 1
    iput-object p1, p0, Ljd/d$c;->b:Lpd/j;

    .line 2
    .line 3
    return-object p0
.end method

.method public g(Lhd/f$a;)Ljd/d$c;
    .locals 0

    .line 1
    iput-object p1, p0, Ljd/d$c;->a:Lhd/f$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public h(Lqd/g;)Ljd/d$c;
    .locals 0

    .line 1
    iput-object p1, p0, Ljd/d$c;->c:Lqd/g;

    .line 2
    .line 3
    return-object p0
.end method

.method public i(Lqd/c;)Ljd/d$c;
    .locals 0

    .line 1
    iput-object p1, p0, Ljd/d$c;->d:Lqd/c;

    .line 2
    .line 3
    return-object p0
.end method
