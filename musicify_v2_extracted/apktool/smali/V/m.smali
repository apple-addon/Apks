.class public final LV/m;
.super LW/r;
.source "MusicApp"

# interfaces
.implements LV/M;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LW/r<",
        "LV/i;",
        ">;",
        "LV/M;"
    }
.end annotation


# static fields
.field public static final d:LV/l;


# instance fields
.field public final a:LV/S;

.field public final b:LW/y0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LW/y0<",
            "LV/i;",
            ">;"
        }
    .end annotation
.end field

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LV/l;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LV/m;->d:LV/l;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>(Loi/l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/l<",
            "-",
            "LV/M;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, LW/r;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LV/S;

    .line 5
    .line 6
    invoke-direct {v0, p0}, LV/S;-><init>(LV/m;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LV/m;->a:LV/S;

    .line 10
    .line 11
    new-instance v0, LW/y0;

    .line 12
    .line 13
    invoke-direct {v0}, LW/y0;-><init>()V

    .line 14
    .line 15
    .line 16
    iput-object v0, p0, LV/m;->b:LW/y0;

    .line 17
    .line 18
    invoke-interface {p1, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Loi/l;LH0/h;)V
    .locals 4

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    new-instance v0, LD0/b;

    .line 4
    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-direct {v0, p1, v1}, LD0/b;-><init>(Ljava/lang/Object;I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    :goto_0
    new-instance p1, LV/j;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    invoke-direct {p1, p2, v1}, LV/j;-><init>(Ljava/lang/Object;I)V

    .line 15
    .line 16
    .line 17
    new-instance p2, LO4/x;

    .line 18
    .line 19
    const/4 v1, 0x3

    .line 20
    invoke-direct {p2, v1}, LO4/x;-><init>(I)V

    .line 21
    .line 22
    .line 23
    new-instance v1, LV/k;

    .line 24
    .line 25
    invoke-direct {v1, p3}, LV/k;-><init>(LH0/h;)V

    .line 26
    .line 27
    .line 28
    new-instance p3, LH0/h;

    .line 29
    .line 30
    const v2, -0x116221cb

    .line 31
    .line 32
    .line 33
    const/4 v3, 0x1

    .line 34
    invoke-direct {p3, v2, v1, v3}, LH0/h;-><init>(ILjava/lang/Object;Z)V

    .line 35
    .line 36
    .line 37
    new-instance v1, LV/i;

    .line 38
    .line 39
    invoke-direct {v1, v0, p1, p2, p3}, LV/i;-><init>(Loi/l;Loi/p;Loi/l;LH0/h;)V

    .line 40
    .line 41
    .line 42
    iget-object p1, p0, LV/m;->b:LW/y0;

    .line 43
    .line 44
    invoke-virtual {p1, v3, v1}, LW/y0;->a(ILW/r$a;)V

    .line 45
    .line 46
    .line 47
    iput-boolean v3, p0, LV/m;->c:Z

    .line 48
    .line 49
    return-void
.end method

.method public final h(ILoi/l;Loi/p;Loi/l;LH0/h;)V
    .locals 2

    .line 1
    new-instance v0, LV/i;

    .line 2
    .line 3
    if-nez p3, :cond_0

    .line 4
    .line 5
    sget-object v1, LV/m;->d:LV/l;

    .line 6
    .line 7
    goto :goto_0

    .line 8
    :cond_0
    move-object v1, p3

    .line 9
    :goto_0
    invoke-direct {v0, p2, v1, p4, p5}, LV/i;-><init>(Loi/l;Loi/p;Loi/l;LH0/h;)V

    .line 10
    .line 11
    .line 12
    iget-object p2, p0, LV/m;->b:LW/y0;

    .line 13
    .line 14
    invoke-virtual {p2, p1, v0}, LW/y0;->a(ILW/r$a;)V

    .line 15
    .line 16
    .line 17
    if-eqz p3, :cond_1

    .line 18
    .line 19
    const/4 p1, 0x1

    .line 20
    iput-boolean p1, p0, LV/m;->c:Z

    .line 21
    .line 22
    :cond_1
    return-void
.end method

.method public final i()LW/y0;
    .locals 0

    .line 1
    iget-object p0, p0, LV/m;->b:LW/y0;

    .line 2
    .line 3
    return-object p0
.end method
