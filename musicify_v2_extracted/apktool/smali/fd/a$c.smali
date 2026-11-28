.class public final Lfd/a$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lfd/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field public final a:Lfd/a$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lfd/a$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final b:Lfd/a$e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lfd/a$e<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final c:Lw2/d;


# direct methods
.method public constructor <init>(Lw2/d;Lfd/a$b;Lfd/a$e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfd/a$c;->c:Lw2/d;

    .line 5
    .line 6
    iput-object p2, p0, Lfd/a$c;->a:Lfd/a$b;

    .line 7
    .line 8
    iput-object p3, p0, Lfd/a$c;->b:Lfd/a$e;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lfd/a$c;->c:Lw2/d;

    .line 2
    .line 3
    invoke-virtual {v0}, Lw2/d;->a()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lfd/a$c;->a:Lfd/a$b;

    .line 10
    .line 11
    invoke-interface {p0}, Lfd/a$b;->a()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string p0, "FactoryPools"

    .line 16
    .line 17
    const/4 v1, 0x2

    .line 18
    invoke-static {p0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 19
    .line 20
    .line 21
    move-result p0

    .line 22
    if-eqz p0, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    :cond_0
    instance-of p0, v0, Lfd/a$d;

    .line 32
    .line 33
    if-eqz p0, :cond_1

    .line 34
    .line 35
    move-object p0, v0

    .line 36
    check-cast p0, Lfd/a$d;

    .line 37
    .line 38
    invoke-interface {p0}, Lfd/a$d;->e()Lfd/d$a;

    .line 39
    .line 40
    .line 41
    move-result-object p0

    .line 42
    const/4 v1, 0x0

    .line 43
    iput-boolean v1, p0, Lfd/d$a;->a:Z

    .line 44
    .line 45
    :cond_1
    return-object v0
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)Z"
        }
    .end annotation

    .line 1
    instance-of v0, p1, Lfd/a$d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Lfd/a$d;

    .line 7
    .line 8
    invoke-interface {v0}, Lfd/a$d;->e()Lfd/d$a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x1

    .line 13
    iput-boolean v1, v0, Lfd/d$a;->a:Z

    .line 14
    .line 15
    :cond_0
    iget-object v0, p0, Lfd/a$c;->b:Lfd/a$e;

    .line 16
    .line 17
    invoke-interface {v0, p1}, Lfd/a$e;->a(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    iget-object p0, p0, Lfd/a$c;->c:Lw2/d;

    .line 21
    .line 22
    invoke-virtual {p0, p1}, Lw2/d;->b(Ljava/lang/Object;)Z

    .line 23
    .line 24
    .line 25
    move-result p0

    .line 26
    return p0
.end method
