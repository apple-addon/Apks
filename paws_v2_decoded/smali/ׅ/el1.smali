.class public final synthetic Lׅ/el1;
.super Ljava/lang/Object;
.source "_"

# interfaces
.implements Lׅ/wj0;


# instance fields
.field public final synthetic B:Lׅ/fl1;


# direct methods
.method public synthetic constructor <init>(Lׅ/fl1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lׅ/el1;->B:Lׅ/fl1;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final В(Lׅ/zj0;Lׅ/rj0;)V
    .locals 1

    .line 1
    sget-object p1, Lׅ/rj0;->ON_START:Lׅ/rj0;

    .line 2
    .line 3
    iget-object v0, p0, Lׅ/el1;->B:Lׅ/fl1;

    .line 4
    .line 5
    if-ne p2, p1, :cond_0

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    iput-boolean p1, v0, Lׅ/fl1;->x:Z

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    sget-object p1, Lׅ/rj0;->ON_STOP:Lׅ/rj0;

    .line 12
    .line 13
    if-ne p2, p1, :cond_1

    .line 14
    .line 15
    const/4 p1, 0x0

    .line 16
    iput-boolean p1, v0, Lׅ/fl1;->x:Z

    .line 17
    .line 18
    :cond_1
    return-void
.end method
