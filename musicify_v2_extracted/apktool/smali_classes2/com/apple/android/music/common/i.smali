.class public final synthetic Lcom/apple/android/music/common/i;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/common/r;

.field public final synthetic b:Landroidx/fragment/app/t;

.field public final synthetic c:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic d:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic e:I

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(ILandroidx/fragment/app/t;Lcom/apple/android/music/common/r;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/common/i;->a:Lcom/apple/android/music/common/r;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/common/i;->b:Landroidx/fragment/app/t;

    .line 7
    .line 8
    iput-object p4, p0, Lcom/apple/android/music/common/i;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 9
    .line 10
    iput-object p5, p0, Lcom/apple/android/music/common/i;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 11
    .line 12
    iput p1, p0, Lcom/apple/android/music/common/i;->e:I

    .line 13
    .line 14
    iput-boolean p6, p0, Lcom/apple/android/music/common/i;->f:Z

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6

    .line 1
    check-cast p1, Ljava/lang/Throwable;

    .line 2
    .line 3
    iget v4, p0, Lcom/apple/android/music/common/i;->e:I

    .line 4
    .line 5
    iget-boolean v5, p0, Lcom/apple/android/music/common/i;->f:Z

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/common/i;->a:Lcom/apple/android/music/common/r;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/common/i;->b:Landroidx/fragment/app/t;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/common/i;->c:Lcom/apple/android/music/model/CollectionItemView;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/apple/android/music/common/i;->d:Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    invoke-virtual/range {v0 .. v5}, Lcom/apple/android/music/common/r;->q0(Landroidx/fragment/app/t;Lcom/apple/android/music/model/CollectionItemView;Lcom/apple/android/music/model/CollectionItemView;IZ)V

    .line 16
    .line 17
    .line 18
    return-void
.end method
