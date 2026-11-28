.class public final synthetic LI3/m;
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
    iput-object p1, p0, LI3/m;->a:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, LI3/i;

    .line 2
    .line 3
    iget-object p0, p0, LI3/m;->a:Landroid/content/Context;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LI3/i;-><init>(Landroid/content/Context;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
