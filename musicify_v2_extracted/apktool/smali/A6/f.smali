.class public final synthetic LA6/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/g;
.implements LZ3/r;
.implements LC3/w$a;
.implements Lcom/airbnb/epoxy/g0;
.implements Lz0/f;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LA6/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LJ3/b$a;Z)V
    .locals 0

    .line 2
    const/4 p1, 0x2

    iput p1, p0, LA6/f;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 2
    .line 3
    sget-object p0, Lcom/apple/android/medialibrary/library/a;->F:LXh/c;

    .line 4
    .line 5
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LXh/c;->c(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    const/4 p0, 0x0

    .line 11
    sput-object p0, Lcom/apple/android/medialibrary/library/a;->E:Lcom/apple/android/medialibrary/library/a;

    .line 12
    .line 13
    return-object p1
.end method

.method public cancel()V
    .locals 0

    .line 1
    return-void
.end method

.method public createExtractors()[LZ3/n;
    .locals 2

    .line 1
    new-instance p0, LG4/a;

    .line 2
    .line 3
    invoke-direct {p0}, LG4/a;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    new-array v0, v0, [LZ3/n;

    .line 8
    .line 9
    const/4 v1, 0x0

    .line 10
    aput-object p0, v0, v1

    .line 11
    .line 12
    return-object v0
.end method

.method public d(Lcom/airbnb/epoxy/w;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iget p0, p0, LA6/f;->a:I

    .line 2
    .line 3
    packed-switch p0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    check-cast p1, Lcom/apple/android/music/Z;

    .line 7
    .line 8
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 9
    .line 10
    invoke-static {p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/PlaylistPageController;->W(Lcom/apple/android/music/Z;Lcom/airbnb/epoxy/l$a;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    check-cast p1, Lcom/apple/android/music/J;

    .line 15
    .line 16
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 17
    .line 18
    invoke-static {p1, p2}, Lcom/apple/android/music/collection/mediaapi/controller/AlbumPageController;->g(Lcom/apple/android/music/J;Lcom/airbnb/epoxy/l$a;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJ3/b;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    .line 5
    .line 6
    return-void
.end method
