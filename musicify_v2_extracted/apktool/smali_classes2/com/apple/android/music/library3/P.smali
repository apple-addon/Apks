.class public final synthetic Lcom/apple/android/music/library3/P;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Loi/a;

.field public final synthetic c:Ljava/io/Serializable;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/library/model/LibraryState;Lcom/apple/android/music/library/model/LibrarySections;Loi/a;Lz0/t0;)V
    .locals 1

    .line 1
    const/4 v0, 0x0

    iput v0, p0, Lcom/apple/android/music/library3/P;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library3/P;->c:Ljava/io/Serializable;

    iput-object p2, p0, Lcom/apple/android/music/library3/P;->d:Ljava/lang/Object;

    iput-object p3, p0, Lcom/apple/android/music/library3/P;->b:Loi/a;

    iput-object p4, p0, Lcom/apple/android/music/library3/P;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Loi/a;Lcom/apple/android/music/model/CollectionItemView;Landroid/content/Context;Landroid/view/View;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lcom/apple/android/music/library3/P;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/apple/android/music/library3/P;->b:Loi/a;

    iput-object p2, p0, Lcom/apple/android/music/library3/P;->c:Ljava/io/Serializable;

    iput-object p3, p0, Lcom/apple/android/music/library3/P;->d:Ljava/lang/Object;

    iput-object p4, p0, Lcom/apple/android/music/library3/P;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lcom/apple/android/music/library3/P;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/apple/android/music/library3/P;->b:Loi/a;

    .line 7
    .line 8
    invoke-interface {v0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/library3/P;->c:Ljava/io/Serializable;

    .line 12
    .line 13
    check-cast v0, Lcom/apple/android/music/model/CollectionItemView;

    .line 14
    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    new-instance v1, Lcom/apple/android/music/common/actionsheet/e;

    .line 18
    .line 19
    iget-object v2, p0, Lcom/apple/android/music/library3/P;->d:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v2, Landroid/content/Context;

    .line 22
    .line 23
    invoke-direct {v1, v2, v0}, Lcom/apple/android/music/common/actionsheet/e;-><init>(Landroid/content/Context;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 24
    .line 25
    .line 26
    iget-object p0, p0, Lcom/apple/android/music/library3/P;->e:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast p0, Landroid/view/View;

    .line 29
    .line 30
    invoke-virtual {v1, p0, v0}, Lcom/apple/android/music/common/actionsheet/e;->x(Landroid/view/View;Lcom/apple/android/music/model/CollectionItemView;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    .line 35
    return-object p0

    .line 36
    :pswitch_0
    sget-object v0, Lcom/apple/android/music/library/model/LibraryState;->LIBRARY_EDIT_CATEGORIES:Lcom/apple/android/music/library/model/LibraryState;

    .line 37
    .line 38
    iget-object v1, p0, Lcom/apple/android/music/library3/P;->c:Ljava/io/Serializable;

    .line 39
    .line 40
    check-cast v1, Lcom/apple/android/music/library/model/LibraryState;

    .line 41
    .line 42
    if-ne v1, v0, :cond_1

    .line 43
    .line 44
    iget-object v0, p0, Lcom/apple/android/music/library3/P;->e:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v0, Lz0/t0;

    .line 47
    .line 48
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 49
    .line 50
    .line 51
    move-result-object v1

    .line 52
    check-cast v1, Ljava/lang/Boolean;

    .line 53
    .line 54
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    xor-int/lit8 v1, v1, 0x1

    .line 59
    .line 60
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 61
    .line 62
    .line 63
    move-result-object v1

    .line 64
    invoke-interface {v0, v1}, Lz0/t0;->setValue(Ljava/lang/Object;)V

    .line 65
    .line 66
    .line 67
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Ljava/lang/Boolean;

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 74
    .line 75
    .line 76
    move-result v0

    .line 77
    iget-object p0, p0, Lcom/apple/android/music/library3/P;->d:Ljava/lang/Object;

    .line 78
    .line 79
    check-cast p0, Lcom/apple/android/music/library/model/LibrarySections;

    .line 80
    .line 81
    invoke-virtual {p0, v0}, Lcom/apple/android/music/library/model/LibrarySections;->setEnabled(Z)V

    .line 82
    .line 83
    .line 84
    goto :goto_0

    .line 85
    :cond_1
    iget-object p0, p0, Lcom/apple/android/music/library3/P;->b:Loi/a;

    .line 86
    .line 87
    invoke-interface {p0}, Loi/a;->invoke()Ljava/lang/Object;

    .line 88
    .line 89
    .line 90
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 91
    .line 92
    return-object p0

    .line 93
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
