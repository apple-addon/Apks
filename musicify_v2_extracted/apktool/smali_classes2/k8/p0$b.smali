.class public final Lk8/p0$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lk8/p0;->b(LS/A;Lj8/x;LN8/q;Loi/l;Loi/a;LO1/f;Lz0/n;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/p<",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LS/A;

.field public final synthetic b:Lz0/t0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lz0/t0<",
            "Lj8/x;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic c:Lw0/p1;

.field public final synthetic d:LU/L;


# direct methods
.method public constructor <init>(LS/A;Lz0/t0;Lw0/p1;LU/L;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lk8/p0$b;->a:LS/A;

    .line 5
    .line 6
    iput-object p2, p0, Lk8/p0$b;->b:Lz0/t0;

    .line 7
    .line 8
    iput-object p3, p0, Lk8/p0$b;->c:Lw0/p1;

    .line 9
    .line 10
    iput-object p4, p0, Lk8/p0$b;->d:LU/L;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    move-object v4, p1

    .line 2
    check-cast v4, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Number;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    and-int/lit8 p1, p1, 0x3

    .line 11
    .line 12
    const/4 p2, 0x2

    .line 13
    if-ne p1, p2, :cond_1

    .line 14
    .line 15
    invoke-interface {v4}, Lz0/n;->j()Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    if-nez p1, :cond_0

    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-interface {v4}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object v1, p0, Lk8/p0$b;->b:Lz0/t0;

    .line 27
    .line 28
    iget-object v2, p0, Lk8/p0$b;->c:Lw0/p1;

    .line 29
    .line 30
    iget-object v3, p0, Lk8/p0$b;->d:LU/L;

    .line 31
    .line 32
    const/16 v5, 0x30

    .line 33
    .line 34
    iget-object v0, p0, Lk8/p0$b;->a:LS/A;

    .line 35
    .line 36
    invoke-static/range {v0 .. v5}, Lk8/d0;->a(LS/A;Lz0/t0;Lw0/p1;LU/L;Lz0/n;I)V

    .line 37
    .line 38
    .line 39
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 40
    .line 41
    return-object p0
.end method
