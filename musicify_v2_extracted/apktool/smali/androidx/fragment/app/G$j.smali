.class public final Landroidx/fragment/app/G$j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lh/b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/G;->c(Landroidx/fragment/app/y;Landroidx/fragment/app/v;Landroidx/fragment/app/o;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lh/b<",
        "Lh/a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Landroidx/fragment/app/G;


# direct methods
.method public constructor <init>(Landroidx/fragment/app/G;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/G$j;->a:Landroidx/fragment/app/G;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final c(Ljava/lang/Object;)V
    .locals 2

    .line 1
    check-cast p1, Lh/a;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/fragment/app/G$j;->a:Landroidx/fragment/app/G;

    .line 4
    .line 5
    iget-object v0, p0, Landroidx/fragment/app/G;->E:Ljava/util/ArrayDeque;

    .line 6
    .line 7
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Landroidx/fragment/app/G$n;

    .line 12
    .line 13
    if-nez v0, :cond_0

    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v1, v0, Landroidx/fragment/app/G$n;->a:Ljava/lang/String;

    .line 17
    .line 18
    iget-object p0, p0, Landroidx/fragment/app/G;->c:Landroidx/fragment/app/Q;

    .line 19
    .line 20
    invoke-virtual {p0, v1}, Landroidx/fragment/app/Q;->c(Ljava/lang/String;)Landroidx/fragment/app/o;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    if-nez p0, :cond_1

    .line 25
    .line 26
    :goto_0
    return-void

    .line 27
    :cond_1
    iget v1, p1, Lh/a;->a:I

    .line 28
    .line 29
    iget v0, v0, Landroidx/fragment/app/G$n;->b:I

    .line 30
    .line 31
    iget-object p1, p1, Lh/a;->b:Landroid/content/Intent;

    .line 32
    .line 33
    invoke-virtual {p0, v0, v1, p1}, Landroidx/fragment/app/o;->onActivityResult(IILandroid/content/Intent;)V

    .line 34
    .line 35
    .line 36
    return-void
.end method
