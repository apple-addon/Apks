.class public final LQc/b;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LIc/m;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "LIc/m<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final b:LQc/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LQc/b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LQc/b;->b:LQc/b;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;LKc/v;II)LKc/v;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "LKc/v<",
            "TT;>;II)",
            "LKc/v<",
            "TT;>;"
        }
    .end annotation

    .line 1
    return-object p2
.end method

.method public final b(Ljava/security/MessageDigest;)V
    .locals 0

    .line 1
    return-void
.end method
