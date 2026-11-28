.class public Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LV2/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LV2/f<",
        "Ljava/io/InputStream;",
        ">;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;II)LN2/c;
    .locals 0

    .line 1
    check-cast p1, Ljava/io/InputStream;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c;->b(Ljava/io/InputStream;II)LN2/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public b(Ljava/io/InputStream;II)LN2/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/io/InputStream;",
            "II)",
            "LN2/c<",
            "Ljava/io/InputStream;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance p2, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$a;

    .line 2
    .line 3
    invoke-direct {p2, p0, p1}, Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c$a;-><init>(Lcom/auraudio/music/musicinfofetchermaster/glide/InputStreamGlideModule$c;Ljava/io/InputStream;)V

    .line 4
    .line 5
    .line 6
    return-object p2
.end method
