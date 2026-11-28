.class public final LN4/q;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LN4/q$a;
    }
.end annotation


# instance fields
.field public final a:I

.field public final b:Z

.field public final c:Z

.field public final d:Z

.field public final e:Z

.field public final f:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(LN4/q$a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iget v0, p1, LN4/q$a;->a:I

    .line 5
    .line 6
    iput v0, p0, LN4/q;->a:I

    .line 7
    .line 8
    iget-boolean v0, p1, LN4/q$a;->b:Z

    .line 9
    .line 10
    iput-boolean v0, p0, LN4/q;->b:Z

    .line 11
    .line 12
    iget-boolean v0, p1, LN4/q$a;->c:Z

    .line 13
    .line 14
    iput-boolean v0, p0, LN4/q;->c:Z

    .line 15
    .line 16
    iget-boolean v0, p1, LN4/q$a;->d:Z

    .line 17
    .line 18
    iput-boolean v0, p0, LN4/q;->d:Z

    .line 19
    .line 20
    iget-boolean v0, p1, LN4/q$a;->e:Z

    .line 21
    .line 22
    iput-boolean v0, p0, LN4/q;->e:Z

    .line 23
    .line 24
    iget-object p1, p1, LN4/q$a;->f:Landroid/os/Bundle;

    .line 25
    .line 26
    if-nez p1, :cond_0

    .line 27
    .line 28
    sget-object p1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    .line 29
    .line 30
    goto :goto_0

    .line 31
    :cond_0
    new-instance v0, Landroid/os/Bundle;

    .line 32
    .line 33
    invoke-direct {v0, p1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    .line 34
    .line 35
    .line 36
    move-object p1, v0

    .line 37
    :goto_0
    iput-object p1, p0, LN4/q;->f:Landroid/os/Bundle;

    .line 38
    .line 39
    return-void
.end method
