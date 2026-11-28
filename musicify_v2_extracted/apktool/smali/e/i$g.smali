.class public final Le/i$g;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Le/i;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Le/s;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Le/i;


# direct methods
.method public constructor <init>(Le/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le/i$g;->a:Le/i;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/n;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    new-instance v0, Le/s;

    .line 2
    .line 3
    iget-object p0, p0, Le/i$g;->a:Le/i;

    .line 4
    .line 5
    new-instance v1, Le/l;

    .line 6
    .line 7
    invoke-direct {v1, p0}, Le/l;-><init>(Le/i;)V

    .line 8
    .line 9
    .line 10
    iget-object p0, p0, Le/i;->f:Le/i$d;

    .line 11
    .line 12
    invoke-direct {v0, p0, v1}, Le/s;-><init>(Le/i$d;Le/l;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
