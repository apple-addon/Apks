.class public final synthetic Lcom/apple/android/music/profiles/l0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Loi/p;

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(ILjava/util/List;Loi/p;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/android/music/profiles/l0;->a:Loi/p;

    .line 5
    .line 6
    iput p1, p0, Lcom/apple/android/music/profiles/l0;->b:I

    .line 7
    .line 8
    iput-object p2, p0, Lcom/apple/android/music/profiles/l0;->c:Ljava/util/List;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/profiles/l0;->b:I

    .line 2
    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/profiles/l0;->a:Loi/p;

    .line 8
    .line 9
    iget-object p0, p0, Lcom/apple/android/music/profiles/l0;->c:Ljava/util/List;

    .line 10
    .line 11
    invoke-interface {v1, v0, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
