.class public final LTc/B$b;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LTc/B;->b(LTc/D;Lyc/a;Ljc/d;ILjava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/a<",
        "Lac/T0;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:LTc/B$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LTc/B$b;

    .line 2
    .line 3
    invoke-direct {v0}, LTc/B$b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LTc/B$b;->a:LTc/B$b;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lzc/N;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, LTc/B$b;->invoke()V

    sget-object v0, Lac/T0;->a:Lac/T0;

    return-object v0
.end method

.method public final invoke()V
    .locals 0

    .line 1
    return-void
.end method
