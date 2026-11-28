.class public final synthetic Lcom/apple/android/music/radio2/k;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Z

.field public final synthetic f:Lcom/apple/android/music/radio2/RadioEpoxyController;

.field public final synthetic g:Lcom/apple/android/music/common/S0;

.field public final synthetic h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic j:Lcom/apple/android/music/mediaapi/models/StationEvent;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/StationEvent;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/k;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/k;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/k;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/radio2/k;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/radio2/k;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/radio2/k;->f:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/radio2/k;->g:Lcom/apple/android/music/common/S0;

    .line 17
    .line 18
    iput-object p8, p0, Lcom/apple/android/music/radio2/k;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 19
    .line 20
    iput-object p9, p0, Lcom/apple/android/music/radio2/k;->j:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 21
    .line 22
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 12

    .line 1
    move-object v9, p1

    .line 2
    check-cast v9, Lcom/apple/android/music/C0;

    .line 3
    .line 4
    move-object v10, p2

    .line 5
    check-cast v10, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v5, p0, Lcom/apple/android/music/radio2/k;->f:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 8
    .line 9
    iget-object v7, p0, Lcom/apple/android/music/radio2/k;->h:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget-object v8, p0, Lcom/apple/android/music/radio2/k;->j:Lcom/apple/android/music/mediaapi/models/StationEvent;

    .line 12
    .line 13
    iget-object v0, p0, Lcom/apple/android/music/radio2/k;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/radio2/k;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 16
    .line 17
    iget-object v2, p0, Lcom/apple/android/music/radio2/k;->c:Ljava/lang/String;

    .line 18
    .line 19
    iget-object v3, p0, Lcom/apple/android/music/radio2/k;->d:Ljava/lang/String;

    .line 20
    .line 21
    iget-boolean v4, p0, Lcom/apple/android/music/radio2/k;->e:Z

    .line 22
    .line 23
    iget-object v6, p0, Lcom/apple/android/music/radio2/k;->g:Lcom/apple/android/music/common/S0;

    .line 24
    .line 25
    move v11, p3

    .line 26
    invoke-static/range {v0 .. v11}, Lcom/apple/android/music/radio2/RadioEpoxyController;->c(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/StationEvent;Lcom/apple/android/music/C0;Lcom/airbnb/epoxy/l$a;I)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
