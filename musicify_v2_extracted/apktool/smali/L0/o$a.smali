.class public final LL0/o$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LL0/n$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL0/o;->b(Ljava/lang/String;Loi/a;)LL0/n$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic a:LF/K;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LF/K<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;>;>;"
        }
    .end annotation
.end field

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Loi/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LF/K;Ljava/lang/String;Loi/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LF/K<",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Loi/a<",
            "Ljava/lang/Object;",
            ">;>;>;",
            "Ljava/lang/String;",
            "Loi/a<",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LL0/o$a;->a:LF/K;

    .line 5
    .line 6
    iput-object p2, p0, LL0/o$a;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, LL0/o$a;->c:Loi/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    .line 1
    iget-object v0, p0, LL0/o$a;->a:LF/K;

    .line 2
    .line 3
    iget-object v1, p0, LL0/o$a;->b:Ljava/lang/String;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LF/K;->k(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    check-cast v2, Ljava/util/List;

    .line 10
    .line 11
    if-eqz v2, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, LL0/o$a;->c:Loi/a;

    .line 14
    .line 15
    invoke-interface {v2, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    :cond_0
    move-object p0, v2

    .line 19
    check-cast p0, Ljava/util/Collection;

    .line 20
    .line 21
    if-eqz p0, :cond_2

    .line 22
    .line 23
    invoke-interface {p0}, Ljava/util/Collection;->isEmpty()Z

    .line 24
    .line 25
    .line 26
    move-result p0

    .line 27
    if-eqz p0, :cond_1

    .line 28
    .line 29
    goto :goto_0

    .line 30
    :cond_1
    invoke-virtual {v0, v1, v2}, LF/K;->m(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    :cond_2
    :goto_0
    return-void
.end method
