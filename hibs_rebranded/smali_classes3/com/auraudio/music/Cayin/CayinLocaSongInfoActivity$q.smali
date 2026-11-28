.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "q"
.end annotation


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;->a:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;->b:Ljava/lang/String;

    .line 12
    .line 13
    invoke-virtual {v0, v1, v2}, LJ4/p;->P(Landroid/content/Context;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 17
    .line 18
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->N3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 19
    .line 20
    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-static {}, LJ4/p;->s()LJ4/p;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 27
    .line 28
    invoke-virtual {v0, v1}, LJ4/p;->i(Landroid/content/Context;)V

    .line 29
    .line 30
    .line 31
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$q;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 32
    .line 33
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->N3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)V

    .line 34
    .line 35
    .line 36
    :goto_0
    return-void
.end method
