.class public final Landroidx/fragment/app/G$o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroidx/fragment/app/M;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "o"
.end annotation


# instance fields
.field public final a:Landroidx/lifecycle/u;

.field public final b:Landroidx/fragment/app/M;

.field public final c:Landroidx/fragment/app/G$g;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/u;Landroidx/fragment/app/M;Landroidx/fragment/app/G$g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/G$o;->a:Landroidx/lifecycle/u;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/G$o;->b:Landroidx/fragment/app/M;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/fragment/app/G$o;->c:Landroidx/fragment/app/G$g;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/G$o;->b:Landroidx/fragment/app/M;

    .line 2
    .line 3
    invoke-interface {p0, p1, p2}, Landroidx/fragment/app/M;->b(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
