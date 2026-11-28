.class public Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;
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
    name = "s"
.end annotation


# instance fields
.field public a:Z

.field public b:Ljava/lang/String;

.field public final synthetic c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;ZLjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-boolean p2, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;->a:Z

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;->b:Ljava/lang/String;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public run()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 6
    .line 7
    iget-object v1, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;->b:Ljava/lang/String;

    .line 8
    .line 9
    invoke-static {v0, v1}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->E3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    goto :goto_0

    .line 13
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 14
    .line 15
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->F3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)LP6/A;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    iget-object v0, p0, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity$s;->c:Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;

    .line 22
    .line 23
    invoke-static {v0}, Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;->F3(Lcom/auraudio/music/Cayin/CayinLocaSongInfoActivity;)LP6/A;

    .line 24
    .line 25
    .line 26
    move-result-object v0

    .line 27
    invoke-virtual {v0}, LP6/A;->dismiss()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 28
    .line 29
    .line 30
    :catch_0
    :cond_1
    :goto_0
    return-void
.end method
