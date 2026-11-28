.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

.field public final synthetic f:Ljava/lang/String;

.field public final synthetic g:Loi/a;

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;Ljava/lang/String;ZZLcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;Ljava/lang/String;Loi/a;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->c:Z

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->e:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->f:Ljava/lang/String;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->g:Loi/a;

    .line 17
    .line 18
    iput p8, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->h:I

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    move-object v8, p1

    .line 2
    check-cast v8, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v9

    .line 10
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->g:Loi/a;

    .line 11
    .line 12
    iget v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->h:I

    .line 13
    .line 14
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;

    .line 15
    .line 16
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->b:Ljava/lang/String;

    .line 17
    .line 18
    iget-boolean v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->c:Z

    .line 19
    .line 20
    iget-boolean v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->d:Z

    .line 21
    .line 22
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->e:Lcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;

    .line 23
    .line 24
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/n;->f:Ljava/lang/String;

    .line 25
    .line 26
    invoke-static/range {v0 .. v9}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitBarButtonItemKt;->f(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/BarImage;Ljava/lang/String;ZZLcom/apple/mediaservices/amskit/webcontainers/WebButtonModel$Style;Ljava/lang/String;Loi/a;ILz0/n;I)Lkotlin/Unit;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method
