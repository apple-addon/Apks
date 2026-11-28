.class public final synthetic Lcom/apple/android/music/search2/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/search2/SearchLandingEpoxyController;

.field public final synthetic b:LFa/o$a;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/o$a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/search2/i;->a:Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/search2/i;->b:LFa/o$a;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/search2/i;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/search2/i;->a:Lcom/apple/android/music/search2/SearchLandingEpoxyController;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/apple/android/music/search2/i;->b:LFa/o$a;

    .line 4
    .line 5
    iget p0, p0, Lcom/apple/android/music/search2/i;->c:I

    .line 6
    .line 7
    invoke-static {v0, v1, p0, p1}, Lcom/apple/android/music/search2/SearchLandingEpoxyController;->c(Lcom/apple/android/music/search2/SearchLandingEpoxyController;LFa/o$a;ILandroid/view/View;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
