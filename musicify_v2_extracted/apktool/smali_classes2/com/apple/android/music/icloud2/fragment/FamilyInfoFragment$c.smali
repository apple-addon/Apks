.class public final synthetic Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment$c;
.super Lkotlin/jvm/internal/k;
.source "MusicApp"

# interfaces
.implements Loi/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->s1(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/k;",
        "Loi/l<",
        "Lcom/apple/android/music/icloud2/model/a$c;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .line 1
    check-cast p1, Lcom/apple/android/music/icloud2/model/a$c;

    .line 2
    .line 3
    const-string v0, "p0"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lkotlin/jvm/internal/c;->receiver:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;

    .line 11
    .line 12
    sget v0, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->e:I

    .line 13
    .line 14
    invoke-virtual {p0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->z1()Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel;->getState()LQj/x0;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, LQj/x0;->getValue()Ljava/lang/Object;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    check-cast v0, Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;

    .line 27
    .line 28
    invoke-static {p0}, LE1/M;->g(Landroidx/fragment/app/o;)LO4/w;

    .line 29
    .line 30
    .line 31
    move-result-object v1

    .line 32
    invoke-virtual {p0, v0}, Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;->y1(Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;)Landroid/os/Bundle;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    const-string p0, "key_family_pending_member_details"

    .line 37
    .line 38
    iget-object p1, p1, Lcom/apple/android/music/icloud2/model/a$c;->d:Lcom/apple/android/music/storeapi/model/responses/icloud/InvitationsFromFamily;

    .line 39
    .line 40
    invoke-virtual {v3, p0, p1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    .line 41
    .line 42
    .line 43
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 44
    .line 45
    const v2, 0x7f0a03ce

    .line 46
    .line 47
    .line 48
    const/16 v6, 0xc

    .line 49
    .line 50
    const/4 v4, 0x0

    .line 51
    const/4 v5, 0x0

    .line 52
    invoke-static/range {v1 .. v6}, LM9/p;->p(LO4/w;ILandroid/os/Bundle;LO4/L;LM9/n$a;I)V

    .line 53
    .line 54
    .line 55
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 56
    .line 57
    return-object p0
.end method
