.class Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/widget/AdapterView$OnItemClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->initListeren()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onItemClick(Landroid/widget/AdapterView;Landroid/view/View;IJ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/widget/AdapterView<",
            "*>;",
            "Landroid/view/View;",
            "IJ)V"
        }
    .end annotation

    .line 1
    new-instance p1, Landroid/content/Intent;

    .line 2
    .line 3
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 4
    .line 5
    const-class p4, Lcom/auraudio/music/dingfang/ClassifyActivity;

    .line 6
    .line 7
    invoke-direct {p1, p2, p4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 11
    .line 12
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$000(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Ljava/util/ArrayList;

    .line 13
    .line 14
    .line 15
    move-result-object p2

    .line 16
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    check-cast p2, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;

    .line 21
    .line 22
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->getId()I

    .line 23
    .line 24
    .line 25
    move-result p2

    .line 26
    int-to-long p4, p2

    .line 27
    const-string p2, "ArtistId"

    .line 28
    .line 29
    invoke-virtual {p1, p2, p4, p5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;J)Landroid/content/Intent;

    .line 30
    .line 31
    .line 32
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 33
    .line 34
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$000(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Ljava/util/ArrayList;

    .line 35
    .line 36
    .line 37
    move-result-object p2

    .line 38
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object p2

    .line 42
    check-cast p2, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;

    .line 43
    .line 44
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->getName()Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object p2

    .line 48
    const-string p4, "name"

    .line 49
    .line 50
    invoke-virtual {p1, p4, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 51
    .line 52
    .line 53
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 54
    .line 55
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$000(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Ljava/util/ArrayList;

    .line 56
    .line 57
    .line 58
    move-result-object p2

    .line 59
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p2

    .line 63
    check-cast p2, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;

    .line 64
    .line 65
    invoke-virtual {p2}, Lcom/auraudio/music/dingfang/ClassifyInfo$Songer;->getSmallimg()Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object p2

    .line 69
    const-string p3, "URL"

    .line 70
    .line 71
    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 72
    .line 73
    .line 74
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 75
    .line 76
    invoke-static {p2}, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;->access$100(Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;)Ljava/lang/String;

    .line 77
    .line 78
    .line 79
    move-result-object p2

    .line 80
    const-string p3, "mClassifyName"

    .line 81
    .line 82
    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 83
    .line 84
    .line 85
    iget-object p2, p0, Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity$3;->this$0:Lcom/auraudio/music/dingfang/OnlineArtistGroupActivity;

    .line 86
    .line 87
    invoke-virtual {p2, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 88
    .line 89
    .line 90
    return-void
.end method
