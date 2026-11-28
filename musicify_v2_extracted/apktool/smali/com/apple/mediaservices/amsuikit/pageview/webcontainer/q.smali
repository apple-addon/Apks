.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z

.field public final synthetic e:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

.field public final synthetic f:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

.field public final synthetic g:Loi/a;

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->b:LO0/i;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->d:Z

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->e:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->f:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->g:Loi/a;

    .line 17
    .line 18
    iput p8, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->h:I

    .line 19
    .line 20
    iput p9, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->j:I

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lz0/n;

    .line 3
    .line 4
    check-cast p2, Ljava/lang/Integer;

    .line 5
    .line 6
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 7
    .line 8
    .line 9
    move-result v10

    .line 10
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->a:Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;

    .line 11
    .line 12
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->g:Loi/a;

    .line 13
    .line 14
    iget v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->h:I

    .line 15
    .line 16
    iget v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->j:I

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->b:LO0/i;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->c:Ljava/lang/String;

    .line 21
    .line 22
    iget-boolean v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->d:Z

    .line 23
    .line 24
    iget-object v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->e:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;

    .line 25
    .line 26
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/q;->f:Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;

    .line 27
    .line 28
    invoke-static/range {v0 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButtonKt;->a(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitButton;LO0/i;Ljava/lang/String;ZLcom/apple/mediaservices/amsuikit/ui/components/ButtonStyle;Lcom/apple/mediaservices/amsuikit/ui/components/ButtonLoadingState;Loi/a;IILz0/n;I)Lkotlin/Unit;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
