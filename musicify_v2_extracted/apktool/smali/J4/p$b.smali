.class public final LJ4/p$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LZf/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ4/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LZf/l<",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:Lk2/m;

.field public final b:LJ4/j2;

.field public c:Z


# direct methods
.method public constructor <init>(Lk2/m;LJ4/j2;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LJ4/p$b;->a:Lk2/m;

    .line 5
    .line 6
    iput-object p2, p0, LJ4/p$b;->b:LJ4/j2;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    iget-boolean p0, p0, LJ4/p$b;->c:Z

    .line 2
    .line 3
    if-nez p0, :cond_0

    .line 4
    .line 5
    new-instance p0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    const-string v0, "Failed to load bitmap: "

    .line 8
    .line 9
    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p1

    .line 16
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p0

    .line 23
    invoke-static {p0}, LC3/x;->g(Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    :cond_0
    return-void
.end method

.method public final onSuccess(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    .line 2
    .line 3
    iget-boolean v0, p0, LJ4/p$b;->c:Z

    .line 4
    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    iget-object v0, p0, LJ4/p$b;->a:Lk2/m;

    .line 8
    .line 9
    invoke-virtual {v0, p1}, Lk2/m;->e(Landroid/graphics/Bitmap;)V

    .line 10
    .line 11
    .line 12
    new-instance p1, LJ4/c2;

    .line 13
    .line 14
    invoke-virtual {v0}, Lk2/m;->a()Landroid/app/Notification;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-direct {p1, v0}, LJ4/c2;-><init>(Landroid/app/Notification;)V

    .line 19
    .line 20
    .line 21
    iget-object p0, p0, LJ4/p$b;->b:LJ4/j2;

    .line 22
    .line 23
    iget-object v0, p0, LJ4/j2;->a:LJ4/o2;

    .line 24
    .line 25
    new-instance v1, LJ4/m2;

    .line 26
    .line 27
    iget v2, p0, LJ4/j2;->b:I

    .line 28
    .line 29
    iget-object p0, p0, LJ4/j2;->c:LJ4/q2;

    .line 30
    .line 31
    invoke-direct {v1, v0, v2, p0, p1}, LJ4/m2;-><init>(LJ4/o2;ILJ4/q2;LJ4/c2;)V

    .line 32
    .line 33
    .line 34
    iget-object p0, v0, LJ4/o2;->e:LJ4/e2;

    .line 35
    .line 36
    invoke-virtual {p0, v1}, LJ4/e2;->execute(Ljava/lang/Runnable;)V

    .line 37
    .line 38
    .line 39
    :cond_0
    return-void
.end method
