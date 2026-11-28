.class public Lc3/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LM2/f;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LM2/f<",
        "Lc3/a;",
        ">;"
    }
.end annotation


# instance fields
.field public final a:LM2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/f<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field public final b:LM2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM2/f<",
            "Lb3/b;",
            ">;"
        }
    .end annotation
.end field

.field public c:Ljava/lang/String;


# direct methods
.method public constructor <init>(LM2/f;LM2/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LM2/f<",
            "Landroid/graphics/Bitmap;",
            ">;",
            "LM2/f<",
            "Lb3/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lc3/d;->a:LM2/f;

    .line 5
    .line 6
    iput-object p2, p0, Lc3/d;->b:LM2/f;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;Ljava/io/OutputStream;)Z
    .locals 0

    .line 1
    check-cast p1, LO2/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lc3/d;->b(LO2/l;Ljava/io/OutputStream;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(LO2/l;Ljava/io/OutputStream;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO2/l<",
            "Lc3/a;",
            ">;",
            "Ljava/io/OutputStream;",
            ")Z"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, LO2/l;->get()Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lc3/a;

    .line 6
    .line 7
    invoke-virtual {p1}, Lc3/a;->a()LO2/l;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object p1, p0, Lc3/d;->a:LM2/f;

    .line 14
    .line 15
    invoke-interface {p1, v0, p2}, LM2/b;->a(Ljava/lang/Object;Ljava/io/OutputStream;)Z

    .line 16
    .line 17
    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    iget-object v0, p0, Lc3/d;->b:LM2/f;

    .line 21
    .line 22
    invoke-virtual {p1}, Lc3/a;->b()LO2/l;

    .line 23
    .line 24
    .line 25
    move-result-object p1

    .line 26
    invoke-interface {v0, p1, p2}, LM2/b;->a(Ljava/lang/Object;Ljava/io/OutputStream;)Z

    .line 27
    .line 28
    .line 29
    move-result p1

    .line 30
    return p1
.end method

.method public getId()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lc3/d;->c:Ljava/lang/String;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 6
    .line 7
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 8
    .line 9
    .line 10
    iget-object v1, p0, Lc3/d;->a:LM2/f;

    .line 11
    .line 12
    invoke-interface {v1}, LM2/b;->getId()Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object v1

    .line 16
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    iget-object v1, p0, Lc3/d;->b:LM2/f;

    .line 20
    .line 21
    invoke-interface {v1}, LM2/b;->getId()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iput-object v0, p0, Lc3/d;->c:Ljava/lang/String;

    .line 33
    .line 34
    :cond_0
    iget-object v0, p0, Lc3/d;->c:Ljava/lang/String;

    .line 35
    .line 36
    return-object v0
.end method
