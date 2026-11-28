.class public final Lcb/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Ldb/a;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:I

.field public final synthetic c:Ldb/a;


# direct methods
.method public constructor <init>(LM0/q;ILdb/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM0/q<",
            "Ldb/a;",
            ">;I",
            "Ldb/a;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/d0;->a:LM0/q;

    .line 5
    .line 6
    iput p2, p0, Lcb/d0;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcb/d0;->c:Ldb/a;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    .line 1
    iget-object v0, p0, Lcb/d0;->c:Ldb/a;

    .line 2
    .line 3
    iget-boolean v1, v0, Ldb/a;->e:Z

    .line 4
    .line 5
    xor-int/lit8 v6, v1, 0x1

    .line 6
    .line 7
    const-string v1, "id"

    .line 8
    .line 9
    iget-object v3, v0, Ldb/a;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-static {v3, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    const-string v1, "title"

    .line 15
    .line 16
    iget-object v4, v0, Ldb/a;->b:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v4, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    new-instance v2, Ldb/a;

    .line 22
    .line 23
    iget-object v5, v0, Ldb/a;->c:Ljava/lang/String;

    .line 24
    .line 25
    iget-object v7, v0, Ldb/a;->d:Ljava/lang/String;

    .line 26
    .line 27
    invoke-direct/range {v2 .. v7}, Ldb/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V

    .line 28
    .line 29
    .line 30
    iget-object v0, p0, Lcb/d0;->a:LM0/q;

    .line 31
    .line 32
    iget p0, p0, Lcb/d0;->b:I

    .line 33
    .line 34
    invoke-virtual {v0, p0, v2}, LM0/q;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 38
    .line 39
    return-object p0
.end method
