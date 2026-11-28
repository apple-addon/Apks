.class public LS3/a$a$g;
.super LS3/a$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS3/a$a;->j()LS3/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:LS3/a$a;


# direct methods
.method public constructor <init>(LS3/a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS3/a$a$g;->a:LS3/a$a;

    .line 2
    .line 3
    invoke-direct {p0}, LS3/a$c;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Ljava/lang/Class;->isArray()Z

    .line 2
    .line 3
    .line 4
    move-result p1

    .line 5
    return p1
.end method
