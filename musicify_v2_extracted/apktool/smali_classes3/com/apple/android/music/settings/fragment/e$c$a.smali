.class public final Lcom/apple/android/music/settings/fragment/e$c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings/fragment/e$c;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/apple/android/music/settings/fragment/e$c;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/e$c;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e$c$a;->b:Lcom/apple/android/music/settings/fragment/e$c;

    .line 5
    .line 6
    iput p2, p0, Lcom/apple/android/music/settings/fragment/e$c$a;->a:I

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/settings/fragment/e$c$a;->b:Lcom/apple/android/music/settings/fragment/e$c;

    .line 2
    .line 3
    iget-object v0, v0, Lcom/apple/android/music/settings/fragment/e$c;->T:Lcom/apple/android/music/settings/fragment/e;

    .line 4
    .line 5
    iget-object v0, v0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 6
    .line 7
    iget p0, p0, Lcom/apple/android/music/settings/fragment/e$c$a;->a:I

    .line 8
    .line 9
    invoke-virtual {v0, p0}, Landroidx/recyclerview/widget/RecyclerView$f;->h(I)V

    .line 10
    .line 11
    .line 12
    return-void
.end method
