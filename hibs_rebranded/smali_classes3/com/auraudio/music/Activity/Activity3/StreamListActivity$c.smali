.class public Lcom/auraudio/music/Activity/Activity3/StreamListActivity$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LP6/Q1$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Activity/Activity3/StreamListActivity;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/auraudio/music/Activity/Activity3/StreamListActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Activity/Activity3/StreamListActivity;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Activity/Activity3/StreamListActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/StreamListActivity;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Activity/Activity3/StreamListActivity$c;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Activity/Activity3/StreamListActivity$c;->b:Lcom/auraudio/music/Activity/Activity3/StreamListActivity;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/Activity/Activity3/StreamListActivity;->y3(Lcom/auraudio/music/Activity/Activity3/StreamListActivity;)Lcom/auraudio/music/Presenter/StreamListActivityPresenter;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    iget-object v6, p0, Lcom/auraudio/music/Activity/Activity3/StreamListActivity$c;->a:Ljava/lang/String;

    .line 8
    .line 9
    move-object v2, p1

    .line 10
    move-object v3, p2

    .line 11
    move-object v4, p3

    .line 12
    move-object v5, p4

    .line 13
    move v7, p5

    .line 14
    invoke-virtual/range {v1 .. v7}, Lcom/auraudio/music/Presenter/StreamListActivityPresenter;->onServerAdded(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V

    .line 15
    .line 16
    .line 17
    return-void
.end method

.method public onCancel()V
    .locals 0

    return-void
.end method
