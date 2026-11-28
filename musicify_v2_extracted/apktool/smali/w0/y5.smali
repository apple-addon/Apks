.class public final Lw0/y5;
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
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:LQ/k;

.field public final synthetic d:Lw0/u5;

.field public final synthetic e:LV0/f0;


# direct methods
.method public constructor <init>(ZZLQ/k;Lw0/u5;LV0/f0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lw0/y5;->a:Z

    .line 5
    .line 6
    iput-boolean p2, p0, Lw0/y5;->b:Z

    .line 7
    .line 8
    iput-object p3, p0, Lw0/y5;->c:LQ/k;

    .line 9
    .line 10
    iput-object p4, p0, Lw0/y5;->d:Lw0/u5;

    .line 11
    .line 12
    iput-object p5, p0, Lw0/y5;->e:LV0/f0;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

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
    and-int/lit8 p2, p1, 0x3

    .line 11
    .line 12
    const/4 v0, 0x2

    .line 13
    const/4 v1, 0x1

    .line 14
    if-eq p2, v0, :cond_0

    .line 15
    .line 16
    move p2, v1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    and-int/2addr p1, v1

    .line 20
    invoke-interface {v9, p1, p2}, Lz0/n;->s(IZ)Z

    .line 21
    .line 22
    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_1

    .line 25
    .line 26
    sget-object v0, Lw0/B5;->a:Lw0/B5;

    .line 27
    .line 28
    sget-object v4, LO0/i$a;->a:LO0/i$a;

    .line 29
    .line 30
    sget v7, Lw0/B5;->e:F

    .line 31
    .line 32
    sget v8, Lw0/B5;->d:F

    .line 33
    .line 34
    const v10, 0x6d80c00

    .line 35
    .line 36
    .line 37
    const/4 v11, 0x0

    .line 38
    iget-boolean v1, p0, Lw0/y5;->a:Z

    .line 39
    .line 40
    iget-boolean v2, p0, Lw0/y5;->b:Z

    .line 41
    .line 42
    iget-object v3, p0, Lw0/y5;->c:LQ/k;

    .line 43
    .line 44
    iget-object v5, p0, Lw0/y5;->d:Lw0/u5;

    .line 45
    .line 46
    iget-object v6, p0, Lw0/y5;->e:LV0/f0;

    .line 47
    .line 48
    invoke-virtual/range {v0 .. v11}, Lw0/B5;->a(ZZLQ/k;LO0/i$a;Lw0/u5;LV0/f0;FFLz0/n;II)V

    .line 49
    .line 50
    .line 51
    goto :goto_1

    .line 52
    :cond_1
    invoke-interface {v9}, Lz0/n;->I()V

    .line 53
    .line 54
    .line 55
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
