.class public final Lcom/apple/android/music/utils/y$h;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LDh/e;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/apple/android/music/utils/y;->c()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LDh/e;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/y;


# direct methods
.method public constructor <init>(Lcom/apple/android/music/utils/y;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/y$h;->a:Lcom/apple/android/music/utils/y;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;

    .line 2
    .line 3
    const-string v0, "result"

    .line 4
    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    iget-object p0, p0, Lcom/apple/android/music/utils/y$h;->a:Lcom/apple/android/music/utils/y;

    .line 9
    .line 10
    sget-object v0, Lcom/apple/android/music/utils/y$a;->FUSE_HEADER_ENRICHMENT_RESPONSE:Lcom/apple/android/music/utils/y$a;

    .line 11
    .line 12
    invoke-static {p0, p1, v0}, Lcom/apple/android/music/utils/y;->a(Lcom/apple/android/music/utils/y;Lcom/apple/android/music/storeapi/model/responses/carrier/HeaderEnrichmentResponse;Lcom/apple/android/music/utils/y$a;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
