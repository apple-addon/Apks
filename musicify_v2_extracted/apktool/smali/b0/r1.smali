.class public final synthetic Lb0/r1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:LE1/l;

.field public final synthetic b:LU5/V;

.field public final synthetic c:Lkotlin/jvm/internal/F;


# direct methods
.method public synthetic constructor <init>(LE1/l;LU5/V;Lkotlin/jvm/internal/F;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb0/r1;->a:LE1/l;

    .line 5
    .line 6
    iput-object p2, p0, Lb0/r1;->b:LU5/V;

    .line 7
    .line 8
    iput-object p3, p0, Lb0/r1;->c:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/util/List;

    .line 2
    .line 3
    iget-object v0, p0, Lb0/r1;->c:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    iget-object v0, v0, Lkotlin/jvm/internal/F;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, LE1/X;

    .line 8
    .line 9
    iget-object v1, p0, Lb0/r1;->a:LE1/l;

    .line 10
    .line 11
    invoke-virtual {v1, p1}, LE1/l;->a(Ljava/util/List;)LE1/L;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    invoke-virtual {v0, v1, p1}, LE1/X;->a(LE1/L;LE1/L;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    iget-object p0, p0, Lb0/r1;->b:LU5/V;

    .line 22
    .line 23
    invoke-virtual {p0, p1}, LU5/V;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    .line 28
    return-object p0
.end method
