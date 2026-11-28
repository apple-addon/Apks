.class public final LQ0/a$e;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ0/a;->g(Lw1/y;Lp1/X0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/p<",
        "Ljava/lang/Integer;",
        "Lw1/y;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lp1/X0;

.field public final synthetic b:LQ0/a;


# direct methods
.method public constructor <init>(Lp1/X0;LQ0/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LQ0/a$e;->a:Lp1/X0;

    .line 2
    .line 3
    iput-object p2, p0, LQ0/a$e;->b:LQ0/a;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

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
    check-cast p2, Lw1/y;

    .line 8
    .line 9
    iget-object v0, p0, LQ0/a$e;->a:Lp1/X0;

    .line 10
    .line 11
    iget-object v0, v0, Lp1/X0;->b:LF/C;

    .line 12
    .line 13
    iget v1, p2, Lw1/y;->g:I

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LF/m;->a(I)Z

    .line 16
    .line 17
    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 20
    .line 21
    iget-object p0, p0, LQ0/a$e;->b:LQ0/a;

    .line 22
    .line 23
    invoke-virtual {p0, p1, p2}, LQ0/a;->h(ILw1/y;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, LQ0/a;->h:LPj/c;

    .line 27
    .line 28
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    .line 30
    invoke-interface {p0, p1}, LPj/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0
.end method
