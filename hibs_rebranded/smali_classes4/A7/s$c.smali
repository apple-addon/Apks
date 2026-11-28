.class public abstract LA7/s$c;
.super LA7/d;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA7/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x401
    name = "c"
.end annotation


# instance fields
.field public p:Ljava/util/regex/Matcher;

.field public final synthetic q:LA7/s;


# direct methods
.method public constructor <init>(LA7/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/s$c;->q:LA7/s;

    .line 2
    .line 3
    invoke-direct {p0}, LA7/d;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public F(Ljava/util/regex/Matcher;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA7/s$c;->p:Ljava/util/regex/Matcher;

    .line 2
    .line 3
    return-void
.end method

.method public i()Ljava/util/regex/Matcher;
    .locals 1

    .line 1
    iget-object v0, p0, LA7/s$c;->p:Ljava/util/regex/Matcher;

    .line 2
    .line 3
    return-object v0
.end method
