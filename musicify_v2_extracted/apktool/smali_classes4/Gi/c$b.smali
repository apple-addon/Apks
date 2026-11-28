.class public final LGi/c$b;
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
    name = "b"
.end annotation


# static fields
.field public static final a:LGi/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LGi/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LGi/c$b;->a:LGi/c$b;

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
    invoke-virtual {p2}, LCk/b0;->getAnnotations()LFi/g;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    sget-object p1, LGi/d;->a:Ldj/c;

    .line 11
    .line 12
    invoke-interface {p0, p1}, LFi/g;->c0(Ldj/c;)Z

    .line 13
    .line 14
    .line 15
    move-result p0

    .line 16
    xor-int/lit8 p0, p0, 0x1

    .line 17
    .line 18
    return p0
.end method
