.class public interface abstract Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;
.super Ljava/lang/Object;
.source "MusicApp"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0008\u000f\u0008f\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\n\u0010\u0008J!\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u000c\u0010\rJC\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001c\u0008\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH&\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J=\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u001c\u0008\u0002\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000fH&\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J!\u0010\u0017\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u001d\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00122\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010\u001e\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u001e\u0010 \u00a8\u0006!"
    }
    d2 = {
        "Lcom/apple/android/music/storeapi/stores/interfaces/CookieStoreInterface;",
        "",
        "",
        "cookieString",
        "",
        "dsid",
        "",
        "setCookieFromHeaderValue",
        "(Ljava/lang/String;J)V",
        "name",
        "removeCookieByName",
        "Lcom/apple/android/music/storeapi/model/Cookie;",
        "findCookieByName",
        "(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;",
        "url",
        "Lkotlin/Function2;",
        "",
        "cookieFilter",
        "",
        "getCookieListForHttpHeader",
        "(Ljava/lang/String;JLoi/p;)Ljava/util/List;",
        "getCookieForHttpHeader",
        "(Ljava/lang/String;JLoi/p;)Ljava/lang/String;",
        "getCookieForUser",
        "(Ljava/lang/String;J)Ljava/lang/String;",
        "allCookiesForUser",
        "(J)Ljava/util/List;",
        "allow",
        "setExplicitContentState",
        "(ZJ)V",
        "clear",
        "(J)V",
        "()V",
        "StoreApi_musicRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public abstract allCookiesForUser(J)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/Cookie;",
            ">;"
        }
    .end annotation
.end method

.method public abstract clear()V
.end method

.method public abstract clear(J)V
.end method

.method public abstract findCookieByName(Ljava/lang/String;J)Lcom/apple/android/music/storeapi/model/Cookie;
.end method

.method public abstract getCookieForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/lang/String;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Loi/p<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation
.end method

.method public abstract getCookieForUser(Ljava/lang/String;J)Ljava/lang/String;
.end method

.method public abstract getCookieListForHttpHeader(Ljava/lang/String;JLoi/p;)Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "J",
            "Loi/p<",
            "-",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/apple/android/music/storeapi/model/Cookie;",
            ">;"
        }
    .end annotation
.end method

.method public abstract removeCookieByName(Ljava/lang/String;J)V
.end method

.method public abstract setCookieFromHeaderValue(Ljava/lang/String;J)V
.end method

.method public abstract setExplicitContentState(ZJ)V
.end method
