.class public LX6/a$c;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX6/a$c$a;
    }
.end annotation


# instance fields
.field private a:LX6/a$c$a;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "error"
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

.method public static synthetic a(LX6/a$c;)LX6/a$c$a;
    .locals 0

    .line 1
    iget-object p0, p0, LX6/a$c;->a:LX6/a$c$a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public b()LX6/a$c$a;
    .locals 1

    .line 1
    iget-object v0, p0, LX6/a$c;->a:LX6/a$c$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(LX6/a$c$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX6/a$c;->a:LX6/a$c$a;

    .line 2
    .line 3
    return-void
.end method
