.class public final LY5/a$b;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY5/a;->c(LO0/i;LY5/b;Ljava/lang/String;LO0/c;Lm1/k;FLV0/z;ZLz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Lo1/g;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lo1/E$a;


# direct methods
.method public constructor <init>(Lo1/E$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY5/a$b;->a:Lo1/E$a;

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
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lo1/g;"
        }
    .end annotation

    .line 1
    iget-object p0, p0, LY5/a$b;->a:Lo1/E$a;

    .line 2
    .line 3
    invoke-virtual {p0}, Lo1/E$a;->invoke()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
