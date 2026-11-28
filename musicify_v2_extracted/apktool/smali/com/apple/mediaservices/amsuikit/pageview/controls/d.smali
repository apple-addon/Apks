.class public final synthetic Lcom/apple/mediaservices/amsuikit/pageview/controls/d;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/p;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LO0/i;

.field public final synthetic c:Z

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Z

.field public final synthetic f:Lb0/S0;

.field public final synthetic g:Loi/l;

.field public final synthetic h:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->b:LO0/i;

    .line 7
    .line 8
    iput-boolean p3, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->c:Z

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->f:Lb0/S0;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->g:Loi/l;

    .line 17
    .line 18
    iput p8, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->h:I

    .line 19
    .line 20
    iput p9, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->j:I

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
    iget-object v0, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->a:Ljava/lang/String;

    .line 11
    .line 12
    iget-object v6, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->g:Loi/l;

    .line 13
    .line 14
    iget v7, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->h:I

    .line 15
    .line 16
    iget v8, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->j:I

    .line 17
    .line 18
    iget-object v1, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->b:LO0/i;

    .line 19
    .line 20
    iget-boolean v2, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->c:Z

    .line 21
    .line 22
    iget-object v3, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->d:Ljava/lang/String;

    .line 23
    .line 24
    iget-boolean v4, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->e:Z

    .line 25
    .line 26
    iget-object v5, p0, Lcom/apple/mediaservices/amsuikit/pageview/controls/d;->f:Lb0/S0;

    .line 27
    .line 28
    invoke-static/range {v0 .. v10}, Lcom/apple/mediaservices/amsuikit/pageview/controls/PhoneNumberFieldKt;->a(Ljava/lang/String;LO0/i;ZLjava/lang/String;ZLb0/S0;Loi/l;IILz0/n;I)Lkotlin/Unit;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    return-object p0
.end method
