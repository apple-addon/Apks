.class public final Lk9/m;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation runtime Lbk/h;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lk9/m$a;,
        Lk9/m$b;
    }
.end annotation


# static fields
.field public static final Companion:Lk9/m$b;

.field public static final j:[Lbk/c;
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
.field public a:[Ljava/lang/String;

.field public b:Lk9/k;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    const/4 v0, 0x0

    .line 2
    new-instance v1, Lk9/m$b;

    .line 3
    .line 4
    invoke-direct {v1}, Lk9/m$b;-><init>()V

    .line 5
    .line 6
    .line 7
    sput-object v1, Lk9/m;->Companion:Lk9/m$b;

    .line 8
    .line 9
    new-instance v1, Lfk/i0;

    .line 10
    .line 11
    sget-object v2, Lkotlin/jvm/internal/G;->a:Lkotlin/jvm/internal/H;

    .line 12
    .line 13
    const-class v3, Ljava/lang/String;

    .line 14
    .line 15
    invoke-virtual {v2, v3}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lvi/d;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    sget-object v3, Lfk/o0;->a:Lfk/o0;

    .line 20
    .line 21
    invoke-direct {v1, v2, v3}, Lfk/i0;-><init>(Lvi/d;Lbk/c;)V

    .line 22
    .line 23
    .line 24
    const/16 v2, 0x8

    .line 25
    .line 26
    new-array v2, v2, [Lbk/c;

    .line 27
    .line 28
    const/4 v3, 0x0

    .line 29
    aput-object v1, v2, v3

    .line 30
    .line 31
    const/4 v1, 0x1

    .line 32
    aput-object v0, v2, v1

    .line 33
    .line 34
    const/4 v1, 0x2

    .line 35
    aput-object v0, v2, v1

    .line 36
    .line 37
    const/4 v1, 0x3

    .line 38
    aput-object v0, v2, v1

    .line 39
    .line 40
    const/4 v1, 0x4

    .line 41
    aput-object v0, v2, v1

    .line 42
    .line 43
    const/4 v1, 0x5

    .line 44
    aput-object v0, v2, v1

    .line 45
    .line 46
    const/4 v1, 0x6

    .line 47
    aput-object v0, v2, v1

    .line 48
    .line 49
    const/4 v1, 0x7

    .line 50
    aput-object v0, v2, v1

    .line 51
    .line 52
    sput-object v2, Lk9/m;->j:[Lbk/c;

    .line 53
    .line 54
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lk9/m;->a:[Ljava/lang/String;

    .line 6
    .line 7
    iput-object v0, p0, Lk9/m;->b:Lk9/k;

    .line 8
    .line 9
    iput-object v0, p0, Lk9/m;->c:Ljava/lang/String;

    .line 10
    .line 11
    iput-object v0, p0, Lk9/m;->d:Ljava/lang/String;

    .line 12
    .line 13
    iput-object v0, p0, Lk9/m;->e:Ljava/lang/String;

    .line 14
    .line 15
    iput-object v0, p0, Lk9/m;->f:Ljava/lang/String;

    .line 16
    .line 17
    iput-object v0, p0, Lk9/m;->g:Ljava/lang/String;

    .line 18
    .line 19
    iput-object v0, p0, Lk9/m;->h:Ljava/lang/String;

    .line 20
    .line 21
    return-void
.end method
