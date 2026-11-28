.class public final LJ4/o1$d;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/o1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field public final a:LK4/x$d;

.field public final b:LK4/C;

.field public final c:LK4/z;

.field public final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LK4/A$g;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/lang/CharSequence;

.field public final f:I

.field public final g:I

.field public final h:Landroid/os/Bundle;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, LJ4/o1$d;->a:LK4/x$d;

    .line 3
    iput-object v0, p0, LJ4/o1$d;->b:LK4/C;

    .line 4
    iput-object v0, p0, LJ4/o1$d;->c:LK4/z;

    .line 5
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v1, p0, LJ4/o1$d;->d:Ljava/util/List;

    .line 6
    iput-object v0, p0, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    const/4 v0, 0x0

    .line 7
    iput v0, p0, LJ4/o1$d;->f:I

    .line 8
    iput v0, p0, LJ4/o1$d;->g:I

    .line 9
    sget-object v0, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    iput-object v0, p0, LJ4/o1$d;->h:Landroid/os/Bundle;

    return-void
.end method

.method public constructor <init>(LK4/x$d;LK4/C;LK4/z;Ljava/util/List;Ljava/lang/CharSequence;IILandroid/os/Bundle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LK4/x$d;",
            "LK4/C;",
            "LK4/z;",
            "Ljava/util/List<",
            "LK4/A$g;",
            ">;",
            "Ljava/lang/CharSequence;",
            "II",
            "Landroid/os/Bundle;",
            ")V"
        }
    .end annotation

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, LJ4/o1$d;->a:LK4/x$d;

    .line 12
    iput-object p2, p0, LJ4/o1$d;->b:LK4/C;

    .line 13
    iput-object p3, p0, LJ4/o1$d;->c:LK4/z;

    .line 14
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    check-cast p4, Ljava/util/List;

    iput-object p4, p0, LJ4/o1$d;->d:Ljava/util/List;

    .line 16
    iput-object p5, p0, LJ4/o1$d;->e:Ljava/lang/CharSequence;

    .line 17
    iput p6, p0, LJ4/o1$d;->f:I

    .line 18
    iput p7, p0, LJ4/o1$d;->g:I

    if-eqz p8, :cond_0

    goto :goto_0

    .line 19
    :cond_0
    sget-object p8, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    :goto_0
    iput-object p8, p0, LJ4/o1$d;->h:Landroid/os/Bundle;

    return-void
.end method
