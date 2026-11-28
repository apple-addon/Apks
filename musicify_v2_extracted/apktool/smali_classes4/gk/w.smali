.class public final Lgk/w;
.super Lgk/B;
.source "MusicApp"


# annotations
.annotation runtime Lbk/h;
    with = Lgk/x;
.end annotation


# static fields
.field public static final INSTANCE:Lgk/w;

.field public static final a:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lgk/w;

    .line 2
    .line 3
    invoke-direct {v0}, Lgk/w;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lgk/w;->INSTANCE:Lgk/w;

    .line 7
    .line 8
    const-string v0, "null"

    .line 9
    .line 10
    sput-object v0, Lgk/w;->a:Ljava/lang/String;

    .line 11
    .line 12
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lgk/B;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final d()Ljava/lang/String;
    .locals 0

    .line 1
    sget-object p0, Lgk/w;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public final serializer()Lbk/c;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lbk/c<",
            "Lgk/w;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object p0, Lgk/x;->a:Lgk/x;

    .line 2
    .line 3
    return-object p0
.end method
