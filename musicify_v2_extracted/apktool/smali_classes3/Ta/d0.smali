.class public final synthetic LTa/d0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lz0/t0;

.field public final synthetic c:Z

.field public final synthetic d:Lz0/t0;


# direct methods
.method public synthetic constructor <init>(ZLz0/t0;ZLz0/t0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, LTa/d0;->a:Z

    .line 5
    .line 6
    iput-object p2, p0, LTa/d0;->b:Lz0/t0;

    .line 7
    .line 8
    iput-boolean p3, p0, LTa/d0;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, LTa/d0;->d:Lz0/t0;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .line 1
    iget-object v0, p0, LTa/d0;->d:Lz0/t0;

    .line 2
    .line 3
    invoke-interface {v0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 8
    .line 9
    sget-object v1, Lcom/apple/android/music/collection/mediaapi/viewmodel/j;->GENERATED_TRACKS_LOADED:Lcom/apple/android/music/collection/mediaapi/viewmodel/j;

    .line 10
    .line 11
    iget-boolean v2, p0, LTa/d0;->a:Z

    .line 12
    .line 13
    iget-boolean v3, p0, LTa/d0;->c:Z

    .line 14
    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    if-eqz v2, :cond_1

    .line 18
    .line 19
    iget-object p0, p0, LTa/d0;->b:Lz0/t0;

    .line 20
    .line 21
    invoke-interface {p0}, Lz0/D1;->getValue()Ljava/lang/Object;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    check-cast p0, LTa/a;

    .line 26
    .line 27
    iget-object p0, p0, LTa/a;->a:Ljava/lang/Enum;

    .line 28
    .line 29
    sget-object v0, LTa/g;->EXIT:LTa/g;

    .line 30
    .line 31
    if-ne p0, v0, :cond_1

    .line 32
    .line 33
    if-eqz v3, :cond_1

    .line 34
    .line 35
    goto :goto_0

    .line 36
    :cond_0
    if-eqz v2, :cond_1

    .line 37
    .line 38
    if-eqz v3, :cond_1

    .line 39
    .line 40
    :goto_0
    const/4 p0, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    const/4 p0, 0x0

    .line 43
    :goto_1
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method
