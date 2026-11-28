.class public final synthetic Lcom/apple/android/music/profiles/g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ld1/a;

.field public final synthetic c:Loi/p;

.field public final synthetic d:I

.field public final synthetic e:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Ld1/a;Loi/p;ILjava/util/List;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcom/apple/android/music/profiles/g0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/profiles/g0;->b:Ld1/a;

    .line 4
    .line 5
    iput-object p2, p0, Lcom/apple/android/music/profiles/g0;->c:Loi/p;

    .line 6
    .line 7
    iput p3, p0, Lcom/apple/android/music/profiles/g0;->d:I

    .line 8
    .line 9
    iput-object p4, p0, Lcom/apple/android/music/profiles/g0;->e:Ljava/util/List;

    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget v0, p0, Lcom/apple/android/music/profiles/g0;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iget-object v1, p0, Lcom/apple/android/music/profiles/g0;->b:Ld1/a;

    .line 8
    .line 9
    invoke-interface {v1, v0}, Ld1/a;->a(I)V

    .line 10
    .line 11
    .line 12
    iget v0, p0, Lcom/apple/android/music/profiles/g0;->d:I

    .line 13
    .line 14
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/apple/android/music/profiles/g0;->e:Ljava/util/List;

    .line 19
    .line 20
    iget-object p0, p0, Lcom/apple/android/music/profiles/g0;->c:Loi/p;

    .line 21
    .line 22
    invoke-interface {p0, v0, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    .line 27
    return-object p0

    .line 28
    :pswitch_0
    const/4 v0, 0x0

    .line 29
    iget-object v1, p0, Lcom/apple/android/music/profiles/g0;->b:Ld1/a;

    .line 30
    .line 31
    invoke-interface {v1, v0}, Ld1/a;->a(I)V

    .line 32
    .line 33
    .line 34
    iget v0, p0, Lcom/apple/android/music/profiles/g0;->d:I

    .line 35
    .line 36
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    iget-object v1, p0, Lcom/apple/android/music/profiles/g0;->e:Ljava/util/List;

    .line 41
    .line 42
    check-cast v1, Ljava/util/ArrayList;

    .line 43
    .line 44
    iget-object p0, p0, Lcom/apple/android/music/profiles/g0;->c:Loi/p;

    .line 45
    .line 46
    invoke-interface {p0, v0, v1}, Loi/p;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    .line 48
    .line 49
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    .line 51
    return-object p0

    .line 52
    nop

    .line 53
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
