.class public final LQ5/i$a$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LQ5/i$a;->collect(LQj/h;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "[",
        "LQ5/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:[LQj/g;


# direct methods
.method public constructor <init>([LQj/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LQ5/i$a$a;->a:[LQj/g;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LQ5/i$a$a;->a:[LQj/g;

    .line 2
    .line 3
    array-length p0, p0

    .line 4
    new-array p0, p0, [LQ5/b;

    .line 5
    .line 6
    return-object p0
.end method
