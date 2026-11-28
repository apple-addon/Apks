.class public LO3/B$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LO3/B$m;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO3/B;->q()[Ljava/lang/Class;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LO3/B$m<",
        "[",
        "Ljava/lang/Class<",
        "*>;>;"
    }
.end annotation


# instance fields
.field public final synthetic a:LO3/B;


# direct methods
.method public constructor <init>(LO3/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO3/B$b;->a:LO3/B;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic a(LO3/h;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LO3/B$b;->b(LO3/h;)[Ljava/lang/Class;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b(LO3/h;)[Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LO3/h;",
            ")[",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LO3/B$b;->a:LO3/B;

    .line 2
    .line 3
    iget-object v0, v0, LO3/B;->d:LG3/b;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, LG3/b;->u0(LO3/a;)[Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
