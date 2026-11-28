.class public final synthetic Lcom/apple/android/music/browse/l;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lw0/n4;


# direct methods
.method public synthetic constructor <init>(Lw0/n4;I)V
    .locals 0

    .line 1
    iput p2, p0, Lcom/apple/android/music/browse/l;->a:I

    .line 2
    .line 3
    iput-object p1, p0, Lcom/apple/android/music/browse/l;->b:Lw0/n4;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/browse/l;->b:Lw0/n4;

    .line 2
    .line 3
    iget p0, p0, Lcom/apple/android/music/browse/l;->a:I

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Throwable;

    .line 6
    .line 7
    packed-switch p0, :pswitch_data_0

    .line 8
    .line 9
    .line 10
    invoke-virtual {v0}, Lw0/n4;->d()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    if-nez p0, :cond_0

    .line 15
    .line 16
    sget-object p0, Lcom/apple/android/music/library/fragments/h;->a:Lcom/apple/android/music/library/fragments/h;

    .line 17
    .line 18
    sget-object p0, Lcom/apple/android/music/library/fragments/h;->b:Lz0/C0;

    .line 19
    .line 20
    const/4 p1, 0x0

    .line 21
    invoke-virtual {p0, p1}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    .line 26
    return-object p0

    .line 27
    :pswitch_0
    invoke-virtual {v0}, Lw0/n4;->d()Z

    .line 28
    .line 29
    .line 30
    move-result p0

    .line 31
    if-nez p0, :cond_1

    .line 32
    .line 33
    sget-object p0, Lcom/apple/android/music/browse/m;->a:Lcom/apple/android/music/browse/m;

    .line 34
    .line 35
    sget-object p0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 36
    .line 37
    sget-object p1, Lcom/apple/android/music/browse/m;->b:Lz0/C0;

    .line 38
    .line 39
    invoke-virtual {p1, p0}, Lz0/s1;->setValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    .line 44
    return-object p0

    .line 45
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
