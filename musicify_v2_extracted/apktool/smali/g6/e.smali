.class public final Lg6/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lg6/g;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg6/e$a;
    }
.end annotation


# instance fields
.field public final a:Lg6/h;

.field public final b:Lg6/e$b;


# direct methods
.method public constructor <init>(ILg6/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, Lg6/e;->a:Lg6/h;

    .line 5
    .line 6
    new-instance p2, Lg6/e$b;

    .line 7
    .line 8
    invoke-direct {p2, p1, p0}, Lg6/e$b;-><init>(ILg6/e;)V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Lg6/e;->b:Lg6/e$b;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 1

    .line 1
    const/16 v0, 0x28

    .line 2
    .line 3
    if-lt p1, v0, :cond_0

    .line 4
    .line 5
    const/4 p1, -0x1

    .line 6
    iget-object p0, p0, Lg6/e;->b:Lg6/e$b;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, LF/w;->i(I)V

    .line 9
    .line 10
    .line 11
    return-void

    .line 12
    :cond_0
    const/16 v0, 0xa

    .line 13
    .line 14
    if-gt v0, p1, :cond_1

    .line 15
    .line 16
    const/16 v0, 0x14

    .line 17
    .line 18
    if-ge p1, v0, :cond_1

    .line 19
    .line 20
    iget-object p0, p0, Lg6/e;->b:Lg6/e$b;

    .line 21
    .line 22
    iget-object p1, p0, LF/w;->c:LG/b;

    .line 23
    .line 24
    monitor-enter p1

    .line 25
    :try_start_0
    iget v0, p0, LF/w;->d:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    monitor-exit p1

    .line 28
    div-int/lit8 v0, v0, 0x2

    .line 29
    .line 30
    invoke-virtual {p0, v0}, LF/w;->i(I)V

    .line 31
    .line 32
    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p0

    .line 35
    monitor-exit p1

    .line 36
    throw p0

    .line 37
    :cond_1
    return-void
.end method

.method public final b(Lg6/b$a;)Lg6/b$b;
    .locals 1

    .line 1
    iget-object p0, p0, Lg6/e;->b:Lg6/e$b;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LF/w;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Lg6/e$a;

    .line 8
    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    new-instance p1, Lg6/b$b;

    .line 12
    .line 13
    iget-object v0, p0, Lg6/e$a;->a:Landroid/graphics/Bitmap;

    .line 14
    .line 15
    iget-object p0, p0, Lg6/e$a;->b:Ljava/util/Map;

    .line 16
    .line 17
    invoke-direct {p1, v0, p0}, Lg6/b$b;-><init>(Landroid/graphics/Bitmap;Ljava/util/Map;)V

    .line 18
    .line 19
    .line 20
    return-object p1

    .line 21
    :cond_0
    const/4 p0, 0x0

    .line 22
    return-object p0
.end method

.method public final c(Lg6/b$a;Landroid/graphics/Bitmap;Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lg6/b$a;",
            "Landroid/graphics/Bitmap;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Ln6/a;->a(Landroid/graphics/Bitmap;)I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lg6/e;->b:Lg6/e$b;

    .line 6
    .line 7
    iget-object v2, v1, LF/w;->c:LG/b;

    .line 8
    .line 9
    monitor-enter v2

    .line 10
    :try_start_0
    iget v1, v1, LF/w;->a:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    .line 12
    monitor-exit v2

    .line 13
    if-gt v0, v1, :cond_0

    .line 14
    .line 15
    iget-object p0, p0, Lg6/e;->b:Lg6/e$b;

    .line 16
    .line 17
    new-instance v1, Lg6/e$a;

    .line 18
    .line 19
    invoke-direct {v1, p2, p3, v0}, Lg6/e$a;-><init>(Landroid/graphics/Bitmap;Ljava/util/Map;I)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0, p1, v1}, LF/w;->d(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    return-void

    .line 26
    :cond_0
    iget-object v1, p0, Lg6/e;->b:Lg6/e$b;

    .line 27
    .line 28
    invoke-virtual {v1, p1}, LF/w;->e(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    .line 30
    .line 31
    iget-object p0, p0, Lg6/e;->a:Lg6/h;

    .line 32
    .line 33
    invoke-interface {p0, p1, p2, p3, v0}, Lg6/h;->c(Lg6/b$a;Landroid/graphics/Bitmap;Ljava/util/Map;I)V

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    monitor-exit v2

    .line 39
    throw p0
.end method
