.class public final Lz3/w$e$a;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lz3/w$e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field public a:Ljava/util/UUID;

.field public b:Landroid/net/Uri;

.field public c:LUf/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/G<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public d:Z

.field public e:Z

.field public f:Z

.field public g:LUf/E;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LUf/E<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public h:[B


# direct methods
.method public constructor <init>()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    sget-object v0, LUf/m0;->g:LUf/m0;

    .line 5
    iput-object v0, p0, Lz3/w$e$a;->c:LUf/G;

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lz3/w$e$a;->e:Z

    .line 7
    sget-object v0, LUf/E;->b:LUf/E$b;

    .line 8
    sget-object v0, LUf/l0;->e:LUf/l0;

    .line 9
    iput-object v0, p0, Lz3/w$e$a;->g:LUf/E;

    return-void
.end method

.method public constructor <init>(Ljava/util/UUID;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lz3/w$e$a;-><init>()V

    .line 2
    iput-object p1, p0, Lz3/w$e$a;->a:Ljava/util/UUID;

    return-void
.end method
