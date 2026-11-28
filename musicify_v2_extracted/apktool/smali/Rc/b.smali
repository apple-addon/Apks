.class public final LRc/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIc/l;
.implements Lcom/google/android/gms/internal/measurement/L;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LRc/b;->a:Ljava/lang/Object;

    .line 4
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p1

    iput-object p1, p0, LRc/b;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, LRc/b;->a:Ljava/lang/Object;

    iput-object p2, p0, LRc/b;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/google/android/gms/internal/measurement/q;)Lcom/google/android/gms/internal/measurement/m2;
    .locals 1

    .line 1
    iget-object v0, p0, LRc/b;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, LRc/b;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast p0, Lcom/google/android/gms/internal/measurement/m2;

    .line 8
    .line 9
    invoke-virtual {p0, v0, p1}, Lcom/google/android/gms/internal/measurement/m2;->e(Ljava/lang/String;Lcom/google/android/gms/internal/measurement/q;)V

    .line 10
    .line 11
    .line 12
    return-object p0
.end method

.method public b(LIc/i;)LIc/c;
    .locals 0

    .line 1
    sget-object p0, LIc/c;->TRANSFORMED:LIc/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public c(Ljava/lang/Object;Ljava/io/File;LIc/i;)Z
    .locals 2

    .line 1
    check-cast p1, LKc/v;

    .line 2
    .line 3
    new-instance v0, LRc/e;

    .line 4
    .line 5
    invoke-interface {p1}, LKc/v;->get()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    .line 10
    .line 11
    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    iget-object v1, p0, LRc/b;->a:Ljava/lang/Object;

    .line 16
    .line 17
    check-cast v1, LLc/b;

    .line 18
    .line 19
    invoke-direct {v0, v1, p1}, LRc/e;-><init>(LLc/b;Landroid/graphics/Bitmap;)V

    .line 20
    .line 21
    .line 22
    iget-object p0, p0, LRc/b;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, LRc/c;

    .line 25
    .line 26
    invoke-virtual {p0, v0, p2, p3}, LRc/c;->c(Ljava/lang/Object;Ljava/io/File;LIc/i;)Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    return p0
.end method
