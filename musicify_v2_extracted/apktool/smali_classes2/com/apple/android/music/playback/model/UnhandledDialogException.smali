.class public final Lcom/apple/android/music/playback/model/UnhandledDialogException;
.super Ljava/io/IOException;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/playback/model/UnhandledDialogException$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0010\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0003J\u0006\u0010\u0011\u001a\u00020\u0003R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u0007\u0010\u0008\"\u0004\u0008\t\u0010\u0005R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000b\u0010\u0008\"\u0004\u0008\u000c\u0010\u0005R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\u0008\u000e\u0010\u0008\"\u0004\u0008\u000f\u0010\u0005\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/apple/android/music/playback/model/UnhandledDialogException;",
        "Ljava/io/IOException;",
        "dialogInfo",
        "",
        "<init>",
        "(Ljava/lang/String;)V",
        "dialogTitle",
        "getDialogTitle",
        "()Ljava/lang/String;",
        "setDialogTitle",
        "dialogMessage",
        "getDialogMessage",
        "setDialogMessage",
        "dialogKind",
        "getDialogKind",
        "setDialogKind",
        "getReadableDialogText",
        "getFormattedDialogText",
        "Companion",
        "SV_MediaPlayback_fuseRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lcom/apple/android/music/playback/model/UnhandledDialogException$Companion;

.field private static final TAG:Ljava/lang/String;


# instance fields
.field private dialogKind:Ljava/lang/String;

.field private dialogMessage:Ljava/lang/String;

.field private dialogTitle:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/playback/model/UnhandledDialogException$Companion;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/apple/android/music/playback/model/UnhandledDialogException$Companion;-><init>(Lkotlin/jvm/internal/g;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->Companion:Lcom/apple/android/music/playback/model/UnhandledDialogException$Companion;

    .line 8
    .line 9
    const-string v0, "UnhandledDialogException"

    .line 10
    .line 11
    sput-object v0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->TAG:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    const-string v0, "dialogInfo"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    const-string v0, ""

    .line 10
    .line 11
    iput-object v0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogTitle:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogMessage:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogKind:Ljava/lang/String;

    .line 16
    .line 17
    const-string v0, "UnhandledDialogException: "

    .line 18
    .line 19
    invoke-static {p1, v0}, LGj/A;->V(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    const-string v0, "{"

    .line 24
    .line 25
    invoke-static {p1, v0}, LGj/A;->V(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    const-string v0, "}"

    .line 30
    .line 31
    invoke-static {p1, v0}, LGj/A;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    const-string v0, "}, {"

    .line 36
    .line 37
    filled-new-array {v0}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    const/4 v1, 0x6

    .line 42
    invoke-static {p1, v0, v1}, LGj/A;->a0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    .line 43
    .line 44
    .line 45
    move-result-object p1

    .line 46
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    const/4 v1, 0x3

    .line 51
    if-eq v0, v1, :cond_0

    .line 52
    .line 53
    return-void

    .line 54
    :cond_0
    const/4 v0, 0x0

    .line 55
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    check-cast v0, Ljava/lang/String;

    .line 60
    .line 61
    iput-object v0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogTitle:Ljava/lang/String;

    .line 62
    .line 63
    const/4 v0, 0x1

    .line 64
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    .line 66
    .line 67
    move-result-object v0

    .line 68
    check-cast v0, Ljava/lang/String;

    .line 69
    .line 70
    iput-object v0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogMessage:Ljava/lang/String;

    .line 71
    .line 72
    const/4 v0, 0x2

    .line 73
    invoke-interface {p1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 74
    .line 75
    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Ljava/lang/String;

    .line 78
    .line 79
    iput-object p1, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogKind:Ljava/lang/String;

    .line 80
    .line 81
    return-void
.end method


# virtual methods
.method public final getDialogKind()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogKind:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDialogMessage()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogMessage:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getDialogTitle()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogTitle:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final getFormattedDialogText()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogTitle:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogMessage:Ljava/lang/String;

    .line 4
    .line 5
    const-string v1, "title: {"

    .line 6
    .line 7
    const-string v2, "}, message: {"

    .line 8
    .line 9
    const-string v3, "}"

    .line 10
    .line 11
    invoke-static {v1, v0, v2, p0, v3}, LJ3/j;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public final getReadableDialogText()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogTitle:Ljava/lang/String;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogMessage:Ljava/lang/String;

    .line 4
    .line 5
    const-string v1, " "

    .line 6
    .line 7
    invoke-static {v0, v1, p0}, LJ3/e;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public final setDialogKind(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogKind:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setDialogMessage(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogMessage:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final setDialogTitle(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/apple/android/music/playback/model/UnhandledDialogException;->dialogTitle:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method
