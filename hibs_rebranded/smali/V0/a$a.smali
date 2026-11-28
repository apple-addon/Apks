.class public LV0/a$a;
.super LS0/L$c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV0/a;-><init>(LS0/B0;LS0/F0;ZZ[Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic b:LV0/a;


# direct methods
.method public constructor <init>(LV0/a;[Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV0/a$a;->b:LV0/a;

    .line 2
    .line 3
    invoke-direct {p0, p2}, LS0/L$c;-><init>([Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Ljava/util/Set;)V
    .locals 0
    .param p1    # Ljava/util/Set;
        .annotation build Lf/O;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object p1, p0, LV0/a$a;->b:LV0/a;

    .line 2
    .line 3
    invoke-virtual {p1}, LV0/a;->invalidate()V

    .line 4
    .line 5
    .line 6
    return-void
.end method
