.class public final synthetic Lp0/F;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Loi/a;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILC7/a;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lp0/F;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lp0/F;->b:I

    iput-object p2, p0, Lp0/F;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lp0/B;I)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lp0/F;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp0/F;->c:Ljava/lang/Object;

    iput p2, p0, Lp0/F;->b:I

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .line 1
    iget v0, p0, Lp0/F;->a:I

    .line 2
    .line 3
    packed-switch v0, :pswitch_data_0

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lp0/F;->c:Ljava/lang/Object;

    .line 7
    .line 8
    check-cast v0, LC7/a;

    .line 9
    .line 10
    iget-object v0, v0, LC7/a;->a:Ljava/lang/String;

    .line 11
    .line 12
    new-instance v1, Ljava/lang/StringBuilder;

    .line 13
    .line 14
    const-string v2, "related-shelf index="

    .line 15
    .line 16
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    iget p0, p0, Lp0/F;->b:I

    .line 20
    .line 21
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    const-string p0, " key="

    .line 25
    .line 26
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    .line 31
    .line 32
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object p0

    .line 36
    return-object p0

    .line 37
    :pswitch_0
    iget-object v0, p0, Lp0/F;->c:Ljava/lang/Object;

    .line 38
    .line 39
    check-cast v0, Lp0/B;

    .line 40
    .line 41
    iget-object v0, v0, Lp0/B;->d:Lz1/Q;

    .line 42
    .line 43
    iget-object v0, v0, Lz1/Q;->b:Lz1/s;

    .line 44
    .line 45
    iget p0, p0, Lp0/F;->b:I

    .line 46
    .line 47
    invoke-virtual {v0, p0}, Lz1/s;->d(I)I

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 52
    .line 53
    .line 54
    move-result-object p0

    .line 55
    return-object p0

    .line 56
    nop

    .line 57
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
