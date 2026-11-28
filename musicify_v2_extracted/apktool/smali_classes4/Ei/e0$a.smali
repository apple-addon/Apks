.class public final LEi/e0$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LEi/e0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LEi/e0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LEi/e0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LEi/e0$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LEi/e0$a;->a:LEi/e0$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Luj/Y;Ljava/util/Collection;LHi/a;LRi/s;)Ljava/util/Collection;
    .locals 0

    .line 1
    const-string p0, "currentTypeConstructor"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "superTypes"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object p2
.end method
