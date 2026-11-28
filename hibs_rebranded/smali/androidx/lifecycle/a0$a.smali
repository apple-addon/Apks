.class public final Landroidx/lifecycle/a0$a;
.super Lzc/N;
.source "SourceFile"

# interfaces
.implements Lyc/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/a0;-><init>(LJc/d;Lyc/a;Lyc/a;Lyc/a;ILzc/w;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lzc/N;",
        "Lyc/a<",
        "LF0/a$a;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Landroidx/lifecycle/a0$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/lifecycle/a0$a;

    invoke-direct {v0}, Landroidx/lifecycle/a0$a;-><init>()V

    sput-object v0, Landroidx/lifecycle/a0$a;->a:Landroidx/lifecycle/a0$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lzc/N;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final c()LF0/a$a;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    .line 1
    sget-object v0, LF0/a$a;->b:LF0/a$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/a0$a;->c()LF0/a$a;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
