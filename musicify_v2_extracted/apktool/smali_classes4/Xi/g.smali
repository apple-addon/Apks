.class public final LXi/g;
.super LXi/b$a;
.source "MusicApp"


# instance fields
.field public final synthetic b:LXi/b$d;


# direct methods
.method public constructor <init>(LXi/b$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LXi/g;->b:LXi/b$d;

    .line 2
    .line 3
    invoke-direct {p0}, LXi/b$a;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final f([Ljava/lang/String;)V
    .locals 0

    .line 1
    if-eqz p1, :cond_0

    .line 2
    .line 3
    iget-object p0, p0, LXi/g;->b:LXi/b$d;

    .line 4
    .line 5
    iget-object p0, p0, LXi/b$d;->a:LXi/b;

    .line 6
    .line 7
    iput-object p1, p0, LXi/b;->e:[Ljava/lang/String;

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 11
    .line 12
    const-string p1, "Argument for @NotNull parameter \'data\' of kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2.visitEnd must not be null"

    .line 13
    .line 14
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0
.end method
