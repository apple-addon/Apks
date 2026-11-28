.class public final Lcom/apple/android/music/model/ContentTypeAware$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/ContentTypeAware;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u007f\u0010\u000f\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\n\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\r\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010JQ\u0010\u0015\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u0004*\u00020\u00112\u000c\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00072\u000c\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0007H\u0007\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Lcom/apple/android/music/model/ContentTypeAware$Companion;",
        "",
        "<init>",
        "()V",
        "T",
        "",
        "type",
        "Lkotlin/Function0;",
        "artistAction",
        "connectPostAction",
        "localNewPlaylistAction",
        "videoAction",
        "movieAction",
        "socialProfileAction",
        "defaultAction",
        "executeByContentType",
        "(ILoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;",
        "Lcom/apple/android/music/model/ContentTypeAware;",
        "folderAction",
        "smartAction",
        "geniusAction",
        "executeByPlaylistType",
        "(Lcom/apple/android/music/model/ContentTypeAware;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;",
        "SV_DataModel_release"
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
.field static final synthetic $$INSTANCE:Lcom/apple/android/music/model/ContentTypeAware$Companion;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/android/music/model/ContentTypeAware$Companion;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/model/ContentTypeAware$Companion;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/model/ContentTypeAware$Companion;->$$INSTANCE:Lcom/apple/android/music/model/ContentTypeAware$Companion;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final executeByContentType(ILoi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string p0, "artistAction"

    .line 2
    .line 3
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "connectPostAction"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "localNewPlaylistAction"

    .line 12
    .line 13
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "videoAction"

    .line 17
    .line 18
    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "movieAction"

    .line 22
    .line 23
    invoke-static {p6, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    const-string p0, "socialProfileAction"

    .line 27
    .line 28
    invoke-static {p7, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-string p0, "defaultAction"

    .line 32
    .line 33
    invoke-static {p8, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 34
    .line 35
    .line 36
    const/4 p0, 0x2

    .line 37
    if-eq p1, p0, :cond_5

    .line 38
    .line 39
    const/4 p0, 0x6

    .line 40
    if-eq p1, p0, :cond_4

    .line 41
    .line 42
    const/16 p0, 0xe

    .line 43
    .line 44
    if-eq p1, p0, :cond_5

    .line 45
    .line 46
    const/16 p0, 0x18

    .line 47
    .line 48
    if-eq p1, p0, :cond_3

    .line 49
    .line 50
    const/16 p0, 0x1e

    .line 51
    .line 52
    if-eq p1, p0, :cond_2

    .line 53
    .line 54
    const/16 p0, 0x21

    .line 55
    .line 56
    if-eq p1, p0, :cond_5

    .line 57
    .line 58
    const/16 p0, 0x25

    .line 59
    .line 60
    if-eq p1, p0, :cond_1

    .line 61
    .line 62
    const/16 p0, 0x2b

    .line 63
    .line 64
    if-eq p1, p0, :cond_0

    .line 65
    .line 66
    const/16 p0, 0x1a

    .line 67
    .line 68
    if-eq p1, p0, :cond_5

    .line 69
    .line 70
    const/16 p0, 0x1b

    .line 71
    .line 72
    if-eq p1, p0, :cond_5

    .line 73
    .line 74
    invoke-interface {p8}, Loi/a;->invoke()Ljava/lang/Object;

    .line 75
    .line 76
    .line 77
    move-result-object p0

    .line 78
    return-object p0

    .line 79
    :cond_0
    invoke-interface {p4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object p0

    .line 83
    return-object p0

    .line 84
    :cond_1
    invoke-interface {p7}, Loi/a;->invoke()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    return-object p0

    .line 89
    :cond_2
    invoke-interface {p6}, Loi/a;->invoke()Ljava/lang/Object;

    .line 90
    .line 91
    .line 92
    move-result-object p0

    .line 93
    return-object p0

    .line 94
    :cond_3
    invoke-interface {p3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object p0

    .line 98
    return-object p0

    .line 99
    :cond_4
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0

    .line 104
    :cond_5
    invoke-interface {p5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0
.end method

.method public final executeByPlaylistType(Lcom/apple/android/music/model/ContentTypeAware;Loi/a;Loi/a;Loi/a;Loi/a;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/apple/android/music/model/ContentTypeAware;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;",
            "Loi/a<",
            "+TT;>;)TT;"
        }
    .end annotation

    .line 1
    const-string p0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "folderAction"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "smartAction"

    .line 12
    .line 13
    invoke-static {p3, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const-string p0, "geniusAction"

    .line 17
    .line 18
    invoke-static {p4, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string p0, "defaultAction"

    .line 22
    .line 23
    invoke-static {p5, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    invoke-interface {p1}, Lcom/apple/android/music/model/ContentTypeAware;->isFolder()Z

    .line 27
    .line 28
    .line 29
    move-result p0

    .line 30
    if-eqz p0, :cond_0

    .line 31
    .line 32
    invoke-interface {p2}, Loi/a;->invoke()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :cond_0
    invoke-interface {p1}, Lcom/apple/android/music/model/ContentTypeAware;->isSmart()Z

    .line 38
    .line 39
    .line 40
    move-result p0

    .line 41
    if-eqz p0, :cond_1

    .line 42
    .line 43
    invoke-interface {p3}, Loi/a;->invoke()Ljava/lang/Object;

    .line 44
    .line 45
    .line 46
    move-result-object p0

    .line 47
    return-object p0

    .line 48
    :cond_1
    invoke-interface {p1}, Lcom/apple/android/music/model/ContentTypeAware;->isSmartGenius()Z

    .line 49
    .line 50
    .line 51
    move-result p0

    .line 52
    if-eqz p0, :cond_2

    .line 53
    .line 54
    invoke-interface {p4}, Loi/a;->invoke()Ljava/lang/Object;

    .line 55
    .line 56
    .line 57
    move-result-object p0

    .line 58
    return-object p0

    .line 59
    :cond_2
    invoke-interface {p5}, Loi/a;->invoke()Ljava/lang/Object;

    .line 60
    .line 61
    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method
