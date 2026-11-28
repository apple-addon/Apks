.class public final LN4/q$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LN4/q;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:I

.field public b:Z

.field public c:Z

.field public d:Z

.field public e:Z

.field public final f:Landroid/os/Bundle;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 2
    iput v0, p0, LN4/q$a;->a:I

    .line 3
    iput-boolean v0, p0, LN4/q$a;->b:Z

    return-void
.end method

.method public constructor <init>(LN4/q;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iget v0, p1, LN4/q;->a:I

    iput v0, p0, LN4/q$a;->a:I

    .line 6
    iget-boolean v0, p1, LN4/q;->c:Z

    iput-boolean v0, p0, LN4/q$a;->c:Z

    .line 7
    iget-boolean v0, p1, LN4/q;->d:Z

    iput-boolean v0, p0, LN4/q$a;->d:Z

    .line 8
    iget-boolean v0, p1, LN4/q;->b:Z

    iput-boolean v0, p0, LN4/q$a;->b:Z

    .line 9
    iget-boolean v0, p1, LN4/q;->e:Z

    iput-boolean v0, p0, LN4/q$a;->e:Z

    .line 10
    iget-object p1, p1, LN4/q;->f:Landroid/os/Bundle;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    move-object p1, v0

    :goto_0
    iput-object p1, p0, LN4/q$a;->f:Landroid/os/Bundle;

    return-void
.end method
