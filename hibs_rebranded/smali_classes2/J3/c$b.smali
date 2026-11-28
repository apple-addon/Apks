.class public LJ3/c$b;
.super LK3/z$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ3/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field public final c:LG3/g;

.field public final d:LJ3/v;

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LG3/g;LJ3/w;LG3/j;LK3/y;LJ3/v;)V
    .locals 0

    .line 1
    invoke-direct {p0, p2, p3}, LK3/z$a;-><init>(LJ3/w;LG3/j;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ3/c$b;->c:LG3/g;

    .line 5
    .line 6
    iput-object p5, p0, LJ3/c$b;->d:LJ3/v;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    iget-object p1, p0, LJ3/c$b;->e:Ljava/lang/Object;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    iget-object p1, p0, LJ3/c$b;->c:LG3/g;

    .line 6
    .line 7
    iget-object v0, p0, LJ3/c$b;->d:LJ3/v;

    .line 8
    .line 9
    invoke-virtual {v0}, LJ3/v;->getName()Ljava/lang/String;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    iget-object v2, p0, LJ3/c$b;->d:LJ3/v;

    .line 14
    .line 15
    invoke-virtual {v2}, LJ3/v;->v()Ljava/lang/Class;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object v2

    .line 23
    const/4 v3, 0x2

    .line 24
    new-array v3, v3, [Ljava/lang/Object;

    .line 25
    .line 26
    const/4 v4, 0x0

    .line 27
    aput-object v1, v3, v4

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    aput-object v2, v3, v1

    .line 31
    .line 32
    const-string v1, "Cannot resolve ObjectId forward reference using property \'%s\' (of type %s): Bean not yet resolved"

    .line 33
    .line 34
    invoke-virtual {p1, v0, v1, v3}, LG3/g;->R0(LG3/d;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    :cond_0
    iget-object p1, p0, LJ3/c$b;->d:LJ3/v;

    .line 38
    .line 39
    iget-object v0, p0, LJ3/c$b;->e:Ljava/lang/Object;

    .line 40
    .line 41
    invoke-virtual {p1, v0, p2}, LJ3/v;->I(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    return-void
.end method

.method public e(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ3/c$b;->e:Ljava/lang/Object;

    .line 2
    .line 3
    return-void
.end method
