.class public final Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;,
        Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$OptionsBuilder;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u000c\rB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J$\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\nH\u0087@\u00a2\u0006\u0002\u0010\u000b\u00a8\u0006\u000e"
    }
    d2 = {
        "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;",
        "",
        "<init>",
        "()V",
        "perform",
        "Lcom/apple/mediaservices/amskit/bindings/Expected;",
        "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;",
        "amsKit",
        "Lcom/apple/mediaservices/amskit/AMSKit;",
        "options",
        "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;",
        "(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "OptionsBuilder",
        "Options",
        "AMSKit_fullRelease"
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
.field public static final INSTANCE:Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;

    .line 2
    .line 3
    invoke-direct {v0}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;->INSTANCE:Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask;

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
.method public final perform(Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/apple/mediaservices/amskit/AMSKit;",
            "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcom/apple/mediaservices/amskit/bindings/Expected<",
            "Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkResult;",
            ">;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance p0, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1;

    .line 2
    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-direct {p0, v0, p1, p2, p2}, Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$perform$$inlined$launchWithCancellationListener$1;-><init>(Lkotlin/coroutines/Continuation;Lcom/apple/mediaservices/amskit/AMSKit;Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;Lcom/apple/mediaservices/amskit/channellinking/ChannelLinkTask$Options;)V

    .line 5
    .line 6
    .line 7
    invoke-static {p0, p3}, LNj/H;->e(Loi/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
