package com.apple.android.music.model.notifications;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C17167h0;
import dk.InterfaceC18177e;
import fk.C18523L;
import fk.C18558k0;
import fk.C18566o0;
import fk.C18585y;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 #2\u00020\u0001:\u0003$%#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BO\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001aJ\u0019\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010!R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010 R\"\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/ServerAction;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "url", "Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "method", TtmlNode.TAG_BODY, "", "headers", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;Ljava/lang/String;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/ServerAction;Lek/b;Ldk/e;)V", "write$Self", "getUrl", "()Ljava/lang/String;", "getMethod", "()Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "getBody", "getHeaders", "()Ljava/util/Map;", "Ljava/lang/String;", "Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "Ljava/util/Map;", "Companion", "ServerActionMethod", "$serializer", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public final class ServerAction implements Serializable {
    private static final InterfaceC10091c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String body;
    private Map<String, String> headers;
    private ServerActionMethod method;
    private String url;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/ServerAction$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/ServerAction;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final InterfaceC10091c<ServerAction> serializer() {
            return ServerAction$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m26487d2 = {"Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "", "<init>", "(Ljava/lang/String;I)V", "GET", "POST", "SV_DataModel_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum ServerActionMethod {
        GET,
        POST;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<ServerActionMethod> getEntries() {
            return $ENTRIES;
        }
    }

    static {
        C18585y c18585yM5306k = C3408a.m5306k("com.apple.android.music.model.notifications.ServerAction.ServerActionMethod", ServerActionMethod.values());
        C18566o0 c18566o0 = C18566o0.f59891a;
        $childSerializers = new InterfaceC10091c[]{null, c18585yM5306k, null, new C18523L(c18566o0, c18566o0)};
    }

    public ServerAction() {
        Map<String, String> map = Collections.EMPTY_MAP;
        C19981l.m26524f(map, "emptyMap(...)");
        this.headers = map;
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(ServerAction self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        InterfaceC10091c<Object>[] interfaceC10091cArr = $childSerializers;
        if (output.mo24452u0(serialDesc) || self.url != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.url);
        }
        if (output.mo24452u0(serialDesc) || self.method != null) {
            output.mo3434Z(serialDesc, 1, interfaceC10091cArr[1], self.method);
        }
        if (output.mo24452u0(serialDesc) || self.body != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.body);
        }
        if (!output.mo24452u0(serialDesc)) {
            Map<String, String> map = self.headers;
            Map map2 = Collections.EMPTY_MAP;
            C19981l.m26524f(map2, "emptyMap(...)");
            if (C19981l.m26521c(map, map2)) {
                return;
            }
        }
        output.mo3458v(serialDesc, 3, interfaceC10091cArr[3], self.headers);
    }

    public final String getBody() {
        return this.body;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final ServerActionMethod getMethod() {
        return this.method;
    }

    public final String getUrl() {
        return this.url;
    }

    public /* synthetic */ ServerAction(int i10, String str, ServerActionMethod serverActionMethod, String str2, Map map, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.url = null;
        } else {
            this.url = str;
        }
        if ((i10 & 2) == 0) {
            this.method = null;
        } else {
            this.method = serverActionMethod;
        }
        if ((i10 & 4) == 0) {
            this.body = null;
        } else {
            this.body = str2;
        }
        if ((i10 & 8) != 0) {
            this.headers = map;
            return;
        }
        Map<String, String> map2 = Collections.EMPTY_MAP;
        C19981l.m26524f(map2, "emptyMap(...)");
        this.headers = map2;
    }
}
