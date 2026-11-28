.class public final Lg6/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lg6/b;


# instance fields
.field public final a:Lg6/g;

.field public final b:Lg6/h;


# direct methods
.method public constructor <init>(Lg6/g;Lg6/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lg6/d;->a:Lg6/g;

    .line 5
    .line 6
    iput-object p2, p0, Lg6/d;->b:Lg6/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lg6/d;->a:Lg6/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg6/g;->a(I)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lg6/d;->b:Lg6/h;

    .line 7
    .line 8
    invoke-interface {p0, p1}, Lg6/h;->a(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public final b(Lg6/b$a;)Lg6/b$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lg6/d;->a:Lg6/g;

    .line 2
    .line 3
    invoke-interface {v0, p1}, Lg6/g;->b(Lg6/b$a;)Lg6/b$b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object p0, p0, Lg6/d;->b:Lg6/h;

    .line 10
    .line 11
    invoke-interface {p0, p1}, Lg6/h;->b(Lg6/b$a;)Lg6/b$b;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    return-object v0
.end method

.method public final c(Lg6/b$a;Lg6/b$b;)V
    .locals 2

    .line 1
    iget-object v0, p1, Lg6/b$a;->b:Ljava/util/Map;

    .line 2
    .line 3
    invoke-static {v0}, Ln6/b;->b(Ljava/util/Map;)Ljava/util/Map;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lg6/b$a;

    .line 8
    .line 9
    iget-object p1, p1, Lg6/b$a;->a:Ljava/lang/String;

    .line 10
    .line 11
    invoke-direct {v1, p1, v0}, Lg6/b$a;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    .line 12
    .line 13
    .line 14
    iget-object p1, p2, Lg6/b$b;->a:Landroid/graphics/Bitmap;

    .line 15
    .line 16
    iget-object p2, p2, Lg6/b$b;->b:Ljava/util/Map;

    .line 17
    .line 18
    invoke-static {p2}, Ln6/b;->b(Ljava/util/Map;)Ljava/util/Map;

    .line 19
    .line 20
    .line 21
    move-result-object p2

    .line 22
    iget-object p0, p0, Lg6/d;->a:Lg6/g;

    .line 23
    .line 24
    invoke-interface {p0, v1, p1, p2}, Lg6/g;->c(Lg6/b$a;Landroid/graphics/Bitmap;Ljava/util/Map;)V

    .line 25
    .line 26
    .line 27
    return-void
.end method
