.class public final synthetic Lcom/apple/android/music/utils/g1;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/util/function/Function;


# instance fields
.field public final synthetic a:Lcom/apple/android/music/utils/h1;


# direct methods
.method public synthetic constructor <init>(Lcom/apple/android/music/utils/h1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/utils/g1;->a:Lcom/apple/android/music/utils/h1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/apple/android/music/utils/g1;->a:Lcom/apple/android/music/utils/h1;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/apple/android/music/utils/h1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroid/graphics/fonts/Font;

    .line 8
    .line 9
    return-object p0
.end method
