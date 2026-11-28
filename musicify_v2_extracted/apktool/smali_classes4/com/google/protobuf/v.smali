.class public Lcom/google/protobuf/v;
.super Lcom/google/protobuf/x;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/protobuf/v$a;,
        Lcom/google/protobuf/v$b;
    }
.end annotation


# static fields
.field public static final h:Lcom/google/protobuf/v;


# instance fields
.field public final d:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/google/protobuf/v$b;",
            ">;"
        }
    .end annotation
.end field

.field public final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/google/protobuf/v$b;",
            ">;"
        }
    .end annotation
.end field

.field public final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/google/protobuf/v$a;",
            "Lcom/google/protobuf/v$b;",
            ">;"
        }
    .end annotation
.end field

.field public final g:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/google/protobuf/v$a;",
            "Lcom/google/protobuf/v$b;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/google/protobuf/v;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/google/protobuf/v;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/google/protobuf/v;->h:Lcom/google/protobuf/v;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/x;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 3
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/google/protobuf/v;->f:Ljava/util/Map;

    .line 5
    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 6
    sget-object p1, Lcom/google/protobuf/x;->c:Lcom/google/protobuf/x;

    invoke-direct {p0, p1}, Lcom/google/protobuf/x;-><init>(Lcom/google/protobuf/x;)V

    .line 7
    sget-object p1, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    iput-object p1, p0, Lcom/google/protobuf/v;->d:Ljava/util/Map;

    .line 8
    iput-object p1, p0, Lcom/google/protobuf/v;->e:Ljava/util/Map;

    .line 9
    iput-object p1, p0, Lcom/google/protobuf/v;->f:Ljava/util/Map;

    .line 10
    iput-object p1, p0, Lcom/google/protobuf/v;->g:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final b(Lcom/google/protobuf/q$b;I)Lcom/google/protobuf/v$b;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/protobuf/v$a;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2}, Lcom/google/protobuf/v$a;-><init>(Lcom/google/protobuf/q$b;I)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/google/protobuf/v;->f:Ljava/util/Map;

    .line 7
    .line 8
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/protobuf/v$b;

    .line 13
    .line 14
    return-object p0
.end method
