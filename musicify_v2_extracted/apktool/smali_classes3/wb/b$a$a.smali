.class public final synthetic Lwb/b$a$a;
.super Lkotlin/jvm/internal/x;
.source "MusicApp"


# static fields
.field public static final a:Lwb/b$a$a;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .line 1
    new-instance v0, Lwb/b$a$a;

    .line 2
    .line 3
    const-string v1, "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;"

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    const-class v3, Lni/a;

    .line 7
    .line 8
    const-string v4, "javaClass"

    .line 9
    .line 10
    invoke-direct {v0, v3, v4, v1, v2}, Lkotlin/jvm/internal/x;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    .line 11
    .line 12
    .line 13
    sput-object v0, Lwb/b$a$a;->a:Lwb/b$a$a;

    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
