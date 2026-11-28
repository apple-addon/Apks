.class public final synthetic LN9/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/model/CollectionItemView;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/fragment/app/t;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/model/CollectionItemView;ILandroidx/fragment/app/t;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN9/f;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 5
    .line 6
    iput p2, p0, LN9/f;->b:I

    .line 7
    .line 8
    iput-object p3, p0, LN9/f;->c:Landroidx/fragment/app/t;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    const/4 v0, 0x4

    .line 2
    iget-object v1, p0, LN9/f;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 3
    .line 4
    iget v2, p0, LN9/f;->b:I

    .line 5
    .line 6
    iget-object p0, p0, LN9/f;->c:Landroidx/fragment/app/t;

    .line 7
    .line 8
    invoke-static {v0, v2, p0, v1}, Lcom/apple/android/music/player/L0;->s(IILandroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 9
    .line 10
    .line 11
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    .line 13
    return-object p0
.end method
