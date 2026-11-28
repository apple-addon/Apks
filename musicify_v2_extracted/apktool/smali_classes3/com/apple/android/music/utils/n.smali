.class public final synthetic Lcom/apple/android/music/utils/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic a:LO7/d;

.field public final synthetic b:LO7/g;


# direct methods
.method public synthetic constructor <init>(LO7/d;LO7/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/n;->a:LO7/d;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/utils/n;->b:LO7/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object p1, p0, Lcom/apple/android/music/utils/n;->a:LO7/d;

    .line 2
    .line 3
    iget v0, p1, LO7/d;->a:I

    .line 4
    .line 5
    const/4 v1, 0x3

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object p1, p1, LO7/d;->c:Ljava/util/List;

    .line 9
    .line 10
    iget-object p0, p0, Lcom/apple/android/music/utils/n;->b:LO7/g;

    .line 11
    .line 12
    invoke-virtual {p0, p1}, LO7/g;->d(Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    :cond_0
    return-void
.end method
