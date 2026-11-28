.class public final LWc/e;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LWc/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<Z:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LWc/c<",
        "TZ;TZ;>;"
    }
.end annotation


# static fields
.field public static final a:LWc/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWc/e<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LWc/e;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LWc/e;->a:LWc/e;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final b(LKc/v;LIc/i;)LKc/v;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LKc/v<",
            "TZ;>;",
            "LIc/i;",
            ")",
            "LKc/v<",
            "TZ;>;"
        }
    .end annotation

    .line 1
    return-object p1
.end method
