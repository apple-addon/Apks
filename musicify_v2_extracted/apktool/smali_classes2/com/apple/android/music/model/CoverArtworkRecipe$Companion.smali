.class public final Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/apple/android/music/model/CoverArtworkRecipe;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00060\t\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u001c\u0010\r\u001a\n \u000c*\u0004\u0018\u00010\u00040\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000e\u00a8\u0006\u000f"
    }
    d2 = {
        "Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;",
        "",
        "<init>",
        "()V",
        "",
        "recipe",
        "Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "createCoverArtworkRecipe",
        "(Ljava/lang/String;)Lcom/apple/android/music/model/CoverArtworkRecipe;",
        "Lbk/c;",
        "serializer",
        "()Lbk/c;",
        "kotlin.jvm.PlatformType",
        "TAG",
        "Ljava/lang/String;",
        "SV_DataModel_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final createCoverArtworkRecipe(Ljava/lang/String;)Lcom/apple/android/music/model/CoverArtworkRecipe;
    .locals 1

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    :try_start_0
    sget-object p0, Lgk/c;->d:Lgk/c$a;

    .line 4
    .line 5
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    sget-object v0, Lcom/apple/android/music/model/CoverArtworkRecipe;->Companion:Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;

    .line 9
    .line 10
    invoke-virtual {v0}, Lcom/apple/android/music/model/CoverArtworkRecipe$Companion;->serializer()Lbk/c;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0, p1}, Lgk/c;->b(Lbk/c;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    check-cast p0, Lcom/apple/android/music/model/CoverArtworkRecipe;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    .line 20
    return-object p0

    .line 21
    :catch_0
    move-exception p0

    .line 22
    invoke-static {}, Lcom/apple/android/music/model/CoverArtworkRecipe;->access$getTAG$cp()Ljava/lang/String;

    .line 23
    .line 24
    .line 25
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return-object p0
.end method

.method public final serializer()Lbk/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbk/c<",
            "Lcom/apple/android/music/model/CoverArtworkRecipe;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lcom/apple/android/music/model/CoverArtworkRecipe$$serializer;->INSTANCE:Lcom/apple/android/music/model/CoverArtworkRecipe$$serializer;

    .line 2
    .line 3
    return-object p0
.end method
