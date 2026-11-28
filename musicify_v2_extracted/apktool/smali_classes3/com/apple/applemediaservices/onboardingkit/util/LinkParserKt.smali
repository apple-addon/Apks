.class public final Lcom/apple/applemediaservices/onboardingkit/util/LinkParserKt;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001d\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "",
        "text",
        "LFj/i;",
        "LGj/j;",
        "findLinkLocationsInText",
        "(Ljava/lang/String;)LFj/i;",
        "onboardingkit-ui_tvRelease"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final findLinkLocationsInText(Ljava/lang/String;)LFj/i;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "LFj/i<",
            "LGj/j;",
            ">;"
        }
    .end annotation

    .line 1
    const-string v0, "text"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/l;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LGj/n;

    .line 7
    .line 8
    const-string v1, "(?<![@0-9a-z?&/:.\\-])(?:[0-9a-z?&/:.\\-]+\\.)?apple\\.com[0-9a-z?&/:.\\-]*(?<!\\.)"

    .line 9
    .line 10
    sget-object v2, LGj/q;->IGNORE_CASE:LGj/q;

    .line 11
    .line 12
    invoke-direct {v0, v1, v2}, LGj/n;-><init>(Ljava/lang/String;LGj/q;)V

    .line 13
    .line 14
    .line 15
    invoke-static {v0, p0}, LGj/n;->c(LGj/n;Ljava/lang/String;)LFj/g;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    return-object p0
.end method
