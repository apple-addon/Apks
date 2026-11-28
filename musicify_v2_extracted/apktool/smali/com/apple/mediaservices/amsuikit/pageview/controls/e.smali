.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/controls/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LO0/i;

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(ILO0/i;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/e;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/e;->b:LO0/i;

    .line 7
    .line 8
    iput p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/e;->c:I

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
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/e;->b:LO0/i;

    .line 10
    .line 11
    iget v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/e;->c:I

    .line 12
    .line 13
    iget-object p0, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/e;->a:Ljava/lang/String;

    .line 14
    .line 15
    invoke-static {p0, v0, v1, p1, p2}, Lcom/apple/mediaservices/amsuikit/pageview/controls/SMSInputKt;->b(Ljava/lang/String;LO0/i;ILz0/n;I)Lkotlin/Unit;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
