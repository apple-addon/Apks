.class public final Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LQj/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LQj/h;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$b;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;

    .line 2
    .line 3
    sget p1, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->f:I

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iget-object p0, p0, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment$c$b;->a:Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;

    .line 7
    .line 8
    invoke-virtual {p0, p1}, Lcom/apple/android/music/icloud2/fragment/FamilyInviteFragment;->y1(Z)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Lcom/apple/android/music/common/fragment/a;->finish()V

    .line 12
    .line 13
    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    .line 16
    return-object p0
.end method
