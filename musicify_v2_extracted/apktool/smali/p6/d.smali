.class public final Lp6/d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp6/d$a;
    }
.end annotation


# instance fields
.field public final a:Lcom/airbnb/epoxy/f;

.field public final b:Ljava/util/LinkedHashMap;


# direct methods
.method public constructor <init>(Lcom/airbnb/epoxy/f;)V
    .locals 2

    .line 1
    const-string v0, "adapter"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "errorHandler"

    .line 7
    .line 8
    const/4 v1, 0x0

    .line 9
    invoke-static {v1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, Lp6/d;->a:Lcom/airbnb/epoxy/f;

    .line 16
    .line 17
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 18
    .line 19
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 20
    .line 21
    .line 22
    iput-object p1, p0, Lp6/d;->b:Ljava/util/LinkedHashMap;

    .line 23
    .line 24
    return-void
.end method


# virtual methods
.method public final a(Lp6/a;Lcom/airbnb/epoxy/w;I)Lp6/d$a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/airbnb/epoxy/w<",
            "*>;>(",
            "Lp6/a<",
            "TT;**>;TT;I)",
            "Lp6/d$a;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, Lp6/d;->a:Lcom/airbnb/epoxy/f;

    .line 2
    .line 3
    iget p1, p0, Lcom/airbnb/epoxy/f;->d:I

    .line 4
    .line 5
    const/4 v0, 0x1

    .line 6
    if-le p1, v0, :cond_0

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/airbnb/epoxy/f;->d()I

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    invoke-virtual {p2, p1, p3, p0}, Lcom/airbnb/epoxy/w;->z(III)I

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    :cond_0
    new-instance p0, Lp6/d$a;

    .line 17
    .line 18
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    invoke-virtual {p2}, Lcom/airbnb/epoxy/w;->n()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    invoke-direct {p0, v0, p2, p1}, Lp6/d$a;-><init>(IILjava/lang/Class;)V

    .line 27
    .line 28
    .line 29
    return-object p0
.end method
