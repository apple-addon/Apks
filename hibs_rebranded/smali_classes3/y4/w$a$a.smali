.class public Ly4/w$a$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ly4/w$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly4/w$a$a$a;
    }
.end annotation


# instance fields
.field private a:Ly4/w$a$a$a;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "Primary"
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
.method public a()Ly4/w$a$a$a;
    .locals 1

    .line 1
    iget-object v0, p0, Ly4/w$a$a;->a:Ly4/w$a$a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public b(Ly4/w$a$a$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly4/w$a$a;->a:Ly4/w$a$a$a;

    .line 2
    .line 3
    return-void
.end method
