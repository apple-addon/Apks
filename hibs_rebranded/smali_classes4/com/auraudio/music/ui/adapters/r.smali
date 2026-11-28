.class public final synthetic Lcom/auraudio/music/ui/adapters/r;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

.field public final synthetic b:LH4/u;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;LH4/u;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/ui/adapters/r;->a:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/ui/adapters/r;->b:LH4/u;

    .line 7
    .line 8
    iput p3, p0, Lcom/auraudio/music/ui/adapters/r;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/ui/adapters/r;->a:Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;

    iget-object v1, p0, Lcom/auraudio/music/ui/adapters/r;->b:LH4/u;

    iget v2, p0, Lcom/auraudio/music/ui/adapters/r;->c:I

    invoke-static {v0, v1, v2, p1}, Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;->c(Lcom/auraudio/music/ui/adapters/SearchAudioRecyclerAdapter;LH4/u;ILandroid/view/View;)V

    return-void
.end method
