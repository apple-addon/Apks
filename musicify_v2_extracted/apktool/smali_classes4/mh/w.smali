.class public final Lmh/w;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:LM0/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LM0/q<",
            "Lmh/g;",
            ">;"
        }
    .end annotation
.end field

.field public final b:Lz0/C0;


# direct methods
.method public constructor <init>()V
    .locals 2

    .line 5
    sget v0, Lmh/i;->a:F

    .line 6
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 7
    :goto_0
    invoke-direct {p0, v0}, Lmh/w;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, LM0/q;

    invoke-direct {v0}, LM0/q;-><init>()V

    .line 3
    iput-object v0, p0, Lmh/w;->a:LM0/q;

    .line 4
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {p1}, LC4/f;->h(Ljava/lang/Object;)Lz0/C0;

    move-result-object p1

    iput-object p1, p0, Lmh/w;->b:Lz0/C0;

    return-void
.end method
