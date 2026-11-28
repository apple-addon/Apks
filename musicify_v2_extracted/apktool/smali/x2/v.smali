.class public final Lx2/v;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lx2/v$b;,
        Lx2/v$c;,
        Lx2/v$a;
    }
.end annotation


# instance fields
.field public final a:Lx2/v$b;


# direct methods
.method public constructor <init>(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lx2/v$b;

    .line 3
    invoke-direct {v0, p1}, Lx2/v$a;-><init>(Landroid/view/View;)V

    .line 4
    iput-object p1, v0, Lx2/v$b;->b:Landroid/view/View;

    .line 5
    iput-object v0, p0, Lx2/v;->a:Lx2/v$b;

    return-void
.end method

.method public constructor <init>(Landroid/view/WindowInsetsController;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v0, Lx2/v$b;

    const/4 v1, 0x0

    .line 8
    invoke-direct {v0, v1}, Lx2/v$a;-><init>(Landroid/view/View;)V

    .line 9
    iput-object p1, v0, Lx2/v$b;->c:Landroid/view/WindowInsetsController;

    .line 10
    iput-object v0, p0, Lx2/v;->a:Lx2/v$b;

    return-void
.end method
