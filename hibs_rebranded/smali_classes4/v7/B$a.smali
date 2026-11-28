.class public Lv7/B$a;
.super Lv7/G;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lv7/B;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic c:Lv7/B;


# direct methods
.method public constructor <init>(Lv7/B;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/B$a;->c:Lv7/B;

    .line 2
    .line 3
    invoke-direct {p0}, Lv7/G;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public l()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, LD7/l;

    .line 2
    .line 3
    invoke-direct {v0}, LD7/l;-><init>()V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
