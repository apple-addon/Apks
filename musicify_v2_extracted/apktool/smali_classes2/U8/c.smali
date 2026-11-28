.class public final LU8/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnLongClickListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU8/c$a;
    }
.end annotation


# instance fields
.field public final a:LU8/c$a;


# direct methods
.method public constructor <init>(LU8/c$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LU8/c;->a:LU8/c$a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final onLongClick(Landroid/view/View;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LU8/c;->a:LU8/c$a;

    .line 2
    .line 3
    invoke-interface {p0, p1}, LU8/c$a;->c(Landroid/view/View;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
