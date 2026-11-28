.class public LS3/a$a$f;
.super LS3/a$b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS3/a$a;->h(Ljava/lang/String;)LS3/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:LS3/a$a;


# direct methods
.method public constructor <init>(LS3/a$a;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS3/a$a$f;->b:LS3/a$a;

    .line 2
    .line 3
    iput-object p2, p0, LS3/a$a$f;->a:Ljava/lang/String;

    .line 4
    .line 5
    invoke-direct {p0}, LS3/a$b;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, LS3/a$a$f;->a:Ljava/lang/String;

    .line 2
    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
