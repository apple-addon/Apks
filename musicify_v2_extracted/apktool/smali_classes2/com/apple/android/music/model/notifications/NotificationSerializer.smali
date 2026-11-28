.class public final Lcom/apple/android/music/model/notifications/NotificationSerializer;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c6\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J,\u0010\u0008\u001a\u0004\u0018\u00018\u0000\"\u0006\u0008\u0000\u0010\u0004\u0018\u00012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0082\u0008\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u00a2\u0006\u0004\u0008\u001a\u0010\u001eJ\u0017\u0010 \u001a\u00020\u00052\u0008\u0010\u001f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\u0008 \u0010!R\u0014\u0010\"\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\"\u0010#R\u0017\u0010%\u001a\u00020$8\u0006\u00a2\u0006\u000c\n\u0004\u0008%\u0010&\u001a\u0004\u0008\'\u0010(\u00a8\u0006)"
    }
    d2 = {
        "Lcom/apple/android/music/model/notifications/NotificationSerializer;",
        "",
        "<init>",
        "()V",
        "T",
        "",
        "jsonString",
        "method",
        "decode",
        "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;",
        "Lcom/apple/android/music/model/notifications/Message;",
        "parseMessage",
        "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Message;",
        "Lcom/apple/android/music/model/notifications/SilentPayload;",
        "parseSilentPayload",
        "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/SilentPayload;",
        "Lcom/apple/android/music/model/notifications/Payload;",
        "parsePayload",
        "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Payload;",
        "Lcom/apple/android/music/model/notifications/CloudPayload;",
        "parseCloudPayload",
        "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CloudPayload;",
        "Lcom/apple/android/music/model/notifications/ApsPayload;",
        "parseApsPayload",
        "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;",
        "Lcom/apple/android/music/model/notifications/AccountFlags;",
        "parseAccountFlags",
        "(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/AccountFlags;",
        "Lgk/l;",
        "element",
        "(Lgk/l;)Lcom/apple/android/music/model/notifications/AccountFlags;",
        "payload",
        "toJson",
        "(Lcom/apple/android/music/model/notifications/Payload;)Ljava/lang/String;",
        "TAG",
        "Ljava/lang/String;",
        "Lgk/c;",
        "json",
        "Lgk/c;",
        "getJson",
        "()Lgk/c;",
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
.field public static final INSTANCE:Lcom/apple/android/music/model/notifications/NotificationSerializer;

.field private static final TAG:Ljava/lang/String;

.field private static final json:Lgk/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/android/music/model/notifications/NotificationSerializer;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->INSTANCE:Lcom/apple/android/music/model/notifications/NotificationSerializer;

    .line 7
    .line 8
    const-string v0, "NotificationSerializer"

    .line 9
    .line 10
    sput-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->TAG:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v0, LSa/E;

    .line 13
    .line 14
    const/4 v1, 0x3

    .line 15
    invoke-direct {v0, v1}, LSa/E;-><init>(I)V

    .line 16
    .line 17
    .line 18
    invoke-static {v0}, Lgk/s;->a(Loi/l;)Lgk/r;

    .line 19
    .line 20
    .line 21
    move-result-object v0

    .line 22
    sput-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 23
    .line 24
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

.method public static synthetic a(Lgk/g;)Lkotlin/Unit;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json$lambda$0(Lgk/g;)Lkotlin/Unit;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final decode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")TT;"
        }
    .end annotation

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result p1

    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    sget-object p1, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 12
    .line 13
    iget-object p1, p1, Lgk/c;->b:Lik/c;

    .line 14
    .line 15
    invoke-static {}, Lkotlin/jvm/internal/l;->l()V

    .line 16
    .line 17
    .line 18
    throw p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :catch_0
    :cond_1
    :goto_0
    return-object p0
.end method

.method private static final json$lambda$0(Lgk/g;)Lkotlin/Unit;
    .locals 2

    .line 1
    const-string v0, "$this$Json"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lgk/g;->c:Z

    .line 8
    .line 9
    iput-boolean v0, p0, Lgk/g;->d:Z

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    iput-boolean v1, p0, Lgk/g;->e:Z

    .line 13
    .line 14
    iput-boolean v0, p0, Lgk/g;->g:Z

    .line 15
    .line 16
    iput-boolean v0, p0, Lgk/g;->a:Z

    .line 17
    .line 18
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    .line 20
    return-object p0
.end method


# virtual methods
.method public final getJson()Lgk/c;
    .locals 0

    .line 1
    sget-object p0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 2
    .line 3
    return-object p0
.end method

