.class public final LXc/g$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LXc/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LXc/g;->a(Landroid/content/Context;Lcom/bumptech/glide/c;Landroidx/lifecycle/u;Landroidx/fragment/app/G;Z)Lcom/bumptech/glide/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroidx/lifecycle/u;

.field public final synthetic b:LXc/g;


# direct methods
.method public constructor <init>(LXc/g;Landroidx/lifecycle/u;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LXc/g$a;->b:LXc/g;

    .line 5
    .line 6
    iput-object p2, p0, LXc/g$a;->a:Landroidx/lifecycle/u;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    .line 1
    return-void
.end method

.method public final k()V
    .locals 0

    .line 1
    return-void
.end method

.method public final onDestroy()V
    .locals 1

    .line 1
    iget-object v0, p0, LXc/g$a;->b:LXc/g;

    .line 2
    .line 3
    iget-object v0, v0, LXc/g;->a:Ljava/util/HashMap;

    .line 4
    .line 5
    iget-object p0, p0, LXc/g$a;->a:Landroidx/lifecycle/u;

    .line 6
    .line 7
    invoke-virtual {v0, p0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    return-void
.end method
