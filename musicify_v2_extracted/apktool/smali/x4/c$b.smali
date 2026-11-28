.class public final Lx4/c$b;
.super Lw4/m;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lx4/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public f:LG8/e;


# virtual methods
.method public final n()V
    .locals 1

    .line 1
    iget-object v0, p0, Lx4/c$b;->f:LG8/e;

    .line 2
    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    iget-object v0, v0, LG8/e;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lx4/c;

    .line 9
    .line 10
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lw4/m;->g()V

    .line 14
    .line 15
    .line 16
    iget-object v0, v0, Lx4/c;->b:Ljava/util/ArrayDeque;

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    return-void
.end method
