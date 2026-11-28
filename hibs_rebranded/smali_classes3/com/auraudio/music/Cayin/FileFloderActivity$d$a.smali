.class public Lcom/auraudio/music/Cayin/FileFloderActivity$d$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/Cayin/FileFloderActivity$d;->callback(Ljava/util/List;Ljava/util/List;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lcom/auraudio/music/Cayin/FileFloderActivity$d;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/Cayin/FileFloderActivity$d;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d$a;->b:Lcom/auraudio/music/Cayin/FileFloderActivity$d;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d$a;->a:Ljava/util/List;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d$a;->b:Lcom/auraudio/music/Cayin/FileFloderActivity$d;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/auraudio/music/Cayin/FileFloderActivity$d;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 4
    .line 5
    iget-object v1, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d$a;->a:Ljava/util/List;

    .line 6
    .line 7
    invoke-static {v0, v1}, Lcom/auraudio/music/Cayin/FileFloderActivity;->v3(Lcom/auraudio/music/Cayin/FileFloderActivity;Ljava/util/List;)Ljava/util/List;

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lcom/auraudio/music/Cayin/FileFloderActivity$d$a;->b:Lcom/auraudio/music/Cayin/FileFloderActivity$d;

    .line 11
    .line 12
    iget-object v0, v0, Lcom/auraudio/music/Cayin/FileFloderActivity$d;->a:Lcom/auraudio/music/Cayin/FileFloderActivity;

    .line 13
    .line 14
    invoke-static {v0}, Lcom/auraudio/music/Cayin/FileFloderActivity;->A3(Lcom/auraudio/music/Cayin/FileFloderActivity;)Lcom/auraudio/music/Cayin/FileFloderActivity$e;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    .line 19
    .line 20
    .line 21
    return-void
.end method
