.class public final synthetic LH1/f;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:LV0/v;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(LV0/v;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LH1/f;->a:LV0/v;

    .line 5
    .line 6
    iput-wide p2, p0, LH1/f;->b:J

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget-object v0, p0, LH1/f;->a:LV0/v;

    .line 2
    .line 3
    check-cast v0, LV0/d0;

    .line 4
    .line 5
    iget-wide v1, p0, LH1/f;->b:J

    .line 6
    .line 7
    invoke-virtual {v0, v1, v2}, LV0/d0;->b(J)Landroid/graphics/Shader;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method
