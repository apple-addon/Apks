package com.apple.android.music.model.notifications;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.internal.measurement.C4609h0;
import ek.b;
import fk.C4981y;
import fk.L;
import fk.k0;
import fk.o0;
import java.io.Serializable;
import java.util.Collections;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p044bk.c;
import p044bk.h;
import p088dk.e;
import p169hi.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u0000 #2\u00020\u0001:\u0003$%#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003BO\b\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0002\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u001d\u0010\u001aJ\u0019\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010 R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010!R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010 R\"\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\"¨\u0006&"}, d2 = {"Lcom/apple/android/music/model/notifications/ServerAction;", "Ljava/io/Serializable;", "<init>", "()V", "", "seen0", "", "url", "Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "method", TtmlNode.TAG_BODY, "", "headers", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;Ljava/lang/String;Ljava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/notifications/ServerAction;Lek/b;Ldk/e;)V", "write$Self", "getUrl", "()Ljava/lang/String;", "getMethod", "()Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "getBody", "getHeaders", "()Ljava/util/Map;", "Ljava/lang/String;", "Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "Ljava/util/Map;", "Companion", "ServerActionMethod", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@h
public final class ServerAction implements Serializable {
    private static final c<Object>[] $childSerializers;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String body;
    private Map<String, String> headers;
    private ServerActionMethod method;
    private String url;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/notifications/ServerAction$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/notifications/ServerAction;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public final c<ServerAction> serializer() {
            return ServerAction$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/model/notifications/ServerAction$ServerActionMethod;", "", "<init>", "(Ljava/lang/String;I)V", "GET", "POST", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public enum ServerActionMethod {
        GET,
        POST;

        private static final /* synthetic */ a $ENTRIES = C4609h0.e(values());

        public static a<ServerActionMethod> getEntries() {
            return $ENTRIES;
        }
    }

    static {
        C4981y c4981yK = L0.a.k("com.apple.android.music.model.notifications.ServerAction.ServerActionMethod", ServerActionMethod.values());
        o0 o0Var = o0.f58340a;
        $childSerializers = new c[]{null, c4981yK, null, new L(o0Var, o0Var)};
    }

    public ServerAction() {
        Map<String, String> map = Collections.EMPTY_MAP;
        l.f(map, "emptyMap(...)");
        this.headers = map;
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(ServerAction self, b output, e serialDesc) {
        c<Object>[] cVarArr = $childSerializers;
        if (output.u0(serialDesc) || self.url != null) {
            output.Z(serialDesc, 0, o0.f58340a, self.url);
        }
        if (output.u0(serialDesc) || self.method != null) {
            output.Z(serialDesc, 1, cVarArr[1], self.method);
        }
        if (output.u0(serialDesc) || self.body != null) {
            output.Z(serialDesc, 2, o0.f58340a, self.body);
        }
        if (!output.u0(serialDesc)) {
            Map<String, String> map = self.headers;
            Map map2 = Collections.EMPTY_MAP;
            l.f(map2, "emptyMap(...)");
            if (l.c(map, map2)) {
                return;
            }
        }
        output.v(serialDesc, 3, cVarArr[3], self.headers);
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

    public /* synthetic */ ServerAction(int i10, String str, ServerActionMethod serverActionMethod, String str2, Map map, k0 k0Var) {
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
        l.f(map2, "emptyMap(...)");
        this.headers = map2;
    }
}
