.class public final synthetic LI3/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LTf/r;


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LI3/n;->a:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 3

    .line 1
    new-instance v0, LR3/n;

    .line 2
    .line 3
    new-instance v1, LZ3/k;

    .line 4
    .line 5
    invoke-direct {v1}, LZ3/k;-><init>()V

    .line 6
    .line 7
    .line 8
    new-instance v2, LF3/o$a;

    .line 9
    .line 10
    iget-object p0, p0, LI3/n;->a:Landroid/content/Context;

    .line 11
    .line 12
    invoke-direct {v2, p0}, LF3/o$a;-><init>(Landroid/content/Context;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {v0, v2, v1}, LR3/n;-><init>(LF3/f$a;LZ3/k;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method
