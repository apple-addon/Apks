.class public final LWd/a;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:Lke/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lke/a<",
            "Lcom/google/android/gms/auth/api/signin/GoogleSignInOptions;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lke/a$g;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    new-instance v1, LWd/d;

    .line 7
    .line 8
    invoke-direct {v1}, Lke/a$a;-><init>()V

    .line 9
    .line 10
    .line 11
    new-instance v1, LWd/e;

    .line 12
    .line 13
    invoke-direct {v1}, Lke/a$a;-><init>()V

    .line 14
    .line 15
    .line 16
    sget-object v2, LWd/b;->a:Lke/a;

    .line 17
    .line 18
    new-instance v2, Lke/a;

    .line 19
    .line 20
    const-string v3, "Auth.GOOGLE_SIGN_IN_API"

    .line 21
    .line 22
    invoke-direct {v2, v3, v1, v0}, Lke/a;-><init>(Ljava/lang/String;Lke/a$a;Lke/a$g;)V

    .line 23
    .line 24
    .line 25
    sput-object v2, LWd/a;->a:Lke/a;

    .line 26
    .line 27
    return-void
.end method
