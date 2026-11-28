.class public final synthetic Lcom/apple/android/music/storeapi/stores/c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/l;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/storeapi/stores/c;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-wide p2, p0, Lcom/apple/android/music/storeapi/stores/c;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/Cookie;

    .line 2
    .line 3
    iget-object v0, p0, Lcom/apple/android/music/storeapi/stores/c;->a:Ljava/lang/String;

    .line 4
    .line 5
    iget-wide v1, p0, Lcom/apple/android/music/storeapi/stores/c;->b:J

    .line 6
    .line 7
    invoke-static {v0, v1, v2, p1}, Lcom/apple/android/music/storeapi/stores/CookieStore;->a(Ljava/lang/String;JLcom/apple/android/music/storeapi/model/Cookie;)Z

    .line 8
    .line 9
    .line 10
    move-result p0

    .line 11
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
