package com.apple.mediaservices.amsuikit.pageview.webcontainer.webview;

import android.annotation.SuppressLint;
import dk.InterfaceC18177e;
import fk.C18558k0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p170I.C2084W;
import p195J3.C2448C;
import p210Ji.C2933e;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p660gk.C18802A;
import p660gk.C18830y;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081\b\u0018\u0000 52\u00020\u0001:\u000265B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fBU\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000b\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0012J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0012J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0012J\u0010\u0010!\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b!\u0010\"JL\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010\u0012J\u0010\u0010&\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b&\u0010\u001dJ\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0003\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\f\n\u0004\b\u0003\u0010+\u0012\u0004\b,\u0010-R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b/\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010+\u001a\u0004\b0\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b1\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010+\u001a\u0004\b2\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\"¨\u00067"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "", "", "type", "", "code", "domain", "title", "message", "Lgk/y;", "userInfo", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/y;)V", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/y;Lfk/k0;)V", "component1", "()Ljava/lang/String;", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$AMSUIKit_release", "(Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;Lek/b;Ldk/e;)V", "write$Self", "component2", "()I", "component3", "component4", "component5", "component6", "()Lgk/y;", "copy", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lgk/y;)Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getType$annotations", "()V", "I", "getCode", "getDomain", "getTitle", "getMessage", "Lgk/y;", "getUserInfo", "Companion", "$serializer", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@SuppressLint({"UnsafeOptInUsageError"})
@InterfaceC10096h
public final /* data */ class WebJSError {
    private final int code;
    private final String domain;
    private final String message;
    private final String title;
    private final String type;
    private final C18830y userInfo;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/mediaservices/amsuikit/pageview/webcontainer/webview/WebJSError;", "serializer", "()Lbk/c;", "AMSUIKit_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<WebJSError> serializer() {
            return WebJSError$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    public /* synthetic */ WebJSError(int i10, String str, int i11, String str2, String str3, String str4, C18830y c18830y, C18558k0 c18558k0) {
        if (62 != (i10 & 62)) {
            C2933e.m4762h(i10, 62, WebJSError$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        if ((i10 & 1) == 0) {
            this.type = "Error";
        } else {
            this.type = str;
        }
        this.code = i11;
        this.domain = str2;
        this.title = str3;
        this.message = str4;
        this.userInfo = c18830y;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getType() {
        return this.type;
    }

    public static /* synthetic */ WebJSError copy$default(WebJSError webJSError, String str, int i10, String str2, String str3, String str4, C18830y c18830y, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = webJSError.type;
        }
        if ((i11 & 2) != 0) {
            i10 = webJSError.code;
        }
        if ((i11 & 4) != 0) {
            str2 = webJSError.domain;
        }
        if ((i11 & 8) != 0) {
            str3 = webJSError.title;
        }
        if ((i11 & 16) != 0) {
            str4 = webJSError.message;
        }
        if ((i11 & 32) != 0) {
            c18830y = webJSError.userInfo;
        }
        String str5 = str4;
        C18830y c18830y2 = c18830y;
        return webJSError.copy(str, i10, str2, str3, str5, c18830y2);
    }

    public static final /* synthetic */ void write$Self$AMSUIKit_release(WebJSError self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        output.mo3460w0(serialDesc, 0, self.type);
        output.mo3433Y(1, self.code, serialDesc);
        output.mo3460w0(serialDesc, 2, self.domain);
        output.mo3460w0(serialDesc, 3, self.title);
        output.mo3460w0(serialDesc, 4, self.message);
        output.mo3458v(serialDesc, 5, C18802A.f60452a, self.userInfo);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCode() {
        return this.code;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final C18830y getUserInfo() {
        return this.userInfo;
    }

    public final WebJSError copy(String type, int code, String domain, String title, String message, C18830y userInfo) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(domain, "domain");
        C19981l.m26525g(title, "title");
        C19981l.m26525g(message, "message");
        C19981l.m26525g(userInfo, "userInfo");
        return new WebJSError(type, code, domain, title, message, userInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WebJSError)) {
            return false;
        }
        WebJSError webJSError = (WebJSError) other;
        return C19981l.m26521c(this.type, webJSError.type) && this.code == webJSError.code && C19981l.m26521c(this.domain, webJSError.domain) && C19981l.m26521c(this.title, webJSError.title) && C19981l.m26521c(this.message, webJSError.message) && C19981l.m26521c(this.userInfo, webJSError.userInfo);
    }

    public final int getCode() {
        return this.code;
    }

    public final String getDomain() {
        return this.domain;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getTitle() {
        return this.title;
    }

    public final C18830y getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        return this.userInfo.f60503a.hashCode() + C2448C.m3853a(C2448C.m3853a(C2448C.m3853a(C2084W.m3470a(this.code, this.type.hashCode() * 31, 31), 31, this.domain), 31, this.title), 31, this.message);
    }

    public String toString() {
        return "WebJSError(type=" + this.type + ", code=" + this.code + ", domain=" + this.domain + ", title=" + this.title + ", message=" + this.message + ", userInfo=" + this.userInfo + ')';
    }

    public WebJSError(String type, int i10, String domain, String title, String message, C18830y userInfo) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(domain, "domain");
        C19981l.m26525g(title, "title");
        C19981l.m26525g(message, "message");
        C19981l.m26525g(userInfo, "userInfo");
        this.type = type;
        this.code = i10;
        this.domain = domain;
        this.title = title;
        this.message = message;
        this.userInfo = userInfo;
    }

    public /* synthetic */ WebJSError(String str, int i10, String str2, String str3, String str4, C18830y c18830y, int i11, C19976g c19976g) {
        this((i11 & 1) != 0 ? "Error" : str, i10, str2, str3, str4, c18830y);
    }

    private static /* synthetic */ void getType$annotations() {
    }
}
