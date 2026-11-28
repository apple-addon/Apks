.class public final LC8/h;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC8/h$a;
    }
.end annotation


# instance fields
.field public final a:LC8/h$a;

.field public final b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LH8/b;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Lcom/apple/android/music/model/BaseContentItem;

.field public final d:I


# direct methods
.method public constructor <init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC8/h$a;",
            "Ljava/util/List<",
            "LH8/b;",
            ">;I",
            "Lcom/apple/android/music/model/BaseContentItem;",
            ")V"
        }
    .end annotation

    const-string v0, "type"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "queueItems"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LC8/h;->a:LC8/h$a;

    iput-object p2, p0, LC8/h;->b:Ljava/util/List;

    iput-object p4, p0, LC8/h;->c:Lcom/apple/android/music/model/BaseContentItem;

    .line 2
    iput p3, p0, LC8/h;->d:I

    return-void
.end method

.method public synthetic constructor <init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;I)V
    .locals 1

    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_0

    .line 3
    sget-object p2, Lbi/x;->a:Lbi/x;

    :cond_0
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_2

    const/4 p4, 0x0

    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, LC8/h;-><init>(LC8/h$a;Ljava/util/List;ILcom/apple/android/music/model/BaseContentItem;)V

    return-void
.end method
