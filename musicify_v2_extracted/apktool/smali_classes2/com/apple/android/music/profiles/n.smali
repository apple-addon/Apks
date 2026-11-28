.class public final synthetic Lcom/apple/android/music/profiles/n;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/n;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/n;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/n;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/apple/android/music/profiles/n;->d:Ljava/lang/String;

    .line 11
    .line 12
    iput p5, p0, Lcom/apple/android/music/profiles/n;->e:I

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lcom/apple/android/music/v1;

    .line 3
    .line 4
    move-object v6, p2

    .line 5
    check-cast v6, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/profiles/n;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 8
    .line 9
    iget-object v1, p0, Lcom/apple/android/music/profiles/n;->b:Ljava/lang/String;

    .line 10
    .line 11
    iget-object v2, p0, Lcom/apple/android/music/profiles/n;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    iget-object v3, p0, Lcom/apple/android/music/profiles/n;->d:Ljava/lang/String;

    .line 14
    .line 15
    iget v4, p0, Lcom/apple/android/music/profiles/n;->e:I

    .line 16
    .line 17
    move v7, p3

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->d(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;Ljava/lang/String;ILcom/apple/android/music/v1;Lcom/airbnb/epoxy/l$a;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
