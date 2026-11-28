.class public final Ldj/g;
.super Ljava/lang/Object;
.source "MusicApp"


# static fields
.field public static final a:LGj/n;

.field public static final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LGj/n;

    .line 2
    .line 3
    const-string v1, "[^\\p{L}\\p{Digit}]"

    .line 4
    .line 5
    invoke-direct {v0, v1}, LGj/n;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Ldj/g;->a:LGj/n;

    .line 9
    .line 10
    const-string v0, "$context_receiver"

    .line 11
    .line 12
    sput-object v0, Ldj/g;->b:Ljava/lang/String;

    .line 13
    .line 14
    return-void
.end method
