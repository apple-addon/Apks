.class public final synthetic Lcom/apple/android/music/profiles/w;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/profiles/w;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/profiles/w;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/apple/android/music/profiles/w;->c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 9
    .line 10
    iput p4, p0, Lcom/apple/android/music/profiles/w;->d:I

    .line 11
    .line 12
    iput-object p5, p0, Lcom/apple/android/music/profiles/w;->e:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 8

    .line 1
    move-object v5, p1

    .line 2
    check-cast v5, Lcom/apple/android/music/F0;

    .line 3
    .line 4
    move-object v6, p2

    .line 5
    check-cast v6, Lcom/airbnb/epoxy/l$a;

    .line 6
    .line 7
    iget-object v0, p0, Lcom/apple/android/music/profiles/w;->a:Lcom/apple/android/music/profiles/BaseProfileEpoxyController;

    .line 8
    .line 9
    iget-object v2, p0, Lcom/apple/android/music/profiles/w;->c:Lcom/apple/android/music/mediaapi/models/internals/Relationship;

    .line 10
    .line 11
    iget v3, p0, Lcom/apple/android/music/profiles/w;->d:I

    .line 12
    .line 13
    iget-object v4, p0, Lcom/apple/android/music/profiles/w;->e:Ljava/lang/String;

    .line 14
    .line 15
    iget-object v1, p0, Lcom/apple/android/music/profiles/w;->b:Ljava/lang/String;

    .line 16
    .line 17
    move v7, p3

    .line 18
    invoke-static/range {v0 .. v7}, Lcom/apple/android/music/profiles/BaseProfileEpoxyController;->i(Lcom/apple/android/music/profiles/BaseProfileEpoxyController;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Relationship;ILjava/lang/String;Lcom/apple/android/music/F0;Lcom/airbnb/epoxy/l$a;I)V

    .line 19
    .line 20
    .line 21
    return-void
.end method
