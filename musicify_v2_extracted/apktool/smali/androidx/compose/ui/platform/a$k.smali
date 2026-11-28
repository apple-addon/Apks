.class public final Landroidx/compose/ui/platform/a$k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Li1/u;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/a;-><init>(Landroid/content/Context;Lei/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public a:Li1/t;

.field public final synthetic b:Landroidx/compose/ui/platform/a;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/compose/ui/platform/a$k;->b:Landroidx/compose/ui/platform/a;

    .line 5
    .line 6
    sget-object p0, Li1/t;->a:Li1/t$a;

    .line 7
    .line 8
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a()Li1/t;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/compose/ui/platform/a$k;->a:Li1/t;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b(Li1/t;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/a$k;->a:Li1/t;

    .line 2
    .line 3
    return-void
.end method

.method public final c(Li1/t;)V
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    sget-object p1, Li1/t;->a:Li1/t$a;

    .line 4
    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object p1, Li1/v;->a:Li1/b;

    .line 9
    .line 10
    :cond_0
    sget-object v0, Lp1/C;->a:Lp1/C;

    .line 11
    .line 12
    iget-object p0, p0, Landroidx/compose/ui/platform/a$k;->b:Landroidx/compose/ui/platform/a;

    .line 13
    .line 14
    invoke-virtual {v0, p0, p1}, Lp1/C;->a(Landroid/view/View;Li1/t;)V

    .line 15
    .line 16
    .line 17
    return-void
.end method
