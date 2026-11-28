.class public Lv7/o$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lv7/o;->R()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lv7/o;


# direct methods
.method public constructor <init>(Lv7/o;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lv7/o$a;->a:Lv7/o;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onCompleted(Ljava/lang/Exception;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lv7/o$a;->a:Lv7/o;

    .line 2
    .line 3
    invoke-virtual {v0, p1}, Lv7/o;->S(Ljava/lang/Exception;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
