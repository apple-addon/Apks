.class public final LUa/F$f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LUa/F;->a(Lz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Loi/a<",
        "LV0/y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LTa/m0;


# direct methods
.method public constructor <init>(LTa/m0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LUa/F$f;->a:LTa/m0;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, LUa/F$f;->a:LTa/m0;

    .line 2
    .line 3
    iget-wide v0, p0, LTa/m0;->a:J

    .line 4
    .line 5
    new-instance p0, LV0/y;

    .line 6
    .line 7
    invoke-direct {p0, v0, v1}, LV0/y;-><init>(J)V

    .line 8
    .line 9
    .line 10
    return-object p0
.end method
