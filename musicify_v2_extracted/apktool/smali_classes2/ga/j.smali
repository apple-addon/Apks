.class public final synthetic Lga/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/player/e1;

.field public final synthetic b:Lz3/w;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/player/e1;Lz3/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lga/j;->a:Lcom/apple/android/music/player/e1;

    .line 5
    .line 6
    iput-object p2, p0, Lga/j;->b:Lz3/w;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lga/j;->a:Lcom/apple/android/music/player/e1;

    .line 2
    .line 3
    iget-object p0, p0, Lga/j;->b:Lz3/w;

    .line 4
    .line 5
    invoke-virtual {p1, p0}, Lcom/apple/android/music/player/e1;->F0(Lz3/w;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
