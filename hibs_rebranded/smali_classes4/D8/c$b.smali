.class public LD8/c$b;
.super LD8/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LD8/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LD8/c;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static j(Ljava/lang/String;)LD8/c$b;
    .locals 1

    .line 1
    new-instance v0, LD8/c$b;

    .line 2
    .line 3
    invoke-direct {v0}, LD8/c$b;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {v0, p0}, LD8/c;->i(Ljava/lang/String;)V

    .line 7
    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public g()LD8/d;
    .locals 1

    .line 1
    new-instance v0, LD8/d$b;

    .line 2
    .line 3
    invoke-direct {v0}, LD8/d$b;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
