.class public final synthetic Lcom/apple/android/music/radio2/h;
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


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/radio2/h;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/radio2/h;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/radio2/h;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/radio2/h;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput-boolean p5, p0, Lcom/apple/android/music/radio2/h;->e:Z

    .line 13
    .line 14
    iput-object p6, p0, Lcom/apple/android/music/radio2/h;->f:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 15
    .line 16
    iput-object p7, p0, Lcom/apple/android/music/radio2/h;->g:Lcom/apple/android/music/common/S0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 10

    .line 1
    move-object v7, p1

    .line 2
    check-cast v7, Lcom/apple/android/music/z0;

    .line 3
    .line 4
    move-object v8, p2

    .line 5
    check-cast v8, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v5, p0, Lcom/apple/android/music/radio2/h;->f:Lcom/apple/android/music/radio2/RadioEpoxyController;

    .line 8
    .line 9
    iget-object v6, p0, Lcom/apple/android/music/radio2/h;->g:Lcom/apple/android/music/common/S0;

    .line 10
    .line 11
    iget-object v0, p0, Lcom/apple/android/music/radio2/h;->a:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    iget-object v1, p0, Lcom/apple/android/music/radio2/h;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 14
    .line 15
    iget-object v2, p0, Lcom/apple/android/music/radio2/h;->c:Ljava/lang/String;

    .line 16
    .line 17
    iget-object v3, p0, Lcom/apple/android/music/radio2/h;->d:Ljava/lang/String;

    .line 18
    .line 19
    iget-boolean v4, p0, Lcom/apple/android/music/radio2/h;->e:Z

    .line 20
    .line 21
    move v9, p3

    .line 22
    invoke-static/range {v0 .. v9}, Lcom/apple/android/music/radio2/RadioEpoxyController;->b(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;Ljava/lang/String;ZLcom/apple/android/music/radio2/RadioEpoxyController;Lcom/apple/android/music/common/S0;Lcom/apple/android/music/z0;Lcom/airbnb/epoxy/l$a;I)V

    .line 23
    .line 24
    .line 25
    return-void
.end method
