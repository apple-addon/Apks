.class public final LAa/J1$c$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LAa/J1$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x11
    name = "a"
.end annotation


# instance fields
.field public final a:LOa/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LOa/j<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic b:LAa/J1$c;


# direct methods
.method public constructor <init>(LAa/J1$c;LOa/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LOa/j<",
            "TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LAa/J1$c$a;->b:LAa/J1$c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p2, p0, LAa/J1$c$a;->a:LOa/j;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, LAa/J1$c$a;->b:LAa/J1$c;

    .line 2
    .line 3
    iget-object v1, p0, LAa/J1$c$a;->a:LOa/j;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, LAa/J1$c;->i(LOa/j;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
