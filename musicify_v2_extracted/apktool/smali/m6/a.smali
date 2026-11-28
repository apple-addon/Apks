.class public final Lm6/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm6/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm6/a$a;
    }
.end annotation


# instance fields
.field public final a:Lm6/d;

.field public final b:Li6/h;

.field public final c:I


# direct methods
.method public constructor <init>(Lm6/d;Li6/h;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm6/a;->a:Lm6/d;

    .line 5
    .line 6
    iput-object p2, p0, Lm6/a;->b:Li6/h;

    .line 7
    .line 8
    iput p3, p0, Lm6/a;->c:I

    .line 9
    .line 10
    if-lez p3, :cond_0

    .line 11
    .line 12
    return-void

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 14
    .line 15
    const-string p1, "durationMillis must be > 0."

    .line 16
    .line 17
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    throw p0
.end method


# virtual methods
.method public final a()V
    .locals 9

    .line 1
    new-instance v0, Lb6/a;

    .line 2
    .line 3
    iget-object v6, p0, Lm6/a;->a:Lm6/d;

    .line 4
    .line 5
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    iget-object v7, p0, Lm6/a;->b:Li6/h;

    .line 9
    .line 10
    invoke-virtual {v7}, Li6/h;->a()Landroid/graphics/drawable/Drawable;

    .line 11
    .line 12
    .line 13
    move-result-object v2

    .line 14
    invoke-virtual {v7}, Li6/h;->b()Li6/g;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    iget-object v3, v1, Li6/g;->x:Lj6/f;

    .line 19
    .line 20
    instance-of v8, v7, Li6/o;

    .line 21
    .line 22
    if-eqz v8, :cond_1

    .line 23
    .line 24
    move-object v1, v7

    .line 25
    check-cast v1, Li6/o;

    .line 26
    .line 27
    iget-boolean v1, v1, Li6/o;->g:Z

    .line 28
    .line 29
    if-nez v1, :cond_0

    .line 30
    .line 31
    goto :goto_1

    .line 32
    :cond_0
    const/4 v1, 0x0

    .line 33
    :goto_0
    move v5, v1

    .line 34
    goto :goto_2

    .line 35
    :cond_1
    :goto_1
    const/4 v1, 0x1

    .line 36
    goto :goto_0

    .line 37
    :goto_2
    iget v4, p0, Lm6/a;->c:I

    .line 38
    .line 39
    const/4 v1, 0x0

    .line 40
    invoke-direct/range {v0 .. v5}, Lb6/a;-><init>(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Lj6/f;IZ)V

    .line 41
    .line 42
    .line 43
    if-eqz v8, :cond_2

    .line 44
    .line 45
    invoke-interface {v6, v0}, Lk6/a;->a(Landroid/graphics/drawable/Drawable;)V

    .line 46
    .line 47
    .line 48
    return-void

    .line 49
    :cond_2
    instance-of p0, v7, Li6/e;

    .line 50
    .line 51
    return-void
.end method
