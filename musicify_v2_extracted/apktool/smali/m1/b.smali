.class public final Lm1/b;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lm1/o;

.field public static final b:Lm1/o;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lm1/o;

    .line 2
    .line 3
    sget-object v1, Lm1/b$a;->a:Lm1/b$a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lm1/a;-><init>(Loi/p;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lm1/b;->a:Lm1/o;

    .line 9
    .line 10
    new-instance v0, Lm1/o;

    .line 11
    .line 12
    sget-object v1, Lm1/b$b;->a:Lm1/b$b;

    .line 13
    .line 14
    invoke-direct {v0, v1}, Lm1/a;-><init>(Loi/p;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lm1/b;->b:Lm1/o;

    .line 18
    .line 19
    return-void
.end method
