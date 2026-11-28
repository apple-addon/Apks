.class public final LS5/p;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LS5/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS5/i<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public final c:LS5/c;

.field public final d:LS5/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS5/i<",
            "LQ5/f;",
            ">;"
        }
    .end annotation
.end field

.field public final e:LS5/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LS5/i<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    const/4 p0, 0x0

    throw p0
.end method

.method public constructor <init>(Landroid/content/Context;LV5/c;)V
    .locals 6

    .line 1
    new-instance v0, LS5/a;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "getApplicationContext(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {v0, v1, p2}, LS5/f;-><init>(Landroid/content/Context;LV5/c;)V

    .line 3
    new-instance v1, LS5/c;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-direct {v1, v3, p2}, LS5/f;-><init>(Landroid/content/Context;LV5/c;)V

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-static {v3, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    sget v4, LS5/m;->a:I

    .line 6
    new-instance v4, LS5/l;

    invoke-direct {v4, v3, p2}, LS5/l;-><init>(Landroid/content/Context;LV5/c;)V

    .line 7
    new-instance v3, LS5/n;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    invoke-static {v5, v2}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-direct {v3, v5, p2}, LS5/f;-><init>(Landroid/content/Context;LV5/c;)V

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, LS5/p;->a:Landroid/content/Context;

    .line 11
    iput-object v0, p0, LS5/p;->b:LS5/i;

    .line 12
    iput-object v1, p0, LS5/p;->c:LS5/c;

    .line 13
    iput-object v4, p0, LS5/p;->d:LS5/i;

    .line 14
    iput-object v3, p0, LS5/p;->e:LS5/i;

    return-void
.end method
