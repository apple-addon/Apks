.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/g0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;

.field public final synthetic b:Loi/p;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/g0;->a:Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/g0;->b:Loi/p;

    .line 7
    .line 8
    iput p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/g0;->c:I

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Lz0/n;

    .line 2
    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 4
    .line 5
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/g0;->a:Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;

    .line 10
    .line 11
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/g0;->b:Loi/p;

    .line 12
    .line 13
    iget p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/g0;->c:I

    .line 14
    .line 15
    invoke-static {v0, v1, p0, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/WebContainerViewThemeKt;->a(Lcom/apple/mediaservices/amskit/webcontainers/UserInterfaceStyle;Loi/p;ILz0/n;I)Lkotlin/Unit;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
