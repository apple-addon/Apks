.class public LX6/a$c$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX6/a$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX6/a$c$a$a;
    }
.end annotation


# instance fields
.field private a:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "code"
    .end annotation
.end field

.field private b:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "message"
    .end annotation
.end field

.field private c:LX6/a$c$a$a;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "innerError"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static synthetic a(LX6/a$c$a;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LX6/a$c$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LX6/a$c$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LX6/a$c$a$a;
    .locals 1

    .line 1
    iget-object v0, p0, LX6/a$c$a;->c:LX6/a$c$a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LX6/a$c$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public e(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX6/a$c$a;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public f(LX6/a$c$a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX6/a$c$a;->c:LX6/a$c$a$a;

    .line 2
    .line 3
    return-void
.end method

.method public g(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX6/a$c$a;->b:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method
