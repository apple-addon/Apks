.class public final Lcom/apple/android/music/settings/fragment/e$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/settings/fragment/e;->M(Lo/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/settings/fragment/e;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/settings/fragment/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/settings/fragment/e$b;->a:Lcom/apple/android/music/settings/fragment/e;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e$b;->a:Lcom/apple/android/music/settings/fragment/e;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/settings/fragment/e;->f:LJa/a;

    .line 4
    .line 5
    invoke-virtual {p0}, Landroidx/recyclerview/widget/RecyclerView$f;->g()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
