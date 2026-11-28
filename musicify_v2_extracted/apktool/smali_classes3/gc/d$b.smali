.class public final Lgc/d$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lgc/d;->k(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lgc/d$b;->a:Landroid/content/Context;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    .line 2
    invoke-static {p1}, Lja/u0;->m(Ljava/util/ArrayList;)V

    .line 3
    .line 4
    .line 5
    const p1, 0x7f0a09b7

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lgc/d$b;->a:Landroid/content/Context;

    .line 9
    .line 10
    invoke-static {p0, p1}, LM9/p;->a(Landroid/content/Context;I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method
