.class public final Lcb/Y0$d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcb/Y0;->e(Ljava/lang/String;Lcom/apple/android/music/social/viewmodel/c;Loi/a;Loi/l;Loi/p;Loi/l;Loi/q;Loi/p;Loi/a;Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Loi/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Loi/p<",
            "Ljava/lang/Integer;",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic b:I

.field public final synthetic c:Lcom/apple/android/music/social/viewmodel/c;


# direct methods
.method public constructor <init>(Loi/p;ILcom/apple/android/music/social/viewmodel/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Loi/p<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/util/List<",
            "+",
            "Lcom/apple/android/music/mediaapi/models/MediaEntity;",
            ">;",
            "Lkotlin/Unit;",
            ">;I",
            "Lcom/apple/android/music/social/viewmodel/c;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcb/Y0$d;->a:Loi/p;

    .line 5
    .line 6
    iput p2, p0, Lcb/Y0$d;->b:I

    .line 7
    .line 8
    iput-object p3, p0, Lcb/Y0$d;->c:Lcom/apple/android/music/social/viewmodel/c;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcb/Y0$d;->b:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcb/Y0$d;->c:Lcom/apple/android/music/social/viewmodel/c;

    .line 8
    .line 9
    check-cast v1, Lcom/apple/android/music/social/viewmodel/c$e;

    .line 10
    .line 11
    iget-object v1, v1, Lcom/apple/android/music/social/viewmodel/c$e;->b:Ljava/util/List;

    .line 12
    .line 13
    iget-object p0, p0, Lcb/Y0$d;->a:Loi/p;

    .line 14
    .line 15
    invoke-interface {p0, v0, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method
