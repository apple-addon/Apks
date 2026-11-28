.class public final Lh9/d$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lw2/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lh9/d;->z(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lw2/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:I

.field public final synthetic d:Lh9/d;


# direct methods
.method public constructor <init>(ILandroid/view/View;Lcom/apple/android/music/model/CollectionItemView;Lh9/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lh9/d$a;->d:Lh9/d;

    .line 5
    .line 6
    iput-object p3, p0, Lh9/d$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 7
    .line 8
    iput-object p2, p0, Lh9/d$a;->b:Landroid/view/View;

    .line 9
    .line 10
    iput p1, p0, Lh9/d$a;->c:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    iget-object p1, p0, Lh9/d$a;->b:Landroid/view/View;

    .line 10
    .line 11
    iget v0, p0, Lh9/d$a;->c:I

    .line 12
    .line 13
    iget-object v1, p0, Lh9/d$a;->d:Lh9/d;

    .line 14
    .line 15
    iget-object p0, p0, Lh9/d$a;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 16
    .line 17
    const/4 v2, 0x0

    .line 18
    invoke-virtual {v1, p0, p1, v0, v2}, Lcom/apple/android/music/common/r;->a0(Lcom/apple/android/music/model/CollectionItemView;Landroid/view/View;ILcom/apple/android/music/common/actionsheet/J;)V

    .line 19
    .line 20
    .line 21
    :cond_0
    return-void
.end method
