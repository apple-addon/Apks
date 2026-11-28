.class public final synthetic Lcom/apple/android/music/storeapi/stores/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:J


# direct methods
.method public synthetic constructor <init>(J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p1, p0, Lcom/apple/android/music/storeapi/stores/b;->a:J

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/apple/android/music/storeapi/stores/b;->a:J

    .line 2
    .line 3
    check-cast p1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, Lcom/apple/android/music/storeapi/stores/CookieStore;->e(JLcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
