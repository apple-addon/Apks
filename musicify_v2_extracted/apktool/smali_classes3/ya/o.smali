.class public final Lya/o;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lcom/airbnb/epoxy/i0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/airbnb/epoxy/i0<",
        "Lcom/apple/android/music/S0;",
        "Lcom/airbnb/epoxy/l$a;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lya/t;

.field public final synthetic b:Lcom/apple/android/music/mediaapi/models/MediaEntity;


# direct methods
.method public constructor <init>(Lya/t;Lcom/apple/android/music/mediaapi/models/MediaEntity;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lya/o;->a:Lya/t;

    .line 5
    .line 6
    iput-object p2, p0, Lya/o;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final g(Lcom/airbnb/epoxy/w;Ljava/lang/Object;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/apple/android/music/S0;

    .line 2
    .line 3
    check-cast p2, Lcom/airbnb/epoxy/l$a;

    .line 4
    .line 5
    if-nez p3, :cond_0

    .line 6
    .line 7
    iget-object p1, p0, Lya/o;->a:Lya/t;

    .line 8
    .line 9
    iget-object p1, p1, Lya/k;->a:LXa/b;

    .line 10
    .line 11
    iget-object p0, p0, Lya/o;->b:Lcom/apple/android/music/mediaapi/models/MediaEntity;

    .line 12
    .line 13
    invoke-virtual {p1, p0}, LXa/b;->a(Lcom/apple/android/music/mediaapi/models/MediaEntity;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    return-void
.end method
