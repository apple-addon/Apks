.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LS/t1;

.field public final synthetic b:LO1/c;


# direct methods
.method public synthetic constructor <init>(LS/t1;LO1/c;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Q;->a:LS/t1;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Q;->b:LO1/c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Q;->a:LS/t1;

    .line 2
    .line 3
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/Q;->b:LO1/c;

    .line 4
    .line 5
    invoke-static {v0, p0}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitView$TrackLifecycle$2$1;->c(LS/t1;LO1/c;)Ljava/util/List;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method
