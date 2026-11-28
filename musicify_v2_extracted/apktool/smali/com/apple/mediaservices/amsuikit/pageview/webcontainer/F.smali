.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Lz0/r0;


# direct methods
.method public synthetic constructor <init>(Lz0/r0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/F;->a:Lz0/r0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/F;->a:Lz0/r0;

    .line 8
    .line 9
    invoke-static {p0, p1}, Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/UIKitNavigationView$Render$2;->b(Lz0/r0;I)Lkotlin/Unit;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
