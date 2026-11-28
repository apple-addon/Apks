.class public final synthetic La7/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILjava/lang/Object;)V
    .locals 0

    .line 1
    iput p2, p0, La7/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, La7/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    iput-object p3, p0, La7/a;->c:Ljava/lang/Object;

    .line 6
    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, La7/a;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, La7/a;->b:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, Lcom/apple/android/music/AppleMusicApplication;

    .line 9
    .line 10
    iget-object p0, p0, La7/a;->c:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast p0, LDh/e;

    .line 13
    .line 14
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 15
    .line 16
    const/4 v1, 0x0

    .line 17
    iput-boolean v1, v0, Lcom/apple/android/music/AppleMusicApplication;->b:Z

    .line 18
    .line 19
    invoke-static {p1}, Lkotlin/jvm/internal/l;->d(Ljava/lang/Object;)V

    .line 20
    .line 21
    .line 22
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    invoke-interface {p0, p1}, LDh/e;->accept(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    invoke-virtual {v0}, Lcom/apple/android/music/AppleMusicApplication;->d()V

    .line 33
    .line 34
    .line 35
    return-void

    .line 36
    :pswitch_0
    iget-object v0, p0, La7/a;->c:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast v0, Ljava/lang/String;

    .line 39
    .line 40
    check-cast p1, Ljava/lang/Throwable;

    .line 41
    .line 42
    iget-object p0, p0, La7/a;->b:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast p0, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;

    .line 45
    .line 46
    invoke-static {p0, v0, p1}, Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;->a(Lcom/apple/android/music/amplify/AmplifyLoadingViewModel;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 47
    .line 48
    .line 49
    return-void

    .line 50
    nop

    .line 51
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
