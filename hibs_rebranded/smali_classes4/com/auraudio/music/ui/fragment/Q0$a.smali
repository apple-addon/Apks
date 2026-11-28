.class public Lcom/auraudio/music/ui/fragment/Q0$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/Q0;->initUI()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/Q0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/Q0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$a;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 5

    .line 1
    iget-object p1, p0, Lcom/auraudio/music/ui/fragment/Q0$a;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-static {p1, v0}, Lcom/auraudio/music/ui/fragment/Q0;->t1(Lcom/auraudio/music/ui/fragment/Q0;I)V

    .line 5
    .line 6
    .line 7
    new-instance p1, Ljava/lang/Thread;

    .line 8
    .line 9
    new-instance v0, Lcom/auraudio/music/ui/fragment/Q0$j;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/auraudio/music/ui/fragment/Q0$a;->a:Lcom/auraudio/music/ui/fragment/Q0;

    .line 12
    .line 13
    const-wide/16 v2, 0x1f4

    .line 14
    .line 15
    invoke-static {}, Lcom/auraudio/music/ui/fragment/Q0;->y1()Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object v4

    .line 19
    invoke-direct {v0, v1, v2, v3, v4}, Lcom/auraudio/music/ui/fragment/Q0$j;-><init>(Lcom/auraudio/music/ui/fragment/Q0;JLjava/lang/String;)V

    .line 20
    .line 21
    .line 22
    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 23
    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    .line 26
    .line 27
    .line 28
    return-void
.end method
