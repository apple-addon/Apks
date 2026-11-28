.class public final LGi/c$a;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements LGi/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LGi/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LGi/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LGi/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LGi/c$a;->a:LGi/c$a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(LEi/e;Lsj/v;)Z
    .locals 0

    .line 1
    const-string p0, "classDescriptor"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 p0, 0x1

    .line 7
    return p0
.end method
