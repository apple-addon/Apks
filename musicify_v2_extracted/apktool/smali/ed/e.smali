.class public final Led/e;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Led/e$a;

.field public static final b:Led/e$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Led/e$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Led/e;->a:Led/e$a;

    .line 7
    .line 8
    new-instance v0, Led/e$b;

    .line 9
    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, Led/e;->b:Led/e$b;

    .line 14
    .line 15
    return-void
.end method
