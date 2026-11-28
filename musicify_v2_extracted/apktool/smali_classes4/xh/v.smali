.class public final Lxh/v;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/l<",
        "Ljava/lang/Integer;",
        "Lxh/Y<",
        "Ljava/lang/Object;",
        ">;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LO1/c;

.field public final synthetic c:Lxh/P;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lxh/P<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILO1/c;Lxh/P;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "LO1/c;",
            "Lxh/P<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput p1, p0, Lxh/v;->a:I

    .line 2
    .line 3
    iput-object p2, p0, Lxh/v;->b:LO1/c;

    .line 4
    .line 5
    iput-object p3, p0, Lxh/v;->c:Lxh/P;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    new-instance v0, Lxh/W;

    .line 8
    .line 9
    iget v1, p0, Lxh/v;->a:I

    .line 10
    .line 11
    iget-object v2, p0, Lxh/v;->b:LO1/c;

    .line 12
    .line 13
    invoke-direct {v0, v1, p1, v2}, Lxh/W;-><init>(IILO1/c;)V

    .line 14
    .line 15
    .line 16
    iget-object p0, p0, Lxh/v;->c:Lxh/P;

    .line 17
    .line 18
    iget-object p0, p0, Lxh/P;->a:Lxh/Q;

    .line 19
    .line 20
    iget-object p0, p0, Lxh/Q;->b:Loi/l;

    .line 21
    .line 22
    invoke-interface {p0, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    iget-object p0, v0, Lxh/W;->d:Ljava/util/LinkedHashMap;

    .line 26
    .line 27
    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-nez p0, :cond_0

    .line 32
    .line 33
    new-instance p0, Lxh/u;

    .line 34
    .line 35
    invoke-direct {p0, v0}, Lxh/u;-><init>(Lxh/W;)V

    .line 36
    .line 37
    .line 38
    new-instance p1, Lxh/a0;

    .line 39
    .line 40
    new-instance v0, Lxh/Z;

    .line 41
    .line 42
    invoke-direct {v0}, Lxh/Z;-><init>()V

    .line 43
    .line 44
    .line 45
    invoke-virtual {p0, v0}, Lxh/u;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    .line 47
    .line 48
    iget-object p0, v0, Lxh/Z;->a:Ljava/util/LinkedHashMap;

    .line 49
    .line 50
    invoke-direct {p1, p0}, Lxh/a0;-><init>(Ljava/util/Map;)V

    .line 51
    .line 52
    .line 53
    return-object p1

    .line 54
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 55
    .line 56
    const-string p1, "No bottom sheet values provided!"

    .line 57
    .line 58
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0
.end method
