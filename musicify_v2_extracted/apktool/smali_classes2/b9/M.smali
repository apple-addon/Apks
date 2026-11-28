.class public final synthetic Lb9/M;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, Lb9/M;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lb9/M;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, Lb9/M;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object v0, p0, Lb9/M;->c:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Lb9/M;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iget p0, p0, Lb9/M;->a:I

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    check-cast v1, Loi/l;

    .line 11
    .line 12
    check-cast v0, Ljava/lang/String;

    .line 13
    .line 14
    invoke-interface {v1, v0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_0
    sget p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->f:I

    .line 21
    .line 22
    check-cast v0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$a;

    .line 23
    .line 24
    iget-object p0, v0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$a;->a:Ljava/lang/String;

    .line 25
    .line 26
    const/4 v0, 0x0

    .line 27
    check-cast v1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 28
    .line 29
    invoke-virtual {v1, p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->x1(Ljava/lang/String;Z)V

    .line 30
    .line 31
    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    .line 34
    return-object p0

    .line 35
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
