.class public final synthetic Lcom/apple/android/music/profiles/i0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Ld1/a;

.field public final synthetic b:Loi/p;

.field public final synthetic c:I

.field public final synthetic d:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Ld1/a;Loi/p;ILjava/util/List;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/i0;->a:Ld1/a;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/i0;->b:Loi/p;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/android/music/profiles/i0;->c:I

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/i0;->d:Ljava/util/List;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/apple/android/music/profiles/i0;->a:Ld1/a;

    .line 3
    .line 4
    invoke-interface {v1, v0}, Ld1/a;->a(I)V

    .line 5
    .line 6
    .line 7
    iget v0, p0, Lcom/apple/android/music/profiles/i0;->c:I

    .line 8
    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/apple/android/music/profiles/i0;->b:Loi/p;

    .line 14
    .line 15
    iget-object p0, p0, Lcom/apple/android/music/profiles/i0;->d:Ljava/util/List;

    .line 16
    .line 17
    invoke-interface {v1, v0, p0}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    .line 22
    return-object p0
.end method
