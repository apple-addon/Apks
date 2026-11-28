.class public final LCd/a$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LCd/a;-><init>(Landroid/graphics/drawable/Drawable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "LCd/b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LCd/a;


# direct methods
.method public constructor <init>(LCd/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LCd/a$b;->a:LCd/a;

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
    .locals 1

    .line 1
    new-instance v0, LCd/b;

    .line 2
    .line 3
    iget-object p0, p0, LCd/a$b;->a:LCd/a;

    .line 4
    .line 5
    invoke-direct {v0, p0}, LCd/b;-><init>(LCd/a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method
