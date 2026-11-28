.class public final LJ4/o1$c;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# instance fields
.field public final a:LJ4/m4;

.field public final b:LJ4/s4;

.field public final c:Lz3/F$a;

.field public final d:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "LJ4/f;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Landroid/os/Bundle;

.field public final f:LJ4/t4;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, LJ4/m4;->H:LJ4/m4;

    sget-object v1, LJ4/o4;->g:LJ4/o4;

    invoke-virtual {v0, v1}, LJ4/m4;->l(Lz3/M;)LJ4/m4;

    move-result-object v0

    iput-object v0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 3
    sget-object v0, LJ4/s4;->b:LJ4/s4;

    iput-object v0, p0, LJ4/o1$c;->b:LJ4/s4;

    .line 4
    sget-object v0, Lz3/F$a;->b:Lz3/F$a;

    iput-object v0, p0, LJ4/o1$c;->c:Lz3/F$a;

    .line 5
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 6
    iput-object v0, p0, LJ4/o1$c;->d:LUf/E;

    .line 7
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    iput-object v0, p0, LJ4/o1$c;->e:Landroid/os/Bundle;

    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, LJ4/o1$c;->f:LJ4/t4;

    return-void
.end method

.method public constructor <init>(LJ4/m4;LJ4/s4;Lz3/F$a;LUf/E;Landroid/os/Bundle;LJ4/t4;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJ4/m4;",
            "LJ4/s4;",
            "Lz3/F$a;",
            "LUf/E<",
            "LJ4/f;",
            ">;",
            "Landroid/os/Bundle;",
            "LJ4/t4;",
            ")V"
        }
    .end annotation

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p1, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 11
    iput-object p2, p0, LJ4/o1$c;->b:LJ4/s4;

    .line 12
    iput-object p3, p0, LJ4/o1$c;->c:Lz3/F$a;

    .line 13
    iput-object p4, p0, LJ4/o1$c;->d:LUf/E;

    if-nez p5, :cond_0

    .line 14
    sget-object p5, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    :cond_0
    iput-object p5, p0, LJ4/o1$c;->e:Landroid/os/Bundle;

    .line 15
    iput-object p6, p0, LJ4/o1$c;->f:LJ4/t4;

    return-void
.end method
