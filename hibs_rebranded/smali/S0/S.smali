.class public final synthetic LS0/S;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LS0/Q;

.field public final synthetic b:[Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(LS0/Q;[Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LS0/S;->a:LS0/Q;

    .line 5
    .line 6
    iput-object p2, p0, LS0/S;->b:[Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .line 1
    iget-object v0, p0, LS0/S;->a:LS0/Q;

    .line 2
    .line 3
    iget-object v1, p0, LS0/S;->b:[Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0, v1}, LS0/Q$b;->x(LS0/Q;[Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
