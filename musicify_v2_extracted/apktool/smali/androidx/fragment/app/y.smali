.class public abstract Landroidx/fragment/app/y;
.super Landroidx/fragment/app/v;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/fragment/app/v;"
    }
.end annotation


# instance fields
.field public final a:Landroidx/fragment/app/t;

.field public final b:Landroidx/fragment/app/t;

.field public final c:Landroid/os/Handler;

.field public final d:Landroidx/fragment/app/H;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/t;)V
    .locals 2

    .line 1
    new-instance v0, Landroid/os/Handler;

    .line 2
    .line 3
    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    new-instance v1, Landroidx/fragment/app/H;

    .line 10
    .line 11
    invoke-direct {v1}, Landroidx/fragment/app/G;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object v1, p0, Landroidx/fragment/app/y;->d:Landroidx/fragment/app/H;

    .line 15
    .line 16
    iput-object p1, p0, Landroidx/fragment/app/y;->a:Landroidx/fragment/app/t;

    .line 17
    .line 18
    iput-object p1, p0, Landroidx/fragment/app/y;->b:Landroidx/fragment/app/t;

    .line 19
    .line 20
    iput-object v0, p0, Landroidx/fragment/app/y;->c:Landroid/os/Handler;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public abstract g(Ljava/io/PrintWriter;[Ljava/lang/String;)V
.end method

.method public abstract i()Landroidx/fragment/app/t;
.end method

.method public abstract j()Landroid/view/LayoutInflater;
.end method

.method public abstract k(Ljava/lang/String;)Z
.end method

.method public abstract l()V
.end method
