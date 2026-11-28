.class public final synthetic LC2/a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LVe/g;
.implements LDh/e;
.implements Ly2/d;
.implements LC3/w$a;
.implements LEd/g;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LC2/a;->a:I

    .line 2
    .line 3
    iput-object p1, p0, LC2/a;->b:Ljava/lang/Object;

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
    .locals 2

    .line 1
    iget-object v0, p0, LC2/a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LC2/a;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast p1, Ljava/lang/Boolean;

    .line 9
    .line 10
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 11
    .line 12
    .line 13
    move-result p0

    .line 14
    new-instance p1, Landroid/os/Bundle;

    .line 15
    .line 16
    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    .line 17
    .line 18
    .line 19
    const-string v1, "com.apple.android.music.playback.command.COMMAND_ARGUMENT_OVERWRITE_CAST_REMOTE_QUEUE"

    .line 20
    .line 21
    invoke-virtual {p1, v1, p0}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    .line 22
    .line 23
    .line 24
    new-instance p0, LJ4/r4;

    .line 25
    .line 26
    const-string v1, "com.apple.android.music.playback.command.COMMAND_OVERWRITE_CAST_REMOTE_QUEUE"

    .line 27
    .line 28
    invoke-direct {p0, v1, p1}, LJ4/r4;-><init>(Ljava/lang/String;Landroid/os/Bundle;)V

    .line 29
    .line 30
    .line 31
    check-cast v0, LJ4/B;

    .line 32
    .line 33
    invoke-virtual {v0, p0, p1}, LJ4/B;->q0(LJ4/r4;Landroid/os/Bundle;)LZf/q;

    .line 34
    .line 35
    .line 36
    return-void

    .line 37
    :pswitch_0
    check-cast p1, Lcom/apple/android/medialibrary/results/SVMediaError;

    .line 38
    .line 39
    const-string p0, "mediaError"

    .line 40
    .line 41
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 42
    .line 43
    .line 44
    invoke-virtual {p1}, Lcom/apple/android/medialibrary/results/SVMediaError;->code()Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 45
    .line 46
    .line 47
    move-result-object p0

    .line 48
    sget-object p1, Lcom/apple/android/medialibrary/results/SVMediaError$a;->NoError:Lcom/apple/android/medialibrary/results/SVMediaError$a;

    .line 49
    .line 50
    check-cast v0, LD9/c;

    .line 51
    .line 52
    if-eq p0, p1, :cond_0

    .line 53
    .line 54
    invoke-virtual {v0}, LD9/q;->a()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {v0}, LD9/q;->c()V

    .line 59
    .line 60
    .line 61
    :goto_0
    return-void

    .line 62
    nop

    .line 63
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    check-cast p1, LZg/w;

    .line 2
    .line 3
    iget-object p0, p0, LC2/a;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p0, LJ4/n2;

    .line 6
    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    .line 9
    .line 10
    sget-object p0, LZg/x;->a:LZg/x;

    .line 11
    .line 12
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 13
    .line 14
    .line 15
    sget-object p0, LZg/x;->b:LCk/q0;

    .line 16
    .line 17
    invoke-virtual {p0, p1}, LCk/q0;->b(Ljava/lang/Object;)Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    const-string v0, "SessionEvents.SESSION_EVENT_ENCODER.encode(value)"

    .line 22
    .line 23
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-object p1, p1, LZg/w;->a:LZg/k;

    .line 27
    .line 28
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    sget-object p1, LGj/b;->b:Ljava/nio/charset/Charset;

    .line 32
    .line 33
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const-string p1, "this as java.lang.String).getBytes(charset)"

    .line 38
    .line 39
    invoke-static {p0, p1}, Lkotlin/jvm/internal/l;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    .line 41
    .line 42
    return-object p0
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget v0, p0, LC2/a;->a:I

    .line 2
    .line 3
    check-cast p1, Lz3/F$c;

    .line 4
    .line 5
    packed-switch v0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, LC2/a;->b:Ljava/lang/Object;

    .line 9
    .line 10
    check-cast p0, LJ4/o1;

    .line 11
    .line 12
    iget-object p0, p0, LJ4/o1;->p:LJ4/o1$c;

    .line 13
    .line 14
    iget-object p0, p0, LJ4/o1$c;->a:LJ4/m4;

    .line 15
    .line 16
    iget-object p0, p0, LJ4/m4;->B:Lz3/y;

    .line 17
    .line 18
    invoke-interface {p1, p0}, Lz3/F$c;->onMediaMetadataChanged(Lz3/y;)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :pswitch_0
    iget-object p0, p0, LC2/a;->b:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p0, Lz3/z;

    .line 25
    .line 26
    invoke-interface {p1, p0}, Lz3/F$c;->onMetadata(Lz3/z;)V

    .line 27
    .line 28
    .line 29
    return-void

    .line 30
    nop

    .line 31
    :pswitch_data_0
    .packed-switch 0x3
        :pswitch_0
    .end packed-switch
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LC2/a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    iget p0, p0, LC2/a;->a:I

    .line 4
    .line 5
    packed-switch p0, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    check-cast v0, LV/z;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lcom/apple/android/music/concerts/ConcertHubLocationViewModel;->c(LV/z;Ljava/lang/Object;)V

    .line 11
    .line 12
    .line 13
    return-void

    .line 14
    :pswitch_0
    sget p0, Landroidx/credentials/playservices/HiddenActivity;->c:I

    .line 15
    .line 16
    check-cast v0, LC2/k;

    .line 17
    .line 18
    invoke-virtual {v0, p1}, LC2/k;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    nop

    .line 23
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public onTouchExplorationStateChanged(Z)V
    .locals 1

    .line 1
    iget-object p0, p0, LC2/a;->b:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast p0, LGf/q;

    .line 4
    .line 5
    iget-object v0, p0, LGf/q;->h:Landroid/widget/AutoCompleteTextView;

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    invoke-static {v0}, Lcom/apple/android/music/library3/X0;->f(Landroid/widget/EditText;)Z

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 14
    .line 15
    if-eqz p1, :cond_0

    .line 16
    .line 17
    const/4 p1, 0x2

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x1

    .line 20
    :goto_0
    sget-object v0, Lx2/E;->a:Ljava/util/WeakHashMap;

    .line 21
    .line 22
    iget-object p0, p0, LGf/r;->d:Lcom/google/android/material/internal/CheckableImageButton;

    .line 23
    .line 24
    invoke-virtual {p0, p1}, Landroid/view/View;->setImportantForAccessibility(I)V

    .line 25
    .line 26
    .line 27
    :cond_1
    return-void
.end method
