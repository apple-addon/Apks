.class public final LY5/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lk6/a;


# instance fields
.field public final synthetic a:LY5/b;


# direct methods
.method public constructor <init>(LY5/b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LY5/c;->a:LY5/b;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    .line 1
    return-void
.end method

.method public final b(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    new-instance v0, LY5/b$b$c;

    .line 2
    .line 3
    iget-object p0, p0, LY5/c;->a:LY5/b;

    .line 4
    .line 5
    if-eqz p1, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0, p1}, LY5/b;->j(Landroid/graphics/drawable/Drawable;)LZ0/c;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p1, 0x0

    .line 13
    :goto_0
    invoke-direct {v0, p1}, LY5/b$b$c;-><init>(LZ0/c;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, v0}, LY5/b;->k(LY5/b$b;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method
