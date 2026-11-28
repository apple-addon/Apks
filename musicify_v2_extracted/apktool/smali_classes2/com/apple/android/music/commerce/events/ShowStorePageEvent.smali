.class public final Lcom/apple/android/music/commerce/events/ShowStorePageEvent;
.super Ljava/lang/Object;
.source "MusicApp"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    const-string v0, "welcome-carrier"

    iput-object v0, p0, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;->a:Ljava/lang/String;

    .line 3
    const-string v0, "banner"

    iput-object v0, p0, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/util/HashMap;)V
    .locals 1

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    const-string v0, "studentreverification"

    iput-object v0, p0, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;->a:Ljava/lang/String;

    .line 6
    iput-object p1, p0, Lcom/apple/android/music/commerce/events/ShowStorePageEvent;->c:Ljava/util/HashMap;

    return-void
.end method
