.class public LS3/a$a$a;
.super LS3/a$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS3/a$a;->d(Ljava/lang/Class;)LS3/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Ljava/lang/Class;

.field public final synthetic b:LS3/a$a;


# direct methods
.method public constructor <init>(LS3/a$a;Ljava/lang/Class;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS3/a$a$a;->b:LS3/a$a;

    .line 2
    .line 3
    iput-object p2, p0, LS3/a$a$a;->a:Ljava/lang/Class;

    .line 4
    .line 5
    invoke-direct {p0}, LS3/a$c;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Class;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)Z"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LS3/a$a$a;->a:Ljava/lang/Class;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    return p1
.end method
