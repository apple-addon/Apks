.class public final LY5/a$c;
.super Ljava/lang/Object;
.source "MusicApp"

# interfaces
.implements Lm1/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LY5/a;->c(LO0/i;LY5/b;Ljava/lang/String;LO0/c;Lm1/k;FLV0/z;ZLz0/n;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# static fields
.field public static final a:LY5/a$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY5/a$c;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY5/a$c;->a:LY5/a$c;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final h(Lm1/d0;Ljava/util/List;J)Lm1/b0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lm1/d0;",
            "Ljava/util/List<",
            "+",
            "Lm1/Z;",
            ">;J)",
            "Lm1/b0;"
        }
    .end annotation

    .line 1
    invoke-static {p3, p4}, LO1/a;->j(J)I

    .line 2
    .line 3
    .line 4
    move-result p0

    .line 5
    invoke-static {p3, p4}, LO1/a;->i(J)I

    .line 6
    .line 7
    .line 8
    move-result p2

    .line 9
    sget-object p3, Lbi/y;->a:Lbi/y;

    .line 10
    .line 11
    sget-object p4, LY5/a$c$a;->a:LY5/a$c$a;

    .line 12
    .line 13
    invoke-interface {p1, p0, p2, p3, p4}, Lm1/d0;->G0(IILjava/util/Map;Loi/l;)Lm1/b0;

    .line 14
    .line 15
    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method
