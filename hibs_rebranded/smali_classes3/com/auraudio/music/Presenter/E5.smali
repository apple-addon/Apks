.class public final synthetic Lcom/auraudio/music/Presenter/E5;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;

.field public final synthetic b:Lo5/a;

.field public final synthetic c:LZ6/q;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;Lo5/a;LZ6/q;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/auraudio/music/Presenter/E5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/auraudio/music/Presenter/E5;->b:Lo5/a;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/auraudio/music/Presenter/E5;->c:LZ6/q;

    .line 9
    .line 10
    iput p4, p0, Lcom/auraudio/music/Presenter/E5;->d:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/auraudio/music/Presenter/E5;->a:Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;

    iget-object v1, p0, Lcom/auraudio/music/Presenter/E5;->b:Lo5/a;

    iget-object v2, p0, Lcom/auraudio/music/Presenter/E5;->c:LZ6/q;

    iget v3, p0, Lcom/auraudio/music/Presenter/E5;->d:I

    invoke-static {v0, v1, v2, v3}, Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;->a(Lcom/auraudio/music/Presenter/UsbHidHelper$18$2;Lo5/a;LZ6/q;I)V

    return-void
.end method
