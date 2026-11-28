.class public LV6/a$a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV6/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV6/a$a$a$a;,
        LV6/a$a$a$b;
    }
.end annotation


# instance fields
.field private a:LV6/a$a$a$a;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "application"
    .end annotation
.end field

.field private b:LV6/a$a$a$b;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "user"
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


# virtual methods
.method public a()LV6/a$a$a$a;
    .locals 1

    .line 1
    iget-object v0, p0, LV6/a$a$a;->a:LV6/a$a$a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LV6/a$a$a$b;
    .locals 1

    .line 1
    iget-object v0, p0, LV6/a$a$a;->b:LV6/a$a$a$b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(LV6/a$a$a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV6/a$a$a;->a:LV6/a$a$a$a;

    .line 2
    .line 3
    return-void
.end method

.method public d(LV6/a$a$a$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV6/a$a$a;->b:LV6/a$a$a$b;

    .line 2
    .line 3
    return-void
.end method
