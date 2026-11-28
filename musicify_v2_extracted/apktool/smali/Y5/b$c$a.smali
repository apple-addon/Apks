.class public final LY5/b$c$a;
.super Lkotlin/jvm/internal/n;
.source "MusicApp"

# interfaces
.implements Loi/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY5/b$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/n;",
        "Loi/a<",
        "Li6/g;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:LY5/b;


# direct methods
.method public constructor <init>(LY5/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY5/b$c$a;->a:LY5/b;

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

    .line 1
    iget-object p0, p0, LY5/b$c$a;->a:LY5/b;

    .line 2
    .line 3
    iget-object p0, p0, LY5/b;->U:Lz0/C0;

    .line 4
    .line 5
    invoke-virtual {p0}, Lz0/s1;->getValue()Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Li6/g;

    .line 10
    .line 11
    return-object p0
.end method
