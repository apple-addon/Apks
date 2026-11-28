.class public final Lcc/a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lkotlin/coroutines/Continuation;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcc/a;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/coroutines/Continuation<",
        "Lcom/apple/android/music/utils/StoreLoc;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lcc/a;


# direct methods
.method public constructor <init>(Lcc/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcc/a$a;->a:Lcc/a;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final getContext()Lei/e;
    .locals 0

    .line 1
    sget-object p0, LNj/Y;->a:LXj/c;

    .line 2
    .line 3
    sget-object p0, LUj/q;->a:LOj/e;

    .line 4
    .line 5
    return-object p0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lcom/apple/android/music/utils/StoreLoc;

    .line 2
    .line 3
    const-string v0, "FUSE.Android.Download.Url"

    .line 4
    .line 5
    invoke-virtual {p1, v0}, Lcom/apple/android/music/utils/StoreLoc;->getValueByKey(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    iget-object p0, p0, Lcc/a$a;->a:Lcc/a;

    .line 10
    .line 11
    iput-object p1, p0, Lcc/a;->a:Ljava/lang/String;

    .line 12
    .line 13
    return-void
.end method
