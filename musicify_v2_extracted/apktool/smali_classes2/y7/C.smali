.class public final Ly7/C;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# annotations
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
.field public final synthetic a:LD7/h;

.field public final synthetic b:LD7/u;

.field public final synthetic c:Ly7/F;

.field public final synthetic d:LSb/z5;

.field public final synthetic e:Z

.field public final synthetic f:LSb/B5;

.field public final synthetic g:Loi/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/l<",
            "Ly7/H;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LD7/h;LD7/u;Ly7/F;LSb/z5;ZLSb/B5;Loi/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD7/h;",
            "LD7/u;",
            "Ly7/F;",
            "LSb/z5;",
            "Z",
            "LSb/B5;",
            "Loi/l<",
            "-",
            "Ly7/H;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ly7/C;->a:LD7/h;

    .line 5
    .line 6
    iput-object p2, p0, Ly7/C;->b:LD7/u;

    .line 7
    .line 8
    iput-object p3, p0, Ly7/C;->c:Ly7/F;

    .line 9
    .line 10
    iput-object p4, p0, Ly7/C;->d:LSb/z5;

    .line 11
    .line 12
    iput-boolean p5, p0, Ly7/C;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Ly7/C;->f:LSb/B5;

    .line 15
    .line 16
    iput-object p7, p0, Ly7/C;->g:Loi/l;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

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
    invoke-interface {v8}, Lz0/n;->j()Z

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
    invoke-interface {v8}, Lz0/n;->I()V

    .line 23
    .line 24
    .line 25
    goto :goto_1

    .line 26
    :cond_1
    :goto_0
    iget-object p1, p0, Ly7/C;->f:LSb/B5;

    .line 27
    .line 28
    invoke-interface {p1}, LSb/B5;->a()Z

    .line 29
    .line 30
    .line 31
    move-result v6

    .line 32
    iget-object v4, p0, Ly7/C;->d:LSb/z5;

    .line 33
    .line 34
    const/4 v9, 0x0

    .line 35
    const/4 v0, 0x0

    .line 36
    iget-object v1, p0, Ly7/C;->a:LD7/h;

    .line 37
    .line 38
    iget-object v2, p0, Ly7/C;->b:LD7/u;

    .line 39
    .line 40
    iget-object v3, p0, Ly7/C;->c:Ly7/F;

    .line 41
    .line 42
    iget-boolean v5, p0, Ly7/C;->e:Z

    .line 43
    .line 44
    iget-object v7, p0, Ly7/C;->g:Loi/l;

    .line 45
    .line 46
    invoke-static/range {v0 .. v9}, Ly7/E;->d(LO0/i;LD7/h;LD7/u;Ly7/F;LSb/z5;ZZLoi/l;Lz0/n;I)V

    .line 47
    .line 48
    .line 49
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0
.end method
