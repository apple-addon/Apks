.class public final Ld7/a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ld7/a$a;,
        Ld7/a$b;
    }
.end annotation


# instance fields
.field public a:Ld7/a$a;

.field public final b:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ld7/b<",
            "+",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 5
    .line 6
    const-class v1, Ld7/a;

    .line 7
    .line 8
    invoke-virtual {v0, v1}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-interface {v0}, Lvi/d;->i()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    sget-object v0, Ld7/a$a;->Uninitialized:Ld7/a$a;

    .line 16
    .line 17
    iput-object v0, p0, Ld7/a;->a:Ld7/a$a;

    .line 18
    .line 19
    new-instance v0, Lg7/e;

    .line 20
    .line 21
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 22
    .line 23
    .line 24
    new-instance v1, Le7/a;

    .line 25
    .line 26
    invoke-direct {v1}, Le7/a;-><init>()V

    .line 27
    .line 28
    .line 29
    const/4 v2, 0x2

    .line 30
    new-array v2, v2, [Ld7/b;

    .line 31
    .line 32
    const/4 v3, 0x0

    .line 33
    aput-object v0, v2, v3

    .line 34
    .line 35
    const/4 v0, 0x1

    .line 36
    aput-object v1, v2, v0

    .line 37
    .line 38
    invoke-static {v2}, Lbi/o;->p([Ljava/lang/Object;)Ljava/util/ArrayList;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    iput-object v0, p0, Ld7/a;->b:Ljava/util/ArrayList;

    .line 43
    .line 44
    return-void
.end method
