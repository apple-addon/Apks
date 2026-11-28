.class public final Lcom/apple/android/music/common/actionsheet/D;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/apple/android/music/common/actionsheet/C;


# instance fields
.field public final a:Lcom/apple/android/music/model/CollectionItemView;

.field public final b:I


# direct methods
.method public constructor <init>(ILcom/apple/android/music/model/CollectionItemView;)V
    .locals 1

    .line 1
    const-string v0, "parentItem"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lcom/apple/android/music/common/actionsheet/D;->a:Lcom/apple/android/music/model/CollectionItemView;

    .line 10
    .line 11
    iput p1, p0, Lcom/apple/android/music/common/actionsheet/D;->b:I

    .line 12
    .line 13
    return-void
.end method
