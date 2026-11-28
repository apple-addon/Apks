.class public Lcom/auraudio/music/ui/fragment/S0$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/auraudio/music/ui/adapters/FileAdapter$UpdateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/auraudio/music/ui/fragment/S0;->r2(Landroid/view/View;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/fragment/S0;


# direct methods
.method public constructor <init>(Lcom/auraudio/music/ui/fragment/S0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/auraudio/music/ui/fragment/S0$b;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public updatePlaylist(Ljava/lang/String;ILjava/util/List;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "I",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0$b;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/auraudio/music/ui/fragment/S0;->s1(Lcom/auraudio/music/ui/fragment/S0;)Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0$b;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 10
    .line 11
    iget-object v1, v0, Lcom/auraudio/music/ui/fragment/S0;->j:Ljava/util/List;

    .line 12
    .line 13
    invoke-static {v0, v1}, Lcom/auraudio/music/ui/fragment/S0;->u1(Lcom/auraudio/music/ui/fragment/S0;Ljava/util/List;)Ljava/util/List;

    .line 14
    .line 15
    .line 16
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0$b;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 17
    .line 18
    iget-object v1, v0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 19
    .line 20
    iget-object v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter;->mData:Ljava/util/List;

    .line 21
    .line 22
    iput-object v1, v0, Lcom/auraudio/music/ui/fragment/S0;->j:Ljava/util/List;

    .line 23
    .line 24
    :cond_0
    if-eqz p1, :cond_1

    .line 25
    .line 26
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0$b;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 27
    .line 28
    iget-object v1, v0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 29
    .line 30
    iget v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_DELETE:I

    .line 31
    .line 32
    if-ne p2, v1, :cond_1

    .line 33
    .line 34
    invoke-static {v0, p1, p4}, Lcom/auraudio/music/ui/fragment/S0;->S1(Lcom/auraudio/music/ui/fragment/S0;Ljava/lang/String;Ljava/util/List;)V

    .line 35
    .line 36
    .line 37
    goto :goto_0

    .line 38
    :cond_1
    if-eqz p1, :cond_2

    .line 39
    .line 40
    iget-object v0, p0, Lcom/auraudio/music/ui/fragment/S0$b;->a:Lcom/auraudio/music/ui/fragment/S0;

    .line 41
    .line 42
    iget-object v1, v0, Lcom/auraudio/music/ui/fragment/S0;->d:Lcom/auraudio/music/ui/adapters/FileAdapter;

    .line 43
    .line 44
    iget v1, v1, Lcom/auraudio/music/ui/adapters/FileAdapter;->STATE_PASTER:I

    .line 45
    .line 46
    if-ne p2, v1, :cond_2

    .line 47
    .line 48
    invoke-static {v0, p1, p3, p4}, Lcom/auraudio/music/ui/fragment/S0;->U1(Lcom/auraudio/music/ui/fragment/S0;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V

    .line 49
    .line 50
    .line 51
    :cond_2
    :goto_0
    return-void
.end method
