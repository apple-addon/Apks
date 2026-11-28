.class public final Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\u0008\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001b\u0010\n\u001a\u00020\t2\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000cH\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u000cH\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u000eJ\r\u0010\u0012\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u001c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0016\u0010\u0017R\u001a\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u0015\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;",
        "",
        "Landroid/content/Context;",
        "context",
        "",
        "",
        "scripts",
        "<init>",
        "(Landroid/content/Context;Ljava/util/List;)V",
        "",
        "replaceUserScripts",
        "(Ljava/util/List;)Z",
        "LFj/i;",
        "getAllScripts$AMSUIKit_release",
        "()LFj/i;",
        "getAllScripts",
        "getUserScriptsOnly$AMSUIKit_release",
        "getUserScriptsOnly",
        "getScriptsAsHTMLTags",
        "()Ljava/lang/String;",
        "userScripts",
        "Ljava/util/List;",
        "hasLoadedCurrentUserScripts",
        "Z",
        "AMSUIKit_release"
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
.field public static final $stable:I = 0x8


# instance fields
.field private hasLoadedCurrentUserScripts:Z

.field private final scripts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private userScripts:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    const/4 v0, 0x1

    .line 2
    const-string v1, "context"

    .line 3
    .line 4
    invoke-static {p1, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    .line 6
    .line 7
    const-string v1, "scripts"

    .line 8
    .line 9
    invoke-static {p2, v1}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    sget-object v1, Lbi/x;->a:Lbi/x;

    .line 16
    .line 17
    iput-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->userScripts:Ljava/util/List;

    .line 18
    .line 19
    sget v1, Lcom/apple/applemediaservices/amsuikit/R$raw;->js_ams_adaptor:I

    .line 20
    .line 21
    invoke-static {p1, v1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScriptsKt;->access$loadResourcesAsString(Landroid/content/Context;I)Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p1

    .line 25
    filled-new-array {p1}, [Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lbi/n;->L([Ljava/lang/Object;)LFj/i;

    .line 30
    .line 31
    .line 32
    move-result-object p1

    .line 33
    check-cast p2, Ljava/lang/Iterable;

    .line 34
    .line 35
    invoke-static {p2}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 36
    .line 37
    .line 38
    move-result-object p2

    .line 39
    const/4 v1, 0x2

    .line 40
    new-array v1, v1, [LFj/i;

    .line 41
    .line 42
    const/4 v2, 0x0

    .line 43
    aput-object p1, v1, v2

    .line 44
    .line 45
    aput-object p2, v1, v0

    .line 46
    .line 47
    invoke-static {v1}, Lbi/n;->L([Ljava/lang/Object;)LFj/i;

    .line 48
    .line 49
    .line 50
    move-result-object p1

    .line 51
    new-instance p2, LEc/a;

    .line 52
    .line 53
    invoke-direct {p2, v0}, LEc/a;-><init>(I)V

    .line 54
    .line 55
    .line 56
    invoke-static {p1, p2}, LFj/p;->v(LFj/i;Loi/l;)LFj/f;

    .line 57
    .line 58
    .line 59
    move-result-object p1

    .line 60
    invoke-static {p1}, LFj/t;->M(LFj/i;)Ljava/util/List;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->scripts:Ljava/util/List;

    .line 65
    .line 66
    return-void
.end method

.method public static synthetic a(Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->getScriptsAsHTMLTags$lambda$4(Ljava/lang/String;)Ljava/lang/CharSequence;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final getScriptsAsHTMLTags$lambda$4(Ljava/lang/String;)Ljava/lang/CharSequence;
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    const-string v1, "<script>"

    .line 9
    .line 10
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    const-string p0, "</script>"

    .line 17
    .line 18
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    .line 20
    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method


# virtual methods
.method public final getAllScripts$AMSUIKit_release()LFj/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->hasLoadedCurrentUserScripts:Z

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->userScripts:Ljava/util/List;

    .line 6
    .line 7
    check-cast v0, Ljava/lang/Iterable;

    .line 8
    .line 9
    invoke-static {v0}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    monitor-exit p0

    .line 14
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->scripts:Ljava/util/List;

    .line 15
    .line 16
    check-cast p0, Ljava/lang/Iterable;

    .line 17
    .line 18
    invoke-static {p0}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 19
    .line 20
    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0, v0}, LFj/t;->J(LFj/i;LFj/i;)LFj/f;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    return-object p0

    .line 27
    :catchall_0
    move-exception v0

    .line 28
    monitor-exit p0

    .line 29
    throw v0
.end method

.method public final getScriptsAsHTMLTags()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->getAllScripts$AMSUIKit_release()LFj/i;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    new-instance v0, Lcom/apple/android/music/data/emoji/db/dao/d;

    .line 6
    .line 7
    const/4 v1, 0x2

    .line 8
    invoke-direct {v0, v1}, Lcom/apple/android/music/data/emoji/db/dao/d;-><init>(I)V

    .line 9
    .line 10
    .line 11
    const/16 v1, 0x1e

    .line 12
    .line 13
    const-string v2, "\n"

    .line 14
    .line 15
    invoke-static {p0, v2, v0, v1}, LFj/t;->F(LFj/i;Ljava/lang/String;Lcom/apple/android/music/data/emoji/db/dao/d;I)Ljava/lang/String;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method

.method public final getUserScriptsOnly$AMSUIKit_release()LFj/i;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LFj/i<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    monitor-enter p0

    .line 2
    const/4 v0, 0x1

    .line 3
    :try_start_0
    iput-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->hasLoadedCurrentUserScripts:Z

    .line 4
    .line 5
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->userScripts:Ljava/util/List;

    .line 6
    .line 7
    check-cast v0, Ljava/lang/Iterable;

    .line 8
    .line 9
    invoke-static {v0}, Lbi/v;->Q(Ljava/lang/Iterable;)Lbi/u;

    .line 10
    .line 11
    .line 12
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    monitor-exit p0

    .line 14
    return-object v0

    .line 15
    :catchall_0
    move-exception v0

    .line 16
    monitor-exit p0

    .line 17
    throw v0
.end method

.method public final replaceUserScripts(Ljava/util/List;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    const-string v0, "scripts"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->userScripts:Ljava/util/List;

    .line 8
    .line 9
    iget-boolean p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->hasLoadedCurrentUserScripts:Z

    .line 10
    .line 11
    const/4 v0, 0x0

    .line 12
    iput-boolean v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerScripts;->hasLoadedCurrentUserScripts:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    .line 14
    monitor-exit p0

    .line 15
    return p1

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    monitor-exit p0

    .line 18
    throw p1
.end method
