.class public final Lm6/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm6/c;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lm6/b$a;
    }
.end annotation


# instance fields
.field public final a:Lm6/d;

.field public final b:Li6/h;


# direct methods
.method public constructor <init>(Lm6/d;Li6/h;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lm6/b;->a:Lm6/d;

    .line 5
    .line 6
    iput-object p2, p0, Lm6/b;->b:Li6/h;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Lm6/b;->b:Li6/h;

    .line 2
    .line 3
    instance-of v1, v0, Li6/o;

    .line 4
    .line 5
    iget-object p0, p0, Lm6/b;->a:Lm6/d;

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    check-cast v0, Li6/o;

    .line 10
    .line 11
    iget-object v0, v0, Li6/o;->a:Landroid/graphics/drawable/Drawable;

    .line 12
    .line 13
    invoke-interface {p0, v0}, Lk6/a;->a(Landroid/graphics/drawable/Drawable;)V

    .line 14
    .line 15
    .line 16
    return-void

    .line 17
    :cond_0
    instance-of v1, v0, Li6/e;

    .line 18
    .line 19
    if-eqz v1, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    .line 23
    .line 24
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method
