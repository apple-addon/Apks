.class public final synthetic Lb9/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

.field public final synthetic b:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;Lz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lb9/Q;->a:Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

    .line 5
    .line 6
    iput-object p2, p0, Lb9/Q;->b:Lz0/t0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    sget v0, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->e:I

    .line 2
    .line 3
    iget-object v0, p0, Lb9/Q;->b:Lz0/t0;

    .line 4
    .line 5
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;

    .line 10
    .line 11
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    .line 13
    iget-object v2, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;->a:Ljava/lang/Boolean;

    .line 14
    .line 15
    invoke-static {v2, v1}, Lkotlin/jvm/internal/l;->c(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    .line 17
    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 20
    .line 21
    iget-boolean v0, v0, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel$c;->b:Z

    .line 22
    .line 23
    if-nez v0, :cond_0

    .line 24
    .line 25
    iget-object p0, p0, Lb9/Q;->a:Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;

    .line 26
    .line 27
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilySetupFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    invoke-virtual {p0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {v0, p0}, Lcom/apple/android/music/icloud2/model/FamilySetupViewModel;->createFamily(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;)V

    .line 36
    .line 37
    .line 38
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 39
    .line 40
    return-object p0
.end method
