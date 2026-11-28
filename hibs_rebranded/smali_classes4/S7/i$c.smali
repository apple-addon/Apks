.class public LS7/i$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS7/i;->j()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LS7/i;


# direct methods
.method public constructor <init>(LS7/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS7/i$c;->a:LS7/i;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, LS7/i$c;->a:LS7/i;

    .line 2
    .line 3
    iget-object v1, v0, LS7/i;->n:LY7/a;

    .line 4
    .line 5
    iget-object v2, v0, LS7/i;->i:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, v0, LS7/i;->k:LX7/a;

    .line 8
    .line 9
    invoke-interface {v0}, LX7/a;->a()Landroid/view/View;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-interface {v1, v2, v0}, LY7/a;->onLoadingCancelled(Ljava/lang/String;Landroid/view/View;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
