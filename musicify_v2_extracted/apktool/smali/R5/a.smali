.class public final synthetic LR5/a;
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
    iput p2, p0, LR5/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LR5/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, LR5/a;->c:Ljava/lang/Object;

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
    .locals 3

    .line 1
    iget v0, p0, LR5/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LR5/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Loi/l;

    .line 9
    .line 10
    iget-object p0, p0, LR5/a;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, Lj8/C;

    .line 13
    .line 14
    invoke-interface {v0, p0}, Loi/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    .line 19
    return-object p0

    .line 20
    :pswitch_0
    sget v0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->e:I

    .line 21
    .line 22
    iget-object v0, p0, LR5/a;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast v0, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;

    .line 25
    .line 26
    invoke-virtual {v0}, Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;->x1()Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;

    .line 27
    .line 28
    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0}, Lb9/Z;->t1()Lcom/apple/android/music/common/viewmodel/FamilyViewModel;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    iget-object p0, p0, LR5/a;->c:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast p0, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;

    .line 37
    .line 38
    invoke-virtual {v1, v0, p0}, Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel;->performAction(Lcom/apple/android/music/common/viewmodel/FamilyViewModel;Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$b;)V

    .line 39
    .line 40
    .line 41
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 42
    .line 43
    return-object p0

    .line 44
    :pswitch_1
    iget-object v0, p0, LR5/a;->b:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, LR5/c;

    .line 47
    .line 48
    iget-object p0, p0, LR5/a;->c:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast p0, LR5/b$a;

    .line 51
    .line 52
    iget-object v0, v0, LR5/c;->a:LS5/i;

    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    .line 56
    .line 57
    iget-object v1, v0, LS5/i;->c:Ljava/lang/Object;

    .line 58
    .line 59
    monitor-enter v1

    .line 60
    :try_start_0
    iget-object v2, v0, LS5/i;->d:Ljava/util/LinkedHashSet;

    .line 61
    .line 62
    invoke-virtual {v2, p0}, Ljava/util/AbstractCollection;->remove(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_0

    .line 67
    .line 68
    iget-object p0, v0, LS5/i;->d:Ljava/util/LinkedHashSet;

    .line 69
    .line 70
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 71
    .line 72
    .line 73
    move-result p0

    .line 74
    if-eqz p0, :cond_0

    .line 75
    .line 76
    invoke-virtual {v0}, LS5/i;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 77
    .line 78
    .line 79
    goto :goto_0

    .line 80
    :catchall_0
    move-exception p0

    .line 81
    goto :goto_1

    .line 82
    :cond_0
    :goto_0
    monitor-exit v1

    .line 83
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 84
    .line 85
    return-object p0

    .line 86
    :goto_1
    monitor-exit v1

    .line 87
    throw p0

    .line 88
    nop

    .line 89
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
