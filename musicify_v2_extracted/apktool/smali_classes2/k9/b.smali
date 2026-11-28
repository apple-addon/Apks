.class public final Lk9/b;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk9/b$a;,
        Lk9/b$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\u0008\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0005\u0006B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0007"
    }
    d2 = {
        "Lk9/b;",
        "",
        "<init>",
        "()V",
        "Companion",
        "a",
        "b",
        "SV_MediaApi_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final Companion:Lk9/b$b;

.field public static final c:[Lbk/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lbk/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field public a:[Lk9/l;

.field public b:[Lcom/apple/android/music/mediaapi/models/Error;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lk9/b$b;

    .line 2
    .line 3
    invoke-direct {v0}, Lk9/b$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lk9/b;->Companion:Lk9/b$b;

    .line 7
    .line 8
    new-instance v0, Lfk/i0;

    .line 9
    .line 10
    sget-object v1, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 11
    .line 12
    const-class v2, Lk9/l;

    .line 13
    .line 14
    invoke-virtual {v1, v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    sget-object v3, Lk9/l$a;->a:Lk9/l$a;

    .line 19
    .line 20
    invoke-direct {v0, v2, v3}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lfk/i0;

    .line 24
    .line 25
    const-class v3, Lcom/apple/android/music/mediaapi/models/Error;

    .line 26
    .line 27
    invoke-virtual {v1, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 28
    .line 29
    .line 30
    move-result-object v1

    .line 31
    sget-object v3, Lcom/apple/android/music/mediaapi/models/Error$$serializer;->INSTANCE:Lcom/apple/android/music/mediaapi/models/Error$$serializer;

    .line 32
    .line 33
    invoke-direct {v2, v1, v3}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 34
    .line 35
    .line 36
    const/4 v1, 0x2

    .line 37
    new-array v1, v1, [Lbk/c;

    .line 38
    .line 39
    const/4 v3, 0x0

    .line 40
    aput-object v0, v1, v3

    .line 41
    .line 42
    const/4 v0, 0x1

    .line 43
    aput-object v2, v1, v0

    .line 44
    .line 45
    sput-object v1, Lk9/b;->c:[Lbk/c;

    .line 46
    .line 47
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
