.class public LV6/a$a$d;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LV6/a$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LV6/a$a$d$a;
    }
.end annotation


# instance fields
.field private a:Ljava/lang/Integer;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "childCount"
    .end annotation
.end field

.field private b:LV6/a$a$d$a;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "view"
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
.method public a()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, LV6/a$a$d;->a:Ljava/lang/Integer;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LV6/a$a$d$a;
    .locals 1

    .line 1
    iget-object v0, p0, LV6/a$a$d;->b:LV6/a$a$d$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public c(Ljava/lang/Integer;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV6/a$a$d;->a:Ljava/lang/Integer;

    .line 2
    .line 3
    return-void
.end method

.method public d(LV6/a$a$d$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV6/a$a$d;->b:LV6/a$a$d$a;

    .line 2
    .line 3
    return-void
.end method
