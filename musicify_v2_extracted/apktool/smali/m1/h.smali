.class public final Lm1/h;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Ln1/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ln1/h<",
            "Lm1/g;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ln1/h;

    .line 2
    .line 3
    sget-object v1, Lm1/h$a;->a:Lm1/h$a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, Ln1/c;-><init>(Loi/a;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Lm1/h;->a:Ln1/h;

    .line 9
    .line 10
    return-void
.end method
