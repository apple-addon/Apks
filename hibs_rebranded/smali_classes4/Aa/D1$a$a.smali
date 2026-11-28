.class public final LAa/D1$a$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/D1$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final synthetic a:LAa/D1$a;


# direct methods
.method public constructor <init>(LAa/D1$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LAa/D1$a$a;->a:LAa/D1$a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .line 1
    iget-object v0, p0, LAa/D1$a$a;->a:LAa/D1$a;

    .line 2
    .line 3
    iget-object v0, v0, LAa/D1$a;->c:Loa/c;

    .line 4
    .line 5
    invoke-interface {v0}, Loa/c;->dispose()V

    .line 6
    .line 7
    .line 8
    return-void
.end method
