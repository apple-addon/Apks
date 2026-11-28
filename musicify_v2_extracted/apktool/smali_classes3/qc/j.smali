.class public final Lqc/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/q;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/q<",
        "Lg3/k;",
        "Lz0/n;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z

.field public final synthetic d:Landroid/content/Intent;

.field public final synthetic e:Z

.field public final synthetic f:Lmc/O$c;

.field public final synthetic g:Z

.field public final synthetic h:Z

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;ZLandroid/content/Intent;ZLmc/O$c;ZZZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lqc/j;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lqc/j;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, Lqc/j;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lqc/j;->d:Landroid/content/Intent;

    .line 11
    .line 12
    iput-boolean p5, p0, Lqc/j;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lqc/j;->f:Lmc/O$c;

    .line 15
    .line 16
    iput-boolean p7, p0, Lqc/j;->g:Z

    .line 17
    .line 18
    iput-boolean p8, p0, Lqc/j;->h:Z

    .line 19
    .line 20
    iput-boolean p9, p0, Lqc/j;->j:Z

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    check-cast p1, Lg3/k;

    .line 2
    .line 3
    move-object v6, p2

    .line 4
    check-cast v6, Lz0/n;

    .line 5
    .line 6
    check-cast p3, Ljava/lang/Number;

    .line 7
    .line 8
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 9
    .line 10
    .line 11
    const-string p2, "$this$Column"

    .line 12
    .line 13
    invoke-static {p1, p2}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    sget-object p2, LX2/s$a;->a:LX2/s$a;

    .line 17
    .line 18
    invoke-static {p2}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 19
    .line 20
    .line 21
    move-result-object p3

    .line 22
    invoke-interface {p1, p3}, Lg3/k;->a(LX2/s;)LX2/s;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    iget-object p1, p0, Lqc/j;->d:Landroid/content/Intent;

    .line 27
    .line 28
    invoke-static {p1}, La3/n;->a(Landroid/content/Intent;)La3/m;

    .line 29
    .line 30
    .line 31
    move-result-object v5

    .line 32
    iget-object v0, p0, Lqc/j;->a:Ljava/lang/String;

    .line 33
    .line 34
    iget-object v1, p0, Lqc/j;->b:Ljava/lang/String;

    .line 35
    .line 36
    const/4 v2, 0x0

    .line 37
    iget-boolean v3, p0, Lqc/j;->c:Z

    .line 38
    .line 39
    const/16 v7, 0x180

    .line 40
    .line 41
    invoke-static/range {v0 .. v7}, Lqc/r;->a(Ljava/lang/String;Ljava/lang/String;ZZLX2/s;La3/m;Lz0/n;I)V

    .line 42
    .line 43
    .line 44
    invoke-static {p2}, Lg3/B;->c(LX2/s;)LX2/s;

    .line 45
    .line 46
    .line 47
    move-result-object v5

    .line 48
    iget-boolean v3, p0, Lqc/j;->h:Z

    .line 49
    .line 50
    iget-boolean v4, p0, Lqc/j;->j:Z

    .line 51
    .line 52
    iget-boolean v0, p0, Lqc/j;->e:Z

    .line 53
    .line 54
    iget-object v1, p0, Lqc/j;->f:Lmc/O$c;

    .line 55
    .line 56
    iget-boolean v2, p0, Lqc/j;->g:Z

    .line 57
    .line 58
    const/4 v7, 0x0

    .line 59
    invoke-static/range {v0 .. v7}, Lqc/r;->c(ZLmc/O$c;ZZZLX2/s;Lz0/n;I)V

    .line 60
    .line 61
    .line 62
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    .line 64
    return-object p0
.end method
