.class public final Lcom/apple/android/music/library3/c0;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LU5/x;

.field public final synthetic b:LQ7/e;


# direct methods
.method public constructor <init>(LU5/x;LQ7/e;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/apple/android/music/library3/c0;->a:LU5/x;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/apple/android/music/library3/c0;->b:LQ7/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/apple/android/music/library3/c0;->b:LQ7/e;

    .line 2
    .line 3
    iget-object v0, v0, LQ7/e;->k:Ljava/lang/String;

    .line 4
    .line 5
    iget-object p0, p0, Lcom/apple/android/music/library3/c0;->a:LU5/x;

    .line 6
    .line 7
    invoke-virtual {p0, v0}, LU5/x;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 11
    .line 12
    return-object p0
.end method
