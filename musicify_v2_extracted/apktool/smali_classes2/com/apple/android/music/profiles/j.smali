.class public final synthetic Lcom/apple/android/music/profiles/j;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/b0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(IILcom/apple/android/music/mediaapi/models/MediaEntity;Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p4, p0, Lcom/apple/android/music/profiles/j;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 5
    .line 6
    iput-object p5, p0, Lcom/apple/android/music/profiles/j;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/j;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 9
    .line 10
    iput p1, p0, Lcom/apple/android/music/profiles/j;->d:I

    .line 11
    .line 12
    iput-object p6, p0, Lcom/apple/android/music/profiles/j;->e:Ljava/lang/String;

    .line 13
    .line 14
    iput p2, p0, Lcom/apple/android/music/profiles/j;->f:I

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final onModelBound(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 9

    .line 1
    move-object v6, p1

    .line 2
    check-cast v6, Lcom/apple/android/music/m0;

    .line 3
    .line 4
    move-object v7, p2

    .line 5
    check-cast v7, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/profiles/j;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/profiles/j;->c:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 10
    .line 11
    iget-object v4, p0, Lcom/apple/android/music/profiles/j;->e:Ljava/lang/String;

    .line 12
    .line 13
    iget v5, p0, Lcom/apple/android/music/profiles/j;->f:I

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/profiles/j;->b:Ljava/lang/String;

    .line 16
    .line 17
    iget v3, p0, Lcom/apple/android/music/profiles/j;->d:I

    .line 18
    .line 19
    move v8, p3

    .line 20
    invoke-static/range {v0 .. v8}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->r(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/MediaEntity;ILjava/lang/String;ILcom/apple/android/music/m0;Lcom/airbnb/epoxy/l$a;I)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