.method public final parseAccountFlags(Lgk/l;)Lcom/apple/android/music/model/notifications/AccountFlags;
    .locals 2

    const/4 p0, 0x0

    if-nez p1, :cond_0

    return-object p0

    .line 1
    :cond_0
    :try_start_0
    sget-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 2
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lcom/apple/android/music/model/notifications/AccountFlags;->Companion:Lcom/apple/android/music/model/notifications/AccountFlags$Companion;

    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/AccountFlags$Companion;->serializer()Lbk/c;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lgk/c;->a(Lbk/b;Lgk/l;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/apple/android/music/model/notifications/AccountFlags;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    .line 3
    :catch_0
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    return-object p0
.end method

.method public final parseAccountFlags(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/AccountFlags;
    .locals 2

    const/4 p0, 0x0

    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    :try_start_0
    sget-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lcom/apple/android/music/model/notifications/AccountFlags;->Companion:Lcom/apple/android/music/model/notifications/AccountFlags$Companion;

    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/AccountFlags$Companion;->serializer()Lbk/c;

    move-result-object v1

    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 7
    :catch_0
    :cond_1
    :goto_0
    check-cast p0, Lcom/apple/android/music/model/notifications/AccountFlags;

    return-object p0
.end method

.method public final parseApsPayload(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/ApsPayload;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    sget-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/model/notifications/ApsPayload;->Companion:Lcom/apple/android/music/model/notifications/ApsPayload$Companion;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/ApsPayload$Companion;->serializer()Lbk/c;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :catch_0
    :cond_1
    :goto_0
    check-cast p0, Lcom/apple/android/music/model/notifications/ApsPayload;

    .line 31
    .line 32
    return-object p0
.end method

.method public final parseCloudPayload(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/CloudPayload;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    sget-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/model/notifications/CloudPayload;->Companion:Lcom/apple/android/music/model/notifications/CloudPayload$Companion;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/CloudPayload$Companion;->serializer()Lbk/c;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :catch_0
    :cond_1
    :goto_0
    check-cast p0, Lcom/apple/android/music/model/notifications/CloudPayload;

    .line 31
    .line 32
    return-object p0
.end method

.method public final parseMessage(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Message;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    sget-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/model/notifications/Message;->Companion:Lcom/apple/android/music/model/notifications/Message$Companion;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/Message$Companion;->serializer()Lbk/c;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :catch_0
    :cond_1
    :goto_0
    check-cast p0, Lcom/apple/android/music/model/notifications/Message;

    .line 31
    .line 32
    return-object p0
.end method

.method public final parsePayload(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/Payload;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    sget-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/model/notifications/Payload;->Companion:Lcom/apple/android/music/model/notifications/Payload$Companion;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/Payload$Companion;->serializer()Lbk/c;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :catch_0
    :cond_1
    :goto_0
    check-cast p0, Lcom/apple/android/music/model/notifications/Payload;

    .line 31
    .line 32
    return-object p0
.end method

.method public final parseSilentPayload(Ljava/lang/String;)Lcom/apple/android/music/model/notifications/SilentPayload;
    .locals 2

    .line 1
    const/4 p0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 3
    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 5
    .line 6
    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_0

    .line 9
    .line 10
    goto :goto_0

    .line 11
    :cond_0
    :try_start_0
    sget-object v0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 12
    .line 13
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    .line 15
    .line 16
    sget-object v1, Lcom/apple/android/music/model/notifications/SilentPayload;->Companion:Lcom/apple/android/music/model/notifications/SilentPayload$Companion;

    .line 17
    .line 18
    invoke-virtual {v1}, Lcom/apple/android/music/model/notifications/SilentPayload$Companion;->serializer()Lbk/c;

    .line 19
    .line 20
    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Lck/a;->b(Lbk/c;)Lbk/c;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 30
    :catch_0
    :cond_1
    :goto_0
    check-cast p0, Lcom/apple/android/music/model/notifications/SilentPayload;

    .line 31
    .line 32
    return-object p0
.end method

.method public final toJson(Lcom/apple/android/music/model/notifications/Payload;)Ljava/lang/String;
    .locals 1

    .line 1
    if-nez p1, :cond_0

    .line 2
    .line 3
    goto :goto_0

    .line 4
    :cond_0
    :try_start_0
    sget-object p0, Lcom/apple/android/music/model/notifications/NotificationSerializer;->json:Lgk/c;

    .line 5
    .line 6
    sget-object v0, Lcom/apple/android/music/model/notifications/Payload;->Companion:Lcom/apple/android/music/model/notifications/Payload$Companion;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/apple/android/music/model/notifications/Payload$Companion;->serializer()Lbk/c;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {p0, v0, p1}, Lgk/c;->d(Lbk/c;Ljava/lang/Object;)Ljava/lang/String;

    .line 13
    .line 14
    .line 15
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    return-object p0

    .line 17
    :catch_0
    :goto_0
    const-string p0, "null"

    .line 18
    .line 19
    return-object p0
.end method
