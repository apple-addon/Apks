.class public Lcom/auraudio/music/ui/fragment/H1$a;
.super LK6/a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/H1;->A1(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LK6/a<",
        "Lcom/auraudio/subsonicapi/entity/PodcastChannel;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic i:Lcom/auraudio/music/ui/fragment/H1;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/H1;Landroid/content/Context;ILjava/util/List;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/H1$a;->i:Lcom/auraudio/music/ui/fragment/H1;

    .line 2
    .line 3
    invoke-direct {p0, p2, p3, p4}, LK6/a;-><init>(Landroid/content/Context;ILjava/util/List;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic l(LL6/c;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p2, Lcom/auraudio/subsonicapi/entity/PodcastChannel;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/ui/fragment/H1$a;->m(LL6/c;Lcom/auraudio/subsonicapi/entity/PodcastChannel;I)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public m(LL6/c;Lcom/auraudio/subsonicapi/entity/PodcastChannel;I)V
    .locals 0

    .line 1
    const p3, 0x7f0a0981

    .line 2
    .line 3
    .line 4
    iget-object p2, p2, Lcom/auraudio/subsonicapi/entity/PodcastChannel;->title:Ljava/lang/String;

    .line 5
    .line 6
    invoke-virtual {p1, p3, p2}, LL6/c;->x(ILjava/lang/String;)LL6/c;

    .line 7
    .line 8
    .line 9
    return-void
.end method
