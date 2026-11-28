.class public final synthetic LJ4/j0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LJ4/e1$c;
.implements LDh/e;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LJ4/j0;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LJ4/j0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LJ4/j0;->a:I

    .line 2
    .line 3
    iget-object p0, p0, LJ4/j0;->b:Ljava/lang/Object;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p0, Lcom/apple/android/music/library/LibraryPrimaryViewModel;

    .line 9
    .line 10
    check-cast p1, Ljava/util/List;

    .line 11
    .line 12
    invoke-static {p0, p1}, Lcom/apple/android/music/library/LibraryPrimaryViewModel;->o(Lcom/apple/android/music/library/LibraryPrimaryViewModel;Ljava/util/List;)V

    .line 13
    .line 14
    .line 15
    return-void

    .line 16
    :pswitch_0
    check-cast p0, Lcom/apple/android/music/common/ActivityViewModel;

    .line 17
    .line 18
    check-cast p1, Lcom/apple/android/medialibrary/playlist/events/f;

    .line 19
    .line 20
    invoke-static {p0, p1}, Lcom/apple/android/music/common/ActivityViewModel;->a(Lcom/apple/android/music/common/ActivityViewModel;Lcom/apple/android/medialibrary/playlist/events/f;)V

    .line 21
    .line 22
    .line 23
    return-void

    .line 24
    nop

    .line 25
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public e(LJ4/r;I)V
    .locals 0

    .line 1
    iget-object p0, p0, LJ4/j0;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LJ4/e1;

    .line 4
    .line 5
    iget-object p0, p0, LJ4/e1;->c:LJ4/z1;

    .line 6
    .line 7
    invoke-interface {p1, p0, p2}, LJ4/r;->f1(LJ4/q;I)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
